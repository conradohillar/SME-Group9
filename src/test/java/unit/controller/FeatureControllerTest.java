package unit.controller;

import controller.FeatureController;
import model.feature.FeatureModel;
import model.feature.FeatureType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import utils.Subscriber;

import static org.junit.jupiter.api.Assertions.*;

public class FeatureControllerTest {
    private FeatureController featureController;
    private int notifications;
    private final Subscriber counter = () -> notifications++;

    @BeforeEach
    void setUp() {
        featureController = FeatureController.getInstance();
        featureController.resetState();

        notifications = 0;
        FeatureModel.getInstance().subscribe(counter);
    }

    @AfterEach
    void tearDown() {
        FeatureModel.getInstance().unsubscribe(counter);
    }

    @Test
    void testDeactivateNonMandatoryFeature() {
        assertDoesNotThrow(() -> featureController.deactivate(FeatureType.EXAM));
        assertFalse(featureController.isActive(FeatureType.EXAM));
    }

    @Test
    void testDeactivateMandatoryFeature() {
        assertThrows(IllegalStateException.class, () -> featureController.deactivate(FeatureType.COURSE));
        assertTrue(featureController.isActive(FeatureType.COURSE));
    }

    @Test
    void testDeactivateFeatureWithInactiveDependencyFeature() {
        featureController.deactivate(FeatureType.EXERCISE);
        assertThrows(IllegalStateException.class, () -> featureController.deactivate(FeatureType.EXAM));
        assertFalse(featureController.isActive(FeatureType.EXAM));
    }

    @Test
    void testDeactivateWithChildrenNotifiesOnce() {
        featureController.deactivate(FeatureType.EXERCISE);
        assertEquals(1, notifications);
    }

    @Test
    void testActivateWithChildrenNotifiesOnce() {
        featureController.deactivate(FeatureType.EXERCISE);
        notifications = 0;

        featureController.activate(FeatureType.EXERCISE);

        assertEquals(1, notifications);
    }

    @Test
    void testUnsubscribedSubscriberIsNotNotified() {
        FeatureModel.getInstance().unsubscribe(counter);

        featureController.deactivate(FeatureType.EXAM);

        assertEquals(0, notifications);
    }
}
