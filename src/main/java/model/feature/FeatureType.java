package model.feature;

import java.util.Set;
import java.util.HashSet;

public enum FeatureType {
    COURSE                      (false),
    EXERCISE                    (true),
    EXERCISE_MULTIPLE_CHOICE    (true, new HashSet<>(Set.of(FeatureType.EXERCISE))),
    THEORETICAL_SECTION         (true, new TheoreticalSectionFeatureHandler()),
    EXERCISE_TRUE_FALSE         (true, new HashSet<>(Set.of(FeatureType.EXERCISE))),
    EXERCISE_COMPLETE_PHRASE    (true, new HashSet<>(Set.of(FeatureType.EXERCISE))),
    EXERCISE_OPEN_ENDED         (true, new HashSet<>(Set.of(FeatureType.EXERCISE))),
    EXERCISE_UPLOAD_IMAGE       (true, new HashSet<>(Set.of(FeatureType.EXERCISE))),
    EXERCISE_HINTS              (true, new HashSet<>(Set.of(FeatureType.EXERCISE))),
    EXERCISE_EXPLANATIONS       (true, new HashSet<>(Set.of(FeatureType.EXERCISE))),
    EXAM                        (true, new HashSet<>(Set.of(FeatureType.EXERCISE))),
    DIFFICULTY                  (false),
    UNIT                        (false),
    LEARNING_MATERIAL           (false),
    USER                        (false),
    SUBSCRIPTION                (true, new SubscriptionFeatureHandler()),
    ONLINE_CLASS                (true),
    GROUP_CLASS                 (true, new HashSet<>(Set.of(FeatureType.ONLINE_CLASS))),
    PRIVATE_CLASS               (true, new HashSet<>(Set.of(FeatureType.ONLINE_CLASS))),
    PRACTICAL_SECTION           (true, new PracticalSectionFeatureHandler(), new HashSet<>(Set.of(FeatureType.EXERCISE))),
    AI_CHATBOT                  (true),
    BUG_REPORT                  (true);

    private final boolean canBeDeactivated;
    private final FeatureHandler handler;
    private Set<FeatureType> dependencies = new HashSet<>();

    FeatureType(boolean canBeDeactivated) {
        this.canBeDeactivated = canBeDeactivated;
        this.handler = new FeatureHandler() {};
    }

    FeatureType(boolean canBeDeactivated, FeatureHandler handler) {
        this.canBeDeactivated = canBeDeactivated;
        this.handler = handler;
    }

    FeatureType(boolean canBeDeactivated, FeatureHandler handler, Set<FeatureType> dependsOn) {
        this(canBeDeactivated, handler);
        this.dependencies = dependsOn;
    }

    FeatureType(boolean canBeDeactivated, Set<FeatureType> dependsOn) {
        this(canBeDeactivated);
        this.dependencies = dependsOn;
    }

    public boolean canBeDeactivated() {
        return canBeDeactivated;
    }

    public FeatureHandler getHandler() {
        return handler;
    }

    public Set<FeatureType> getDependencies() {
        return Set.copyOf(dependencies);
    }

    public Set<FeatureType> getChildrenFeatures() {
        Set<FeatureType> toReturn = new HashSet<>();
        for (FeatureType childFeature : FeatureType.values()) {
            if (childFeature.dependsOn(this)) {
                toReturn.add(childFeature);
            }
        }
        return toReturn;
    }

    public boolean dependsOn(FeatureType featureType) {
        return dependencies.contains(featureType);
    }

}
