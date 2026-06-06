package com.android.dx.dex.file;

import bsh.C2632;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class IndexedItem extends Item {
    private int index = -1;

    public final int getIndex() {
        int i = this.index;
        if (i >= 0) {
            return i;
        }
        C2632.m5294("index not yet set");
        return 0;
    }

    public final boolean hasIndex() {
        return this.index >= 0;
    }

    public final String indexString() {
        return "[" + Integer.toHexString(this.index) + ']';
    }

    public final void setIndex(int i) {
        if (this.index == -1) {
            this.index = i;
        } else {
            C2632.m5294("index already set");
        }
    }
}
