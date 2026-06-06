package p206;

import androidx.activity.AbstractC0053;
import java.util.Arrays;
import p193.C7823;

/* JADX INFO: renamed from: 飘花落叶言子苏哲兰世楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7908 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7823 f21923;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7907 f21924;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public int f21925 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public int f21922 = 8;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int[] f21921 = new int[8];

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public int[] f21920 = new int[8];

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public float[] f21927 = new float[8];

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public int f21926 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public int f21928 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public boolean f21929 = false;

    public C7908(C7907 c7907, C7823 c7823) {
        this.f21924 = c7907;
        this.f21923 = c7823;
    }

    public final String toString() {
        int i = this.f21926;
        String string = "";
        for (int i2 = 0; i != -1 && i2 < this.f21925; i2++) {
            StringBuilder sbM149 = AbstractC0053.m149(string.concat(" -> "));
            sbM149.append(this.f21927[i]);
            sbM149.append(" : ");
            StringBuilder sbM1492 = AbstractC0053.m149(sbM149.toString());
            sbM1492.append(((C7904[]) this.f21923.f21368)[this.f21921[i]]);
            string = sbM1492.toString();
            i = this.f21920[i];
        }
        return string;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final float m13360(int i) {
        int i2 = this.f21926;
        for (int i3 = 0; i2 != -1 && i3 < this.f21925; i3++) {
            if (i3 == i) {
                return this.f21927[i2];
            }
            i2 = this.f21920[i2];
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C7904 m13361(int i) {
        int i2 = this.f21926;
        for (int i3 = 0; i2 != -1 && i3 < this.f21925; i3++) {
            if (i3 == i) {
                return ((C7904[]) this.f21923.f21368)[this.f21921[i2]];
            }
            i2 = this.f21920[i2];
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int m13362() {
        return this.f21925;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final float m13363(C7904 c7904) {
        int i = this.f21926;
        for (int i2 = 0; i != -1 && i2 < this.f21925; i2++) {
            if (this.f21921[i] == c7904.f21891) {
                return this.f21927[i];
            }
            i = this.f21920[i];
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m13364() {
        int i = this.f21926;
        for (int i2 = 0; i != -1 && i2 < this.f21925; i2++) {
            C7904 c7904 = ((C7904[]) this.f21923.f21368)[this.f21921[i]];
            if (c7904 != null) {
                c7904.m13327(this.f21924);
            }
            i = this.f21920[i];
        }
        this.f21926 = -1;
        this.f21928 = -1;
        this.f21929 = false;
        this.f21925 = 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13365(C7904 c7904, float f, boolean z) {
        if (f <= -0.001f || f >= 0.001f) {
            int i = this.f21926;
            C7907 c7907 = this.f21924;
            if (i == -1) {
                this.f21926 = 0;
                this.f21927[0] = f;
                this.f21921[0] = c7904.f21891;
                this.f21920[0] = -1;
                c7904.f21882++;
                c7904.m13328(c7907);
                this.f21925++;
                if (this.f21929) {
                    return;
                }
                int i2 = this.f21928 + 1;
                this.f21928 = i2;
                int[] iArr = this.f21921;
                if (i2 >= iArr.length) {
                    this.f21929 = true;
                    this.f21928 = iArr.length - 1;
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.f21925; i4++) {
                int i5 = this.f21921[i];
                int i6 = c7904.f21891;
                if (i5 == i6) {
                    float[] fArr = this.f21927;
                    float f2 = fArr[i] + f;
                    if (f2 > -0.001f && f2 < 0.001f) {
                        f2 = 0.0f;
                    }
                    fArr[i] = f2;
                    if (f2 == 0.0f) {
                        int i7 = this.f21926;
                        int[] iArr2 = this.f21920;
                        if (i == i7) {
                            this.f21926 = iArr2[i];
                        } else {
                            iArr2[i3] = iArr2[i];
                        }
                        if (z) {
                            c7904.m13327(c7907);
                        }
                        if (this.f21929) {
                            this.f21928 = i;
                        }
                        c7904.f21882--;
                        this.f21925--;
                        return;
                    }
                    return;
                }
                if (i5 < i6) {
                    i3 = i;
                }
                i = this.f21920[i];
            }
            int length = this.f21928;
            int i8 = length + 1;
            if (this.f21929) {
                int[] iArr3 = this.f21921;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i8;
            }
            int[] iArr4 = this.f21921;
            if (length >= iArr4.length && this.f21925 < iArr4.length) {
                int i9 = 0;
                while (true) {
                    int[] iArr5 = this.f21921;
                    if (i9 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i9] == -1) {
                        length = i9;
                        break;
                    }
                    i9++;
                }
            }
            int[] iArr6 = this.f21921;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i10 = this.f21922 * 2;
                this.f21922 = i10;
                this.f21929 = false;
                this.f21928 = length - 1;
                this.f21927 = Arrays.copyOf(this.f21927, i10);
                this.f21921 = Arrays.copyOf(this.f21921, this.f21922);
                this.f21920 = Arrays.copyOf(this.f21920, this.f21922);
            }
            this.f21921[length] = c7904.f21891;
            this.f21927[length] = f;
            int[] iArr7 = this.f21920;
            if (i3 != -1) {
                iArr7[length] = iArr7[i3];
                iArr7[i3] = length;
            } else {
                iArr7[length] = this.f21926;
                this.f21926 = length;
            }
            c7904.f21882++;
            c7904.m13328(c7907);
            this.f21925++;
            if (!this.f21929) {
                this.f21928++;
            }
            int i11 = this.f21928;
            int[] iArr8 = this.f21921;
            if (i11 >= iArr8.length) {
                this.f21929 = true;
                this.f21928 = iArr8.length - 1;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final float m13366(C7904 c7904, boolean z) {
        int i = this.f21926;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f21925) {
            if (this.f21921[i] == c7904.f21891) {
                int i4 = this.f21926;
                int[] iArr = this.f21920;
                if (i == i4) {
                    this.f21926 = iArr[i];
                } else {
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    c7904.m13327(this.f21924);
                }
                c7904.f21882--;
                this.f21925--;
                this.f21921[i] = -1;
                if (this.f21929) {
                    this.f21928 = i;
                }
                return this.f21927[i];
            }
            i2++;
            i3 = i;
            i = this.f21920[i];
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m13367(C7904 c7904, float f) {
        if (f == 0.0f) {
            m13366(c7904, true);
            return;
        }
        int i = this.f21926;
        C7907 c7907 = this.f21924;
        if (i == -1) {
            this.f21926 = 0;
            this.f21927[0] = f;
            this.f21921[0] = c7904.f21891;
            this.f21920[0] = -1;
            c7904.f21882++;
            c7904.m13328(c7907);
            this.f21925++;
            if (this.f21929) {
                return;
            }
            int i2 = this.f21928 + 1;
            this.f21928 = i2;
            int[] iArr = this.f21921;
            if (i2 >= iArr.length) {
                this.f21929 = true;
                this.f21928 = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f21925; i4++) {
            int i5 = this.f21921[i];
            int i6 = c7904.f21891;
            if (i5 == i6) {
                this.f21927[i] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i;
            }
            i = this.f21920[i];
        }
        int length = this.f21928;
        int i7 = length + 1;
        if (this.f21929) {
            int[] iArr2 = this.f21921;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i7;
        }
        int[] iArr3 = this.f21921;
        if (length >= iArr3.length && this.f21925 < iArr3.length) {
            int i8 = 0;
            while (true) {
                int[] iArr4 = this.f21921;
                if (i8 >= iArr4.length) {
                    break;
                }
                if (iArr4[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr5 = this.f21921;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i9 = this.f21922 * 2;
            this.f21922 = i9;
            this.f21929 = false;
            this.f21928 = length - 1;
            this.f21927 = Arrays.copyOf(this.f21927, i9);
            this.f21921 = Arrays.copyOf(this.f21921, this.f21922);
            this.f21920 = Arrays.copyOf(this.f21920, this.f21922);
        }
        this.f21921[length] = c7904.f21891;
        this.f21927[length] = f;
        int[] iArr6 = this.f21920;
        if (i3 != -1) {
            iArr6[length] = iArr6[i3];
            iArr6[i3] = length;
        } else {
            iArr6[length] = this.f21926;
            this.f21926 = length;
        }
        c7904.f21882++;
        c7904.m13328(c7907);
        int i10 = this.f21925 + 1;
        this.f21925 = i10;
        if (!this.f21929) {
            this.f21928++;
        }
        int[] iArr7 = this.f21921;
        if (i10 >= iArr7.length) {
            this.f21929 = true;
        }
        if (this.f21928 >= iArr7.length) {
            this.f21929 = true;
            this.f21928 = iArr7.length - 1;
        }
    }
}
