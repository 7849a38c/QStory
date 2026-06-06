package p297;

import com.android.dx.io.Opcodes;
import p283.C8373;
import p283.C8378;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪子苏兰世哲.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8599 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f24063;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public String f24064;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8595 f24065;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public C8373[] f24066;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public int f24067;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public C8373[] f24062 = new C8373[256];

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f24061 = 1;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C8378 f24060 = new C8378(4096);

    public C8599(C8595 c8595) {
        this.f24065 = c8595;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m14203(C8373 c8373) {
        int i = this.f24063;
        C8373[] c8373Arr = this.f24062;
        if (i > (c8373Arr.length * 3) / 4) {
            int length = c8373Arr.length;
            int i2 = (length * 2) + 1;
            C8373[] c8373Arr2 = new C8373[i2];
            for (int i3 = length - 1; i3 >= 0; i3--) {
                C8373 c83732 = this.f24062[i3];
                while (c83732 != null) {
                    int i4 = c83732.f23133 % i2;
                    C8373 c83733 = (C8373) c83732.f23135;
                    c83732.f23135 = c8373Arr2[i4];
                    c8373Arr2[i4] = c83732;
                    c83732 = c83733;
                }
            }
            this.f24062 = c8373Arr2;
        }
        this.f24063++;
        int i5 = c8373.f23133;
        C8373[] c8373Arr3 = this.f24062;
        int length2 = i5 % c8373Arr3.length;
        c8373.f23135 = c8373Arr3[length2];
        c8373Arr3[length2] = c8373;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int m14204(C8373 c8373) {
        if (this.f24066 == null) {
            this.f24066 = new C8373[16];
        }
        int i = this.f24067;
        C8373[] c8373Arr = this.f24066;
        if (i == c8373Arr.length) {
            C8373[] c8373Arr2 = new C8373[c8373Arr.length * 2];
            System.arraycopy(c8373Arr, 0, c8373Arr2, 0, c8373Arr.length);
            this.f24066 = c8373Arr2;
        }
        C8373[] c8373Arr3 = this.f24066;
        int i2 = this.f24067;
        this.f24067 = i2 + 1;
        c8373Arr3[i2] = c8373;
        m14203(c8373);
        return c8373.f23132;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int m14205(String str) {
        int iHashCode = (str.hashCode() + 128) & Integer.MAX_VALUE;
        C8373[] c8373Arr = this.f24062;
        for (C8373 c8373 = c8373Arr[iHashCode % c8373Arr.length]; c8373 != null; c8373 = (C8373) c8373.f23135) {
            if (c8373.f23131 == 128 && c8373.f23133 == iHashCode && c8373.f23128.equals(str)) {
                return c8373.f23132;
            }
        }
        return m14204(new C8373(this.f24067, 128, null, null, str, 0L, iHashCode, 1));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8373 m14206(int i, String str) {
        int iHashCode = (str.hashCode() + i) & Integer.MAX_VALUE;
        C8373[] c8373Arr = this.f24062;
        for (C8373 c8373 = c8373Arr[iHashCode % c8373Arr.length]; c8373 != null; c8373 = (C8373) c8373.f23135) {
            if (c8373.f23131 == i && c8373.f23133 == iHashCode && c8373.f23128.equals(str)) {
                return c8373;
            }
        }
        this.f24060.m13917(i, m14207(str));
        int i2 = this.f24061;
        this.f24061 = i2 + 1;
        C8373 c83732 = new C8373(i2, i, null, null, str, 0L, iHashCode, 1);
        m14203(c83732);
        return c83732;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int m14207(String str) {
        int iHashCode = (str.hashCode() + 1) & Integer.MAX_VALUE;
        C8373[] c8373Arr = this.f24062;
        for (C8373 c8373 = c8373Arr[iHashCode % c8373Arr.length]; c8373 != null; c8373 = (C8373) c8373.f23135) {
            if (c8373.f23131 == 1 && c8373.f23133 == iHashCode && c8373.f23128.equals(str)) {
                return c8373.f23132;
            }
        }
        C8378 c8378 = this.f24060;
        c8378.m13915(1);
        int length = str.length();
        if (length > 65535) {
            C5880.m11230("UTF8 string too large");
            return 0;
        }
        int i = c8378.f23198;
        int i2 = i + 2;
        if (i2 + length > c8378.f23199.length) {
            c8378.m13919(length + 2);
        }
        byte[] bArr = c8378.f23199;
        bArr[i] = (byte) (length >>> 8);
        bArr[i + 1] = (byte) length;
        int i3 = 0;
        while (i3 < length) {
            char cCharAt = str.charAt(i3);
            if (cCharAt < 1 || cCharAt > 127) {
                c8378.f23198 = i2;
                int length2 = str.length();
                int i4 = i3;
                int i5 = i4;
                while (i4 < length2) {
                    char cCharAt2 = str.charAt(i4);
                    i5 = (cCharAt2 < 1 || cCharAt2 > 127) ? cCharAt2 <= 2047 ? i5 + 2 : i5 + 3 : i5 + 1;
                    i4++;
                }
                if (i5 > 65535) {
                    C5880.m11230("UTF8 string too large");
                    return 0;
                }
                int i6 = c8378.f23198;
                int i7 = i6 - i3;
                int i8 = i7 - 2;
                if (i8 >= 0) {
                    byte[] bArr2 = c8378.f23199;
                    bArr2[i8] = (byte) (i5 >>> 8);
                    bArr2[i7 - 1] = (byte) i5;
                }
                if ((i6 + i5) - i3 > c8378.f23199.length) {
                    c8378.m13919(i5 - i3);
                }
                int i9 = c8378.f23198;
                while (i3 < length2) {
                    char cCharAt3 = str.charAt(i3);
                    if (cCharAt3 < 1 || cCharAt3 > 127) {
                        byte[] bArr3 = c8378.f23199;
                        if (cCharAt3 <= 2047) {
                            int i10 = i9 + 1;
                            bArr3[i9] = (byte) (((cCharAt3 >> 6) & 31) | 192);
                            i9 += 2;
                            bArr3[i10] = (byte) ((cCharAt3 & '?') | 128);
                        } else {
                            bArr3[i9] = (byte) (((cCharAt3 >> '\f') & 15) | Opcodes.SHL_INT_LIT8);
                            int i11 = i9 + 2;
                            bArr3[i9 + 1] = (byte) (((cCharAt3 >> 6) & 63) | 128);
                            i9 += 3;
                            bArr3[i11] = (byte) ((cCharAt3 & '?') | 128);
                        }
                    } else {
                        c8378.f23199[i9] = (byte) cCharAt3;
                        i9++;
                    }
                    i3++;
                }
                c8378.f23198 = i9;
                int i12 = this.f24061;
                this.f24061 = i12 + 1;
                m14203(new C8373(i12, 1, null, null, str, 0L, iHashCode, 1));
                return i12;
            }
            bArr[i2] = (byte) cCharAt;
            i3++;
            i2++;
        }
        c8378.f23198 = i2;
        int i122 = this.f24061;
        this.f24061 = i122 + 1;
        m14203(new C8373(i122, 1, null, null, str, 0L, iHashCode, 1));
        return i122;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8373 m14208(int i, String str, String str2, String str3) {
        int i2;
        C8378 c8378;
        int iHashCode = ((str3.hashCode() * str2.hashCode() * str.hashCode()) + i) & Integer.MAX_VALUE;
        C8373[] c8373Arr = this.f24062;
        for (C8373 c8373 = c8373Arr[iHashCode % c8373Arr.length]; c8373 != null; c8373 = (C8373) c8373.f23135) {
            if (c8373.f23131 == i && c8373.f23133 == iHashCode && c8373.f23130.equals(str) && c8373.f23129.equals(str2) && c8373.f23128.equals(str3)) {
                return c8373;
            }
        }
        int i3 = m14206(7, str).f23132;
        int iHashCode2 = ((str3.hashCode() * str2.hashCode()) + 12) & Integer.MAX_VALUE;
        C8373[] c8373Arr2 = this.f24062;
        C8373 c83732 = c8373Arr2[iHashCode2 % c8373Arr2.length];
        while (true) {
            C8378 c83782 = this.f24060;
            if (c83732 == null) {
                c83782.m13916(12, m14207(str2), m14207(str3));
                i2 = this.f24061;
                this.f24061 = i2 + 1;
                c8378 = c83782;
                m14203(new C8373(i2, 12, null, str2, str3, 0L, iHashCode2, 1));
                break;
            }
            if (c83732.f23131 == 12 && c83732.f23133 == iHashCode2 && c83732.f23129.equals(str2) && c83732.f23128.equals(str3)) {
                i2 = c83732.f23132;
                c8378 = c83782;
                break;
            }
            c83732 = (C8373) c83732.f23135;
        }
        c8378.m13916(i, i3, i2);
        int i4 = this.f24061;
        this.f24061 = i4 + 1;
        C8373 c83733 = new C8373(i4, i, str, str2, str3, 0L, iHashCode, 1);
        m14203(c83733);
        return c83733;
    }
}
