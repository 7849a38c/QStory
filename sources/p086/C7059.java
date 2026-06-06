package p086;

import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.InterfaceC5092;
import p053.AbstractC6557;

/* JADX INFO: renamed from: 飘花落叶言世楪苏子哲兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7059 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC5092 f18968;

    public C7059(InterfaceC5092 interfaceC5092) {
        interfaceC5092.getClass();
        this.f18968 = interfaceC5092;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7059) {
            return AbstractC4394.m8917(this.f18968, ((C7059) obj).f18968);
        }
        return false;
    }

    public final int hashCode() {
        return this.f18968.hashCode();
    }

    public final String toString() {
        return AbstractC6557.m12030(this.f18968).getName();
    }
}
