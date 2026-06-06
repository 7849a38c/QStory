package androidx.compose.foundation.text.contextmenu.internal;

import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.InterfaceC2100;
import p205.C7900;
import p205.C7901;
import p205.C7903;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: androidx.compose.foundation.text.contextmenu.internal.飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0800 implements InterfaceC2100 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public C7903 f2284;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public C7901 f2285;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public C7901 f2286;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public LayoutDirection f2287;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C5851 f2288;

    public C0800(C5851 c5851) {
        this.f2288 = c5851;
    }

    @Override // androidx.compose.ui.window.InterfaceC2100
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final long mo1616(C7900 c7900, long j, LayoutDirection layoutDirection, long j2) {
        C7903 c7903 = this.f2284;
        if (c7903 != null) {
            C7901 c7901 = this.f2286;
            if ((c7901 == null ? false : C7901.m13316(c7901.f21880, j)) && this.f2287 == layoutDirection) {
                C7901 c79012 = this.f2285;
                if (c79012 != null ? C7901.m13316(c79012.f21880, j2) : false) {
                    return c7903.f21881;
                }
            }
        }
        long jMo1616 = this.f2288.mo1616(c7900, j, layoutDirection, j2);
        this.f2286 = new C7901(j);
        this.f2287 = layoutDirection;
        this.f2285 = new C7901(j2);
        this.f2284 = new C7903(jMo1616);
        return jMo1616;
    }
}
