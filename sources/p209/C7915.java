package p209;

import androidx.compose.ui.graphics.AbstractC1598;
import androidx.compose.ui.graphics.C1599;
import p195.AbstractC7829;

/* JADX INFO: renamed from: 飘花落叶言子苏哲楪兰世.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7915 implements InterfaceC7918 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f21942;

    public C7915(long j) {
        this.f21942 = j;
        if (j != 16) {
            return;
        }
        AbstractC7829.m13157("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7915) && C1599.m2939(this.f21942, ((C7915) obj).f21942);
    }

    public final int hashCode() {
        int i = C1599.f4698;
        return Long.hashCode(this.f21942);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) C1599.m2944(this.f21942)) + ')';
    }

    @Override // p209.InterfaceC7918
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final AbstractC1598 mo13375() {
        return null;
    }

    @Override // p209.InterfaceC7918
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final long mo13376() {
        return this.f21942;
    }

    @Override // p209.InterfaceC7918
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final float mo13377() {
        return C1599.m2938(this.f21942);
    }
}
