package com.typesafe.config.impl;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
class Tokenizer$ProblemException extends Exception {
    private static final long serialVersionUID = 1;
    private final C3836 problem;

    public Tokenizer$ProblemException(C3836 c3836) {
        this.problem = c3836;
    }

    public C3836 problem() {
        return this.problem;
    }
}
