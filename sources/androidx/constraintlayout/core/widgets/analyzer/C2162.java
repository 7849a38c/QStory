package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;
import p203.C7874;
import p203.C7878;

/* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2162 extends AbstractC2154 {
    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo3879() {
        this.f6359 = null;
        this.f6362.m3869();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo3880() {
        C7874 c7874 = this.f6360;
        if (c7874 instanceof C7878) {
            int i = ((C7878) c7874).f21790;
            C2145 c2145 = this.f6362;
            if (i == 0 || i == 1) {
                c7874.f21759 = c2145.f6327;
            } else {
                c7874.f21756 = c2145.f6327;
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo3881() {
        C7874 c7874 = this.f6360;
        if (c7874 instanceof C7878) {
            C2145 c2145 = this.f6362;
            c2145.f6324 = true;
            ArrayList arrayList = c2145.f6329;
            C7878 c7878 = (C7878) c7874;
            int i = c7878.f21790;
            boolean z = c7878.f21789;
            int i2 = 0;
            if (i == 0) {
                c2145.f6321 = DependencyNode$Type.LEFT;
                while (i2 < c7878.f21845) {
                    C7874 c78742 = c7878.f21846[i2];
                    if (z || c78742.f21740 != 8) {
                        C2145 c21452 = c78742.f21718.f6362;
                        c21452.f6328.add(c2145);
                        arrayList.add(c21452);
                    }
                    i2++;
                }
                m3910(this.f6360.f21718.f6362);
                m3910(this.f6360.f21718.f6364);
                return;
            }
            if (i == 1) {
                c2145.f6321 = DependencyNode$Type.RIGHT;
                while (i2 < c7878.f21845) {
                    C7874 c78743 = c7878.f21846[i2];
                    if (z || c78743.f21740 != 8) {
                        C2145 c21453 = c78743.f21718.f6364;
                        c21453.f6328.add(c2145);
                        arrayList.add(c21453);
                    }
                    i2++;
                }
                m3910(this.f6360.f21718.f6362);
                m3910(this.f6360.f21718.f6364);
                return;
            }
            if (i == 2) {
                c2145.f6321 = DependencyNode$Type.TOP;
                while (i2 < c7878.f21845) {
                    C7874 c78744 = c7878.f21846[i2];
                    if (z || c78744.f21740 != 8) {
                        C2145 c21454 = c78744.f21717.f6362;
                        c21454.f6328.add(c2145);
                        arrayList.add(c21454);
                    }
                    i2++;
                }
                m3910(this.f6360.f21717.f6362);
                m3910(this.f6360.f21717.f6364);
                return;
            }
            if (i != 3) {
                return;
            }
            c2145.f6321 = DependencyNode$Type.BOTTOM;
            while (i2 < c7878.f21845) {
                C7874 c78745 = c7878.f21846[i2];
                if (z || c78745.f21740 != 8) {
                    C2145 c21455 = c78745.f21717.f6364;
                    c21455.f6328.add(c2145);
                    arrayList.add(c21455);
                }
                i2++;
            }
            m3910(this.f6360.f21717.f6362);
            m3910(this.f6360.f21717.f6364);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.InterfaceC2147
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo3871(InterfaceC2147 interfaceC2147) {
        C7878 c7878 = (C7878) this.f6360;
        int i = c7878.f21790;
        C2145 c2145 = this.f6362;
        Iterator it = c2145.f6329.iterator();
        int i2 = 0;
        int i3 = -1;
        while (it.hasNext()) {
            int i4 = ((C2145) it.next()).f6327;
            if (i3 == -1 || i4 < i3) {
                i3 = i4;
            }
            if (i2 < i4) {
                i2 = i4;
            }
        }
        if (i == 0 || i == 2) {
            c2145.mo3868(i3 + c7878.f21788);
        } else {
            c2145.mo3868(i2 + c7878.f21788);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final void m3910(C2145 c2145) {
        C2145 c21452 = this.f6362;
        c21452.f6328.add(c2145);
        c2145.f6329.add(c21452);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final boolean mo3884() {
        return false;
    }
}
