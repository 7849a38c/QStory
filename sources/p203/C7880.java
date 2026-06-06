package p203;

import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;

/* JADX INFO: renamed from: 飘花落叶言子苏兰楪哲世.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7880 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public C7876 f21827;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public C7876 f21828;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public C7876 f21829;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public int f21832;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public int f21835;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C7879 f21836;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public int f21839;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public C7876 f21840;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public int f21841;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public int f21843;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public int f21844;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public C7874 f21831 = null;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f21830 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public int f21842 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public int f21834 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public int f21833 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public int f21837 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public int f21838 = 0;

    public C7880(C7879 c7879, int i, C7876 c7876, C7876 c78762, C7876 c78763, C7876 c78764, int i2) {
        this.f21836 = c7879;
        this.f21832 = i;
        this.f21829 = c7876;
        this.f21828 = c78762;
        this.f21827 = c78763;
        this.f21840 = c78764;
        this.f21839 = c7879.f21817;
        this.f21843 = c7879.f21826;
        this.f21844 = c7879.f21818;
        this.f21841 = c7879.f21825;
        this.f21835 = i2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m13260(int i, C7876 c7876, C7876 c78762, C7876 c78763, C7876 c78764, int i2, int i3, int i4, int i5, int i6) {
        this.f21832 = i;
        this.f21829 = c7876;
        this.f21828 = c78762;
        this.f21827 = c78763;
        this.f21840 = c78764;
        this.f21839 = i2;
        this.f21843 = i3;
        this.f21844 = i4;
        this.f21841 = i5;
        this.f21835 = i6;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m13261(int i) {
        C7879 c7879;
        int i2;
        int i3 = this.f21838;
        if (i3 == 0) {
            return;
        }
        int i4 = this.f21837;
        int i5 = i / i3;
        int i6 = 0;
        while (true) {
            c7879 = this.f21836;
            if (i6 >= i4 || (i2 = this.f21833 + i6) >= c7879.f21793) {
                break;
            }
            C7874 c7874 = c7879.f21794[i2];
            if (this.f21832 == 0) {
                if (c7874 != null) {
                    ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = c7874.f21696;
                    if (constraintWidget$DimensionBehaviourArr[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && c7874.f21731 == 0) {
                        c7879.m13257(c7874, ConstraintWidget$DimensionBehaviour.FIXED, i5, constraintWidget$DimensionBehaviourArr[1], c7874.m13238());
                    }
                }
            } else if (c7874 != null) {
                ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr2 = c7874.f21696;
                if (constraintWidget$DimensionBehaviourArr2[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT && c7874.f21723 == 0) {
                    int i7 = i5;
                    c7879.m13257(c7874, constraintWidget$DimensionBehaviourArr2[0], c7874.m13234(), ConstraintWidget$DimensionBehaviour.FIXED, i7);
                    i5 = i7;
                }
            }
            i6++;
        }
        this.f21842 = 0;
        this.f21834 = 0;
        this.f21831 = null;
        this.f21830 = 0;
        int i8 = this.f21837;
        for (int i9 = 0; i9 < i8; i9++) {
            int i10 = this.f21833 + i9;
            if (i10 >= c7879.f21793) {
                return;
            }
            C7874 c78742 = c7879.f21794[i10];
            if (this.f21832 == 0) {
                int iM13234 = c78742.m13234();
                int i11 = c7879.f21808;
                if (c78742.f21740 == 8) {
                    i11 = 0;
                }
                this.f21842 = iM13234 + i11 + this.f21842;
                int iM13258 = c7879.m13258(c78742, this.f21835);
                if (this.f21831 == null || this.f21830 < iM13258) {
                    this.f21831 = c78742;
                    this.f21830 = iM13258;
                    this.f21834 = iM13258;
                }
            } else {
                int iM13256 = c7879.m13256(c78742, this.f21835);
                int iM132582 = c7879.m13258(c78742, this.f21835);
                int i12 = c7879.f21812;
                if (c78742.f21740 == 8) {
                    i12 = 0;
                }
                this.f21834 = iM132582 + i12 + this.f21834;
                if (this.f21831 == null || this.f21830 < iM13256) {
                    this.f21831 = c78742;
                    this.f21830 = iM13256;
                    this.f21842 = iM13256;
                }
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int m13262() {
        int i = this.f21832;
        int i2 = this.f21842;
        return i == 0 ? i2 - this.f21836.f21808 : i2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int m13263() {
        int i = this.f21832;
        int i2 = this.f21834;
        return i == 1 ? i2 - this.f21836.f21812 : i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0105 A[PHI: r5 r9
      0x0105: PHI (r5v25 int) = (r5v23 int), (r5v26 int) binds: [B:95:0x0115, B:88:0x0103] A[DONT_GENERATE, DONT_INLINE]
      0x0105: PHI (r9v24 float) = (r9v22 float), (r9v27 float) binds: [B:95:0x0115, B:88:0x0103] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m13264(int r23, boolean r24, boolean r25) {
        /*
            Method dump skipped, instruction units count: 724
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p203.C7880.m13264(int, boolean, boolean):void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13265(C7874 c7874) {
        int i = this.f21832;
        int i2 = this.f21835;
        C7879 c7879 = this.f21836;
        if (i == 0) {
            int iM13256 = c7879.m13256(c7874, i2);
            if (c7874.f21696[0] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                this.f21838++;
                iM13256 = 0;
            }
            this.f21842 = iM13256 + (c7874.f21740 != 8 ? c7879.f21808 : 0) + this.f21842;
            int iM13258 = c7879.m13258(c7874, this.f21835);
            if (this.f21831 == null || this.f21830 < iM13258) {
                this.f21831 = c7874;
                this.f21830 = iM13258;
                this.f21834 = iM13258;
            }
        } else {
            int iM132562 = c7879.m13256(c7874, i2);
            int iM132582 = c7879.m13258(c7874, this.f21835);
            if (c7874.f21696[1] == ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) {
                this.f21838++;
                iM132582 = 0;
            }
            this.f21834 = iM132582 + (c7874.f21740 != 8 ? c7879.f21812 : 0) + this.f21834;
            if (this.f21831 == null || this.f21830 < iM132562) {
                this.f21831 = c7874;
                this.f21830 = iM132562;
                this.f21842 = iM132562;
            }
        }
        this.f21837++;
    }
}
