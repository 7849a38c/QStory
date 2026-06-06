package p283;

import androidx.appcompat.widget.C0137;
import com.android.dx.io.Opcodes;
import lin.xposed.hook.javaplugin.C5553;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.pool.TypePool;
import p193.C7823;

/* JADX INFO: renamed from: 飘花落叶言楪子世苏哲兰.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8374 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public static final int[] f23136 = {0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 1, 1, 1, 2, 2, 1, 1, 1, 0, 0, 1, 2, 1, 2, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, 0, -1, 0, -1, -1, -1, -1, -1, -2, -1, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -3, -4, -3, -4, -3, -3, -3, -3, -1, -2, 1, 1, 1, 2, 2, 2, 0, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, -1, -2, 0, 0, 0, 0, -1, -1, -1, -1, -1, -1, -1, -2, -1, -2, -1, -2, 0, 1, 0, 1, -1, -1, 0, 0, 1, 1, -1, 0, -1, 0, 0, 0, -3, -1, -1, -3, -3, -1, -1, -1, -1, -1, -1, -2, -2, -2, -2, -2, -2, -2, -2, 0, 1, 0, -1, -1, -1, -2, -1, -2, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, -1, -1, 0, 0};

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public int f23137;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public boolean f23138;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final String f23139;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int f23140;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f23141;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f23142;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8380 f23143;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public int f23145;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public C8375 f23146;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public int[] f23147;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public boolean f23148;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public int f23149;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public int[] f23150;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final int[] f23151;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final int f23152;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C8375 f23153;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public C8375 f23154;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final int f23155;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final int f23156;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public int f23157;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public int f23158;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public int f23159;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public C8378 f23160;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public C7823 f23162;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public C8374 f23144 = null;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C8378 f23161 = new C8378();

    public C8374(C8380 c8380, int i, String str, String str2, int i2) {
        this.f23143 = c8380;
        this.f23142 = MethodDescription.CONSTRUCTOR_INTERNAL_NAME.equals(str) ? 262144 | i : i;
        this.f23141 = c8380.m13926(str);
        this.f23140 = c8380.m13926(str2);
        this.f23139 = str2;
        this.f23155 = 0;
        this.f23152 = 0;
        this.f23151 = null;
        this.f23156 = i2;
        if (i2 != 0) {
            int iM13923 = C8379.m13923(str2) >> 2;
            this.f23157 = (i & 8) != 0 ? iM13923 - 1 : iM13923;
            C8375 c8375 = new C8375();
            this.f23153 = c8375;
            m13886(c8375);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m13872(int i, int i2, int i3) {
        int i4 = i2 + 3 + i3;
        int[] iArr = this.f23147;
        if (iArr == null || iArr.length < i4) {
            this.f23147 = new int[i4];
        }
        int[] iArr2 = this.f23147;
        iArr2[0] = i;
        iArr2[1] = i2;
        iArr2[2] = i3;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0101  */
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m13873() {
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p283.C8374.m13873():void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m13874(int i, String str, String str2, String str3) {
        int i2;
        int i3;
        C8378 c8378 = this.f23161;
        this.f23137 = c8378.f23198;
        C8380 c8380 = this.f23143;
        C8373 c8373M13927 = c8380.m13927(9, str, str2, str3);
        c8378.m13917(i, c8373M13927.f23132);
        C8375 c8375 = this.f23146;
        if (c8375 != null) {
            int i4 = this.f23156;
            if (i4 == 4 || i4 == 3) {
                c8375.f23170.m13897(i, 0, c8373M13927, c8380);
                return;
            }
            char cCharAt = str3.charAt(0);
            int i5 = -2;
            switch (i) {
                case 178:
                    i2 = this.f23145 + ((cCharAt == 'D' || cCharAt == 'J') ? 2 : 1);
                    break;
                case 179:
                    i3 = this.f23145;
                    if (cCharAt != 'D' && cCharAt != 'J') {
                        i5 = -1;
                    }
                    i2 = i3 + i5;
                    break;
                case 180:
                    i2 = this.f23145 + ((cCharAt == 'D' || cCharAt == 'J') ? 1 : 0);
                    break;
                default:
                    i3 = this.f23145;
                    if (cCharAt == 'D' || cCharAt == 'J') {
                        i5 = -3;
                    }
                    i2 = i3 + i5;
                    break;
            }
            if (i2 > this.f23149) {
                this.f23149 = i2;
            }
            this.f23145 = i2;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m13875(int i, int i2) {
        while (i < i2) {
            int i3 = this.f23147[i];
            C8378 c8378 = this.f23160;
            int i4 = ((-268435456) & i3) >> 28;
            C8380 c8380 = this.f23143;
            if (i4 == 0) {
                int i5 = i3 & 1048575;
                int i6 = i3 & 251658240;
                if (i6 == 16777216) {
                    c8378.m13915(i5);
                } else if (i6 == 33554432) {
                    c8378.m13915(7);
                    c8378.m13920(c8380.m13925(7, c8380.f23220[i5].f23128).f23132);
                } else if (i6 != 50331648) {
                    C5553.m10812();
                    return;
                } else {
                    c8378.m13915(8);
                    c8378.m13920((int) c8380.f23220[i5].f23127);
                }
            } else {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    int i7 = i4 - 1;
                    if (i4 > 0) {
                        sb.append(TypePool.Default.LazyTypeDescription.GenericTypeToken.COMPONENT_TYPE_PATH);
                        i4 = i7;
                    } else {
                        if ((i3 & 251658240) == 33554432) {
                            sb.append('L');
                            sb.append(c8380.f23220[i3 & 1048575].f23128);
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
                        c8378.m13920(c8380.m13925(7, sb.toString()).f23132);
                    }
                }
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m13876() {
        int i = this.f23156;
        if (i != 4) {
            if (i == 1) {
                this.f23146.f23164 = (short) this.f23149;
                this.f23146 = null;
                return;
            }
            return;
        }
        C8375 c8375 = new C8375();
        c8375.f23170 = new C8376(c8375, 0);
        C8378 c8378 = this.f23161;
        c8375.m13887(c8378.f23199, c8378.f23198);
        this.f23154.f23173 = c8375;
        this.f23154 = c8375;
        this.f23146 = null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13877(int i, C8375 c8375) {
        C8375 c83752 = this.f23146;
        c83752.f23174 = new C0137(i, c8375, c83752.f23174);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final void m13878(int i, String str) {
        C8378 c8378 = this.f23161;
        this.f23137 = c8378.f23198;
        C8380 c8380 = this.f23143;
        C8373 c8373M13925 = c8380.m13925(7, str);
        c8378.m13917(i, c8373M13925.f23132);
        C8375 c8375 = this.f23146;
        if (c8375 != null) {
            int i2 = this.f23156;
            if (i2 == 4 || i2 == 3) {
                c8375.f23170.m13897(i, this.f23137, c8373M13925, c8380);
            } else if (i == 187) {
                int i3 = this.f23145 + 1;
                if (i3 > this.f23149) {
                    this.f23149 = i3;
                }
                this.f23145 = i3;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final void m13879(int i, String str, String str2, String str3) {
        C8378 c8378 = this.f23161;
        this.f23137 = c8378.f23198;
        C8380 c8380 = this.f23143;
        C8373 c8373M13927 = c8380.m13927(10, str, str2, str3);
        String str4 = c8373M13927.f23128;
        int i2 = c8373M13927.f23132;
        if (i == 185) {
            c8378.m13917(185, i2);
            if (c8373M13927.f23134 == 0) {
                c8373M13927.f23134 = C8379.m13923(str4);
            }
            c8378.m13918(c8373M13927.f23134 >> 2, 0);
        } else {
            c8378.m13917(i, i2);
        }
        C8375 c8375 = this.f23146;
        if (c8375 != null) {
            int i3 = this.f23156;
            if (i3 == 4 || i3 == 3) {
                c8375.f23170.m13897(i, 0, c8373M13927, c8380);
                return;
            }
            if (c8373M13927.f23134 == 0) {
                c8373M13927.f23134 = C8379.m13923(str4);
            }
            int i4 = c8373M13927.f23134;
            int i5 = (i4 & 3) - (i4 >> 2);
            int i6 = this.f23145;
            int i7 = i == 184 ? i6 + i5 + 1 : i6 + i5;
            if (i7 > this.f23149) {
                this.f23149 = i7;
            }
            this.f23145 = i7;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final void m13880(int i, int i2) {
        C8378 c8378 = this.f23161;
        this.f23137 = c8378.f23198;
        if (i2 < 4 && i != 169) {
            c8378.m13915((i < 54 ? ((i - 21) << 2) + 26 : ((i - 54) << 2) + 59) + i2);
        } else if (i2 >= 256) {
            c8378.m13915(196);
            c8378.m13917(i, i2);
        } else {
            c8378.m13918(i, i2);
        }
        C8375 c8375 = this.f23146;
        int i3 = this.f23156;
        if (c8375 != null) {
            if (i3 == 4 || i3 == 3) {
                c8375.f23170.m13897(i, i2, null, null);
            } else if (i == 169) {
                c8375.f23169 = (short) (c8375.f23169 | 64);
                c8375.f23165 = (short) this.f23145;
                m13876();
            } else {
                int i4 = this.f23145 + f23136[i];
                if (i4 > this.f23149) {
                    this.f23149 = i4;
                }
                this.f23145 = i4;
            }
        }
        if (i3 != 0) {
            int i5 = (i == 22 || i == 24 || i == 55 || i == 57) ? i2 + 2 : i2 + 1;
            if (i5 > this.f23157) {
                this.f23157 = i5;
            }
        }
        if (i < 54 || i3 != 4 || this.f23162 == null) {
            return;
        }
        m13886(new C8375());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m13881(int i, int i2) {
        C8378 c8378 = this.f23161;
        this.f23137 = c8378.f23198;
        if (i == 17) {
            c8378.m13917(i, i2);
        } else {
            c8378.m13918(i, i2);
        }
        C8375 c8375 = this.f23146;
        if (c8375 != null) {
            int i3 = this.f23156;
            if (i3 == 4 || i3 == 3) {
                c8375.f23170.m13897(i, i2, null, null);
            } else if (i != 188) {
                int i4 = this.f23145 + 1;
                if (i4 > this.f23149) {
                    this.f23149 = i4;
                }
                this.f23145 = i4;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m13882(int i) {
        C8378 c8378 = this.f23161;
        this.f23137 = c8378.f23198;
        c8378.m13915(i);
        C8375 c8375 = this.f23146;
        if (c8375 != null) {
            int i2 = this.f23156;
            if (i2 == 4 || i2 == 3) {
                c8375.f23170.m13897(i, 0, null, null);
            } else {
                int i3 = this.f23145 + f23136[i];
                if (i3 > this.f23149) {
                    this.f23149 = i3;
                }
                this.f23145 = i3;
            }
            if ((i < 172 || i > 177) && i != 191) {
                return;
            }
            m13876();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final void m13883(Object obj) {
        C8378 c8378 = this.f23161;
        this.f23137 = c8378.f23198;
        C8380 c8380 = this.f23143;
        C8373 c8373M13930 = c8380.m13930(obj);
        int i = c8373M13930.f23132;
        int i2 = c8373M13930.f23131;
        boolean z = i2 == 5 || i2 == 6;
        if (z) {
            c8378.m13917(20, i);
        } else if (i >= 256) {
            c8378.m13917(19, i);
        } else {
            c8378.m13918(18, i);
        }
        C8375 c8375 = this.f23146;
        if (c8375 != null) {
            int i3 = this.f23156;
            if (i3 == 4 || i3 == 3) {
                c8375.f23170.m13897(18, 0, c8373M13930, c8380);
                return;
            }
            int i4 = this.f23145 + (z ? 2 : 1);
            if (i4 > this.f23149) {
                this.f23149 = i4;
            }
            this.f23145 = i4;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0274 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0178 A[PHI: r3
      0x0178: PHI (r3v70 int) = (r3v69 int), (r3v69 int), (r3v72 int), (r3v72 int) binds: [B:89:0x018a, B:93:0x0194, B:79:0x0169, B:83:0x0173] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m13884() {
        /*
            Method dump skipped, instruction units count: 1082
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p283.C8374.m13884():void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void m13885(int i, C8375 c8375) {
        boolean z;
        C8378 c8378 = this.f23161;
        int i2 = c8378.f23198;
        this.f23137 = i2;
        int i3 = i >= 200 ? i - 33 : i;
        if ((c8375.f23169 & 4) == 0 || c8375.f23168 - i2 >= -32768) {
            if (i3 != i) {
                c8378.m13915(i);
                c8375.m13888(c8378, c8378.f23198 - 1, true);
            } else {
                c8378.m13915(i3);
                c8375.m13888(c8378, c8378.f23198 - 1, false);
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
                this.f23138 = true;
                z = true;
                c8375.m13888(c8378, c8378.f23198 - 1, true);
            }
            z = false;
            c8375.m13888(c8378, c8378.f23198 - 1, true);
        }
        C8375 c83752 = this.f23146;
        if (c83752 != null) {
            C8375 c83753 = null;
            int i4 = this.f23156;
            if (i4 == 4) {
                c83752.f23170.m13897(i3, 0, null, null);
                C8375 c8375M13890 = c8375.m13890();
                c8375M13890.f23169 = (short) (c8375M13890.f23169 | 2);
                m13877(0, c8375);
                if (i3 != 167) {
                    c83753 = new C8375();
                }
            } else if (i4 == 3) {
                c83752.f23170.m13897(i3, 0, null, null);
            } else {
                int[] iArr = f23136;
                if (i4 == 2) {
                    this.f23145 += iArr[i3];
                } else if (i3 == 168) {
                    short s = c8375.f23169;
                    if ((s & 32) == 0) {
                        c8375.f23169 = (short) (s | 32);
                        this.f23148 = true;
                    }
                    c83752.f23169 = (short) (c83752.f23169 | 16);
                    m13877(this.f23145 + 1, c8375);
                    c83753 = new C8375();
                } else {
                    int i5 = this.f23145 + iArr[i3];
                    this.f23145 = i5;
                    m13877(i5, c8375);
                }
            }
            if (c83753 != null) {
                if (z) {
                    c83753.f23169 = (short) (c83753.f23169 | 2);
                }
                m13886(c83753);
            }
            if (i3 == 167) {
                m13876();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m13886(C8375 c8375) {
        boolean z = this.f23138;
        C8378 c8378 = this.f23161;
        this.f23138 = z | c8375.m13887(c8378.f23199, c8378.f23198);
        short s = c8375.f23169;
        if ((s & 1) != 0) {
            return;
        }
        int i = 0;
        int i2 = this.f23156;
        if (i2 == 4) {
            C8375 c83752 = this.f23146;
            if (c83752 != null) {
                if (c8375.f23168 == c83752.f23168) {
                    c83752.f23169 = (short) (c83752.f23169 | (s & 2));
                    c8375.f23170 = c83752.f23170;
                    return;
                }
                m13877(0, c8375);
            }
            C8375 c83753 = this.f23154;
            if (c83753 != null) {
                if (c8375.f23168 == c83753.f23168) {
                    c83753.f23169 = (short) (c83753.f23169 | (c8375.f23169 & 2));
                    c8375.f23170 = c83753.f23170;
                    this.f23146 = c83753;
                    return;
                }
                c83753.f23173 = c8375;
            }
            this.f23154 = c8375;
            this.f23146 = c8375;
            c8375.f23170 = new C8376(c8375, i);
            return;
        }
        if (i2 == 3) {
            C8375 c83754 = this.f23146;
            if (c83754 == null) {
                this.f23146 = c8375;
                return;
            } else {
                c83754.f23170.f23184 = c8375;
                return;
            }
        }
        if (i2 != 1) {
            if (i2 == 2 && this.f23146 == null) {
                this.f23146 = c8375;
                return;
            }
            return;
        }
        C8375 c83755 = this.f23146;
        if (c83755 != null) {
            c83755.f23164 = (short) this.f23149;
            m13877(this.f23145, c8375);
        }
        this.f23146 = c8375;
        this.f23145 = 0;
        this.f23149 = 0;
        C8375 c83756 = this.f23154;
        if (c83756 != null) {
            c83756.f23173 = c8375;
        }
        this.f23154 = c8375;
    }
}
