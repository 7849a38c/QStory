package p056;

import kotlin.jvm.internal.AbstractC4394;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪兰哲世子苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6757 {
    public static final C6751 Companion = new C6751();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C6760 f18199;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C6772 f18200;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C6774 f18201;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7148 f18202;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7148 f18203;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7148 f18204;

    public C6757(int i, C7148 c7148, C7148 c71482, C7148 c71483, C6774 c6774, C6772 c6772, C6760 c6760) {
        this.f18204 = (i & 1) == 0 ? AbstractC6598.f17980 : c7148;
        if ((i & 2) == 0) {
            this.f18203 = AbstractC6598.f17980;
        } else {
            this.f18203 = c71482;
        }
        if ((i & 4) == 0) {
            this.f18202 = AbstractC6598.f17980;
        } else {
            this.f18202 = c71483;
        }
        if ((i & 8) == 0) {
            this.f18201 = null;
        } else {
            this.f18201 = c6774;
        }
        if ((i & 16) == 0) {
            this.f18200 = null;
        } else {
            this.f18200 = c6772;
        }
        if ((i & 32) == 0) {
            this.f18199 = null;
        } else {
            this.f18199 = c6760;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6757)) {
            return false;
        }
        C6757 c6757 = (C6757) obj;
        return AbstractC4394.m8917(this.f18204, c6757.f18204) && AbstractC4394.m8917(this.f18203, c6757.f18203) && AbstractC4394.m8917(this.f18202, c6757.f18202) && AbstractC4394.m8917(this.f18201, c6757.f18201) && AbstractC4394.m8917(this.f18200, c6757.f18200) && AbstractC4394.m8917(this.f18199, c6757.f18199);
    }

    public final int hashCode() {
        C7148 c7148 = this.f18204;
        int iHashCode = (c7148 == null ? 0 : c7148.f19120.hashCode()) * 31;
        C7148 c71482 = this.f18203;
        int iHashCode2 = (iHashCode + (c71482 == null ? 0 : c71482.f19120.hashCode())) * 31;
        C7148 c71483 = this.f18202;
        int iHashCode3 = (iHashCode2 + (c71483 == null ? 0 : c71483.f19120.hashCode())) * 31;
        C6774 c6774 = this.f18201;
        int iHashCode4 = (iHashCode3 + (c6774 == null ? 0 : c6774.hashCode())) * 31;
        C6772 c6772 = this.f18200;
        int iHashCode5 = (iHashCode4 + (c6772 == null ? 0 : c6772.hashCode())) * 31;
        C6760 c6760 = this.f18199;
        return iHashCode5 + (c6760 != null ? c6760.hashCode() : 0);
    }

    public final String toString() {
        return "ServerCapabilities(experimental=" + this.f18204 + ", sampling=" + this.f18203 + ", logging=" + this.f18202 + ", prompts=" + this.f18201 + ", resources=" + this.f18200 + ", tools=" + this.f18199 + ')';
    }

    public C6757(C6774 c6774, C6772 c6772, C6760 c6760, int i) {
        C7148 c7148 = AbstractC6598.f17980;
        c6774 = (i & 8) != 0 ? null : c6774;
        c6772 = (i & 16) != 0 ? null : c6772;
        c6760 = (i & 32) != 0 ? null : c6760;
        this.f18204 = c7148;
        this.f18203 = c7148;
        this.f18202 = c7148;
        this.f18201 = c6774;
        this.f18200 = c6772;
        this.f18199 = c6760;
    }
}
