package view.pages.exerciseTypes;

import model.exercise.MultipleChoiceExercise;
import model.content.ContentType;
import model.content.Text;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class MultipleChoiceView extends ExerciseView {
    private final List<JRadioButton> options;

    public MultipleChoiceView(MultipleChoiceExercise exercise) {
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        ButtonGroup group = new ButtonGroup();
        this.options = new ArrayList<>();

        for (String option : exercise.getOptions()) {
            JRadioButton optionButton = new JRadioButton(option);
            group.add(optionButton);
            this.options.add(optionButton);
            this.add(optionButton);
        }
    }

    @Override
    public ContentType getAnswer() {
        for (JRadioButton option : options) {
            if (option.isSelected()) {
                return new Text(option.getText());
            }
        }

        return null;
    }

    @Override
    public void setAnswerEnabled(boolean enabled) {
        for (JRadioButton option : options) {
            option.setEnabled(enabled);
        }
    }
}
