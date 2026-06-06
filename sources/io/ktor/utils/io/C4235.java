package io.ktor.utils.io;

import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: io.ktor.utils.io.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4235 implements InterfaceC4249 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Throwable f12738;

    public C4235(Throwable th) {
        this.f12738 = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4235) && AbstractC4394.m8917(this.f12738, ((C4235) obj).f12738);
    }

    public final int hashCode() {
        Throwable th = this.f12738;
        if (th == null) {
            return 0;
        }
        return th.hashCode();
    }

    public final String toString() {
        return "Closed(cause=" + this.f12738 + ')';
    }
}
