package androidx.compose.ui.graphics;

import android.graphics.PathMeasure;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1612 implements InterfaceC1578 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final PathMeasure f4719;

    public C1612(PathMeasure pathMeasure) {
        this.f4719 = pathMeasure;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean m2966(float f, float f2, C1614 c1614) {
        if (c1614 != null) {
            return this.f4719.getSegment(f, f2, c1614.f4724, true);
        }
        C5880.m11227("Unable to obtain android.graphics.Path");
        return false;
    }
}
