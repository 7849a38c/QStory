package p283;

import androidx.activity.AbstractC0053;
import com.android.dx.io.Opcodes;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪子世苏哲兰.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8380 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f23217;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public String f23218;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public int f23219;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public C8373[] f23220;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public int f23221;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public C8373[] f23216 = new C8373[256];

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f23215 = 1;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C8378 f23214 = new C8378();

    public C8380(C8377 c8377) {
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C8373 m13925(int i, String str) {
        int iHashCode = (str.hashCode() + i) & Integer.MAX_VALUE;
        for (C8373 c8373M13933 = m13933(iHashCode); c8373M13933 != null; c8373M13933 = (C8373) c8373M13933.f23135) {
            if (c8373M13933.f23131 == i && c8373M13933.f23133 == iHashCode && c8373M13933.f23128.equals(str)) {
                return c8373M13933;
            }
        }
        this.f23214.m13917(i, m13926(str));
        int i2 = this.f23215;
        this.f23215 = i2 + 1;
        C8373 c8373 = new C8373(i2, i, str, iHashCode);
        m13934(c8373);
        return c8373;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int m13926(String str) {
        int iHashCode = (str.hashCode() + 1) & Integer.MAX_VALUE;
        for (C8373 c8373M13933 = m13933(iHashCode); c8373M13933 != null; c8373M13933 = (C8373) c8373M13933.f23135) {
            if (c8373M13933.f23131 == 1 && c8373M13933.f23133 == iHashCode && c8373M13933.f23128.equals(str)) {
                return c8373M13933.f23132;
            }
        }
        C8378 c8378 = this.f23214;
        c8378.m13915(1);
        int length = str.length();
        if (length > 65535) {
            C5880.m11226();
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
                    C5880.m11226();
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
                int i12 = this.f23215;
                this.f23215 = i12 + 1;
                m13934(new C8373(i12, 1, str, iHashCode));
                return i12;
            }
            bArr[i2] = (byte) cCharAt;
            i3++;
            i2++;
        }
        c8378.f23198 = i2;
        int i122 = this.f23215;
        this.f23215 = i122 + 1;
        m13934(new C8373(i122, 1, str, iHashCode));
        return i122;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C8373 m13927(int i, String str, String str2, String str3) {
        C8378 c8378;
        int i2;
        int iHashCode = ((str3.hashCode() * str2.hashCode() * str.hashCode()) + i) & Integer.MAX_VALUE;
        for (C8373 c8373M13933 = m13933(iHashCode); c8373M13933 != null; c8373M13933 = (C8373) c8373M13933.f23135) {
            if (c8373M13933.f23131 == i && c8373M13933.f23133 == iHashCode && c8373M13933.f23130.equals(str) && c8373M13933.f23129.equals(str2) && c8373M13933.f23128.equals(str3)) {
                return c8373M13933;
            }
        }
        int i3 = m13925(7, str).f23132;
        int iHashCode2 = Integer.MAX_VALUE & ((str3.hashCode() * str2.hashCode()) + 12);
        C8373 c8373M139332 = m13933(iHashCode2);
        while (true) {
            c8378 = this.f23214;
            if (c8373M139332 == null) {
                c8378.m13916(12, m13926(str2), m13926(str3));
                int i4 = this.f23215;
                this.f23215 = i4 + 1;
                m13934(new C8373(i4, iHashCode2, str2, str3));
                i2 = i4;
                break;
            }
            if (c8373M139332.f23131 == 12 && c8373M139332.f23133 == iHashCode2 && c8373M139332.f23129.equals(str2) && c8373M139332.f23128.equals(str3)) {
                i2 = c8373M139332.f23132;
                break;
            }
            c8373M139332 = (C8373) c8373M139332.f23135;
        }
        c8378.m13916(i, i3, i2);
        int i5 = this.f23215;
        this.f23215 = i5 + 1;
        C8373 c8373 = new C8373(i5, i, str, str2, str3, 0L, iHashCode, 0);
        m13934(c8373);
        return c8373;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8373 m13928(int i, long j) {
        int i2 = (int) j;
        int i3 = (int) (j >>> 32);
        int i4 = (i + i2 + i3) & Integer.MAX_VALUE;
        for (C8373 c8373M13933 = m13933(i4); c8373M13933 != null; c8373M13933 = (C8373) c8373M13933.f23135) {
            if (c8373M13933.f23131 == i && c8373M13933.f23133 == i4 && c8373M13933.f23127 == j) {
                return c8373M13933;
            }
        }
        int i5 = this.f23215;
        C8378 c8378 = this.f23214;
        c8378.m13915(i);
        int i6 = c8378.f23198;
        int i7 = i6 + 8;
        if (i7 > c8378.f23199.length) {
            c8378.m13919(8);
        }
        byte[] bArr = c8378.f23199;
        bArr[i6] = (byte) (i3 >>> 24);
        bArr[i6 + 1] = (byte) (i3 >>> 16);
        bArr[i6 + 2] = (byte) (i3 >>> 8);
        bArr[i6 + 3] = (byte) i3;
        bArr[i6 + 4] = (byte) (i2 >>> 24);
        bArr[i6 + 5] = (byte) (i2 >>> 16);
        bArr[i6 + 6] = (byte) (i2 >>> 8);
        bArr[i6 + 7] = (byte) i2;
        c8378.f23198 = i7;
        this.f23215 += 2;
        C8373 c8373 = new C8373(i5, i, j, i4);
        m13934(c8373);
        return c8373;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8373 m13929(int i, int i2) {
        int i3 = (i + i2) & Integer.MAX_VALUE;
        for (C8373 c8373M13933 = m13933(i3); c8373M13933 != null; c8373M13933 = (C8373) c8373M13933.f23135) {
            if (c8373M13933.f23131 == i && c8373M13933.f23133 == i3 && c8373M13933.f23127 == i2) {
                return c8373M13933;
            }
        }
        C8378 c8378 = this.f23214;
        c8378.m13915(i);
        c8378.m13921(i2);
        int i4 = this.f23215;
        this.f23215 = i4 + 1;
        C8373 c8373 = new C8373(i4, i, i2, i3);
        m13934(c8373);
        return c8373;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8373 m13930(Object obj) {
        if (obj instanceof Integer) {
            return m13929(3, ((Integer) obj).intValue());
        }
        if (obj instanceof Byte) {
            return m13929(3, ((Byte) obj).intValue());
        }
        if (obj instanceof Character) {
            return m13929(3, ((Character) obj).charValue());
        }
        if (obj instanceof Short) {
            return m13929(3, ((Short) obj).intValue());
        }
        if (obj instanceof Boolean) {
            return m13929(3, ((Boolean) obj).booleanValue() ? 1 : 0);
        }
        if (obj instanceof Float) {
            return m13929(4, Float.floatToRawIntBits(((Float) obj).floatValue()));
        }
        if (obj instanceof Long) {
            return m13928(5, ((Long) obj).longValue());
        }
        if (obj instanceof Double) {
            return m13928(6, Double.doubleToRawLongBits(((Double) obj).doubleValue()));
        }
        if (obj instanceof String) {
            return m13925(8, (String) obj);
        }
        if (!(obj instanceof C8379)) {
            C5880.m11230(AbstractC0053.m153(obj, "value "));
            return null;
        }
        C8379 c8379 = (C8379) obj;
        int i = c8379.f23213;
        if (i == 12) {
            i = 10;
        }
        return i == 10 ? m13925(7, c8379.f23212.substring(c8379.f23211, c8379.f23210)) : i == 11 ? m13925(16, c8379.m13924()) : m13925(7, c8379.m13924());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final int m13931(C8373 c8373) {
        if (this.f23220 == null) {
            this.f23220 = new C8373[16];
        }
        int i = this.f23221;
        C8373[] c8373Arr = this.f23220;
        if (i == c8373Arr.length) {
            C8373[] c8373Arr2 = new C8373[c8373Arr.length * 2];
            System.arraycopy(c8373Arr, 0, c8373Arr2, 0, c8373Arr.length);
            this.f23220 = c8373Arr2;
        }
        C8373[] c8373Arr3 = this.f23220;
        int i2 = this.f23221;
        this.f23221 = i2 + 1;
        c8373Arr3[i2] = c8373;
        m13934(c8373);
        return c8373.f23132;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final int m13932(String str) {
        int iHashCode = (str.hashCode() + 128) & Integer.MAX_VALUE;
        for (C8373 c8373M13933 = m13933(iHashCode); c8373M13933 != null; c8373M13933 = (C8373) c8373M13933.f23135) {
            if (c8373M13933.f23131 == 128 && c8373M13933.f23133 == iHashCode && c8373M13933.f23128.equals(str)) {
                return c8373M13933.f23132;
            }
        }
        return m13931(new C8373(this.f23221, 128, str, iHashCode));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C8373 m13933(int i) {
        C8373[] c8373Arr = this.f23216;
        return c8373Arr[i % c8373Arr.length];
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m13934(C8373 c8373) {
        int i = this.f23217;
        C8373[] c8373Arr = this.f23216;
        if (i > (c8373Arr.length * 3) / 4) {
            int length = c8373Arr.length;
            int i2 = (length * 2) + 1;
            C8373[] c8373Arr2 = new C8373[i2];
            for (int i3 = length - 1; i3 >= 0; i3--) {
                C8373 c83732 = this.f23216[i3];
                while (c83732 != null) {
                    int i4 = c83732.f23133 % i2;
                    C8373 c83733 = (C8373) c83732.f23135;
                    c83732.f23135 = c8373Arr2[i4];
                    c8373Arr2[i4] = c83732;
                    c83732 = c83733;
                }
            }
            this.f23216 = c8373Arr2;
        }
        this.f23217++;
        int i5 = c8373.f23133;
        C8373[] c8373Arr3 = this.f23216;
        int length2 = i5 % c8373Arr3.length;
        c8373.f23135 = c8373Arr3[length2];
        c8373Arr3[length2] = c8373;
    }
}
