package model.navigation;

public class NavigationState {
    private static final NavigationState instance = new NavigationState();
    private Location current = new Location("Login", null, null, null);

    private NavigationState() {
    }

    public static NavigationState getInstance() {
        return instance;
    }

    public Location getCurrent() {
        return current;
    }

    public void setCurrent(Location location) {
        this.current = location;
    }
}
