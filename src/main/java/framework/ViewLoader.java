package framework;

import java.lang.reflect.InvocationTargetException;

final class ViewLoader {

    private ViewLoader() {
    }

    static <V> V load(String viewName, Object model, Class<V> viewType) {
        Class<?> modelClass = model.getClass();
        try {
            Class<?> viewClass = Class.forName(viewName);
            return viewType.cast(viewClass.getConstructor(modelClass).newInstance(model));
        } catch (ClassNotFoundException e) {
            throw new IllegalStateException("No view " + viewName + " for " + modelClass.getSimpleName(), e);
        } catch (NoSuchMethodException e) {
            throw new IllegalStateException(viewName + " needs a public constructor taking " + modelClass.getSimpleName(), e);
        } catch (InvocationTargetException e) {
            throw new RuntimeException(e.getCause());
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }
}
