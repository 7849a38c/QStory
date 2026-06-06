package top.yukonga.miuix.kmp.basic;

import androidx.compose.ui.graphics.C1599;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.basic.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C6006 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final long f16426;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f16427;

    public C6006(long j, long j2) {
        this.f16427 = j;
        this.f16426 = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6006)) {
            return false;
        }
        C6006 c6006 = (C6006) obj;
        return C1599.m2939(this.f16427, c6006.f16427) && C1599.m2939(this.f16426, c6006.f16426);
    }

    public final int hashCode() {
        int i = C1599.f4698;
        return Long.hashCode(this.f16426) + (Long.hashCode(this.f16427) * 31);
    }

    public final String toString() {
        return "BasicComponentColors(color=" + C1599.m2944(this.f16427) + ", disabledColor=" + C1599.m2944(this.f16426) + ")";
    }
}
