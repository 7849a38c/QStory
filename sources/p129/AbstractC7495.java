package p129;

import p164.C7659;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲苏楪.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7495 extends AbstractC7494 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f20339;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public String f20340;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public C7659[] f20341;

    public AbstractC7495(AbstractC7495 abstractC7495) {
        this.f20341 = null;
        this.f20339 = 0;
        this.f20340 = abstractC7495.f20340;
        C7659[] c7659Arr = abstractC7495.f20341;
        C7659[] c7659Arr2 = new C7659[c7659Arr.length];
        for (int i = 0; i < c7659Arr.length; i++) {
            c7659Arr2[i] = new C7659(c7659Arr[i]);
        }
        this.f20341 = c7659Arr2;
    }

    public C7659[] getPathData() {
        return this.f20341;
    }

    public String getPathName() {
        return this.f20340;
    }

    public void setPathData(C7659[] c7659Arr) {
        C7659[] c7659Arr2 = this.f20341;
        if (c7659Arr2 != null && c7659Arr != null && c7659Arr2.length == c7659Arr.length) {
            for (int i = 0; i < c7659Arr2.length; i++) {
                C7659 c7659 = c7659Arr2[i];
                char c = c7659.f20808;
                C7659 c76592 = c7659Arr[i];
                if (c == c76592.f20808 && c7659.f20807.length == c76592.f20807.length) {
                }
            }
            C7659[] c7659Arr3 = this.f20341;
            for (int i2 = 0; i2 < c7659Arr.length; i2++) {
                c7659Arr3[i2].f20808 = c7659Arr[i2].f20808;
                int i3 = 0;
                while (true) {
                    float[] fArr = c7659Arr[i2].f20807;
                    if (i3 < fArr.length) {
                        c7659Arr3[i2].f20807[i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            return;
        }
        C7659[] c7659Arr4 = new C7659[c7659Arr.length];
        for (int i4 = 0; i4 < c7659Arr.length; i4++) {
            c7659Arr4[i4] = new C7659(c7659Arr[i4]);
        }
        this.f20341 = c7659Arr4;
    }

    public AbstractC7495() {
        this.f20341 = null;
        this.f20339 = 0;
    }
}
