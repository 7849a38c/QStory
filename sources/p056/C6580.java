package p056;

import p007.AbstractC6133;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言世子楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6580 implements InterfaceC6578 {
    public static final C6581 Companion = new C6581();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f17962;

    public /* synthetic */ C6580(String str) {
        this.f17962 = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C6580) {
            return this.f17962.equals(((C6580) obj).f17962);
        }
        return false;
    }

    @Override // p056.InterfaceC6578
    public final String getValue() {
        return this.f17962;
    }

    public final int hashCode() {
        return this.f17962.hashCode();
    }

    public final String toString() {
        return AbstractC6133.m11558(')', "Other(value=", this.f17962);
    }
}
