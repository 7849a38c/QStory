package top.yukonga.miuix.kmp.basic;

import androidx.compose.ui.graphics.C1599;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.basic.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6004 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final long f16423;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f16424;

    public C6004(long j, long j2) {
        this.f16424 = j;
        this.f16423 = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6004)) {
            return false;
        }
        C6004 c6004 = (C6004) obj;
        return C1599.m2939(this.f16424, c6004.f16424) && C1599.m2939(this.f16423, c6004.f16423);
    }

    public final int hashCode() {
        int i = C1599.f4698;
        return Long.hashCode(this.f16423) + (Long.hashCode(this.f16424) * 31);
    }

    public final String toString() {
        return "CardColors(color=" + C1599.m2944(this.f16424) + ", contentColor=" + C1599.m2944(this.f16423) + ")";
    }
}
