package framework;

import model.course.Section;

import javax.swing.*;

public class SectionViewFactory {

    private static final String VIEW_PACKAGE = "view.pages.";

    public JPanel create(Section section) {
        String viewName = VIEW_PACKAGE + section.getClass().getSimpleName() + "Panel";
        return ViewLoader.load(viewName, section, JPanel.class);
    }
}
