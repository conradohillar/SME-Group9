package controller;

import model.feature.LoggableState;
import model.feature.FeatureModel;
import model.feature.FeatureType;
import model.feature.ErrorCodes;
import model.feature.FeatureActivationException;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class FeatureController implements LoggableState {
    private static final FeatureController instance = new FeatureController();
    private final FeatureModel featureModel = FeatureModel.getInstance();

    private FeatureController() {
    }

    public static FeatureController getInstance() {
        return instance;
    }

    public void activate(FeatureType featureType) {
        try {
            activateWithChildren(featureType);
        } finally {
            featureModel.notifyChanged();
        }
    }

    private void activateWithChildren(FeatureType featureType) {
        // the following is not an error but a useful message to print later. We capture the exception so no crashing occurs
        if (this.isActive(featureType)) {
            AppController.getInstance().getLogHistory().add(LocalDateTime.now() + ": Tried activating " + featureType + ". Not activated since it is already active.");
            throw new FeatureActivationException(ErrorCodes.ALREADY_IN_REQUESTED_STATE, featureType + " is already activated.");
        }

        // we have to check if all dependencies are being met
        for (FeatureType parentFeature : featureType.getDependencies()) {
            if (!isActive(parentFeature)) {
                AppController.getInstance().getLogHistory().add(LocalDateTime.now() + ": Tried activating " + featureType + ". Not activated since its parent feature is not activate.");
                throw new FeatureActivationException(ErrorCodes.MISSING_DEPENDENCY, "Parent feature " + parentFeature + " is not activated. Activate " + parentFeature + " to automatically activate " + featureType + ".");
            }
        }
        featureType.getHandler().activate();
        featureModel.setActive(featureType, true);
        AppController.getInstance().getLogHistory().add(LocalDateTime.now() + ": " + featureType + " feature activated.");

        // when we activate a feature, we reactivate all child features as well (design choice)
        for (FeatureType childFeature : featureType.getChildrenFeatures()) {
            activateWithChildren(childFeature);
        }
    }

    public void deactivate(FeatureType featureType) {
        try {
            validateMandatory(featureType);
            // the following is not an error but a useful message to print later
            if (!this.isActive(featureType)) {
                AppController.getInstance().getLogHistory().add(LocalDateTime.now() + ": Tried deactivating " + featureType + ". Not deactivated since it is already deactive.");
                throw new FeatureActivationException(ErrorCodes.ALREADY_IN_REQUESTED_STATE, featureType + " is already deactivated.");
            }
            validateDeactivation(featureType);
            deactivateWithChildren(featureType);
        } finally {
            featureModel.notifyChanged();
        }
    }

    private void validateMandatory(FeatureType featureType) {
        if (!featureType.canBeDeactivated()) {
            AppController.getInstance().getLogHistory().add(LocalDateTime.now() + ": Tried deactivating " + featureType + ". Not deactivated since it is a mandatory feature.");
            throw new FeatureActivationException(ErrorCodes.MANDATORY_FEATURE, "Feature " + featureType.name() + " is mandatory, it cannot be deactivated.");
        }
    }

    private void validateDeactivation(FeatureType featureType) {
        validateMandatory(featureType);
        featureType.getHandler().validateDeactivation(this::isActive);
        for (FeatureType childFeature : featureType.getChildrenFeatures()) {
            if (isActive(childFeature)) {
                validateDeactivation(childFeature);
            }
        }
    }

    private void deactivateWithChildren(FeatureType featureType) {
        // when we deactivate a feature, we also deactivate all the child features (design choice)
        for (FeatureType childFeature : featureType.getChildrenFeatures()) {
            if (isActive(childFeature)) {
                deactivateWithChildren(childFeature);
            }
        }
        featureType.getHandler().deactivate();
        featureModel.setActive(featureType, false);
        AppController.getInstance().getLogHistory().add(LocalDateTime.now() + ": " + featureType + " feature deactivated.");

    }

    public boolean isActive(FeatureType featureType) {
        return featureModel.isActive(featureType);
    }

    @Override
    public List<String> getCurrentStateLog() {
        List<String> logs = new ArrayList<>();
        logs.add("featureActivations:");
        for (FeatureType featureType : FeatureType.values()) {
            String dependencies = String.join(", ", featureType.getDependencies().stream().map(Enum::name).toList());
            logs.add("  " + featureType.name() + " is " + (isActive(featureType) ? "activated" : "deactivated")
                    + ", canBeDeactivated: " + featureType.canBeDeactivated() + (dependencies.isBlank() ? " " : (", dependsOn: " + dependencies)));
        }
        return logs;
    }

    // method used for tests, so that we have no problems because of the shared state caused by FeatureController being a singleton
    public void resetState() {
        for (FeatureType featureType : FeatureType.values()) {
            activateRecursively(featureType);
        }
    }

    private void activateRecursively(FeatureType featureType) {
        for (FeatureType dependency : featureType.getDependencies()) {
            if (!isActive(dependency)) {
                activateRecursively(dependency);
            }
        }
        if (!isActive(featureType)) {
            activate(featureType);
        }
    }
}
