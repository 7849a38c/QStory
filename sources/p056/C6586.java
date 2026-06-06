package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言世子苏哲楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6586 implements InterfaceC6836 {
    public static final C6587 Companion = new C6587();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC6812 f17967;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7148 f17968;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f17969;

    public C6586(int i, String str, C7148 c7148, InterfaceC6812 interfaceC6812) {
        if (1 != (i & 1)) {
            AbstractC7140.m12394(i, 1, C6588.f17970.getDescriptor());
            throw null;
        }
        this.f17969 = str;
        if ((i & 2) == 0) {
            this.f17968 = AbstractC6598.f17980;
        } else {
            this.f17968 = c7148;
        }
        if ((i & 4) == 0) {
            this.f17967 = Method$Defined.ResourcesSubscribe;
        } else {
            this.f17967 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6586)) {
            return false;
        }
        C6586 c6586 = (C6586) obj;
        return AbstractC4394.m8917(this.f17969, c6586.f17969) && AbstractC4394.m8917(this.f17968, c6586.f17968);
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f17967;
    }

    public final int hashCode() {
        return this.f17968.f19120.hashCode() + (this.f17969.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SubscribeRequest(uri=");
        sb.append(this.f17969);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f17968, ')');
    }
}
