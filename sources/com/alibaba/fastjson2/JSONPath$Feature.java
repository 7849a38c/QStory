package com.alibaba.fastjson2;

/* JADX INFO: compiled from: r8-map-id-cb39a6809a634dd4ad3d163e22b2e3b526599fa3253f8854b17de2b335a1a776 */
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
