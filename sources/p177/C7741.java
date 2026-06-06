package p177;

import androidx.activity.AbstractC0053;
import androidx.compose.ui.graphics.C1599;

/* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7741 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final long f21020;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final long f21021;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final long f21022;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final long f21023;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f21024;

    public C7741(long j, long j2, long j3, long j4, long j5) {
        this.f21024 = j;
        this.f21023 = j2;
        this.f21022 = j3;
        this.f21021 = j4;
        this.f21020 = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C7741)) {
            return false;
        }
        C7741 c7741 = (C7741) obj;
        return C1599.m2939(this.f21024, c7741.f21024) && C1599.m2939(this.f21023, c7741.f21023) && C1599.m2939(this.f21022, c7741.f21022) && C1599.m2939(this.f21021, c7741.f21021) && C1599.m2939(this.f21020, c7741.f21020);
    }

    public final int hashCode() {
        int i = C1599.f4698;
        return Long.hashCode(this.f21020) + AbstractC0053.m141(AbstractC0053.m141(AbstractC0053.m141(Long.hashCode(this.f21024) * 31, 31, this.f21023), 31, this.f21022), 31, this.f21021);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        AbstractC0053.m138(this.f21024, sb, ", textColor=");
        AbstractC0053.m138(this.f21023, sb, ", iconColor=");
        AbstractC0053.m138(this.f21022, sb, ", disabledTextColor=");
        AbstractC0053.m138(this.f21021, sb, ", disabledIconColor=");
        sb.append((Object) C1599.m2944(this.f21020));
        sb.append(')');
        return sb.toString();
    }
}
