package com.alibaba.fastjson2;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public enum JSONPath$Feature {
    AlwaysReturnList(1),
    NullOnError(2),
    KeepNullValue(4),
    DisableStringArrayUnwrapping(8);

    public final long mask;

    JSONPath$Feature(long j) {
        this.mask = j;
    }
}
