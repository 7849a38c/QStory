package p013;

import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲苏子.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6172 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Throwable f16854;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC6171 f16855;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6171 f16856;

    public /* synthetic */ C6172(InterfaceC6171 interfaceC6171, Throwable th, int i) {
        this(interfaceC6171, (C6168) null, (i & 4) != 0 ? null : th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6172)) {
            return false;
        }
        C6172 c6172 = (C6172) obj;
        return AbstractC4394.m8917(this.f16856, c6172.f16856) && AbstractC4394.m8917(this.f16855, c6172.f16855) && AbstractC4394.m8917(this.f16854, c6172.f16854);
    }

    public final int hashCode() {
        int iHashCode = this.f16856.hashCode() * 31;
        InterfaceC6171 interfaceC6171 = this.f16855;
        int iHashCode2 = (iHashCode + (interfaceC6171 == null ? 0 : interfaceC6171.hashCode())) * 31;
        Throwable th = this.f16854;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "ConnectResult(plan=" + this.f16856 + ", nextPlan=" + this.f16855 + ", throwable=" + this.f16854 + ')';
    }

    public C6172(InterfaceC6171 interfaceC6171, C6168 c6168, Throwable th) {
        this.f16856 = interfaceC6171;
        this.f16855 = c6168;
        this.f16854 = th;
    }
}
