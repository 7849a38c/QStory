package kotlin.text;

import p048.C6515;

/* JADX INFO: renamed from: kotlin.text.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5145 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6515 f14689;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f14690;

    public C5145(String str, C6515 c6515) {
        this.f14690 = str;
        this.f14689 = c6515;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5145)) {
            return false;
        }
        C5145 c5145 = (C5145) obj;
        return this.f14690.equals(c5145.f14690) && this.f14689.equals(c5145.f14689);
    }

    public final int hashCode() {
        return this.f14689.hashCode() + (this.f14690.hashCode() * 31);
    }

    public final String toString() {
        return "MatchGroup(value=" + this.f14690 + ", range=" + this.f14689 + ')';
    }
}
