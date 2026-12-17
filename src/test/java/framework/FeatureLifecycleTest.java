package framework;

import controller.AppController;
import controller.FeatureController;
import model.feature.FeatureModel;
import model.feature.FeatureType;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import utils.Subscriber;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class FeatureLifecycleTest {

    private final FeatureController featureController = FeatureController.getInstance();
    private final List<String> logHistory = AppController.getInstance().getLogHistory();
    private int notifications;
    private final Subscriber counter = () -> notifications++;

    static Stream<FeatureType> optionalFeatures() {
        return Arrays.stream(FeatureType.values()).filter(FeatureType::canBeDeactivated);
    }

    static Stream<FeatureType> mandatoryFeatures() {
        return Arrays.stream(FeatureType.values()).filter(featureType -> !featureType.canBeDeactivated());
    }

    @BeforeEach
    void setUp() {
        featureController.resetState();
        notifications = 0;
        FeatureModel.getInstance().subscribe(counter);
    }

    @AfterEach
    void tearDown() {
        FeatureModel.getInstance().unsubscribe(counter);
        featureController.resetState();
    }

    @ParameterizedTest
    @MethodSource("optionalFeatures")
    void optionalFeatureCanBeDeactivated(FeatureType featureType) {
        featureController.deactivate(featureType);

        assertFalse(featureController.isActive(featureType));
        for (FeatureType child : featureType.getChildrenFeatures()) {
            assertFalse(featureController.isActive(child));
        }
        assertEquals(1, notifications);
        assertTrue(logHistory.getLast().endsWith(featureType + " feature deactivated."));
    }

    @ParameterizedTest
    @MethodSource("optionalFeatures")
    void optionalFeatureCanBeReactivated(FeatureType featureType) {
        featureController.deactivate(featureType);
        notifications = 0;

        featureController.activate(featureType);

        assertTrue(featureController.isActive(featureType));
        for (FeatureType child : featureType.getChildrenFeatures()) {
            assertTrue(featureController.isActive(child));
        }
        assertEquals(1, notifications);
        assertTrue(logHistory.stream().anyMatch(line -> line.endsWith(featureType + " feature activated.")));
    }

    @ParameterizedTest
    @MethodSource("mandatoryFeatures")
    void mandatoryFeatureCannotBeDeactivated(FeatureType featureType) {
        assertThrows(IllegalStateException.class, () -> featureController.deactivate(featureType));
        assertTrue(featureController.isActive(featureType));
    }
}
