package p056;

import kotlin.jvm.internal.AbstractC4394;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6694 {
    public static final C6691 Companion = new C6691();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C6693 f18114;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7148 f18115;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7148 f18116;

    public C6694(int i, C7148 c7148, C7148 c71482, C6693 c6693) {
        this.f18116 = (i & 1) == 0 ? AbstractC6598.f17980 : c7148;
        if ((i & 2) == 0) {
            this.f18115 = AbstractC6598.f17980;
        } else {
            this.f18115 = c71482;
        }
        if ((i & 4) == 0) {
            this.f18114 = null;
        } else {
            this.f18114 = c6693;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6694)) {
            return false;
        }
        C6694 c6694 = (C6694) obj;
        return AbstractC4394.m8917(this.f18116, c6694.f18116) && AbstractC4394.m8917(this.f18115, c6694.f18115) && AbstractC4394.m8917(this.f18114, c6694.f18114);
    }

    public final int hashCode() {
        C7148 c7148 = this.f18116;
        int iHashCode = (c7148 == null ? 0 : c7148.f19120.hashCode()) * 31;
        C7148 c71482 = this.f18115;
        int iHashCode2 = (iHashCode + (c71482 == null ? 0 : c71482.f19120.hashCode())) * 31;
        C6693 c6693 = this.f18114;
        return iHashCode2 + (c6693 != null ? c6693.hashCode() : 0);
    }

    public final String toString() {
        return "ClientCapabilities(experimental=" + this.f18116 + ", sampling=" + this.f18115 + ", roots=" + this.f18114 + ')';
    }
}
