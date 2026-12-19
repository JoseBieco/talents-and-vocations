package com.josebieco.talentsvocations.event;

/** Resultado de eventos que outro mod (ou o próprio jogo) pode negar. */
public enum Result {
    DENY, DEFAULT, ALLOW;

    public boolean isDenied() {
        return this == DENY;
    }
}
