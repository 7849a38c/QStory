package org.apache.commons.lang3.concurrent;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public enum AbstractCircuitBreaker$State {
    CLOSED { // from class: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State.1
        @Override // org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State
        public AbstractCircuitBreaker$State oppositeState() {
            return AbstractCircuitBreaker$State.OPEN;
        }
    },
    OPEN { // from class: org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State.2
        @Override // org.apache.commons.lang3.concurrent.AbstractCircuitBreaker$State
        public AbstractCircuitBreaker$State oppositeState() {
            return AbstractCircuitBreaker$State.CLOSED;
        }
    };

    public abstract AbstractCircuitBreaker$State oppositeState();
}
