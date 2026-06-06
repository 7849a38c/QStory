package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子兰楪苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6647 implements InterfaceC6836 {
    public static final C6643 Companion = new C6643();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC6812 f18051;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7148 f18052;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18053;

    public C6647(int i, String str, C7148 c7148, InterfaceC6812 interfaceC6812) {
        if (1 != (i & 1)) {
            AbstractC7140.m12394(i, 1, C6644.f18046.getDescriptor());
            throw null;
        }
        this.f18053 = str;
        if ((i & 2) == 0) {
            this.f18052 = AbstractC6598.f17980;
        } else {
            this.f18052 = c7148;
        }
        if ((i & 4) == 0) {
            this.f18051 = Method$Defined.ResourcesTemplatesList;
        } else {
            this.f18051 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6647)) {
            return false;
        }
        C6647 c6647 = (C6647) obj;
        return AbstractC4394.m8917(this.f18053, c6647.f18053) && AbstractC4394.m8917(this.f18052, c6647.f18052);
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f18051;
    }

    public final int hashCode() {
        String str = this.f18053;
        return this.f18052.f19120.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListResourceTemplatesRequest(cursor=");
        sb.append(this.f18053);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18052, ')');
    }
}
