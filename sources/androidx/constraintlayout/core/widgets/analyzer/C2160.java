package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import p203.AbstractC7881;
import p203.C7874;
import p203.C7876;

/* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2160 extends AbstractC2154 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final int[] f6377 = new int[2];

    public C2160(C7874 c7874) {
        super(c7874);
        this.f6362.f6321 = DependencyNode$Type.LEFT;
        this.f6364.f6321 = DependencyNode$Type.RIGHT;
        this.f6356 = 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static void m3907(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    public final String toString() {
        return "HorizontalRun " + this.f6360.f21752;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo3879() {
        this.f6359 = null;
        this.f6362.m3869();
        this.f6364.m3869();
        this.f6357.m3869();
        this.f6363 = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo3880() {
        C2145 c2145 = this.f6362;
        if (c2145.f6331) {
            this.f6360.f21759 = c2145.f6327;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo3881() {
        C7874 c7874;
        C7874 c78742;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        C7874 c78743;
        C7874 c78744;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        C7874 c78745 = this.f6360;
        boolean z = c78745.f21721;
        C2158 c2158 = this.f6357;
        if (z) {
            c2158.mo3868(c78745.m13234());
        }
        boolean z2 = c2158.f6331;
        ArrayList arrayList = c2158.f6328;
        ArrayList arrayList2 = c2158.f6329;
        C2145 c2145 = this.f6364;
        C2145 c21452 = this.f6362;
        if (z2) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = this.f6358;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
            if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && (c78742 = (c7874 = this.f6360).f21692) != null && ((constraintWidget$DimensionBehaviour = c78742.f21696[0]) == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour4)) {
                AbstractC2154.m3888(c21452, c78742.f21718.f6362, c7874.f21711.m13243());
                AbstractC2154.m3888(c2145, c78742.f21718.f6364, -this.f6360.f21701.m13243());
                return;
            }
        } else {
            C7874 c78746 = this.f6360;
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = c78746.f21696[0];
            this.f6358 = constraintWidget$DimensionBehaviour5;
            if (constraintWidget$DimensionBehaviour5 != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
                if (constraintWidget$DimensionBehaviour5 == constraintWidget$DimensionBehaviour6 && (c78744 = c78746.f21692) != null && ((constraintWidget$DimensionBehaviour2 = c78744.f21696[0]) == ConstraintWidget$DimensionBehaviour.FIXED || constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour6)) {
                    int iM13234 = (c78744.m13234() - this.f6360.f21711.m13243()) - this.f6360.f21701.m13243();
                    AbstractC2154.m3888(c21452, c78744.f21718.f6362, this.f6360.f21711.m13243());
                    AbstractC2154.m3888(c2145, c78744.f21718.f6364, -this.f6360.f21701.m13243());
                    c2158.mo3868(iM13234);
                    return;
                }
                if (constraintWidget$DimensionBehaviour5 == ConstraintWidget$DimensionBehaviour.FIXED) {
                    c2158.mo3868(c78746.m13234());
                }
            }
        }
        if (c2158.f6331) {
            C7874 c78747 = this.f6360;
            if (c78747.f21721) {
                C7876[] c7876Arr = c78747.f21695;
                C7876 c7876 = c7876Arr[0];
                C7876 c78762 = c7876.f21761;
                if (c78762 != null && c7876Arr[1].f21761 != null) {
                    boolean zM13230 = c78747.m13230();
                    C7874 c78748 = this.f6360;
                    if (zM13230) {
                        c21452.f6320 = c78748.f21695[0].m13243();
                        c2145.f6320 = -this.f6360.f21695[1].m13243();
                        return;
                    }
                    C2145 c2145M3889 = AbstractC2154.m3889(c78748.f21695[0]);
                    if (c2145M3889 != null) {
                        AbstractC2154.m3888(c21452, c2145M3889, this.f6360.f21695[0].m13243());
                    }
                    C2145 c2145M38892 = AbstractC2154.m3889(this.f6360.f21695[1]);
                    if (c2145M38892 != null) {
                        AbstractC2154.m3888(c2145, c2145M38892, -this.f6360.f21695[1].m13243());
                    }
                    c21452.f6324 = true;
                    c2145.f6324 = true;
                    return;
                }
                if (c78762 != null) {
                    C2145 c2145M38893 = AbstractC2154.m3889(c7876);
                    if (c2145M38893 != null) {
                        AbstractC2154.m3888(c21452, c2145M38893, this.f6360.f21695[0].m13243());
                        AbstractC2154.m3888(c2145, c21452, c2158.f6327);
                        return;
                    }
                    return;
                }
                C7876 c78763 = c7876Arr[1];
                if (c78763.f21761 != null) {
                    C2145 c2145M38894 = AbstractC2154.m3889(c78763);
                    if (c2145M38894 != null) {
                        AbstractC2154.m3888(c2145, c2145M38894, -this.f6360.f21695[1].m13243());
                        AbstractC2154.m3888(c21452, c2145, -c2158.f6327);
                        return;
                    }
                    return;
                }
                if ((c78747 instanceof AbstractC7881) || c78747.f21692 == null || c78747.mo13240(ConstraintAnchor$Type.CENTER).f21761 != null) {
                    return;
                }
                C7874 c78749 = this.f6360;
                AbstractC2154.m3888(c21452, c78749.f21692.f21718.f6362, c78749.m13235());
                AbstractC2154.m3888(c2145, c21452, c2158.f6327);
                return;
            }
        }
        if (this.f6358 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            C7874 c787410 = this.f6360;
            int i = c787410.f21731;
            if (i == 2) {
                C7874 c787411 = c787410.f21692;
                if (c787411 != null) {
                    C2158 c21582 = c787411.f21717.f6357;
                    arrayList2.add(c21582);
                    c21582.f6328.add(c2158);
                    c2158.f6324 = true;
                    arrayList.add(c21452);
                    arrayList.add(c2145);
                }
            } else if (i == 3) {
                if (c787410.f21723 == 3) {
                    c21452.f6325 = this;
                    c2145.f6325 = this;
                    C2155 c2155 = c787410.f21717;
                    c2155.f6362.f6325 = this;
                    c2155.f6364.f6325 = this;
                    c2158.f6325 = this;
                    if (c787410.m13217()) {
                        arrayList2.add(this.f6360.f21717.f6357);
                        this.f6360.f21717.f6357.f6328.add(c2158);
                        C2155 c21552 = this.f6360.f21717;
                        c21552.f6357.f6325 = this;
                        arrayList2.add(c21552.f6362);
                        arrayList2.add(this.f6360.f21717.f6364);
                        this.f6360.f21717.f6362.f6328.add(c2158);
                        this.f6360.f21717.f6364.f6328.add(c2158);
                    } else {
                        boolean zM132302 = this.f6360.m13230();
                        C7874 c787412 = this.f6360;
                        if (zM132302) {
                            c787412.f21717.f6357.f6329.add(c2158);
                            arrayList.add(this.f6360.f21717.f6357);
                        } else {
                            c787412.f21717.f6357.f6329.add(c2158);
                        }
                    }
                } else {
                    C2158 c21583 = c787410.f21717.f6357;
                    arrayList2.add(c21583);
                    c21583.f6328.add(c2158);
                    this.f6360.f21717.f6362.f6328.add(c2158);
                    this.f6360.f21717.f6364.f6328.add(c2158);
                    c2158.f6324 = true;
                    arrayList.add(c21452);
                    arrayList.add(c2145);
                    c21452.f6329.add(c2158);
                    c2145.f6329.add(c2158);
                }
            }
        }
        C7874 c787413 = this.f6360;
        C7876[] c7876Arr2 = c787413.f21695;
        C7876 c78764 = c7876Arr2[0];
        C7876 c78765 = c78764.f21761;
        if (c78765 != null && c7876Arr2[1].f21761 != null) {
            boolean zM132303 = c787413.m13230();
            C7874 c787414 = this.f6360;
            if (zM132303) {
                c21452.f6320 = c787414.f21695[0].m13243();
                c2145.f6320 = -this.f6360.f21695[1].m13243();
                return;
            }
            C2145 c2145M38895 = AbstractC2154.m3889(c787414.f21695[0]);
            C2145 c2145M38896 = AbstractC2154.m3889(this.f6360.f21695[1]);
            if (c2145M38895 != null) {
                c2145M38895.m3870(this);
            }
            if (c2145M38896 != null) {
                c2145M38896.m3870(this);
            }
            this.f6365 = WidgetRun$RunType.CENTER;
            return;
        }
        if (c78765 != null) {
            C2145 c2145M38897 = AbstractC2154.m3889(c78764);
            if (c2145M38897 != null) {
                AbstractC2154.m3888(c21452, c2145M38897, this.f6360.f21695[0].m13243());
                m3891(c2145, c21452, 1, c2158);
                return;
            }
            return;
        }
        C7876 c78766 = c7876Arr2[1];
        if (c78766.f21761 != null) {
            C2145 c2145M38898 = AbstractC2154.m3889(c78766);
            if (c2145M38898 != null) {
                AbstractC2154.m3888(c2145, c2145M38898, -this.f6360.f21695[1].m13243());
                m3891(c21452, c2145, -1, c2158);
                return;
            }
            return;
        }
        if ((c787413 instanceof AbstractC7881) || (c78743 = c787413.f21692) == null) {
            return;
        }
        AbstractC2154.m3888(c21452, c78743.f21718.f6362, c787413.m13235());
        m3891(c2145, c21452, 1, c2158);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0262  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.InterfaceC2147
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo3871(androidx.constraintlayout.core.widgets.analyzer.InterfaceC2147 r23) {
        /*
            Method dump skipped, instruction units count: 892
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.C2160.mo3871(androidx.constraintlayout.core.widgets.analyzer.飘花落叶言子楪世哲兰苏):void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final void m3908() {
        this.f6363 = false;
        C2145 c2145 = this.f6362;
        c2145.m3869();
        c2145.f6331 = false;
        C2145 c21452 = this.f6364;
        c21452.m3869();
        c21452.f6331 = false;
        this.f6357.f6331 = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final boolean mo3884() {
        return this.f6358 != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT || this.f6360.f21731 == 0;
    }
}
