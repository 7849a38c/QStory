package p203;

import androidx.activity.AbstractC0053;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import p206.C7904;
import p206.C7906;
import p206.C7907;

/* JADX INFO: renamed from: 飘花落叶言子苏兰楪哲世.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7878 extends AbstractC7881 {

    /* JADX INFO: renamed from: 飘花落叶言子哲楪世兰苏, reason: contains not printable characters */
    public boolean f21787;

    /* JADX INFO: renamed from: 飘花落叶言子哲楪世苏兰, reason: contains not printable characters */
    public int f21788;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰哲世楪, reason: contains not printable characters */
    public boolean f21789;

    /* JADX INFO: renamed from: 飘花落叶言子苏兰哲楪世, reason: contains not printable characters */
    public int f21790;

    @Override // p203.C7874
    public final String toString() {
        String strM146 = AbstractC0053.m146(new StringBuilder("[Barrier] "), this.f21752, " {");
        for (int i = 0; i < this.f21845; i++) {
            C7874 c7874 = this.f21846[i];
            if (i > 0) {
                strM146 = strM146.concat(", ");
            }
            StringBuilder sbM149 = AbstractC0053.m149(strM146);
            sbM149.append(c7874.f21752);
            strM146 = sbM149.toString();
        }
        return strM146.concat("}");
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public final int m13254() {
        int i = this.f21790;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public final boolean m13255() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.f21845;
            if (i4 >= i) {
                break;
            }
            C7874 c7874 = this.f21846[i4];
            if ((this.f21789 || c7874.mo13224()) && ((((i2 = this.f21790) == 0 || i2 == 1) && !c7874.mo13215()) || (((i3 = this.f21790) == 2 || i3 == 3) && !c7874.mo13214()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z2 = false;
        for (int i5 = 0; i5 < this.f21845; i5++) {
            C7874 c78742 = this.f21846[i5];
            if (this.f21789 || c78742.mo13224()) {
                if (!z2) {
                    int i6 = this.f21790;
                    if (i6 == 0) {
                        iMax = c78742.mo13240(ConstraintAnchor$Type.LEFT).m13244();
                    } else if (i6 == 1) {
                        iMax = c78742.mo13240(ConstraintAnchor$Type.RIGHT).m13244();
                    } else if (i6 == 2) {
                        iMax = c78742.mo13240(ConstraintAnchor$Type.TOP).m13244();
                    } else if (i6 == 3) {
                        iMax = c78742.mo13240(ConstraintAnchor$Type.BOTTOM).m13244();
                    }
                    z2 = true;
                }
                int i7 = this.f21790;
                if (i7 == 0) {
                    iMax = Math.min(iMax, c78742.mo13240(ConstraintAnchor$Type.LEFT).m13244());
                } else if (i7 == 1) {
                    iMax = Math.max(iMax, c78742.mo13240(ConstraintAnchor$Type.RIGHT).m13244());
                } else if (i7 == 2) {
                    iMax = Math.min(iMax, c78742.mo13240(ConstraintAnchor$Type.TOP).m13244());
                } else if (i7 == 3) {
                    iMax = Math.max(iMax, c78742.mo13240(ConstraintAnchor$Type.BOTTOM).m13244());
                }
            }
        }
        int i8 = iMax + this.f21788;
        int i9 = this.f21790;
        if (i9 == 0 || i9 == 1) {
            m13218(i8, i8);
        } else {
            m13210(i8, i8);
        }
        this.f21787 = true;
        return true;
    }

    @Override // p203.C7874
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏 */
    public final boolean mo13214() {
        return this.f21787;
    }

    @Override // p203.C7874
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰 */
    public final boolean mo13215() {
        return this.f21787;
    }

    @Override // p203.C7874
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final boolean mo13224() {
        return true;
    }

    @Override // p203.C7874
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo13225(C7906 c7906, boolean z) {
        boolean z2;
        int i;
        int i2;
        C7876[] c7876Arr = this.f21695;
        C7876 c7876 = this.f21711;
        c7876Arr[0] = c7876;
        int i3 = 2;
        C7876 c78762 = this.f21710;
        c7876Arr[2] = c78762;
        C7876 c78763 = this.f21701;
        c7876Arr[1] = c78763;
        C7876 c78764 = this.f21700;
        c7876Arr[3] = c78764;
        for (C7876 c78765 : c7876Arr) {
            c78765.f21769 = c7906.m13350(c78765);
        }
        int i4 = this.f21790;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        C7876 c78766 = c7876Arr[i4];
        if (!this.f21787) {
            m13255();
        }
        if (this.f21787) {
            this.f21787 = false;
            int i5 = this.f21790;
            if (i5 == 0 || i5 == 1) {
                c7906.m13337(c7876.f21769, this.f21759);
                c7906.m13337(c78763.f21769, this.f21759);
                return;
            } else {
                if (i5 == 2 || i5 == 3) {
                    c7906.m13337(c78762.f21769, this.f21756);
                    c7906.m13337(c78764.f21769, this.f21756);
                    return;
                }
                return;
            }
        }
        for (int i6 = 0; i6 < this.f21845; i6++) {
            C7874 c7874 = this.f21846[i6];
            if ((this.f21789 || c7874.mo13224()) && ((((i2 = this.f21790) == 0 || i2 == 1) && c7874.f21696[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && c7874.f21711.f21761 != null && c7874.f21701.f21761 != null) || ((i2 == 2 || i2 == 3) && c7874.f21696[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && c7874.f21710.f21761 != null && c7874.f21700.f21761 != null))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = c7876.m13249() || c78763.m13249();
        boolean z4 = c78762.m13249() || c78764.m13249();
        int i7 = !(!z2 && (((i = this.f21790) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        int i8 = 0;
        while (i8 < this.f21845) {
            C7874 c78742 = this.f21846[i8];
            if (this.f21789 || c78742.mo13224()) {
                C7904 c7904M13350 = c7906.m13350(c78742.f21695[this.f21790]);
                C7876[] c7876Arr2 = c78742.f21695;
                int i9 = this.f21790;
                C7876 c78767 = c7876Arr2[i9];
                c78767.f21769 = c7904M13350;
                C7876 c78768 = c78767.f21761;
                int i10 = (c78768 == null || c78768.f21763 != this) ? 0 : c78767.f21768;
                if (i9 == 0 || i9 == i3) {
                    C7904 c7904 = c78766.f21769;
                    int i11 = this.f21788 - i10;
                    C7907 c7907M13351 = c7906.m13351();
                    C7904 c7904M13343 = c7906.m13343();
                    c7904M13343.f21886 = 0;
                    c7907M13351.m13355(c7904, c7904M13350, c7904M13343, i11);
                    c7906.m13338(c7907M13351);
                } else {
                    C7904 c79042 = c78766.f21769;
                    int i12 = this.f21788 + i10;
                    C7907 c7907M133512 = c7906.m13351();
                    C7904 c7904M133432 = c7906.m13343();
                    c7904M133432.f21886 = 0;
                    c7907M133512.m13356(c79042, c7904M13350, c7904M133432, i12);
                    c7906.m13338(c7907M133512);
                }
                c7906.m13336(c78766.f21769, c7904M13350, this.f21788 + i10, i7);
            }
            i8++;
            i3 = 2;
        }
        int i13 = this.f21790;
        if (i13 == 0) {
            c7906.m13336(c78763.f21769, c7876.f21769, 0, 8);
            c7906.m13336(c7876.f21769, this.f21692.f21701.f21769, 0, 4);
            c7906.m13336(c7876.f21769, this.f21692.f21711.f21769, 0, 0);
            return;
        }
        if (i13 == 1) {
            c7906.m13336(c7876.f21769, c78763.f21769, 0, 8);
            c7906.m13336(c7876.f21769, this.f21692.f21711.f21769, 0, 4);
            c7906.m13336(c7876.f21769, this.f21692.f21701.f21769, 0, 0);
        } else if (i13 == 2) {
            c7906.m13336(c78764.f21769, c78762.f21769, 0, 8);
            c7906.m13336(c78762.f21769, this.f21692.f21700.f21769, 0, 4);
            c7906.m13336(c78762.f21769, this.f21692.f21710.f21769, 0, 0);
        } else if (i13 == 3) {
            c7906.m13336(c78762.f21769, c78764.f21769, 0, 8);
            c7906.m13336(c78762.f21769, this.f21692.f21710.f21769, 0, 4);
            c7906.m13336(c78762.f21769, this.f21692.f21700.f21769, 0, 0);
        }
    }
}
