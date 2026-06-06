package p206;

import androidx.compose.animation.C0426;
import java.util.Arrays;
import kotlin.reflect.jvm.internal.impl.types.C4870;

/* JADX INFO: renamed from: 飘花落叶言子苏哲兰世楪.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7905 extends C7907 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public C7904[] f21894;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public int f21895;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public C7904[] f21896;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public C4870 f21897;

    @Override // p206.C7907
    public final String toString() {
        C4870 c4870 = this.f21897;
        String str = " goal -> (" + this.f21918 + ") : ";
        for (int i = 0; i < this.f21895; i++) {
            c4870.f14160 = this.f21894[i];
            str = str + c4870 + " ";
        }
        return str;
    }

    @Override // p206.C7907
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean mo13329() {
        return this.f21895 == 0;
    }

    @Override // p206.C7907
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7904 mo13330(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.f21895; i2++) {
            C7904[] c7904Arr = this.f21894;
            C7904 c7904 = c7904Arr[i2];
            if (!zArr[c7904.f21891]) {
                C4870 c4870 = this.f21897;
                c4870.f14160 = c7904;
                int i3 = 8;
                if (i == -1) {
                    while (i3 >= 0) {
                        float f = ((C7904) c4870.f14160).f21887[i3];
                        if (f <= 0.0f) {
                            if (f < 0.0f) {
                                i = i2;
                                break;
                            }
                            i3--;
                        }
                    }
                } else {
                    C7904 c79042 = c7904Arr[i];
                    while (true) {
                        if (i3 >= 0) {
                            float f2 = c79042.f21887[i3];
                            float f3 = ((C7904) c4870.f14160).f21887[i3];
                            if (f3 == f2) {
                                i3--;
                            } else if (f3 < f2) {
                            }
                        }
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f21894[i];
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final void m13331(C7904 c7904) {
        int i = 0;
        while (i < this.f21895) {
            if (this.f21894[i] == c7904) {
                while (true) {
                    int i2 = this.f21895;
                    if (i >= i2 - 1) {
                        this.f21895 = i2 - 1;
                        c7904.f21893 = false;
                        return;
                    } else {
                        C7904[] c7904Arr = this.f21894;
                        int i3 = i + 1;
                        c7904Arr[i] = c7904Arr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // p206.C7907
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void mo13332(C7906 c7906, C7907 c7907, boolean z) {
        C7904 c7904 = c7907.f21919;
        if (c7904 == null) {
            return;
        }
        float[] fArr = c7904.f21887;
        C7908 c7908 = c7907.f21916;
        int iM13362 = c7908.m13362();
        for (int i = 0; i < iM13362; i++) {
            C7904 c7904M13361 = c7908.m13361(i);
            float fM13360 = c7908.m13360(i);
            C4870 c4870 = this.f21897;
            c4870.f14160 = c7904M13361;
            if (c7904M13361.f21893) {
                boolean z2 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = ((C7904) c4870.f14160).f21887;
                    float f = (fArr[i2] * fM13360) + fArr2[i2];
                    fArr2[i2] = f;
                    if (Math.abs(f) < 1.0E-4f) {
                        ((C7904) c4870.f14160).f21887[i2] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((C7905) c4870.f14161).m13331((C7904) c4870.f14160);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f2 = fArr[i3];
                    if (f2 != 0.0f) {
                        float f3 = f2 * fM13360;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        ((C7904) c4870.f14160).f21887[i3] = f3;
                    } else {
                        ((C7904) c4870.f14160).f21887[i3] = 0.0f;
                    }
                }
                m13333(c7904M13361);
            }
            this.f21918 = (c7907.f21918 * fM13360) + this.f21918;
        }
        m13331(c7904);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m13333(C7904 c7904) {
        int i;
        C7904[] c7904Arr;
        int i2 = this.f21895 + 1;
        C7904[] c7904Arr2 = this.f21894;
        if (i2 > c7904Arr2.length) {
            C7904[] c7904Arr3 = (C7904[]) Arrays.copyOf(c7904Arr2, c7904Arr2.length * 2);
            this.f21894 = c7904Arr3;
            this.f21896 = (C7904[]) Arrays.copyOf(c7904Arr3, c7904Arr3.length * 2);
        }
        C7904[] c7904Arr4 = this.f21894;
        int i3 = this.f21895;
        c7904Arr4[i3] = c7904;
        int i4 = i3 + 1;
        this.f21895 = i4;
        if (i4 > 1 && c7904Arr4[i3].f21891 > c7904.f21891) {
            int i5 = 0;
            while (true) {
                i = this.f21895;
                c7904Arr = this.f21896;
                if (i5 >= i) {
                    break;
                }
                c7904Arr[i5] = this.f21894[i5];
                i5++;
            }
            Arrays.sort(c7904Arr, 0, i, new C0426(10));
            for (int i6 = 0; i6 < this.f21895; i6++) {
                this.f21894[i6] = this.f21896[i6];
            }
        }
        c7904.f21893 = true;
        c7904.m13328(this);
    }
}
