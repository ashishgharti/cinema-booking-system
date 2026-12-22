package com.cinema.movie_service.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MovieStatusTest {

    @Test
    void comingSoonCannotMoveToComingSoon(){
        assertFalse(MovieStatus.COMING_SOON.canTransitionTo(MovieStatus.COMING_SOON));
    }

    @Test
    void comingSoonCanMoveToNowShowing(){
        assertTrue(MovieStatus.COMING_SOON.canTransitionTo(MovieStatus.NOW_SHOWING));
    }

    @Test
    void comingSoonCannotMoveToEnded(){
        assertFalse(MovieStatus.COMING_SOON.canTransitionTo(MovieStatus.ENDED));
    }
    @Test
    void nowShowingCannotMoveBackToComingSoon(){
        assertFalse(MovieStatus.NOW_SHOWING.canTransitionTo(MovieStatus.COMING_SOON));
    }
    @Test
    void nowShowingCannotMoveToNowShowing(){
        assertFalse(MovieStatus.NOW_SHOWING.canTransitionTo(MovieStatus.NOW_SHOWING));
    }
    @Test
    void nowShowingCanMoveToEnded(){
        assertTrue(MovieStatus.NOW_SHOWING.canTransitionTo(MovieStatus.ENDED));
    }
    @Test
    void endedCannotMoveBackToComingSoon(){
        assertFalse(MovieStatus.ENDED.canTransitionTo(MovieStatus.COMING_SOON));
    }
    @Test
    void endedCannotMoveBackToNowShowing(){
        assertFalse(MovieStatus.ENDED.canTransitionTo(MovieStatus.NOW_SHOWING));
    }
    @Test
    void endedCannotMoveToEnded(){
        assertFalse(MovieStatus.ENDED.canTransitionTo(MovieStatus.ENDED));
    }
}
