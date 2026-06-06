package com.alibaba.fastjson2.stream;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public enum StreamReader$Feature {
    IgnoreEmptyLine(1),
    ErrorAsNull(2);

    public final long mask;

    StreamReader$Feature(long j) {
        this.mask = j;
    }
}
