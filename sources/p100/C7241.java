package p100;

import kotlin.reflect.jvm.internal.impl.types.AbstractC4877;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import p079.AbstractC6985;

/* JADX INFO: renamed from: 飘花落叶言世苏子楪兰哲.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7241 implements InterfaceC7240 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final AbstractC6985 f19308;

    public C7241(AbstractC6985 abstractC6985) {
        this.f19308 = abstractC6985;
    }

    public final boolean equals(Object obj) {
        C7241 c7241 = obj instanceof C7241 ? (C7241) obj : null;
        return this.f19308.equals(c7241 != null ? c7241.f19308 : null);
    }

    @Override // p100.InterfaceC7240
    public final AbstractC4881 getType() {
        AbstractC4877 abstractC4877Mo9035 = this.f19308.mo9035();
        abstractC4877Mo9035.getClass();
        return abstractC4877Mo9035;
    }

    public final int hashCode() {
        return this.f19308.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Class{");
        AbstractC4877 abstractC4877Mo9035 = this.f19308.mo9035();
        abstractC4877Mo9035.getClass();
        sb.append(abstractC4877Mo9035);
        sb.append('}');
        return sb.toString();
    }
}
