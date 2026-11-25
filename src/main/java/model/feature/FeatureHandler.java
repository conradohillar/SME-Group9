package model.feature;

import java.util.function.Predicate;

public interface FeatureHandler {
    default void activate() {
    }
    default void deactivate() {
    }
    default void validateDeactivation(Predicate<FeatureType> isActive) {
    }
}
