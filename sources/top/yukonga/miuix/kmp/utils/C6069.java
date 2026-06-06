package top.yukonga.miuix.kmp.utils;

import androidx.compose.foundation.InterfaceC1084;
import androidx.compose.foundation.gestures.C0502;
import androidx.compose.foundation.gestures.C0510;
import androidx.compose.ui.node.InterfaceC1787;
import kotlinx.coroutines.InterfaceC5451;
import p000.AbstractC6084;
import p112.C7325;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.utils.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6069 implements InterfaceC1084 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public float f16602;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public float f16603;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public float f16604;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public C6072 f16605;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public float f16606;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public float f16607;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public C6072 f16608;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public C6072 f16609;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public float f16612;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public InterfaceC5451 f16613;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public C6068 f16614;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public InterfaceC5451 f16616;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final C6040 f16611 = new C6040();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C6040 f16615 = new C6040();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final C6073 f16610 = new C6073(this);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m11370(float f) {
        if (f == 0.0f) {
            return;
        }
        float f2 = this.f16602;
        if (f2 == 0.0f) {
            return;
        }
        float f3 = this.f16603 + f;
        this.f16603 = f3;
        float fM11419 = AbstractC6084.m11419(f3, -f2, f2);
        this.f16603 = fM11419;
        float fMin = Math.min(Math.abs(fM11419) / this.f16602, 1.0f);
        float fSignum = Math.signum(this.f16603);
        float f4 = this.f16602;
        double dMax = Math.max(0.0f, Math.min(fMin, 1.0f));
        m11372(fSignum * ((float) (((Math.pow(dMax, 3.0d) / 3.0d) + (dMax - Math.pow(dMax, 2.0d))) * ((double) f4))));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m11371(float f) {
        if (f == 0.0f) {
            return;
        }
        float f2 = this.f16612;
        if (f2 == 0.0f) {
            return;
        }
        float f3 = this.f16604 + f;
        this.f16604 = f3;
        float fM11419 = AbstractC6084.m11419(f3, -f2, f2);
        this.f16604 = fM11419;
        float fMin = Math.min(Math.abs(fM11419) / this.f16612, 1.0f);
        float fSignum = Math.signum(this.f16604);
        float f4 = this.f16612;
        double dMax = Math.max(0.0f, Math.min(fMin, 1.0f));
        m11373(fSignum * ((float) (((Math.pow(dMax, 3.0d) / 3.0d) + (dMax - Math.pow(dMax, 2.0d))) * ((double) f4))));
    }

    @Override // androidx.compose.foundation.InterfaceC1084
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final long mo1945(long j, int i, C0510 c0510) {
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        c0510.getClass();
        C0502 c0502 = (C0502) c0510.f1509;
        if (i != 1) {
            C7325 c7325 = new C7325(c0502.m1255(c0502.f1495, j, c0502.f1498));
            m11374();
            return c7325.f19545;
        }
        C6072 c6072 = this.f16609;
        if (c6072 != null) {
            c6072.invoke();
        }
        InterfaceC5451 interfaceC5451 = this.f16613;
        if (interfaceC5451 != null) {
            interfaceC5451.mo10252(null);
        }
        InterfaceC5451 interfaceC54512 = this.f16616;
        if (interfaceC54512 != null) {
            interfaceC54512.mo10252(null);
        }
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat3 = Float.intBitsToFloat(i2);
        if (Math.abs(this.f16606) <= 1.0f || Float.intBitsToFloat(i2) == 0.0f || Math.signum(Float.intBitsToFloat(i2)) == Math.signum(this.f16603)) {
            fIntBitsToFloat = 0.0f;
        } else {
            float fIntBitsToFloat4 = Math.abs(this.f16603) <= Math.abs(Float.intBitsToFloat(i2)) ? -this.f16603 : Float.intBitsToFloat(i2);
            if (Math.abs(this.f16603) <= Math.abs(Float.intBitsToFloat(i2))) {
                m11372(0.0f);
                this.f16603 = 0.0f;
                float f = fIntBitsToFloat4;
                fIntBitsToFloat3 = Float.intBitsToFloat(i2) - fIntBitsToFloat4;
                fIntBitsToFloat = f;
            } else {
                m11370(fIntBitsToFloat4);
                fIntBitsToFloat = Float.intBitsToFloat(i2);
                fIntBitsToFloat3 = 0.0f;
            }
        }
        int i3 = (int) (j >> 32);
        float fIntBitsToFloat5 = Float.intBitsToFloat(i3);
        if (Math.abs(this.f16607) <= 1.0f || Float.intBitsToFloat(i3) == 0.0f || Math.signum(Float.intBitsToFloat(i3)) == Math.signum(this.f16604)) {
            fIntBitsToFloat2 = 0.0f;
        } else {
            float fIntBitsToFloat6 = Math.abs(this.f16604) <= Math.abs(Float.intBitsToFloat(i3)) ? -this.f16604 : Float.intBitsToFloat(i3);
            if (Math.abs(this.f16604) <= Math.abs(Float.intBitsToFloat(i3))) {
                m11373(0.0f);
                this.f16604 = 0.0f;
                float f2 = fIntBitsToFloat6;
                fIntBitsToFloat5 = Float.intBitsToFloat(i3) - fIntBitsToFloat6;
                fIntBitsToFloat2 = f2;
            } else {
                m11371(fIntBitsToFloat6);
                fIntBitsToFloat2 = Float.intBitsToFloat(i3);
                fIntBitsToFloat5 = 0.0f;
            }
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat5)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        long j2 = new C7325(c0502.m1255(c0502.f1495, jFloatToRawIntBits, c0502.f1498)).f19545;
        long jM12500 = C7325.m12500(jFloatToRawIntBits, j2);
        int i4 = (int) (jM12500 & 4294967295L);
        if (Float.intBitsToFloat(i4) != 0.0f) {
            m11370(Float.intBitsToFloat(i4));
        }
        int i5 = (int) (jM12500 >> 32);
        if (Float.intBitsToFloat(i5) != 0.0f) {
            m11371(Float.intBitsToFloat(i5));
        }
        m11374();
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) + fIntBitsToFloat + (Float.intBitsToFloat(i4) != 0.0f ? Float.intBitsToFloat(i4) : 0.0f))) & 4294967295L) | (((long) Float.floatToRawIntBits((Float.intBitsToFloat((int) (j2 >> 32)) + fIntBitsToFloat2) + (Float.intBitsToFloat(i5) == 0.0f ? 0.0f : Float.intBitsToFloat(i5)))) << 32);
    }

    @Override // androidx.compose.foundation.InterfaceC1084
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final boolean mo1946() {
        return Math.abs(this.f16607) > 1.0f || Math.abs(this.f16606) > 1.0f;
    }

    @Override // androidx.compose.foundation.InterfaceC1084
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final InterfaceC1787 mo1947() {
        return this.f16610;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // androidx.compose.foundation.InterfaceC1084
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo1948(long r14, p052.InterfaceC6550 r16, kotlin.coroutines.jvm.internal.ContinuationImpl r17) {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: top.yukonga.miuix.kmp.utils.C6069.mo1948(long, 飘花落叶言世子哲楪兰苏.飘花落叶言子楪哲苏兰世, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m11372(float f) {
        if (this.f16606 == f) {
            return;
        }
        this.f16606 = f;
        C6072 c6072 = this.f16605;
        if (c6072 != null) {
            c6072.invoke();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m11373(float f) {
        if (this.f16607 == f) {
            return;
        }
        this.f16607 = f;
        C6072 c6072 = this.f16605;
        if (c6072 != null) {
            c6072.invoke();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final void m11374() {
        C6065 c6065;
        boolean zMo1946;
        C6072 c6072 = this.f16608;
        if (c6072 == null || (c6065 = (C6065) c6072.invoke()) == null || c6065.m11369() == (zMo1946 = mo1946())) {
            return;
        }
        c6065.m11368(zMo1946);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void m11375(float f) {
        if (Math.abs(this.f16607) <= 1.0f && f == 0.0f) {
            m11373(0.0f);
            this.f16604 = 0.0f;
            return;
        }
        InterfaceC5451 interfaceC5451 = this.f16616;
        if (interfaceC5451 != null) {
            interfaceC5451.mo10252(null);
        }
        C6068 c6068 = this.f16614;
        this.f16616 = c6068 != null ? (InterfaceC5451) c6068.invoke(new MiuixOverscrollEffect$startSpringAnimationX$1(this, f, null)) : null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m11376(float f) {
        if (Math.abs(this.f16606) <= 1.0f && f == 0.0f) {
            m11372(0.0f);
            this.f16603 = 0.0f;
            return;
        }
        InterfaceC5451 interfaceC5451 = this.f16613;
        if (interfaceC5451 != null) {
            interfaceC5451.mo10252(null);
        }
        C6068 c6068 = this.f16614;
        this.f16613 = c6068 != null ? (InterfaceC5451) c6068.invoke(new MiuixOverscrollEffect$startSpringAnimationY$1(this, f, null)) : null;
    }
}
