package p123;

import androidx.compose.runtime.AbstractC1392;
import com.alibaba.fastjson2.AbstractC2904;
import java.util.Arrays;
import kotlin.collections.AbstractC4346;
import kotlin.jvm.internal.AbstractC4394;
import p000.AbstractC6084;
import p048.C6508;
import p115.C7332;
import p115.C7333;

/* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7403 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C7403 f20080 = new C7403(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public Object[] f20081;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7332 f20082;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f20083;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public int f20084;

    public C7403(int i, int i2, Object[] objArr, C7332 c7332) {
        this.f20084 = i;
        this.f20083 = i2;
        this.f20082 = c7332;
        this.f20081 = objArr;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static C7403 m12547(int i, Object obj, Object obj2, int i2, Object obj3, Object obj4, int i3, C7332 c7332) {
        if (i3 > 30) {
            return new C7403(0, 0, new Object[]{obj, obj2, obj3, obj4}, c7332);
        }
        int iM6243 = AbstractC2904.m6243(i, i3);
        int iM62432 = AbstractC2904.m6243(i2, i3);
        if (iM6243 != iM62432) {
            return new C7403((1 << iM6243) | (1 << iM62432), 0, iM6243 < iM62432 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, c7332);
        }
        return new C7403(0, 1 << iM6243, new Object[]{m12547(i, obj, obj2, i2, obj3, obj4, i3 + 5, c7332)}, c7332);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final int m12548(int i) {
        return Integer.bitCount(this.f20084 & (i - 1)) * 2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean m12549(C7403 c7403) {
        if (this == c7403) {
            return true;
        }
        if (this.f20083 == c7403.f20083 && this.f20084 == c7403.f20084) {
            int length = this.f20081.length;
            for (int i = 0; i < length; i++) {
                if (this.f20081[i] == c7403.f20081[i]) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final boolean m12550(Object obj, int i, int i2) {
        int iM6243 = 1 << AbstractC2904.m6243(i, i2);
        if (m12566(iM6243)) {
            return AbstractC4394.m8917(obj, this.f20081[m12548(iM6243)]);
        }
        if (!m12570(iM6243)) {
            return false;
        }
        C7403 c7403M12555 = m12555(m12554(iM6243));
        return i2 == 30 ? c7403M12555.m12551(obj) : c7403M12555.m12550(obj, i, i2 + 5);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean m12551(Object obj) {
        C6508 c6508M11427 = AbstractC6084.m11427(AbstractC6084.m11422(0, this.f20081.length), 2);
        int i = c6508M11427.f17821;
        int i2 = c6508M11427.f17819;
        int i3 = c6508M11427.f17820;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (!AbstractC4394.m8917(obj, this.f20081[i])) {
                if (i != i2) {
                    i += i3;
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int m12552() {
        if (this.f20083 == 0) {
            return this.f20081.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f20084);
        int length = this.f20081.length;
        for (int i = iBitCount * 2; i < length; i++) {
            iBitCount += m12555(i).m12552();
        }
        return iBitCount;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object[] m12553(int i, int i2, int i3, Object obj, Object obj2, int i4, C7332 c7332) {
        Object obj3 = this.f20081[i];
        C7403 c7403M12547 = m12547(obj3 != null ? obj3.hashCode() : 0, obj3, m12557(i), i3, obj, obj2, i4 + 5, c7332);
        int iM12554 = m12554(i2);
        int i5 = iM12554 + 1;
        Object[] objArr = this.f20081;
        Object[] objArr2 = new Object[objArr.length - 1];
        AbstractC4346.m8837(0, i, objArr, 6, objArr2);
        AbstractC4346.m8839(i, i + 2, objArr, i5, objArr2);
        objArr2[iM12554 - 1] = c7403M12547;
        AbstractC4346.m8839(iM12554, i5, objArr, objArr.length, objArr2);
        return objArr2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final int m12554(int i) {
        return (this.f20081.length - 1) - Integer.bitCount(this.f20083 & (i - 1));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C7403 m12555(int i) {
        Object obj = this.f20081[i];
        obj.getClass();
        return (C7403) obj;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final C7403 m12556(int i, int i2, C7403 c7403) {
        Object[] objArr = c7403.f20081;
        if (objArr.length != 2 || c7403.f20083 != 0) {
            Object[] objArr2 = this.f20081;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            objArrCopyOf[i] = c7403;
            return new C7403(this.f20084, this.f20083, objArrCopyOf, null);
        }
        if (this.f20081.length == 1) {
            c7403.f20084 = this.f20083;
            return c7403;
        }
        int iM12548 = m12548(i2);
        Object[] objArr3 = this.f20081;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        AbstractC4346.m8839(i + 2, i + 1, objArrCopyOf2, objArr3.length, objArrCopyOf2);
        AbstractC4346.m8839(iM12548 + 2, iM12548, objArrCopyOf2, i, objArrCopyOf2);
        objArrCopyOf2[iM12548] = obj;
        objArrCopyOf2[iM12548 + 1] = obj2;
        return new C7403(this.f20084 ^ i2, this.f20083 ^ i2, objArrCopyOf2, null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final Object m12557(int i) {
        return this.f20081[i + 1];
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c5, code lost:
    
        if (r14 != null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ce, code lost:
    
        if (r14 == null) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00d1, code lost:
    
        r14.f315 = m12556(r7, r2, (p123.C7403) r14.f315);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00db, code lost:
    
        return r14;
     */
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.appcompat.app.C0107 m12558(int r14, int r15, java.lang.Object r16, java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p123.C7403.m12558(int, int, java.lang.Object, java.lang.Object):androidx.appcompat.app.飘花落叶言子楪苏哲兰世");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final C7403 m12559(Object obj, int i, int i2) {
        C7403 c7403M12559;
        int iM6243 = 1 << AbstractC2904.m6243(i, i2);
        if (m12566(iM6243)) {
            int iM12548 = m12548(iM6243);
            if (!AbstractC4394.m8917(obj, this.f20081[iM12548])) {
                return this;
            }
            Object[] objArr = this.f20081;
            if (objArr.length != 2) {
                return new C7403(this.f20084 ^ iM6243, this.f20083, AbstractC2904.m6255(iM12548, objArr), null);
            }
        } else {
            if (!m12570(iM6243)) {
                return this;
            }
            int iM12554 = m12554(iM6243);
            C7403 c7403M12555 = m12555(iM12554);
            if (i2 == 30) {
                C6508 c6508M11427 = AbstractC6084.m11427(AbstractC6084.m11422(0, c7403M12555.f20081.length), 2);
                int i3 = c6508M11427.f17821;
                int i4 = c6508M11427.f17819;
                int i5 = c6508M11427.f17820;
                if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
                    c7403M12559 = c7403M12555;
                    break;
                }
                while (!AbstractC4394.m8917(obj, c7403M12555.f20081[i3])) {
                    if (i3 == i4) {
                        c7403M12559 = c7403M12555;
                        break;
                    }
                    i3 += i5;
                }
                Object[] objArr2 = c7403M12555.f20081;
                c7403M12559 = objArr2.length == 2 ? null : new C7403(0, 0, AbstractC2904.m6255(i3, objArr2), null);
            } else {
                c7403M12559 = c7403M12555.m12559(obj, i, i2 + 5);
            }
            if (c7403M12559 != null) {
                return c7403M12555 != c7403M12559 ? m12556(iM12554, iM6243, c7403M12559) : this;
            }
            Object[] objArr3 = this.f20081;
            if (objArr3.length != 1) {
                return new C7403(this.f20084, this.f20083 ^ iM6243, AbstractC2904.m6254(iM12554, objArr3), null);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final C7403 m12560(int i, Object obj, int i2, C7395 c7395) {
        C7403 c7403M12560;
        int iM6243 = 1 << AbstractC2904.m6243(i, i2);
        if (m12566(iM6243)) {
            int iM12548 = m12548(iM6243);
            if (AbstractC4394.m8917(obj, this.f20081[iM12548])) {
                return m12565(iM12548, iM6243, c7395);
            }
        } else if (m12570(iM6243)) {
            int iM12554 = m12554(iM6243);
            C7403 c7403M12555 = m12555(iM12554);
            if (i2 == 30) {
                C6508 c6508M11427 = AbstractC6084.m11427(AbstractC6084.m11422(0, c7403M12555.f20081.length), 2);
                int i3 = c6508M11427.f17821;
                int i4 = c6508M11427.f17819;
                int i5 = c6508M11427.f17820;
                if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
                    c7403M12560 = c7403M12555;
                    break;
                }
                while (!AbstractC4394.m8917(obj, c7403M12555.f20081[i3])) {
                    if (i3 == i4) {
                        c7403M12560 = c7403M12555;
                        break;
                    }
                    i3 += i5;
                }
                c7403M12560 = c7403M12555.m12568(i3, c7395);
            } else {
                c7403M12560 = c7403M12555.m12560(i, obj, i2 + 5, c7395);
            }
            return m12562(c7403M12555, c7403M12560, iM12554, iM6243, c7395.f20066);
        }
        return this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final C7403 m12561(C7403 c7403, int i, C7333 c7333, C7395 c7395) {
        Object[] objArr;
        C7403 c7403M12547;
        if (this == c7403) {
            c7333.f19553 += m12552();
            return this;
        }
        int i2 = 0;
        if (i > 30) {
            C7332 c7332 = c7395.f20066;
            int i3 = c7403.f20083;
            Object[] objArr2 = this.f20081;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + c7403.f20081.length);
            int length = this.f20081.length;
            C6508 c6508M11427 = AbstractC6084.m11427(AbstractC6084.m11422(0, c7403.f20081.length), 2);
            int i4 = c6508M11427.f17821;
            int i5 = c6508M11427.f17819;
            int i6 = c6508M11427.f17820;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (m12551(c7403.f20081[i4])) {
                        c7333.f19553++;
                    } else {
                        Object[] objArr3 = c7403.f20081;
                        objArrCopyOf[length] = objArr3[i4];
                        objArrCopyOf[length + 1] = objArr3[i4 + 1];
                        length += 2;
                    }
                    if (i4 == i5) {
                        break;
                    }
                    i4 += i6;
                }
            }
            if (length != this.f20081.length) {
                return length == c7403.f20081.length ? c7403 : length == objArrCopyOf.length ? new C7403(0, 0, objArrCopyOf, c7332) : new C7403(0, 0, Arrays.copyOf(objArrCopyOf, length), c7332);
            }
        } else {
            int i7 = this.f20083 | c7403.f20083;
            int i8 = this.f20084;
            int i9 = c7403.f20084;
            int i10 = (i8 ^ i9) & (~i7);
            int i11 = i8 & i9;
            int i12 = i10;
            while (i11 != 0) {
                int iLowestOneBit = Integer.lowestOneBit(i11);
                if (AbstractC4394.m8917(this.f20081[m12548(iLowestOneBit)], c7403.f20081[c7403.m12548(iLowestOneBit)])) {
                    i12 |= iLowestOneBit;
                } else {
                    i7 |= iLowestOneBit;
                }
                i11 ^= iLowestOneBit;
            }
            if ((i7 & i12) != 0) {
                AbstractC1392.m2527("Check failed.");
            }
            C7403 c74032 = (AbstractC4394.m8917(this.f20082, c7395.f20066) && this.f20084 == i12 && this.f20083 == i7) ? this : new C7403(i12, i7, new Object[Integer.bitCount(i7) + (Integer.bitCount(i12) * 2)], null);
            int i13 = i7;
            int i14 = 0;
            while (i13 != 0) {
                int iLowestOneBit2 = Integer.lowestOneBit(i13);
                Object[] objArr4 = c74032.f20081;
                int length2 = (objArr4.length - 1) - i14;
                if (m12570(iLowestOneBit2)) {
                    c7403M12547 = m12555(m12554(iLowestOneBit2));
                    if (c7403.m12570(iLowestOneBit2)) {
                        c7403M12547 = c7403M12547.m12561(c7403.m12555(c7403.m12554(iLowestOneBit2)), i + 5, c7333, c7395);
                        objArr = objArr4;
                    } else if (c7403.m12566(iLowestOneBit2)) {
                        int iM12548 = c7403.m12548(iLowestOneBit2);
                        Object obj = c7403.f20081[iM12548];
                        Object objM12557 = c7403.m12557(iM12548);
                        int i15 = c7395.f20065;
                        objArr = objArr4;
                        c7403M12547 = c7403M12547.m12569(obj != null ? obj.hashCode() : i2, obj, objM12557, i + 5, c7395);
                        if (c7395.f20065 == i15) {
                            c7333.f19553++;
                        }
                    } else {
                        objArr = objArr4;
                    }
                } else {
                    objArr = objArr4;
                    if (c7403.m12570(iLowestOneBit2)) {
                        C7403 c7403M12555 = c7403.m12555(c7403.m12554(iLowestOneBit2));
                        if (m12566(iLowestOneBit2)) {
                            int iM125482 = m12548(iLowestOneBit2);
                            Object obj2 = this.f20081[iM125482];
                            int i16 = i + 5;
                            if (c7403M12555.m12550(obj2, obj2 != null ? obj2.hashCode() : 0, i16)) {
                                c7333.f19553++;
                                c7403M12547 = c7403M12555;
                            } else {
                                c7403M12547 = c7403M12555.m12569(obj2 != null ? obj2.hashCode() : 0, obj2, m12557(iM125482), i16, c7395);
                            }
                        } else {
                            c7403M12547 = c7403M12555;
                        }
                    } else {
                        int iM125483 = m12548(iLowestOneBit2);
                        Object obj3 = this.f20081[iM125483];
                        Object objM125572 = m12557(iM125483);
                        int iM125484 = c7403.m12548(iLowestOneBit2);
                        Object obj4 = c7403.f20081[iM125484];
                        c7403M12547 = m12547(obj3 != null ? obj3.hashCode() : 0, obj3, objM125572, obj4 != null ? obj4.hashCode() : 0, obj4, c7403.m12557(iM125484), i + 5, c7395.f20066);
                    }
                }
                objArr[length2] = c7403M12547;
                i14++;
                i13 ^= iLowestOneBit2;
                i2 = 0;
            }
            int i17 = 0;
            while (i12 != 0) {
                int iLowestOneBit3 = Integer.lowestOneBit(i12);
                int i18 = i17 * 2;
                if (c7403.m12566(iLowestOneBit3)) {
                    int iM125485 = c7403.m12548(iLowestOneBit3);
                    Object[] objArr5 = c74032.f20081;
                    objArr5[i18] = c7403.f20081[iM125485];
                    objArr5[i18 + 1] = c7403.m12557(iM125485);
                    if (m12566(iLowestOneBit3)) {
                        c7333.f19553++;
                    }
                } else {
                    int iM125486 = m12548(iLowestOneBit3);
                    Object[] objArr6 = c74032.f20081;
                    objArr6[i18] = this.f20081[iM125486];
                    objArr6[i18 + 1] = m12557(iM125486);
                }
                i17++;
                i12 ^= iLowestOneBit3;
            }
            if (!m12549(c74032)) {
                return c7403.m12549(c74032) ? c7403 : c74032;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C7403 m12562(C7403 c7403, C7403 c74032, int i, int i2, C7332 c7332) {
        C7332 c73322 = this.f20082;
        if (c74032 != null) {
            return (c73322 == c7332 || c7403 != c74032) ? m12563(i, c74032, c7332) : this;
        }
        Object[] objArr = this.f20081;
        if (objArr.length == 1) {
            return null;
        }
        if (c73322 != c7332) {
            return new C7403(this.f20084, this.f20083 ^ i2, AbstractC2904.m6254(i, objArr), c7332);
        }
        this.f20081 = AbstractC2904.m6254(i, objArr);
        this.f20083 ^= i2;
        return this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C7403 m12563(int i, C7403 c7403, C7332 c7332) {
        Object[] objArr = this.f20081;
        if (objArr.length == 1 && c7403.f20081.length == 2 && c7403.f20083 == 0) {
            c7403.f20084 = this.f20083;
            return c7403;
        }
        if (this.f20082 == c7332) {
            objArr[i] = c7403;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        objArrCopyOf[i] = c7403;
        return new C7403(this.f20084, this.f20083, objArrCopyOf, c7332);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final C7403 m12564(int i, Object obj, Object obj2, int i2, C7395 c7395) {
        C7395 c73952;
        C7403 c7403M12564;
        int iM6243 = 1 << AbstractC2904.m6243(i, i2);
        if (m12566(iM6243)) {
            int iM12548 = m12548(iM6243);
            return (AbstractC4394.m8917(obj, this.f20081[iM12548]) && AbstractC4394.m8917(obj2, m12557(iM12548))) ? m12565(iM12548, iM6243, c7395) : this;
        }
        if (!m12570(iM6243)) {
            return this;
        }
        int iM12554 = m12554(iM6243);
        C7403 c7403M12555 = m12555(iM12554);
        if (i2 == 30) {
            C6508 c6508M11427 = AbstractC6084.m11427(AbstractC6084.m11422(0, c7403M12555.f20081.length), 2);
            int i3 = c6508M11427.f17821;
            int i4 = c6508M11427.f17819;
            int i5 = c6508M11427.f17820;
            if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
                c7403M12564 = c7403M12555;
                c73952 = c7395;
            } else {
                while (true) {
                    if (!AbstractC4394.m8917(obj, c7403M12555.f20081[i3]) || !AbstractC4394.m8917(obj2, c7403M12555.m12557(i3))) {
                        if (i3 == i4) {
                            break;
                        }
                        i3 += i5;
                    } else {
                        c7403M12564 = c7403M12555.m12568(i3, c7395);
                        break;
                    }
                }
                c7403M12564 = c7403M12555;
                c73952 = c7395;
            }
        } else {
            c73952 = c7395;
            c7403M12564 = c7403M12555.m12564(i, obj, obj2, i2 + 5, c73952);
        }
        return m12562(c7403M12555, c7403M12564, iM12554, iM6243, c73952.f20066);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C7403 m12565(int i, int i2, C7395 c7395) {
        c7395.m12543(c7395.f20065 - 1);
        c7395.f20064 = m12557(i);
        Object[] objArr = this.f20081;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f20082 != c7395.f20066) {
            return new C7403(i2 ^ this.f20084, this.f20083, AbstractC2904.m6255(i, objArr), c7395.f20066);
        }
        this.f20081 = AbstractC2904.m6255(i, objArr);
        this.f20084 ^= i2;
        return this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final boolean m12566(int i) {
        return (this.f20084 & i) != 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final Object m12567(Object obj, int i, int i2) {
        int iM6243 = 1 << AbstractC2904.m6243(i, i2);
        if (m12566(iM6243)) {
            int iM12548 = m12548(iM6243);
            if (AbstractC4394.m8917(obj, this.f20081[iM12548])) {
                return m12557(iM12548);
            }
            return null;
        }
        if (!m12570(iM6243)) {
            return null;
        }
        C7403 c7403M12555 = m12555(m12554(iM6243));
        if (i2 != 30) {
            return c7403M12555.m12567(obj, i, i2 + 5);
        }
        C6508 c6508M11427 = AbstractC6084.m11427(AbstractC6084.m11422(0, c7403M12555.f20081.length), 2);
        int i3 = c6508M11427.f17821;
        int i4 = c6508M11427.f17819;
        int i5 = c6508M11427.f17820;
        if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
            return null;
        }
        while (!AbstractC4394.m8917(obj, c7403M12555.f20081[i3])) {
            if (i3 == i4) {
                return null;
            }
            i3 += i5;
        }
        return c7403M12555.m12557(i3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final C7403 m12568(int i, C7395 c7395) {
        c7395.m12543(c7395.f20065 - 1);
        c7395.f20064 = m12557(i);
        Object[] objArr = this.f20081;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f20082 != c7395.f20066) {
            return new C7403(0, 0, AbstractC2904.m6255(i, objArr), c7395.f20066);
        }
        this.f20081 = AbstractC2904.m6255(i, objArr);
        return this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final C7403 m12569(int i, Object obj, Object obj2, int i2, C7395 c7395) {
        C7395 c73952;
        C7403 c7403M12569;
        int iM6243 = 1 << AbstractC2904.m6243(i, i2);
        boolean zM12566 = m12566(iM6243);
        C7332 c7332 = this.f20082;
        if (zM12566) {
            int iM12548 = m12548(iM6243);
            if (!AbstractC4394.m8917(obj, this.f20081[iM12548])) {
                c7395.m12543(c7395.f20065 + 1);
                C7332 c73322 = c7395.f20066;
                if (c7332 != c73322) {
                    return new C7403(this.f20084 ^ iM6243, this.f20083 | iM6243, m12553(iM12548, iM6243, i, obj, obj2, i2, c73322), c73322);
                }
                this.f20081 = m12553(iM12548, iM6243, i, obj, obj2, i2, c73322);
                this.f20084 ^= iM6243;
                this.f20083 |= iM6243;
                return this;
            }
            c7395.f20064 = m12557(iM12548);
            if (m12557(iM12548) == obj2) {
                return this;
            }
            if (c7332 == c7395.f20066) {
                this.f20081[iM12548 + 1] = obj2;
                return this;
            }
            c7395.f20063++;
            Object[] objArr = this.f20081;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            objArrCopyOf[iM12548 + 1] = obj2;
            return new C7403(this.f20084, this.f20083, objArrCopyOf, c7395.f20066);
        }
        if (!m12570(iM6243)) {
            c7395.m12543(c7395.f20065 + 1);
            C7332 c73323 = c7395.f20066;
            int iM125482 = m12548(iM6243);
            Object[] objArr2 = this.f20081;
            if (c7332 != c73323) {
                return new C7403(this.f20084 | iM6243, this.f20083, AbstractC2904.m6256(objArr2, iM125482, obj, obj2), c73323);
            }
            this.f20081 = AbstractC2904.m6256(objArr2, iM125482, obj, obj2);
            this.f20084 |= iM6243;
            return this;
        }
        int iM12554 = m12554(iM6243);
        C7403 c7403M12555 = m12555(iM12554);
        if (i2 == 30) {
            C6508 c6508M11427 = AbstractC6084.m11427(AbstractC6084.m11422(0, c7403M12555.f20081.length), 2);
            int i3 = c6508M11427.f17821;
            int i4 = c6508M11427.f17819;
            int i5 = c6508M11427.f17820;
            if ((i5 <= 0 || i3 > i4) && (i5 >= 0 || i4 > i3)) {
                c7395.m12543(c7395.f20065 + 1);
                c7403M12569 = new C7403(0, 0, AbstractC2904.m6256(c7403M12555.f20081, 0, obj, obj2), c7395.f20066);
                c73952 = c7395;
            } else {
                while (!AbstractC4394.m8917(obj, c7403M12555.f20081[i3])) {
                    if (i3 == i4) {
                        c7395.m12543(c7395.f20065 + 1);
                        c7403M12569 = new C7403(0, 0, AbstractC2904.m6256(c7403M12555.f20081, 0, obj, obj2), c7395.f20066);
                        break;
                    }
                    i3 += i5;
                }
                c7395.f20064 = c7403M12555.m12557(i3);
                if (c7403M12555.f20082 == c7395.f20066) {
                    c7403M12555.f20081[i3 + 1] = obj2;
                    c7403M12569 = c7403M12555;
                } else {
                    c7395.f20063++;
                    Object[] objArr3 = c7403M12555.f20081;
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length);
                    objArrCopyOf2[i3 + 1] = obj2;
                    c7403M12569 = new C7403(0, 0, objArrCopyOf2, c7395.f20066);
                }
                c73952 = c7395;
            }
        } else {
            c73952 = c7395;
            c7403M12569 = c7403M12555.m12569(i, obj, obj2, i2 + 5, c73952);
        }
        return c7403M12555 == c7403M12569 ? this : m12563(iM12554, c7403M12569, c73952.f20066);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final boolean m12570(int i) {
        return (this.f20083 & i) != 0;
    }
}
