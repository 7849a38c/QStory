package p292;

import com.bumptech.glide.AbstractC3054;
import com.bumptech.glide.AbstractC3065;
import p251.C8173;
import p283.C8378;
import p284.InterfaceC8382;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰苏世.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public int f23858;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f23859;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f23860;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC8382 f23861;

    public C8554(C8555 c8555, int i) {
        this(new C8378(c8555.f23862), i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final int m14091() {
        m14096(23);
        this.f23860 = -1;
        return AbstractC3054.m6604(this.f23861, this.f23858, false);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final long m14092() {
        m14096(6);
        this.f23860 = -1;
        int i = this.f23858;
        long j = 0;
        for (int i2 = i; i2 >= 0; i2--) {
            j = (j >>> 8) | ((((long) this.f23861.readByte()) & 255) << 56);
        }
        return j >> ((7 - i) * 8);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final double m14093() {
        m14096(17);
        this.f23860 = -1;
        long j = 0;
        for (int i = this.f23858; i >= 0; i--) {
            j = (j >>> 8) | ((((long) this.f23861.readByte()) & 255) << 56);
        }
        return Double.longBitsToDouble(j);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int m14094() {
        m14096(29);
        this.f23860 = -1;
        InterfaceC8382 interfaceC8382 = this.f23861;
        this.f23859 = AbstractC3065.m6852(interfaceC8382);
        return AbstractC3065.m6852(interfaceC8382);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int m14095() {
        if (this.f23860 == -1) {
            byte b = this.f23861.readByte();
            this.f23860 = b & 31;
            this.f23858 = (b & 224) >> 5;
        }
        return this.f23860;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m14096(int i) {
        if (m14095() != i) {
            throw new IllegalStateException(String.format("Expected %x but was %x", Integer.valueOf(i), Integer.valueOf(m14095())));
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m14097() {
        int iM14095 = m14095();
        InterfaceC8382 interfaceC8382 = this.f23861;
        int i = 0;
        if (iM14095 == 0) {
            m14096(0);
            this.f23860 = -1;
            AbstractC3054.m6603(interfaceC8382, this.f23858);
            return;
        }
        if (iM14095 == 6) {
            m14092();
            return;
        }
        if (iM14095 == 2) {
            m14096(2);
            this.f23860 = -1;
            AbstractC3054.m6603(interfaceC8382, this.f23858);
            return;
        }
        if (iM14095 == 3) {
            m14096(3);
            this.f23860 = -1;
            AbstractC3054.m6604(interfaceC8382, this.f23858, false);
            return;
        }
        if (iM14095 == 4) {
            m14096(4);
            this.f23860 = -1;
            AbstractC3054.m6603(interfaceC8382, this.f23858);
            return;
        }
        if (iM14095 == 16) {
            m14096(16);
            this.f23860 = -1;
            Float.intBitsToFloat(AbstractC3054.m6604(interfaceC8382, this.f23858, true));
            return;
        }
        if (iM14095 == 17) {
            m14093();
            return;
        }
        switch (iM14095) {
            case 21:
                m14096(21);
                this.f23860 = -1;
                AbstractC3054.m6604(interfaceC8382, this.f23858, false);
                break;
            case 22:
                m14096(22);
                this.f23860 = -1;
                AbstractC3054.m6604(interfaceC8382, this.f23858, false);
                break;
            case 23:
                m14091();
                break;
            case 24:
                m14096(24);
                this.f23860 = -1;
                AbstractC3054.m6604(interfaceC8382, this.f23858, false);
                break;
            case 25:
                m14096(25);
                this.f23860 = -1;
                AbstractC3054.m6604(interfaceC8382, this.f23858, false);
                break;
            case 26:
                m14096(26);
                this.f23860 = -1;
                AbstractC3054.m6604(interfaceC8382, this.f23858, false);
                break;
            case 27:
                m14096(27);
                this.f23860 = -1;
                AbstractC3054.m6604(interfaceC8382, this.f23858, false);
                break;
            case 28:
                m14096(28);
                this.f23860 = -1;
                int iM6852 = AbstractC3065.m6852(interfaceC8382);
                while (i < iM6852) {
                    m14097();
                    i++;
                }
                break;
            case 29:
                int iM14094 = m14094();
                while (i < iM14094) {
                    AbstractC3065.m6852(interfaceC8382);
                    m14097();
                    i++;
                }
                break;
            case 30:
                m14096(30);
                this.f23860 = -1;
                break;
            case 31:
                m14096(31);
                this.f23860 = -1;
                break;
            default:
                C8173.m13639(Integer.toHexString(this.f23860), "Unexpected type: ");
                break;
        }
    }

    public C8554(InterfaceC8382 interfaceC8382) {
        this.f23860 = -1;
        this.f23861 = interfaceC8382;
    }

    public C8554(InterfaceC8382 interfaceC8382, int i) {
        this.f23861 = interfaceC8382;
        this.f23860 = i;
    }
}
