package p199;

import java.util.Arrays;

/* JADX INFO: renamed from: 飘花落叶言子苏兰世楪哲.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7864 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public int f21627;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public float[] f21628;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public int[] f21629;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f21630;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int[] f21631;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public int[] f21632;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public String[] f21633;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public int[] f21634;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public boolean[] f21635;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public int f21636;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public int f21637;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public int[] f21638;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m13186(int i, boolean z) {
        int i2 = this.f21636;
        int[] iArr = this.f21638;
        if (i2 >= iArr.length) {
            this.f21638 = Arrays.copyOf(iArr, iArr.length * 2);
            boolean[] zArr = this.f21635;
            this.f21635 = Arrays.copyOf(zArr, zArr.length * 2);
        }
        int[] iArr2 = this.f21638;
        int i3 = this.f21636;
        iArr2[i3] = i;
        boolean[] zArr2 = this.f21635;
        this.f21636 = i3 + 1;
        zArr2[i3] = z;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m13187(int i, String str) {
        int i2 = this.f21637;
        int[] iArr = this.f21634;
        if (i2 >= iArr.length) {
            this.f21634 = Arrays.copyOf(iArr, iArr.length * 2);
            String[] strArr = this.f21633;
            this.f21633 = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
        }
        int[] iArr2 = this.f21634;
        int i3 = this.f21637;
        iArr2[i3] = i;
        String[] strArr2 = this.f21633;
        this.f21637 = i3 + 1;
        strArr2[i3] = str;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m13188(int i, int i2) {
        int i3 = this.f21630;
        int[] iArr = this.f21632;
        if (i3 >= iArr.length) {
            this.f21632 = Arrays.copyOf(iArr, iArr.length * 2);
            int[] iArr2 = this.f21631;
            this.f21631 = Arrays.copyOf(iArr2, iArr2.length * 2);
        }
        int[] iArr3 = this.f21632;
        int i4 = this.f21630;
        iArr3[i4] = i;
        int[] iArr4 = this.f21631;
        this.f21630 = i4 + 1;
        iArr4[i4] = i2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13189(float f, int i) {
        int i2 = this.f21627;
        int[] iArr = this.f21629;
        if (i2 >= iArr.length) {
            this.f21629 = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f21628;
            this.f21628 = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f21629;
        int i3 = this.f21627;
        iArr2[i3] = i;
        float[] fArr2 = this.f21628;
        this.f21627 = i3 + 1;
        fArr2[i3] = f;
    }
}
