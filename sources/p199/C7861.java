package p199;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.core.widgets.analyzer.C2149;
import androidx.constraintlayout.widget.ConstraintLayout;
import p203.AbstractC7882;
import p203.C7873;
import p203.C7874;
import p203.C7876;
import p203.C7879;

/* JADX INFO: renamed from: 飘花落叶言子苏兰世楪哲.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7861 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public int f21541;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f21542;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public int f21543;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f21544;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f21545;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ConstraintLayout f21546;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final /* synthetic */ ConstraintLayout f21547;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public int f21548;

    public C7861(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f21547 = constraintLayout;
        this.f21546 = constraintLayout2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static boolean m13182(int i, int i2, int i3) {
        if (i == i2) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i3 == size;
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m13183(C7874 c7874, C2149 c2149) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int baseline;
        int iMax;
        int iMax2;
        boolean z;
        int i;
        int childMeasureSpec;
        if (c7874 == null) {
            return;
        }
        C7876 c7876 = c7874.f21701;
        C7876 c78762 = c7874.f21711;
        if (c7874.f21740 == 8) {
            c2149.f6343 = 0;
            c2149.f6342 = 0;
            c2149.f6349 = 0;
            return;
        }
        if (c7874.f21692 == null) {
            return;
        }
        C7853 c7853 = ConstraintLayout.f6380;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = c2149.f6347;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = c2149.f6346;
        int i2 = c2149.f6345;
        int i3 = c2149.f6344;
        int i4 = this.f21545 + this.f21544;
        int i5 = this.f21543;
        View view = c7874.f21741;
        int[] iArr = AbstractC7848.f21482;
        int i6 = iArr[constraintWidget$DimensionBehaviour.ordinal()];
        if (i6 != 1) {
            if (i6 == 2) {
                childMeasureSpec = ViewGroup.getChildMeasureSpec(this.f21541, i5, -2);
            } else if (i6 == 3) {
                int i7 = this.f21541;
                int i8 = c78762 != null ? c78762.f21768 : 0;
                if (c7876 != null) {
                    i8 += c7876.f21768;
                }
                childMeasureSpec = ViewGroup.getChildMeasureSpec(i7, i5 + i8, -1);
            } else if (i6 != 4) {
                iMakeMeasureSpec = 0;
            } else {
                iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f21541, i5, -2);
                boolean z2 = c7874.f21731 == 1;
                int i9 = c2149.f6351;
                if (i9 == 1 || i9 == 2) {
                    boolean z3 = view.getMeasuredHeight() == c7874.m13238();
                    if (c2149.f6351 == 2 || !z2 || ((z2 && z3) || c7874.mo13215())) {
                        childMeasureSpec = View.MeasureSpec.makeMeasureSpec(c7874.m13234(), 1073741824);
                    }
                }
            }
            iMakeMeasureSpec = childMeasureSpec;
        } else {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, 1073741824);
        }
        int i10 = iArr[constraintWidget$DimensionBehaviour2.ordinal()];
        if (i10 == 1) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i3, 1073741824);
        } else if (i10 == 2) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f21548, i4, -2);
        } else if (i10 == 3) {
            int i11 = this.f21548;
            int i12 = c78762 != null ? c7874.f21710.f21768 : 0;
            if (c7876 != null) {
                i12 += c7874.f21700.f21768;
            }
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i11, i4 + i12, -1);
        } else if (i10 != 4) {
            iMakeMeasureSpec2 = 0;
        } else {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f21548, i4, -2);
            boolean z4 = c7874.f21723 == 1;
            int i13 = c2149.f6351;
            if (i13 == 1 || i13 == 2) {
                boolean z5 = view.getMeasuredWidth() == c7874.m13234();
                if (c2149.f6351 == 2 || !z4 || ((z4 && z5) || c7874.mo13214())) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(c7874.m13238(), 1073741824);
                }
            }
        }
        C7873 c7873 = (C7873) c7874.f21692;
        ConstraintLayout constraintLayout = this.f21547;
        if (c7873 != null && AbstractC7882.m13267(constraintLayout.f6390, 256) && view.getMeasuredWidth() == c7874.m13234() && view.getMeasuredWidth() < c7873.m13234() && view.getMeasuredHeight() == c7874.m13238() && view.getMeasuredHeight() < c7873.m13238() && view.getBaseline() == c7874.f21757 && !c7874.m13216() && m13182(c7874.f21713, iMakeMeasureSpec, c7874.m13234()) && m13182(c7874.f21712, iMakeMeasureSpec2, c7874.m13238())) {
            c2149.f6343 = c7874.m13234();
            c2149.f6342 = c7874.m13238();
            c2149.f6349 = c7874.f21757;
            return;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z6 = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour3;
        boolean z7 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour3;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_PARENT;
        boolean z8 = constraintWidget$DimensionBehaviour2 == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour2 == ConstraintWidget$DimensionBehaviour.FIXED;
        boolean z9 = constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour4 || constraintWidget$DimensionBehaviour == ConstraintWidget$DimensionBehaviour.FIXED;
        boolean z10 = z6 && c7874.f21754 > 0.0f;
        boolean z11 = z7 && c7874.f21754 > 0.0f;
        if (view == null) {
            return;
        }
        C7846 c7846 = (C7846) view.getLayoutParams();
        int i14 = c2149.f6351;
        if (i14 != 1 && i14 != 2 && z6 && c7874.f21731 == 0 && z7 && c7874.f21723 == 0) {
            i = -1;
            z = false;
            baseline = 0;
            iMax = 0;
            iMax2 = 0;
        } else {
            if ((view instanceof AbstractC7852) && (c7874 instanceof C7879)) {
                ((AbstractC7852) view).mo3912((C7879) c7874, iMakeMeasureSpec, iMakeMeasureSpec2);
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            c7874.f21713 = iMakeMeasureSpec;
            c7874.f21712 = iMakeMeasureSpec2;
            c7874.f21735 = false;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            baseline = view.getBaseline();
            int i15 = c7874.f21726;
            iMax = i15 > 0 ? Math.max(i15, measuredWidth) : measuredWidth;
            int i16 = c7874.f21727;
            if (i16 > 0) {
                iMax = Math.min(i16, iMax);
            }
            int i17 = c7874.f21725;
            iMax2 = i17 > 0 ? Math.max(i17, measuredHeight) : measuredHeight;
            int i18 = iMakeMeasureSpec2;
            int i19 = c7874.f21709;
            if (i19 > 0) {
                iMax2 = Math.min(i19, iMax2);
            }
            if (!AbstractC7882.m13267(constraintLayout.f6390, 1)) {
                if (z10 && z8) {
                    iMax = (int) ((iMax2 * c7874.f21754) + 0.5f);
                } else if (z11 && z9) {
                    iMax2 = (int) ((iMax / c7874.f21754) + 0.5f);
                }
            }
            if (measuredWidth == iMax && measuredHeight == iMax2) {
                i = -1;
                z = false;
            } else {
                if (measuredWidth != iMax) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                }
                int iMakeMeasureSpec3 = measuredHeight != iMax2 ? View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824) : i18;
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec3);
                c7874.f21713 = iMakeMeasureSpec;
                c7874.f21712 = iMakeMeasureSpec3;
                z = false;
                c7874.f21735 = false;
                iMax = view.getMeasuredWidth();
                iMax2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                i = -1;
            }
        }
        boolean z12 = baseline != i ? true : z;
        c2149.f6350 = (iMax == c2149.f6345 && iMax2 == c2149.f6344) ? z : true;
        if (c7846.f21466) {
            z12 = true;
        }
        if (z12 && baseline != -1 && c7874.f21757 != baseline) {
            c2149.f6350 = true;
        }
        c2149.f6343 = iMax;
        c2149.f6342 = iMax2;
        c2149.f6348 = z12;
        c2149.f6349 = baseline;
    }
}
