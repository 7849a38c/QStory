package p107;

import androidx.compose.ui.input.pointer.util.VelocityTracker1D$Strategy;
import com.bumptech.glide.AbstractC3065;
import io.ktor.util.C4210;
import p210.AbstractC7931;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7308 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final float[] f19499;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f19500;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7310[] f19501;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f19502;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final VelocityTracker1D$Strategy f19503;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean f19504;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final float[] f19505;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final float[] f19506;

    public C7308(boolean z, VelocityTracker1D$Strategy velocityTracker1D$Strategy) {
        this.f19504 = z;
        this.f19503 = velocityTracker1D$Strategy;
        if (z && velocityTracker1D$Strategy.equals(VelocityTracker1D$Strategy.Lsq2)) {
            C5880.m11233("Lsq2 not (yet) supported for differential axes");
            throw null;
        }
        int i = AbstractC7309.f19507[velocityTracker1D$Strategy.ordinal()];
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                C4210.m8621();
                throw null;
            }
            i2 = 3;
        }
        this.f19502 = i2;
        this.f19501 = new C7310[20];
        this.f19499 = new float[20];
        this.f19506 = new float[20];
        this.f19505 = new float[3];
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final float m12481(float f) {
        VelocityTracker1D$Strategy velocityTracker1D$Strategy;
        float[] fArr;
        float[] fArr2;
        float f2;
        boolean z;
        int i;
        float f3;
        float fSignum;
        float f4 = 0.0f;
        if (f <= 0.0f) {
            AbstractC7931.m13382("maximumVelocity should be a positive value. You specified=" + f);
        }
        int i2 = this.f19500;
        C7310[] c7310Arr = this.f19501;
        C7310 c7310 = c7310Arr[i2];
        if (c7310 == null) {
            f3 = 0.0f;
            f2 = 0.0f;
        } else {
            int i3 = 0;
            C7310 c73102 = c7310;
            while (true) {
                C7310 c73103 = c7310Arr[i2];
                boolean z2 = this.f19504;
                velocityTracker1D$Strategy = this.f19503;
                fArr = this.f19499;
                fArr2 = this.f19506;
                if (c73103 == null) {
                    f2 = f4;
                    z = z2;
                    i = 1;
                    break;
                }
                long j = c7310.f19509;
                f2 = f4;
                int i4 = i2;
                long j2 = c73103.f19509;
                float f5 = j - j2;
                z = z2;
                i = 1;
                float fAbs = Math.abs(j2 - c73102.f19509);
                c73102 = (velocityTracker1D$Strategy == VelocityTracker1D$Strategy.Lsq2 || z) ? c73103 : c7310;
                if (f5 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i3] = c73103.f19508;
                fArr2[i3] = -f5;
                i2 = (i4 == 0 ? 20 : i4) - 1;
                i3++;
                if (i3 >= 20) {
                    break;
                }
                f4 = f2;
            }
            if (i3 >= this.f19502) {
                int i5 = AbstractC7309.f19507[velocityTracker1D$Strategy.ordinal()];
                if (i5 == i) {
                    int i6 = i3 - i;
                    float f6 = fArr2[i6];
                    int i7 = i6;
                    float fAbs2 = f2;
                    while (i7 > 0) {
                        int i8 = i7 - 1;
                        float f7 = fArr2[i8];
                        if (f6 != f7) {
                            float f8 = (z ? -fArr[i8] : fArr[i7] - fArr[i8]) / (f6 - f7);
                            fAbs2 += Math.abs(f8) * (f8 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2.0f))));
                            if (i7 == i6) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i7--;
                        f6 = f7;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2.0f));
                } else {
                    if (i5 != 2) {
                        C4210.m8621();
                        return f2;
                    }
                    try {
                        float[] fArr3 = this.f19505;
                        AbstractC3065.m6843(fArr2, fArr, i3, fArr3);
                        fSignum = fArr3[i];
                    } catch (IllegalArgumentException unused) {
                        fSignum = f2;
                    }
                }
                f3 = fSignum * 1000.0f;
            } else {
                f3 = f2;
            }
        }
        if (f3 == f2 || Float.isNaN(f3)) {
            return f2;
        }
        if (f3 <= f2) {
            float f9 = -f;
            if (f3 < f9) {
                return f9;
            }
        } else if (f3 > f) {
            f3 = f;
        }
        return f3;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12482(float f, long j) {
        int i = (this.f19500 + 1) % 20;
        this.f19500 = i;
        C7310[] c7310Arr = this.f19501;
        C7310 c7310 = c7310Arr[i];
        if (c7310 != null) {
            c7310.f19509 = j;
            c7310.f19508 = f;
        } else {
            C7310 c73102 = new C7310();
            c73102.f19509 = j;
            c73102.f19508 = f;
            c7310Arr[i] = c73102;
        }
    }

    public C7308() {
        this(true, VelocityTracker1D$Strategy.Impulse);
    }
}
