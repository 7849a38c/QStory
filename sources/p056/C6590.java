package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言世楪哲兰苏子, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6590 implements InterfaceC6836 {
    public static final C6589 Companion = new C6589();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC6812 f17971;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7148 f17972;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f17973;

    public C6590(int i, String str, C7148 c7148, InterfaceC6812 interfaceC6812) {
        if (1 != (i & 1)) {
            AbstractC7140.m12394(i, 1, C6593.f17975.getDescriptor());
            throw null;
        }
        this.f17973 = str;
        if ((i & 2) == 0) {
            this.f17972 = AbstractC6598.f17980;
        } else {
            this.f17972 = c7148;
        }
        if ((i & 4) == 0) {
            this.f17971 = Method$Defined.ResourcesUnsubscribe;
        } else {
            this.f17971 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6590)) {
            return false;
        }
        C6590 c6590 = (C6590) obj;
        return AbstractC4394.m8917(this.f17973, c6590.f17973) && AbstractC4394.m8917(this.f17972, c6590.f17972);
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f17971;
    }

    public final int hashCode() {
        return this.f17972.f19120.hashCode() + (this.f17973.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UnsubscribeRequest(uri=");
        sb.append(this.f17973);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f17972, ')');
    }
}
