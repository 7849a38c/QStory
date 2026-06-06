package p206;

import androidx.constraintlayout.core.SolverVariable$Type;
import java.util.Arrays;

/* JADX INFO: renamed from: 飘花落叶言子苏哲兰世楪.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7904 implements Comparable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public float f21885;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public SolverVariable$Type f21888;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public boolean f21893;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public int f21891 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public int f21892 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public int f21886 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public boolean f21889 = false;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final float[] f21890 = new float[9];

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final float[] f21887 = new float[9];

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public C7907[] f21884 = new C7907[16];

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public int f21883 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public int f21882 = 0;

    public C7904(SolverVariable$Type solverVariable$Type) {
        this.f21888 = solverVariable$Type;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f21891 - ((C7904) obj).f21891;
    }

    public final String toString() {
        return "" + this.f21891;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m13324(C7906 c7906, C7907 c7907) {
        int i = this.f21883;
        for (int i2 = 0; i2 < i; i2++) {
            this.f21884[i2].mo13332(c7906, c7907, false);
        }
        this.f21883 = 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m13325(C7906 c7906, float f) {
        this.f21885 = f;
        this.f21889 = true;
        int i = this.f21883;
        this.f21892 = -1;
        for (int i2 = 0; i2 < i; i2++) {
            this.f21884[i2].m13358(c7906, this, false);
        }
        this.f21883 = 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m13326() {
        this.f21888 = SolverVariable$Type.UNKNOWN;
        this.f21886 = 0;
        this.f21891 = -1;
        this.f21892 = -1;
        this.f21885 = 0.0f;
        this.f21889 = false;
        int i = this.f21883;
        for (int i2 = 0; i2 < i; i2++) {
            this.f21884[i2] = null;
        }
        this.f21883 = 0;
        this.f21882 = 0;
        this.f21893 = false;
        Arrays.fill(this.f21887, 0.0f);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m13327(C7907 c7907) {
        int i = this.f21883;
        int i2 = 0;
        while (i2 < i) {
            if (this.f21884[i2] == c7907) {
                while (i2 < i - 1) {
                    C7907[] c7907Arr = this.f21884;
                    int i3 = i2 + 1;
                    c7907Arr[i2] = c7907Arr[i3];
                    i2 = i3;
                }
                this.f21883--;
                return;
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13328(C7907 c7907) {
        int i = 0;
        while (true) {
            int i2 = this.f21883;
            C7907[] c7907Arr = this.f21884;
            if (i >= i2) {
                if (i2 >= c7907Arr.length) {
                    this.f21884 = (C7907[]) Arrays.copyOf(c7907Arr, c7907Arr.length * 2);
                }
                C7907[] c7907Arr2 = this.f21884;
                int i3 = this.f21883;
                c7907Arr2[i3] = c7907;
                this.f21883 = i3 + 1;
                return;
            }
            if (c7907Arr[i] == c7907) {
                return;
            } else {
                i++;
            }
        }
    }
}
