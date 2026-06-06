package org.slf4j.helpers;

/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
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
