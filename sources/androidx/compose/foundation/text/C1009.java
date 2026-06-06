package androidx.compose.foundation.text;

import androidx.compose.runtime.internal.C1245;
import androidx.compose.ui.text.AbstractC2048;
import androidx.compose.ui.text.C2031;
import androidx.compose.ui.text.C2068;
import androidx.compose.ui.text.font.InterfaceC1996;
import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import p205.InterfaceC7891;

/* JADX INFO: renamed from: androidx.compose.foundation.text.飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1009 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean f2951;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C2031 f2954;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C2068 f2955;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final InterfaceC1996 f2956;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final InterfaceC7891 f2957;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public LayoutDirection f2958;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final List f2959;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public C1245 f2960;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f2953 = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f2952 = 1;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final int f2950 = 1;

    public C1009(C2068 c2068, C2031 c2031, boolean z, InterfaceC7891 interfaceC7891, InterfaceC1996 interfaceC1996, List list) {
        this.f2955 = c2068;
        this.f2954 = c2031;
        this.f2951 = z;
        this.f2957 = interfaceC7891;
        this.f2956 = interfaceC1996;
        this.f2959 = list;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m1911(LayoutDirection layoutDirection) {
        C1245 c1245 = this.f2960;
        if (c1245 == null || layoutDirection != this.f2958 || c1245.mo2145()) {
            this.f2958 = layoutDirection;
            c1245 = new C1245(this.f2955, AbstractC2048.m3762(this.f2954, layoutDirection), this.f2959, this.f2957, this.f2956);
        }
        this.f2960 = c1245;
    }
}
