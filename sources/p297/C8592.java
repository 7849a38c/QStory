package p297;

import com.android.dx.io.Opcodes;
import lin.xposed.hook.javaplugin.C5553;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.pool.TypePool;
import p230.C8048;
import p283.C8373;
import p283.C8376;
import p283.C8378;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪子苏兰世哲.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8592 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final int f23936;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final String f23937;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f23938;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f23939;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8599 f23940;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public C8592 f23941;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public int f23942;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public C8594 f23943;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final C8594 f23944;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public int[] f23945;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public boolean f23946;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public C8594 f23947;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public int[] f23948;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public int f23949;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final String f23950;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public int f23951;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public C8378 f23952;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public int f23953;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final C8378 f23954;

    public C8592(C8599 c8599, String str, String str2, int i) {
        this.f23940 = c8599;
        this.f23939 = MethodDescription.CONSTRUCTOR_INTERNAL_NAME.equals(str) ? 262145 : 1;
        this.f23938 = c8599.m14207(str);
        this.f23937 = str;
        this.f23936 = c8599.m14207(str2);
        this.f23950 = str2;
        this.f23954 = new C8378(i);
        this.f23953 = C8598.m14199(str2) >> 2;
        C8594 c8594 = new C8594();
        this.f23944 = c8594;
        m14137(c8594);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public final void m14132(long j) {
        C8378 c8378 = this.f23954;
        this.f23942 = c8378.f23198;
        int i = (int) j;
        int i2 = (int) (j >>> 32);
        int i3 = (i + 5 + i2) & Integer.MAX_VALUE;
        C8599 c8599 = this.f23940;
        C8373[] c8373Arr = c8599.f24062;
        C8373 c8373 = c8373Arr[i3 % c8373Arr.length];
        while (true) {
            if (c8373 == null) {
                int i4 = c8599.f24061;
                C8378 c83782 = c8599.f24060;
                c83782.m13915(5);
                int i5 = c83782.f23198;
                int i6 = i5 + 8;
                if (i6 > c83782.f23199.length) {
                    c83782.m13919(8);
                }
                byte[] bArr = c83782.f23199;
                bArr[i5] = (byte) (i2 >>> 24);
                bArr[i5 + 1] = (byte) (i2 >>> 16);
                bArr[i5 + 2] = (byte) (i2 >>> 8);
                bArr[i5 + 3] = (byte) i2;
                bArr[i5 + 4] = (byte) (i >>> 24);
                bArr[i5 + 5] = (byte) (i >>> 16);
                bArr[i5 + 6] = (byte) (i >>> 8);
                bArr[i5 + 7] = (byte) i;
                c83782.f23198 = i6;
                c8599.f24061 += 2;
                C8373 c83732 = new C8373(i4, 5, null, null, null, j, i3, 1);
                c8599.m14203(c83732);
                c8373 = c83732;
            } else if (c8373.f23131 == 5 && c8373.f23133 == i3 && c8373.f23127 == j) {
                break;
            } else {
                c8373 = (C8373) c8373.f23135;
            }
        }
        c8378.m13917(20, c8373.f23132);
        C8594 c8594 = this.f23947;
        if (c8594 != null) {
            c8594.f23962.m13896(18, 0, c8373, c8599);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    public final void m14133(Class cls) {
        String strM14197 = AbstractC8596.m14197(cls);
        C8598 c8598M14198 = C8598.m14198(0, strM14197.length(), strM14197);
        C8378 c8378 = this.f23954;
        this.f23942 = c8378.f23198;
        int i = c8598M14198.f24059;
        if (i == 12) {
            i = 10;
        }
        C8599 c8599 = this.f23940;
        C8373 c8373M14206 = i == 10 ? c8599.m14206(7, c8598M14198.f24058.substring(c8598M14198.f24057, c8598M14198.f24056)) : c8599.m14206(7, c8598M14198.m14201());
        int i2 = c8373M14206.f23132;
        if (i2 >= 256) {
            c8378.m13917(19, i2);
        } else {
            c8378.m13918(18, i2);
        }
        C8594 c8594 = this.f23947;
        if (c8594 != null) {
            c8594.f23962.m13896(18, 0, c8373M14206, c8599);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public final void m14134(int i, C8594 c8594) {
        boolean z;
        C8378 c8378 = this.f23954;
        int i2 = c8378.f23198;
        this.f23942 = i2;
        int i3 = i >= 200 ? i - 33 : i;
        if ((c8594.f23966 & 4) == 0 || c8594.f23965 - i2 >= -32768) {
            if (i3 != i) {
                c8378.m13915(i);
                c8594.m14188(c8378, c8378.f23198 - 1, true);
            } else {
                c8378.m13915(i3);
                c8594.m14188(c8378, c8378.f23198 - 1, false);
            }
            z = false;
        } else {
            if (i3 == 167) {
                c8378.m13915(200);
            } else if (i3 == 168) {
                c8378.m13915(201);
            } else {
                c8378.m13915(i3 >= 198 ? i3 ^ 1 : ((i3 + 1) ^ 1) - 1);
                c8378.m13920(8);
                c8378.m13915(Opcodes.REM_INT_LIT8);
                this.f23946 = true;
                z = true;
                c8594.m14188(c8378, c8378.f23198 - 1, true);
            }
            z = false;
            c8594.m14188(c8378, c8378.f23198 - 1, true);
        }
        C8594 c85942 = this.f23947;
        if (c85942 != null) {
            c85942.f23962.m13896(i3, 0, null, null);
            C8376 c8376 = c8594.f23962;
            C8594 c85943 = c8376 == null ? c8594 : (C8594) c8376.f23184;
            c85943.f23966 = (short) (c85943.f23966 | 2);
            C8594 c85944 = this.f23947;
            c85944.f23968 = new C8048(c8594, c85944.f23968);
            C8594 c85945 = i3 != 167 ? new C8594() : null;
            if (c85945 != null) {
                if (z) {
                    c85945.f23966 = (short) (c85945.f23966 | 2);
                }
                m14137(c85945);
            }
            if (i3 == 167) {
                m14174();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public final void m14135(int i) {
        C8378 c8378 = this.f23954;
        this.f23942 = c8378.f23198;
        c8378.m13915(i);
        C8594 c8594 = this.f23947;
        if (c8594 != null) {
            c8594.f23962.m13896(i, 0, null, null);
            if ((i < 172 || i > 177) && i != 191) {
                return;
            }
            m14174();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public final void m14136(int i) {
        C8378 c8378 = this.f23954;
        this.f23942 = c8378.f23198;
        int i2 = (i + 3) & Integer.MAX_VALUE;
        C8599 c8599 = this.f23940;
        C8373[] c8373Arr = c8599.f24062;
        C8373 c8373 = c8373Arr[i2 % c8373Arr.length];
        while (true) {
            if (c8373 == null) {
                C8378 c83782 = c8599.f24060;
                c83782.m13915(3);
                c83782.m13921(i);
                int i3 = c8599.f24061;
                c8599.f24061 = i3 + 1;
                C8373 c83732 = new C8373(i3, 3, null, null, null, i, i2, 1);
                c8599.m14203(c83732);
                c8373 = c83732;
                break;
            }
            if (c8373.f23131 == 3 && c8373.f23133 == i2 && c8373.f23127 == i) {
                break;
            } else {
                c8373 = (C8373) c8373.f23135;
            }
        }
        int i4 = c8373.f23132;
        if (i4 >= 256) {
            c8378.m13917(19, i4);
        } else {
            c8378.m13918(18, i4);
        }
        C8594 c8594 = this.f23947;
        if (c8594 != null) {
            c8594.f23962.m13896(18, 0, c8373, c8599);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public final void m14137(C8594 c8594) {
        boolean z = this.f23946;
        C8378 c8378 = this.f23954;
        this.f23946 = z | c8594.m14187(c8378.f23199, c8378.f23198);
        short s = c8594.f23966;
        if ((s & 1) != 0) {
            return;
        }
        C8594 c85942 = this.f23947;
        if (c85942 != null) {
            if (c8594.f23965 == c85942.f23965) {
                c85942.f23966 = (short) (c85942.f23966 | (s & 2));
                c8594.f23962 = c85942.f23962;
                return;
            }
            c85942.f23968 = new C8048(c8594, c85942.f23968);
        }
        C8594 c85943 = this.f23943;
        if (c85943 != null) {
            if (c8594.f23965 == c85943.f23965) {
                c85943.f23966 = (short) ((s & 2) | c85943.f23966);
                c8594.f23962 = c85943.f23962;
                this.f23947 = c85943;
                return;
            }
            c85943.f23961 = c8594;
        }
        this.f23943 = c8594;
        this.f23947 = c8594;
        c8594.f23962 = new C8376(c8594, 1);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public final void m14138(int i, int i2, int i3) {
        int i4 = i2 + 3 + i3;
        int[] iArr = this.f23945;
        if (iArr == null || iArr.length < i4) {
            this.f23945 = new int[i4];
        }
        int[] iArr2 = this.f23945;
        iArr2[0] = i;
        iArr2[1] = i2;
        iArr2[2] = i3;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public final void m14139(int i, int i2) {
        C8378 c8378 = this.f23954;
        this.f23942 = c8378.f23198;
        if (i > 255 || i2 > 127 || i2 < -128) {
            c8378.m13915(196);
            c8378.m13917(132, i);
            c8378.m13920(i2);
        } else {
            c8378.m13915(132);
            c8378.m13918(i, i2);
        }
        C8594 c8594 = this.f23947;
        if (c8594 != null) {
            c8594.f23962.m13896(132, i, null, null);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
    public final void m14140(int i, Class cls) {
        if (cls == Byte.TYPE || cls == Short.TYPE || cls == Integer.TYPE || cls == Character.TYPE || cls == Boolean.TYPE) {
            m14180(54, i);
            return;
        }
        if (cls == Long.TYPE) {
            m14180(55, i);
            return;
        }
        if (cls == Float.TYPE) {
            m14180(56, i);
        } else if (cls == Double.TYPE) {
            m14180(57, i);
        } else {
            m14180(58, i);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public final void m14141() {
        m14135(177);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e1  */
    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m14142() {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p297.C8592.m14142():void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public final void m14143(int i, String str, String str2, String str3) {
        C8378 c8378 = this.f23954;
        this.f23942 = c8378.f23198;
        C8599 c8599 = this.f23940;
        C8373 c8373M14208 = c8599.m14208(9, str, str2, str3);
        c8378.m13917(i, c8373M14208.f23132);
        C8594 c8594 = this.f23947;
        if (c8594 != null) {
            c8594.f23962.m13896(i, 0, c8373M14208, c8599);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public final void m14144(int i, Class cls) {
        if (cls == Byte.TYPE || cls == Short.TYPE || cls == Integer.TYPE || cls == Character.TYPE || cls == Boolean.TYPE) {
            m14180(21, i);
            return;
        }
        if (cls == Long.TYPE) {
            m14180(22, i);
            return;
        }
        if (cls == Float.TYPE) {
            m14180(23, i);
        } else if (cls == Double.TYPE) {
            m14180(24, i);
        } else {
            m14180(25, i);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public final void m14145(int i) {
        m14180(22, i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public final void m14146() {
        m14135(9);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final void m14147() {
        m14135(148);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final void m14148() {
        m14135(127);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final void m14149(int i) {
        m14180(54, i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public final void m14150(String str, String str2, String str3) {
        m14143(181, str, str2, str3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public final void m14151(int i, int i2) {
        while (i < i2) {
            int i3 = this.f23945[i];
            C8378 c8378 = this.f23952;
            int i4 = ((-67108864) & i3) >> 26;
            C8599 c8599 = this.f23940;
            if (i4 == 0) {
                int i5 = i3 & 1048575;
                int i6 = i3 & 62914560;
                if (i6 == 4194304) {
                    c8378.m13915(i5);
                } else if (i6 == 8388608) {
                    c8378.m13915(7);
                    c8378.m13920(c8599.m14206(7, c8599.f24066[i5].f23128).f23132);
                } else if (i6 != 12582912) {
                    C5553.m10812();
                    return;
                } else {
                    c8378.m13915(8);
                    c8378.m13920((int) c8599.f24066[i5].f23127);
                }
            } else {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int i7 = i4 - 1;
                    if (i4 > 0) {
                        sb.append(TypePool.Default.LazyTypeDescription.GenericTypeToken.COMPONENT_TYPE_PATH);
                        i4 = i7;
                    } else {
                        if ((i3 & 62914560) == 8388608) {
                            sb.append('L');
                            sb.append(c8599.f24066[i3 & 1048575].f23128);
                            sb.append(TypePool.Default.LazyTypeDescription.GenericTypeToken.INDEXED_TYPE_DELIMITER);
                        } else {
                            int i8 = i3 & 1048575;
                            if (i8 == 1) {
                                sb.append('I');
                            } else if (i8 == 2) {
                                sb.append('F');
                            } else if (i8 == 3) {
                                sb.append('D');
                            } else if (i8 != 4) {
                                switch (i8) {
                                    case 9:
                                        sb.append('Z');
                                        break;
                                    case 10:
                                        sb.append('B');
                                        break;
                                    case 11:
                                        sb.append('C');
                                        break;
                                    case 12:
                                        sb.append('S');
                                        break;
                                    default:
                                        C5553.m10812();
                                        return;
                                }
                            } else {
                                sb.append('J');
                            }
                        }
                        c8378.m13915(7);
                        c8378.m13920(c8599.m14206(7, sb.toString()).f23132);
                    }
                }
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public final void m14152() {
        m14135(87);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public final void m14153(String str) {
        m14184(187, str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public final void m14154(int i) {
        m14180(55, i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public final void m14155() {
        m14135(129);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m14156(Class cls) {
        if (cls == Long.TYPE) {
            m14135(9);
            m14135(148);
        } else if (cls == Double.TYPE) {
            m14135(14);
            m14135(151);
        } else if (cls == Float.TYPE) {
            m14135(11);
            m14135(149);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m14157(String str) {
        m14184(192, str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m14158(int i) {
        C8378 c8378 = this.f23954;
        this.f23942 = c8378.f23198;
        c8378.m13918(16, i);
        C8594 c8594 = this.f23947;
        if (c8594 != null) {
            c8594.f23962.m13896(16, i, null, null);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m14159(int i) {
        m14180(58, i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m14160() {
        m14135(176);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m14161(int i) {
        m14180(25, i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final void m14162(String str, String str2, String str3) {
        m14183(185, str, str2, str3, true);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final void m14163(int i) {
        m14180(21, i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final void m14164(String str, String str2, String str3) {
        m14183(184, str, str2, str3, true);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final void m14165(String str, String str2, String str3) {
        m14183(182, str, str2, str3, false);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final void m14166(String str, String str2, String str3) {
        m14183(183, str, str2, str3, false);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final void m14167(String str, String str2, String str3) {
        m14183(184, str, str2, str3, false);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final void m14168(C8594 c8594) {
        m14134(166, c8594);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final void m14169(int i) {
        switch (i) {
            case -1:
                m14135(2);
                break;
            case 0:
                m14135(3);
                break;
            case 1:
                m14135(4);
                break;
            case 2:
                m14135(5);
                break;
            case 3:
                m14135(6);
                break;
            case 4:
                m14135(7);
                break;
            case 5:
                m14135(8);
                break;
            default:
                if (i >= -128 && i < 127) {
                    m14158(i);
                } else if (i >= -32768 && i < 32767) {
                    C8378 c8378 = this.f23954;
                    this.f23942 = c8378.f23198;
                    c8378.m13917(17, i);
                    C8594 c8594 = this.f23947;
                    if (c8594 != null) {
                        c8594.f23962.m13896(17, i, null, null);
                    }
                } else {
                    m14136(i);
                }
                break;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final void m14170(C8594 c8594) {
        m14134(199, c8594);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final void m14171(C8594 c8594) {
        m14134(198, c8594);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final void m14172(C8594 c8594) {
        m14134(153, c8594);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final void m14173(C8594 c8594) {
        m14134(154, c8594);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m14174() {
        C8594 c8594 = new C8594();
        c8594.f23962 = new C8376(c8594, 1);
        C8378 c8378 = this.f23954;
        c8594.m14187(c8378.f23199, c8378.f23198);
        this.f23943.f23961 = c8594;
        this.f23943 = c8594;
        this.f23947 = null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m14175() {
        m14135(89);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final void m14176(C8594 c8594) {
        m14134(167, c8594);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m14177() {
        m14135(96);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void m14178(String str, String str2, String str3) {
        m14143(180, str, str2, str3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m14179(String str, String str2, String str3) {
        m14143(178, str, str2, str3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏世楪哲兰, reason: contains not printable characters */
    public final void m14180(int i, int i2) {
        C8378 c8378 = this.f23954;
        this.f23942 = c8378.f23198;
        if (i2 < 4 && i != 169) {
            c8378.m13915((i < 54 ? ((i - 21) << 2) + 26 : ((i - 54) << 2) + 59) + i2);
        } else if (i2 >= 256) {
            c8378.m13915(196);
            c8378.m13917(i, i2);
        } else {
            c8378.m13918(i, i2);
        }
        C8594 c8594 = this.f23947;
        if (c8594 != null) {
            c8594.f23962.m13896(i, i2, null, null);
        }
        int i3 = (i == 22 || i == 24 || i == 55 || i == 57) ? i2 + 2 : i2 + 1;
        if (i3 > this.f23953) {
            this.f23953 = i3;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public final void m14181(String str) {
        C8378 c8378 = this.f23954;
        this.f23942 = c8378.f23198;
        C8599 c8599 = this.f23940;
        C8373 c8373M14206 = c8599.m14206(8, str);
        int i = c8373M14206.f23132;
        if (i >= 256) {
            c8378.m13917(19, i);
        } else {
            c8378.m13918(18, i);
        }
        C8594 c8594 = this.f23947;
        if (c8594 != null) {
            c8594.f23962.m13896(18, 0, c8373M14206, c8599);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
    public final void m14182(Number number) {
        if (number instanceof Integer) {
            m14136(number.intValue());
        } else if (number instanceof Long) {
            m14132(number.longValue());
        } else {
            C5880.m11227(number.getClass().getName());
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰世哲, reason: contains not printable characters */
    public final void m14183(int i, String str, String str2, String str3, boolean z) {
        C8378 c8378 = this.f23954;
        this.f23942 = c8378.f23198;
        int i2 = z ? 11 : 10;
        C8599 c8599 = this.f23940;
        C8373 c8373M14208 = c8599.m14208(i2, str, str2, str3);
        int i3 = c8373M14208.f23132;
        if (i == 185) {
            c8378.m13917(185, i3);
            if (c8373M14208.f23134 == 0) {
                c8373M14208.f23134 = C8598.m14199(c8373M14208.f23128);
            }
            c8378.m13918(c8373M14208.f23134 >> 2, 0);
        } else {
            c8378.m13917(i, i3);
        }
        C8594 c8594 = this.f23947;
        if (c8594 != null) {
            c8594.f23962.m13896(i, 0, c8373M14208, c8599);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
    public final void m14184(int i, String str) {
        C8378 c8378 = this.f23954;
        this.f23942 = c8378.f23198;
        C8599 c8599 = this.f23940;
        C8373 c8373M14206 = c8599.m14206(7, str);
        c8378.m13917(i, c8373M14206.f23132);
        C8594 c8594 = this.f23947;
        if (c8594 != null) {
            c8594.f23962.m13896(i, this.f23942, c8373M14206, c8599);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
    public final void m14185(C8594 c8594, int[] iArr, C8594[] c8594Arr) {
        C8378 c8378 = this.f23954;
        this.f23942 = c8378.f23198;
        c8378.m13915(171);
        c8378.m13914(null, (4 - (c8378.f23198 % 4)) % 4);
        c8594.m14188(c8378, this.f23942, true);
        c8378.m13921(c8594Arr.length);
        for (int i = 0; i < c8594Arr.length; i++) {
            c8378.m13921(iArr[i]);
            c8594Arr[i].m14188(c8378, this.f23942, true);
        }
        C8594 c85942 = this.f23947;
        if (c85942 != null) {
            c85942.f23962.m13896(171, 0, null, null);
            C8594 c85943 = this.f23947;
            c85943.f23968 = new C8048(c8594, c85943.f23968);
            C8376 c8376 = c8594.f23962;
            if (c8376 != null) {
                c8594 = (C8594) c8376.f23184;
            }
            c8594.f23966 = (short) (c8594.f23966 | 2);
            for (C8594 c85944 : c8594Arr) {
                C8594 c85945 = this.f23947;
                c85945.f23968 = new C8048(c85944, c85945.f23968);
                C8376 c83762 = c85944.f23962;
                if (c83762 != null) {
                    c85944 = (C8594) c83762.f23184;
                }
                c85944.f23966 = (short) (c85944.f23966 | 2);
            }
            m14174();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01bc  */
    /*  JADX ERROR: JadxOverflowException in pass: LoopRegionVisitor
        jadx.core.utils.exceptions.JadxOverflowException: LoopRegionVisitor.assignOnlyInLoop endless recursion
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m14186() {
        /*
            Method dump skipped, instruction units count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p297.C8592.m14186():void");
    }
}
