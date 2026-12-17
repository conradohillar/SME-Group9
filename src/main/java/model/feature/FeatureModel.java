package model.feature;

import utils.Publisher;
import utils.Subscriber;

import java.util.EnumMap;
import java.util.Map;

public class FeatureModel {
    private static final FeatureModel instance = new FeatureModel();
    private final Map<FeatureType, Boolean> activations = new EnumMap<>(FeatureType.class);
    private final Publisher events = new Publisher();

    private FeatureModel() {
        for (FeatureType featureType : FeatureType.values()) {
            activations.put(featureType, true);
        }
    }

    public static FeatureModel getInstance() {
        return instance;
    }

    public boolean isActive(FeatureType featureType) {
        return activations.getOrDefault(featureType, false);
    }

    public void setActive(FeatureType featureType, boolean active) {
        activations.put(featureType, active);
    }

    public void notifyChanged() {
        events.notifySubscribers();
    }

    public void subscribe(Subscriber subscriber) {
        events.subscribe(subscriber);
    }

    public void unsubscribe(Subscriber subscriber) {
        events.unsubscribe(subscriber);
    }
}
