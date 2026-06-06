package p203;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import p206.C7904;
import p206.C7906;
import p206.C7907;

/* JADX INFO: renamed from: 飘花落叶言子苏兰楪哲世.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7884 extends C7874 {

    /* JADX INFO: renamed from: 飘花落叶言子哲楪世兰苏, reason: contains not printable characters */
    public boolean f21849;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰世楪哲, reason: contains not printable characters */
    public float f21852 = -1.0f;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰世哲楪, reason: contains not printable characters */
    public int f21851 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰哲楪世, reason: contains not printable characters */
    public int f21854 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰哲世楪, reason: contains not printable characters */
    public C7876 f21853 = this.f21710;

    /* JADX INFO: renamed from: 飘花落叶言子哲楪世苏兰, reason: contains not printable characters */
    public int f21850 = 0;

    public C7884() {
        this.f21694.clear();
        this.f21694.add(this.f21853);
        int length = this.f21695.length;
        for (int i = 0; i < length; i++) {
            this.f21695[i] = this.f21853;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public final void m13270(int i) {
        this.f21853.m13251(i);
        this.f21849 = true;
    }

    @Override // p203.C7874
    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲 */
    public final void mo13207(C7906 c7906, boolean z) {
        if (this.f21692 == null) {
            return;
        }
        C7876 c7876 = this.f21853;
        c7906.getClass();
        int iM13334 = C7906.m13334(c7876);
        if (this.f21850 == 1) {
            this.f21759 = iM13334;
            this.f21756 = 0;
            m13209(this.f21692.m13238());
            m13208(0);
            return;
        }
        this.f21759 = 0;
        this.f21756 = iM13334;
        m13208(this.f21692.m13234());
        m13209(0);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public final void m13271(int i) {
        if (this.f21850 == i) {
            return;
        }
        this.f21850 = i;
        ArrayList arrayList = this.f21694;
        arrayList.clear();
        if (this.f21850 == 1) {
            this.f21853 = this.f21711;
        } else {
            this.f21853 = this.f21710;
        }
        arrayList.add(this.f21853);
        C7876[] c7876Arr = this.f21695;
        int length = c7876Arr.length;
        for (int i2 = 0; i2 < length; i2++) {
            c7876Arr[i2] = this.f21853;
        }
    }

    @Override // p203.C7874
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏 */
    public final boolean mo13214() {
        return this.f21849;
    }

    @Override // p203.C7874
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰 */
    public final boolean mo13215() {
        return this.f21849;
    }

    @Override // p203.C7874
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final boolean mo13224() {
        return true;
    }

    @Override // p203.C7874
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo13225(C7906 c7906, boolean z) {
        C7873 c7873 = (C7873) this.f21692;
        if (c7873 == null) {
            return;
        }
        Object objMo13240 = c7873.mo13240(ConstraintAnchor$Type.LEFT);
        Object objMo132402 = c7873.mo13240(ConstraintAnchor$Type.RIGHT);
        C7874 c7874 = this.f21692;
        boolean z2 = c7874 != null && c7874.f21696[0] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        if (this.f21850 == 0) {
            objMo13240 = c7873.mo13240(ConstraintAnchor$Type.TOP);
            objMo132402 = c7873.mo13240(ConstraintAnchor$Type.BOTTOM);
            C7874 c78742 = this.f21692;
            z2 = c78742 != null && c78742.f21696[1] == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
        }
        if (this.f21849) {
            C7876 c7876 = this.f21853;
            if (c7876.f21764) {
                C7904 c7904M13350 = c7906.m13350(c7876);
                c7906.m13337(c7904M13350, this.f21853.m13244());
                if (this.f21851 != -1) {
                    if (z2) {
                        c7906.m13335(c7906.m13350(objMo132402), c7904M13350, 0, 5);
                    }
                } else if (this.f21854 != -1 && z2) {
                    C7904 c7904M133502 = c7906.m13350(objMo132402);
                    c7906.m13335(c7904M13350, c7906.m13350(objMo13240), 0, 5);
                    c7906.m13335(c7904M133502, c7904M13350, 0, 5);
                }
                this.f21849 = false;
                return;
            }
        }
        if (this.f21851 != -1) {
            C7904 c7904M133503 = c7906.m13350(this.f21853);
            c7906.m13336(c7904M133503, c7906.m13350(objMo13240), this.f21851, 8);
            if (z2) {
                c7906.m13335(c7906.m13350(objMo132402), c7904M133503, 0, 5);
                return;
            }
            return;
        }
        if (this.f21854 != -1) {
            C7904 c7904M133504 = c7906.m13350(this.f21853);
            C7904 c7904M133505 = c7906.m13350(objMo132402);
            c7906.m13336(c7904M133504, c7904M133505, -this.f21854, 8);
            if (z2) {
                c7906.m13335(c7904M133504, c7906.m13350(objMo13240), 0, 5);
                c7906.m13335(c7904M133505, c7904M133504, 0, 5);
                return;
            }
            return;
        }
        if (this.f21852 != -1.0f) {
            C7904 c7904M133506 = c7906.m13350(this.f21853);
            C7904 c7904M133507 = c7906.m13350(objMo132402);
            float f = this.f21852;
            C7907 c7907M13351 = c7906.m13351();
            c7907M13351.f21916.m13367(c7904M133506, -1.0f);
            c7907M13351.f21916.m13367(c7904M133507, f);
            c7906.m13338(c7907M13351);
        }
    }

    @Override // p203.C7874
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final C7876 mo13240(ConstraintAnchor$Type constraintAnchor$Type) {
        int i = AbstractC7883.f21848[constraintAnchor$Type.ordinal()];
        if (i == 1 || i == 2) {
            if (this.f21850 == 1) {
                return this.f21853;
            }
            return null;
        }
        if ((i == 3 || i == 4) && this.f21850 == 0) {
            return this.f21853;
        }
        return null;
    }
}
