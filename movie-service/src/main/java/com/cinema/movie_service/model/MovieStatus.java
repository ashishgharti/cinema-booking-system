package com.cinema.movie_service.model;

public enum MovieStatus {
    COMING_SOON, NOW_SHOWING, ENDED;

    public boolean canTransitionTo(MovieStatus next) {
        return (this == COMING_SOON && next == NOW_SHOWING) || (this == NOW_SHOWING && next == ENDED);
    }
}
