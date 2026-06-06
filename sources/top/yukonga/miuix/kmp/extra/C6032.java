package top.yukonga.miuix.kmp.extra;

import androidx.compose.ui.graphics.C1599;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.extra.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C6032 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final long f16511;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f16512;

    public C6032(long j, long j2) {
        this.f16512 = j;
        this.f16511 = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6032)) {
            return false;
        }
        C6032 c6032 = (C6032) obj;
        return C1599.m2939(this.f16512, c6032.f16512) && C1599.m2939(this.f16511, c6032.f16511);
    }

    public final int hashCode() {
        int i = C1599.f4698;
        return Long.hashCode(this.f16511) + (Long.hashCode(this.f16512) * 31);
    }

    public final String toString() {
        return "EndActionColors(color=" + C1599.m2944(this.f16512) + ", disabledColor=" + C1599.m2944(this.f16511) + ")";
    }
}
