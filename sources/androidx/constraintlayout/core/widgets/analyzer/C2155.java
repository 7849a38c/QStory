package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import p203.AbstractC7881;
import p203.C7874;
import p203.C7876;

/* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2155 extends AbstractC2154 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final C2145 f6366;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public C2150 f6367;

    public C2155(C7874 c7874) {
        super(c7874);
        C2145 c2145 = new C2145(this);
        this.f6366 = c2145;
        this.f6367 = null;
        this.f6362.f6321 = DependencyNode$Type.TOP;
        this.f6364.f6321 = DependencyNode$Type.BOTTOM;
        c2145.f6321 = DependencyNode$Type.BASELINE;
        this.f6356 = 1;
    }

    public final String toString() {
        return "VerticalRun " + this.f6360.f21752;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo3879() {
        this.f6359 = null;
        this.f6362.m3869();
        this.f6364.m3869();
        this.f6366.m3869();
        this.f6357.m3869();
        this.f6363 = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo3880() {
        C2145 c2145 = this.f6362;
        if (c2145.f6331) {
            this.f6360.f21756 = c2145.f6327;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo3881() {
        C7874 c7874;
        C7874 c78742;
        C7874 c78743;
        C7874 c78744;
        C7874 c78745 = this.f6360;
        boolean z = c78745.f21721;
        C2158 c2158 = this.f6357;
        if (z) {
            c2158.mo3868(c78745.m13238());
        }
        boolean z2 = c2158.f6331;
        ArrayList arrayList = c2158.f6328;
        ArrayList arrayList2 = c2158.f6329;
        C2145 c2145 = this.f6364;
        C2145 c21452 = this.f6362;
        if (!z2) {
            C7874 c78746 = this.f6360;
            this.f6358 = c78746.f21696[1];
            if (c78746.f21715) {
                this.f6367 = new C2150(this);
            }
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = this.f6358;
            if (constraintWidget$DimensionBehaviour != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                if (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && (c78744 = this.f6360.f21692) != null && c78744.f21696[1] == ConstraintWidget$DimensionBehaviour.FIXED) {
                    int iM13238 = (c78744.m13238() - this.f6360.f21710.m13243()) - this.f6360.f21700.m13243();
                    AbstractC2154.m3888(c21452, c78744.f21717.f6362, this.f6360.f21710.m13243());
                    AbstractC2154.m3888(c2145, c78744.f21717.f6364, -this.f6360.f21700.m13243());
                    c2158.mo3868(iM13238);
                    return;
                }
                if (constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.FIXED) {
                    c2158.mo3868(this.f6360.m13238());
                }
            }
        } else if (this.f6358 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && (c78742 = (c7874 = this.f6360).f21692) != null && c78742.f21696[1] == ConstraintWidget$DimensionBehaviour.FIXED) {
            AbstractC2154.m3888(c21452, c78742.f21717.f6362, c7874.f21710.m13243());
            AbstractC2154.m3888(c2145, c78742.f21717.f6364, -this.f6360.f21700.m13243());
            return;
        }
        boolean z3 = c2158.f6331;
        C2145 c21453 = this.f6366;
        if (z3) {
            C7874 c78747 = this.f6360;
            if (c78747.f21721) {
                C7876[] c7876Arr = c78747.f21695;
                C7876 c7876 = c7876Arr[2];
                C7876 c78762 = c7876.f21761;
                if (c78762 != null && c7876Arr[3].f21761 != null) {
                    boolean zM13217 = c78747.m13217();
                    C7874 c78748 = this.f6360;
                    if (zM13217) {
                        c21452.f6320 = c78748.f21695[2].m13243();
                        c2145.f6320 = -this.f6360.f21695[3].m13243();
                    } else {
                        C2145 c2145M3889 = AbstractC2154.m3889(c78748.f21695[2]);
                        if (c2145M3889 != null) {
                            AbstractC2154.m3888(c21452, c2145M3889, this.f6360.f21695[2].m13243());
                        }
                        C2145 c2145M38892 = AbstractC2154.m3889(this.f6360.f21695[3]);
                        if (c2145M38892 != null) {
                            AbstractC2154.m3888(c2145, c2145M38892, -this.f6360.f21695[3].m13243());
                        }
                        c21452.f6324 = true;
                        c2145.f6324 = true;
                    }
                    C7874 c78749 = this.f6360;
                    if (c78749.f21715) {
                        AbstractC2154.m3888(c21453, c21452, c78749.f21757);
                        return;
                    }
                    return;
                }
                if (c78762 != null) {
                    C2145 c2145M38893 = AbstractC2154.m3889(c7876);
                    if (c2145M38893 != null) {
                        AbstractC2154.m3888(c21452, c2145M38893, this.f6360.f21695[2].m13243());
                        AbstractC2154.m3888(c2145, c21452, c2158.f6327);
                        C7874 c787410 = this.f6360;
                        if (c787410.f21715) {
                            AbstractC2154.m3888(c21453, c21452, c787410.f21757);
                            return;
                        }
                        return;
                    }
                    return;
                }
                C7876 c78763 = c7876Arr[3];
                if (c78763.f21761 != null) {
                    C2145 c2145M38894 = AbstractC2154.m3889(c78763);
                    if (c2145M38894 != null) {
                        AbstractC2154.m3888(c2145, c2145M38894, -this.f6360.f21695[3].m13243());
                        AbstractC2154.m3888(c21452, c2145, -c2158.f6327);
                    }
                    C7874 c787411 = this.f6360;
                    if (c787411.f21715) {
                        AbstractC2154.m3888(c21453, c21452, c787411.f21757);
                        return;
                    }
                    return;
                }
                C7876 c78764 = c7876Arr[4];
                if (c78764.f21761 != null) {
                    C2145 c2145M38895 = AbstractC2154.m3889(c78764);
                    if (c2145M38895 != null) {
                        AbstractC2154.m3888(c21453, c2145M38895, 0);
                        AbstractC2154.m3888(c21452, c21453, -this.f6360.f21757);
                        AbstractC2154.m3888(c2145, c21452, c2158.f6327);
                        return;
                    }
                    return;
                }
                if ((c78747 instanceof AbstractC7881) || c78747.f21692 == null || c78747.mo13240(ConstraintAnchor$Type.CENTER).f21761 != null) {
                    return;
                }
                C7874 c787412 = this.f6360;
                AbstractC2154.m3888(c21452, c787412.f21692.f21717.f6362, c787412.m13228());
                AbstractC2154.m3888(c2145, c21452, c2158.f6327);
                C7874 c787413 = this.f6360;
                if (c787413.f21715) {
                    AbstractC2154.m3888(c21453, c21452, c787413.f21757);
                    return;
                }
                return;
            }
        }
        if (z3 || this.f6358 != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            c2158.m3870(this);
        } else {
            C7874 c787414 = this.f6360;
            int i = c787414.f21723;
            if (i == 2) {
                C7874 c787415 = c787414.f21692;
                if (c787415 != null) {
                    C2158 c21582 = c787415.f21717.f6357;
                    arrayList2.add(c21582);
                    c21582.f6328.add(c2158);
                    c2158.f6324 = true;
                    arrayList.add(c21452);
                    arrayList.add(c2145);
                }
            } else if (i == 3 && !c787414.m13217()) {
                C7874 c787416 = this.f6360;
                if (c787416.f21731 != 3) {
                    C2158 c21583 = c787416.f21718.f6357;
                    arrayList2.add(c21583);
                    c21583.f6328.add(c2158);
                    c2158.f6324 = true;
                    arrayList.add(c21452);
                    arrayList.add(c2145);
                }
            }
        }
        C7874 c787417 = this.f6360;
        C7876[] c7876Arr2 = c787417.f21695;
        C7876 c78765 = c7876Arr2[2];
        C7876 c78766 = c78765.f21761;
        if (c78766 != null && c7876Arr2[3].f21761 != null) {
            boolean zM132172 = c787417.m13217();
            C7874 c787418 = this.f6360;
            if (zM132172) {
                c21452.f6320 = c787418.f21695[2].m13243();
                c2145.f6320 = -this.f6360.f21695[3].m13243();
            } else {
                C2145 c2145M38896 = AbstractC2154.m3889(c787418.f21695[2]);
                C2145 c2145M38897 = AbstractC2154.m3889(this.f6360.f21695[3]);
                if (c2145M38896 != null) {
                    c2145M38896.m3870(this);
                }
                if (c2145M38897 != null) {
                    c2145M38897.m3870(this);
                }
                this.f6365 = WidgetRun$RunType.CENTER;
            }
            if (this.f6360.f21715) {
                m3891(c21453, c21452, 1, this.f6367);
            }
        } else if (c78766 != null) {
            C2145 c2145M38898 = AbstractC2154.m3889(c78765);
            if (c2145M38898 != null) {
                AbstractC2154.m3888(c21452, c2145M38898, this.f6360.f21695[2].m13243());
                m3891(c2145, c21452, 1, c2158);
                if (this.f6360.f21715) {
                    m3891(c21453, c21452, 1, this.f6367);
                }
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = this.f6358;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3) {
                    C7874 c787419 = this.f6360;
                    if (c787419.f21754 > 0.0f) {
                        C2160 c2160 = c787419.f21718;
                        if (c2160.f6358 == constraintWidget$DimensionBehaviour3) {
                            c2160.f6357.f6328.add(c2158);
                            arrayList2.add(this.f6360.f21718.f6357);
                            c2158.f6325 = this;
                        }
                    }
                }
            }
        } else {
            C7876 c78767 = c7876Arr2[3];
            if (c78767.f21761 != null) {
                C2145 c2145M38899 = AbstractC2154.m3889(c78767);
                if (c2145M38899 != null) {
                    AbstractC2154.m3888(c2145, c2145M38899, -this.f6360.f21695[3].m13243());
                    m3891(c21452, c2145, -1, c2158);
                    if (this.f6360.f21715) {
                        m3891(c21453, c21452, 1, this.f6367);
                    }
                }
            } else {
                C7876 c78768 = c7876Arr2[4];
                if (c78768.f21761 != null) {
                    C2145 c2145M388910 = AbstractC2154.m3889(c78768);
                    if (c2145M388910 != null) {
                        AbstractC2154.m3888(c21453, c2145M388910, 0);
                        m3891(c21452, c21453, -1, this.f6367);
                        m3891(c2145, c21452, 1, c2158);
                    }
                } else if (!(c787417 instanceof AbstractC7881) && (c78743 = c787417.f21692) != null) {
                    AbstractC2154.m3888(c21452, c78743.f21717.f6362, c787417.m13228());
                    m3891(c2145, c21452, 1, c2158);
                    if (this.f6360.f21715) {
                        m3891(c21453, c21452, 1, this.f6367);
                    }
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = this.f6358;
                    ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                    if (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour5) {
                        C7874 c787420 = this.f6360;
                        if (c787420.f21754 > 0.0f) {
                            C2160 c21602 = c787420.f21718;
                            if (c21602.f6358 == constraintWidget$DimensionBehaviour5) {
                                c21602.f6357.f6328.add(c2158);
                                arrayList2.add(this.f6360.f21718.f6357);
                                c2158.f6325 = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            c2158.f6323 = true;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.InterfaceC2147
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo3871(InterfaceC2147 interfaceC2147) {
        float f;
        float f2;
        float f3;
        int i;
        if (AbstractC2151.f6352[this.f6365.ordinal()] == 3) {
            C7874 c7874 = this.f6360;
            m3893(c7874.f21710, c7874.f21700, 1);
            return;
        }
        C2158 c2158 = this.f6357;
        if (c2158.f6323 && !c2158.f6331 && this.f6358 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
            C7874 c78742 = this.f6360;
            int i2 = c78742.f21723;
            if (i2 == 2) {
                C7874 c78743 = c78742.f21692;
                if (c78743 != null) {
                    if (c78743.f21717.f6357.f6331) {
                        c2158.mo3868((int) ((r1.f6327 * c78742.f21708) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                C2158 c21582 = c78742.f21718.f6357;
                if (c21582.f6331) {
                    int i3 = c78742.f21758;
                    if (i3 == -1) {
                        f = c21582.f6327;
                        f2 = c78742.f21754;
                    } else if (i3 == 0) {
                        f3 = c21582.f6327 * c78742.f21754;
                        i = (int) (f3 + 0.5f);
                        c2158.mo3868(i);
                    } else if (i3 != 1) {
                        i = 0;
                        c2158.mo3868(i);
                    } else {
                        f = c21582.f6327;
                        f2 = c78742.f21754;
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    c2158.mo3868(i);
                }
            }
        }
        C2145 c2145 = this.f6362;
        boolean z = c2145.f6323;
        ArrayList arrayList = c2145.f6329;
        if (z) {
            C2145 c21452 = this.f6364;
            boolean z2 = c21452.f6323;
            ArrayList arrayList2 = c21452.f6329;
            if (z2) {
                if (c2145.f6331 && c21452.f6331 && c2158.f6331) {
                    return;
                }
                if (!c2158.f6331 && this.f6358 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                    C7874 c78744 = this.f6360;
                    if (c78744.f21731 == 0 && !c78744.m13217()) {
                        C2145 c21453 = (C2145) arrayList.get(0);
                        C2145 c21454 = (C2145) arrayList2.get(0);
                        int i4 = c21453.f6327 + c2145.f6320;
                        int i5 = c21454.f6327 + c21452.f6320;
                        c2145.mo3868(i4);
                        c21452.mo3868(i5);
                        c2158.mo3868(i5 - i4);
                        return;
                    }
                }
                if (!c2158.f6331 && this.f6358 == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && this.f6361 == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    C2145 c21455 = (C2145) arrayList.get(0);
                    int i6 = (((C2145) arrayList2.get(0)).f6327 + c21452.f6320) - (c21455.f6327 + c2145.f6320);
                    int i7 = c2158.f6375;
                    if (i6 < i7) {
                        c2158.mo3868(i6);
                    } else {
                        c2158.mo3868(i7);
                    }
                }
                if (c2158.f6331 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    C2145 c21456 = (C2145) arrayList.get(0);
                    C2145 c21457 = (C2145) arrayList2.get(0);
                    int i8 = c21456.f6327;
                    int i9 = c2145.f6320 + i8;
                    int i10 = c21457.f6327;
                    int i11 = c21452.f6320 + i10;
                    float f4 = this.f6360.f21742;
                    if (c21456 == c21457) {
                        f4 = 0.5f;
                    } else {
                        i8 = i9;
                        i10 = i11;
                    }
                    c2145.mo3868((int) ((((i10 - i8) - c2158.f6327) * f4) + i8 + 0.5f));
                    c21452.mo3868(c2145.f6327 + c2158.f6327);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final void m3894() {
        this.f6363 = false;
        C2145 c2145 = this.f6362;
        c2145.m3869();
        c2145.f6331 = false;
        C2145 c21452 = this.f6364;
        c21452.m3869();
        c21452.f6331 = false;
        C2145 c21453 = this.f6366;
        c21453.m3869();
        c21453.f6331 = false;
        this.f6357.f6331 = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final boolean mo3884() {
        return this.f6358 != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT || this.f6360.f21723 == 0;
    }
}
