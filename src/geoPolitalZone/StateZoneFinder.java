package geoPolitalZone;

public class StateZoneFinder {

    public GeoPoliticalZone findZone(String stateName) {

        String formattedState = stateName.trim()
                .replace(" ", "_")
                .toUpperCase();

        State state = State.valueOf(formattedState);

        return state.getZone();
    }
}