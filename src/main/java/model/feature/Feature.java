package model.feature;

import model.LoggableState;
import utils.Publisher;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/*
    Every feature has to implement this class to work properly with the controller.
    Only features that make sense to be deactivated can be deactivated (e.g. Course can't be deactivated).
    The design is so that features are default-activated, methods need to override activate() and deactivate()
    to truly do something.
*/
public abstract class Feature extends Publisher implements LoggableState {
    private final FeatureType featureType;

    protected Feature(FeatureType featureType) {
        this.featureType = featureType;
    }

    public FeatureType getFeatureType() {
        return featureType;
    }

    // This method is a template method (the hooks toString() and
    // getLoggableChildren() have to be implemented by each subclass)
    public final List<String> getCurrentStateLog(Predicate<FeatureType> isFeatureActive) {
        List<String> log = new ArrayList<>();
        if (!isFeatureActive.test(getFeatureType())) {
            return log;
        }
        log.add(this.toString());
        for (Feature c : getLoggableChildren()) {
            List<String> childLog = c.getCurrentStateLog(isFeatureActive);
            for (String line : childLog) {
                log.add("\t" + line);
            }
        }
        return log;
    }

    //
    public List<Feature> getLoggableChildren() {
        return List.of();
    }



}
