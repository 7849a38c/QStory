package p164;

import android.graphics.Insets;
import androidx.activity.AbstractC0053;
import androidx.core.os.AbstractC2175;

/* JADX INFO: renamed from: 飘花落叶言子哲楪苏世兰.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7660 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C7660 f20809 = new C7660(0, 0, 0, 0);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f20810;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f20811;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f20812;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f20813;

    public C7660(int i, int i2, int i3, int i4) {
        this.f20813 = i;
        this.f20812 = i2;
        this.f20811 = i3;
        this.f20810 = i4;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static C7660 m12896(Insets insets) {
        return m12897(insets.left, insets.top, insets.right, insets.bottom);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static C7660 m12897(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? f20809 : new C7660(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static C7660 m12898(C7660 c7660, C7660 c76602) {
        return m12897(Math.min(c7660.f20813, c76602.f20813), Math.min(c7660.f20812, c76602.f20812), Math.min(c7660.f20811, c76602.f20811), Math.min(c7660.f20810, c76602.f20810));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C7660 m12899(C7660 c7660, C7660 c76602) {
        return m12897(Math.max(c7660.f20813, c76602.f20813), Math.max(c7660.f20812, c76602.f20812), Math.max(c7660.f20811, c76602.f20811), Math.max(c7660.f20810, c76602.f20810));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7660.class != obj.getClass()) {
            return false;
        }
        C7660 c7660 = (C7660) obj;
        return this.f20810 == c7660.f20810 && this.f20813 == c7660.f20813 && this.f20811 == c7660.f20811 && this.f20812 == c7660.f20812;
    }

    public final int hashCode() {
        return (((((this.f20813 * 31) + this.f20812) * 31) + this.f20811) * 31) + this.f20810;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Insets{left=");
        sb.append(this.f20813);
        sb.append(", top=");
        sb.append(this.f20812);
        sb.append(", right=");
        sb.append(this.f20811);
        sb.append(", bottom=");
        return AbstractC0053.m154(sb, this.f20810, '}');
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final Insets m12900() {
        return AbstractC2175.m3961(this.f20813, this.f20812, this.f20811, this.f20810);
    }
}
