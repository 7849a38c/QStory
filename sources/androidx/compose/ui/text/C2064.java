package androidx.compose.ui.text;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p195.AbstractC7829;
import p205.C7894;
import p205.C7896;
import p209.C7913;
import p209.C7914;
import p209.C7921;
import p209.C7923;
import p209.C7927;
import p209.C7928;
import p209.C7929;

/* JADX INFO: renamed from: androidx.compose.ui.text.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2064 implements InterfaceC2053 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C7928 f6107;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C2055 f6108;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7923 f6109;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final long f6110;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f6111;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f6112;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final int f6113;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final int f6114;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C7921 f6115;

    public C2064(int i, int i2, long j, C7923 c7923, C2055 c2055, C7928 c7928, int i3, int i4, C7921 c7921) {
        this.f6112 = i;
        this.f6111 = i2;
        this.f6110 = j;
        this.f6109 = c7923;
        this.f6108 = c2055;
        this.f6107 = c7928;
        this.f6114 = i3;
        this.f6113 = i4;
        this.f6115 = c7921;
        if (C7894.m13304(j, C7894.f21867) || C7894.m13302(j) >= 0.0f) {
            return;
        }
        AbstractC7829.m13156("lineHeight can't be negative (" + C7894.m13302(j) + ')');
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2064)) {
            return false;
        }
        C2064 c2064 = (C2064) obj;
        return this.f6112 == c2064.f6112 && this.f6111 == c2064.f6111 && C7894.m13304(this.f6110, c2064.f6110) && AbstractC4394.m8917(this.f6109, c2064.f6109) && AbstractC4394.m8917(this.f6108, c2064.f6108) && AbstractC4394.m8917(this.f6107, c2064.f6107) && this.f6114 == c2064.f6114 && this.f6113 == c2064.f6113 && AbstractC4394.m8917(this.f6115, c2064.f6115);
    }

    public final int hashCode() {
        int iM143 = AbstractC0053.m143(this.f6111, Integer.hashCode(this.f6112) * 31, 31);
        C7896[] c7896Arr = C7894.f21868;
        int iM141 = AbstractC0053.m141(iM143, 31, this.f6110);
        C7923 c7923 = this.f6109;
        int iHashCode = (iM141 + (c7923 != null ? c7923.hashCode() : 0)) * 31;
        C2055 c2055 = this.f6108;
        int iHashCode2 = (iHashCode + (c2055 != null ? c2055.hashCode() : 0)) * 31;
        C7928 c7928 = this.f6107;
        int iM1432 = AbstractC0053.m143(this.f6113, AbstractC0053.m143(this.f6114, (iHashCode2 + (c7928 != null ? c7928.hashCode() : 0)) * 31, 31), 31);
        C7921 c7921 = this.f6115;
        return iM1432 + (c7921 != null ? c7921.hashCode() : 0);
    }

    public final String toString() {
        return "ParagraphStyle(textAlign=" + ((Object) C7929.m13379(this.f6112)) + ", textDirection=" + ((Object) C7927.m13378(this.f6111)) + ", lineHeight=" + ((Object) C7894.m13301(this.f6110)) + ", textIndent=" + this.f6109 + ", platformStyle=" + this.f6108 + ", lineHeightStyle=" + this.f6107 + ", lineBreak=" + ((Object) C7913.m13373(this.f6114)) + ", hyphens=" + ((Object) C7914.m13374(this.f6113)) + ", textMotion=" + this.f6115 + ')';
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C2064 m3787(C2064 c2064) {
        return c2064 == null ? this : AbstractC2056.m3773(this, c2064.f6112, c2064.f6111, c2064.f6110, c2064.f6109, c2064.f6108, c2064.f6107, c2064.f6114, c2064.f6113, c2064.f6115);
    }
}
