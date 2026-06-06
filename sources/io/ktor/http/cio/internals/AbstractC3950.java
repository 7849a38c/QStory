package io.ktor.http.cio.internals;

import io.ktor.http.cio.C3957;
import p057.InterfaceC6847;

/* JADX INFO: renamed from: io.ktor.http.cio.internals.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3950 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final InterfaceC6847 f12160;

    static {
        String property = System.getProperty("ktor.internal.cio.disable.chararray.pooling");
        f12160 = property != null ? Boolean.parseBoolean(property) : false ? new C3951() : new C3957(4096, 2);
    }
}
