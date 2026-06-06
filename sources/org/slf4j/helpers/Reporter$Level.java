package org.slf4j.helpers;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
enum Reporter$Level {
    DEBUG(0),
    INFO(1),
    WARN(2),
    ERROR(3);

    int levelInt;

    Reporter$Level(int i) {
        this.levelInt = i;
    }

    private int getLevelInt() {
        return this.levelInt;
    }
}
