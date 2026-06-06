package p206;

import androidx.constraintlayout.core.SolverVariable$Type;
import androidx.core.util.C2185;
import com.google.protobuf.DescriptorProtos$Edition;
import java.util.Arrays;
import kotlin.reflect.jvm.internal.impl.types.C4870;
import p193.C7823;
import p203.C7876;

/* JADX INFO: renamed from: 飘花落叶言子苏哲兰世楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7906 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static boolean f21898 = false;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7905 f21901;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final C7823 f21906;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public C7907 f21908;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public int f21904 = DescriptorProtos$Edition.EDITION_2023_VALUE;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public boolean f21903 = false;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f21902 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f21900 = 32;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public int f21899 = 32;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public boolean f21909 = false;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public boolean[] f21913 = new boolean[32];

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public int f21914 = 1;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public int f21911 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public int f21912 = 32;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public C7904[] f21905 = new C7904[DescriptorProtos$Edition.EDITION_2023_VALUE];

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public int f21907 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public C7907[] f21910 = new C7907[32];

    public C7906() {
        m13342();
        C7823 c7823 = new C7823();
        c7823.f21369 = new C2185();
        c7823.f21367 = new C2185();
        c7823.f21368 = new C7904[32];
        this.f21906 = c7823;
        C7905 c7905 = new C7905(c7823);
        c7905.f21894 = new C7904[128];
        c7905.f21896 = new C7904[128];
        c7905.f21895 = 0;
        c7905.f21897 = new C4870(c7905, 25);
        this.f21901 = c7905;
        this.f21908 = new C7907(c7823);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static int m13334(Object obj) {
        C7904 c7904 = ((C7876) obj).f21769;
        if (c7904 != null) {
            return (int) (c7904.f21885 + 0.5f);
        }
        return 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m13335(C7904 c7904, C7904 c79042, int i, int i2) {
        C7907 c7907M13351 = m13351();
        C7904 c7904M13343 = m13343();
        c7904M13343.f21886 = 0;
        c7907M13351.m13356(c7904, c79042, c7904M13343, i);
        if (i2 != 8) {
            c7907M13351.f21916.m13367(m13353(i2), (int) (c7907M13351.f21916.m13363(c7904M13343) * (-1.0f)));
        }
        m13338(c7907M13351);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m13336(C7904 c7904, C7904 c79042, int i, int i2) {
        if (i2 == 8 && c79042.f21889 && c7904.f21892 == -1) {
            c7904.m13325(this, c79042.f21885 + i);
            return;
        }
        C7907 c7907M13351 = m13351();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            c7907M13351.f21918 = i;
        }
        C7908 c7908 = c7907M13351.f21916;
        if (z) {
            c7908.m13367(c7904, 1.0f);
            c7907M13351.f21916.m13367(c79042, -1.0f);
        } else {
            c7908.m13367(c7904, -1.0f);
            c7907M13351.f21916.m13367(c79042, 1.0f);
        }
        if (i2 != 8) {
            c7907M13351.m13357(this, i2);
        }
        m13338(c7907M13351);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m13337(C7904 c7904, int i) {
        int i2 = c7904.f21892;
        if (i2 == -1) {
            c7904.m13325(this, i);
            for (int i3 = 0; i3 < this.f21902 + 1; i3++) {
                C7904 c79042 = ((C7904[]) this.f21906.f21368)[i3];
            }
            return;
        }
        if (i2 == -1) {
            C7907 c7907M13351 = m13351();
            c7907M13351.f21919 = c7904;
            float f = i;
            c7904.f21885 = f;
            c7907M13351.f21918 = f;
            c7907M13351.f21915 = true;
            m13338(c7907M13351);
            return;
        }
        C7907 c7907 = this.f21910[i2];
        if (c7907.f21915) {
            c7907.f21918 = i;
            return;
        }
        if (c7907.f21916.m13362() == 0) {
            c7907.f21915 = true;
            c7907.f21918 = i;
            return;
        }
        C7907 c7907M133512 = m13351();
        if (i < 0) {
            c7907M133512.f21918 = i * (-1);
            c7907M133512.f21916.m13367(c7904, 1.0f);
        } else {
            c7907M133512.f21918 = i;
            c7907M133512.f21916.m13367(c7904, -1.0f);
        }
        m13338(c7907M133512);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f7  */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m13338(p206.C7907 r18) {
        /*
            Method dump skipped, instruction units count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p206.C7906.m13338(飘花落叶言子苏哲兰世楪.飘花落叶言子楪世苏兰哲):void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m13339(C7904 c7904, C7904 c79042, int i, float f, C7904 c79043, C7904 c79044, int i2, int i3) {
        C7907 c7907M13351 = m13351();
        if (c79042 == c79043) {
            c7907M13351.f21916.m13367(c7904, 1.0f);
            c7907M13351.f21916.m13367(c79044, 1.0f);
            c7907M13351.f21916.m13367(c79042, -2.0f);
        } else {
            C7908 c7908 = c7907M13351.f21916;
            if (f == 0.5f) {
                c7908.m13367(c7904, 1.0f);
                c7907M13351.f21916.m13367(c79042, -1.0f);
                c7907M13351.f21916.m13367(c79043, -1.0f);
                c7907M13351.f21916.m13367(c79044, 1.0f);
                if (i > 0 || i2 > 0) {
                    c7907M13351.f21918 = (-i) + i2;
                }
            } else if (f <= 0.0f) {
                c7908.m13367(c7904, -1.0f);
                c7907M13351.f21916.m13367(c79042, 1.0f);
                c7907M13351.f21918 = i;
            } else if (f >= 1.0f) {
                c7908.m13367(c79044, -1.0f);
                c7907M13351.f21916.m13367(c79043, 1.0f);
                c7907M13351.f21918 = -i2;
            } else {
                float f2 = 1.0f - f;
                c7908.m13367(c7904, f2 * 1.0f);
                c7907M13351.f21916.m13367(c79042, f2 * (-1.0f));
                c7907M13351.f21916.m13367(c79043, (-1.0f) * f);
                c7907M13351.f21916.m13367(c79044, 1.0f * f);
                if (i > 0 || i2 > 0) {
                    c7907M13351.f21918 = (i2 * f) + ((-i) * f2);
                }
            }
        }
        if (i3 != 8) {
            c7907M13351.m13357(this, i3);
        }
        m13338(c7907M13351);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7904 m13340(SolverVariable$Type solverVariable$Type) {
        C2185 c2185 = (C2185) this.f21906.f21367;
        int i = c2185.f6456;
        Object obj = null;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = c2185.f6457;
            Object obj2 = objArr[i2];
            objArr[i2] = null;
            c2185.f6456 = i2;
            obj = obj2;
        }
        C7904 c7904 = (C7904) obj;
        if (c7904 == null) {
            c7904 = new C7904(solverVariable$Type);
            c7904.f21888 = solverVariable$Type;
        } else {
            c7904.m13326();
            c7904.f21888 = solverVariable$Type;
        }
        int i3 = this.f21907;
        int i4 = this.f21904;
        if (i3 >= i4) {
            int i5 = i4 * 2;
            this.f21904 = i5;
            this.f21905 = (C7904[]) Arrays.copyOf(this.f21905, i5);
        }
        C7904[] c7904Arr = this.f21905;
        int i6 = this.f21907;
        this.f21907 = i6 + 1;
        c7904Arr[i6] = c7904;
        return c7904;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final void m13341() {
        C7823 c7823;
        int i = 0;
        while (true) {
            c7823 = this.f21906;
            C7904[] c7904Arr = (C7904[]) c7823.f21368;
            if (i >= c7904Arr.length) {
                break;
            }
            C7904 c7904 = c7904Arr[i];
            if (c7904 != null) {
                c7904.m13326();
            }
            i++;
        }
        C2185 c2185 = (C2185) c7823.f21367;
        C7904[] c7904Arr2 = this.f21905;
        int length = this.f21907;
        c2185.getClass();
        if (length > c7904Arr2.length) {
            length = c7904Arr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            C7904 c79042 = c7904Arr2[i2];
            int i3 = c2185.f6456;
            Object[] objArr = c2185.f6457;
            if (i3 < objArr.length) {
                objArr[i3] = c79042;
                c2185.f6456 = i3 + 1;
            }
        }
        this.f21907 = 0;
        Arrays.fill((C7904[]) c7823.f21368, (Object) null);
        this.f21902 = 0;
        C7905 c7905 = this.f21901;
        c7905.f21895 = 0;
        c7905.f21918 = 0.0f;
        this.f21914 = 1;
        for (int i4 = 0; i4 < this.f21911; i4++) {
            C7907 c7907 = this.f21910[i4];
        }
        m13342();
        this.f21911 = 0;
        this.f21908 = new C7907(c7823);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final void m13342() {
        for (int i = 0; i < this.f21911; i++) {
            C7907 c7907 = this.f21910[i];
            if (c7907 != null) {
                ((C2185) this.f21906.f21369).m3980(c7907);
            }
            this.f21910[i] = null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final C7904 m13343() {
        if (this.f21914 + 1 >= this.f21899) {
            m13346();
        }
        C7904 c7904M13340 = m13340(SolverVariable$Type.SLACK);
        int i = this.f21902 + 1;
        this.f21902 = i;
        this.f21914++;
        c7904M13340.f21891 = i;
        ((C7904[]) this.f21906.f21368)[i] = c7904M13340;
        return c7904M13340;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final void m13344(C7905 c7905) {
        int i = 0;
        while (true) {
            if (i >= this.f21911) {
                break;
            }
            C7907 c7907 = this.f21910[i];
            if (c7907.f21919.f21888 != SolverVariable$Type.UNRESTRICTED) {
                float f = 0.0f;
                if (c7907.f21918 < 0.0f) {
                    boolean z = false;
                    int i2 = 0;
                    while (!z) {
                        i2++;
                        float f2 = Float.MAX_VALUE;
                        int i3 = -1;
                        int i4 = -1;
                        int i5 = 0;
                        int i6 = 0;
                        while (i5 < this.f21911) {
                            C7907 c79072 = this.f21910[i5];
                            if (c79072.f21919.f21888 != SolverVariable$Type.UNRESTRICTED && !c79072.f21915 && c79072.f21918 < f) {
                                int iM13362 = c79072.f21916.m13362();
                                int i7 = 0;
                                while (i7 < iM13362) {
                                    C7904 c7904M13361 = c79072.f21916.m13361(i7);
                                    float fM13363 = c79072.f21916.m13363(c7904M13361);
                                    if (fM13363 > f) {
                                        for (int i8 = 0; i8 < 9; i8++) {
                                            float f3 = c7904M13361.f21890[i8] / fM13363;
                                            if ((f3 < f2 && i8 == i6) || i8 > i6) {
                                                i6 = i8;
                                                i4 = c7904M13361.f21891;
                                                i3 = i5;
                                                f2 = f3;
                                            }
                                        }
                                    }
                                    i7++;
                                    f = 0.0f;
                                }
                            }
                            i5++;
                            f = 0.0f;
                        }
                        if (i3 != -1) {
                            C7907 c79073 = this.f21910[i3];
                            c79073.f21919.f21892 = -1;
                            c79073.m13359(((C7904[]) this.f21906.f21368)[i4]);
                            C7904 c7904 = c79073.f21919;
                            c7904.f21892 = i3;
                            c7904.m13324(this, c79073);
                        } else {
                            z = true;
                        }
                        if (i2 > this.f21914 / 2) {
                            z = true;
                        }
                        f = 0.0f;
                    }
                }
            }
            i++;
        }
        m13345(c7905);
        m13352();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0093 A[SYNTHETIC] */
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m13345(p206.C7907 r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = 0
            r3 = r2
        L6:
            int r4 = r0.f21914
            if (r3 >= r4) goto L11
            boolean[] r4 = r0.f21913
            r4[r3] = r2
            int r3 = r3 + 1
            goto L6
        L11:
            r3 = r2
            r4 = r3
        L13:
            if (r3 != 0) goto Lb0
            r5 = 1
            int r4 = r4 + r5
            int r6 = r0.f21914
            int r6 = r6 * 2
            if (r4 < r6) goto L1f
            goto Lb0
        L1f:
            飘花落叶言子苏哲兰世楪.飘花落叶言子楪世兰苏哲 r6 = r1.f21919
            if (r6 == 0) goto L29
            boolean[] r7 = r0.f21913
            int r6 = r6.f21891
            r7[r6] = r5
        L29:
            boolean[] r6 = r0.f21913
            飘花落叶言子苏哲兰世楪.飘花落叶言子楪世兰苏哲 r6 = r1.mo13330(r6)
            if (r6 == 0) goto L3d
            boolean[] r7 = r0.f21913
            int r8 = r6.f21891
            boolean r9 = r7[r8]
            if (r9 == 0) goto L3b
            goto Lb0
        L3b:
            r7[r8] = r5
        L3d:
            if (r6 == 0) goto Lac
            r7 = -1
            r8 = 2139095039(0x7f7fffff, float:3.4028235E38)
            r9 = r2
            r10 = r7
        L45:
            int r11 = r0.f21911
            if (r9 >= r11) goto L97
            飘花落叶言子苏哲兰世楪.飘花落叶言子楪世苏兰哲[] r11 = r0.f21910
            r11 = r11[r9]
            飘花落叶言子苏哲兰世楪.飘花落叶言子楪世兰苏哲 r12 = r11.f21919
            androidx.constraintlayout.core.SolverVariable$Type r12 = r12.f21888
            androidx.constraintlayout.core.SolverVariable$Type r13 = androidx.constraintlayout.core.SolverVariable$Type.UNRESTRICTED
            if (r12 != r13) goto L56
            goto L93
        L56:
            boolean r12 = r11.f21915
            if (r12 == 0) goto L5b
            goto L93
        L5b:
            飘花落叶言子苏哲兰世楪.飘花落叶言子楪世苏哲兰 r12 = r11.f21916
            int r13 = r12.f21926
            if (r13 != r7) goto L62
            goto L7b
        L62:
            r14 = r2
        L63:
            if (r13 == r7) goto L7b
            int r15 = r12.f21925
            if (r14 >= r15) goto L7b
            int[] r15 = r12.f21921
            r15 = r15[r13]
            int r2 = r6.f21891
            if (r15 != r2) goto L73
            r2 = r5
            goto L7c
        L73:
            int[] r2 = r12.f21920
            r13 = r2[r13]
            int r14 = r14 + 1
            r2 = 0
            goto L63
        L7b:
            r2 = 0
        L7c:
            if (r2 == 0) goto L93
            飘花落叶言子苏哲兰世楪.飘花落叶言子楪世苏哲兰 r2 = r11.f21916
            float r2 = r2.m13363(r6)
            r12 = 0
            int r12 = (r2 > r12 ? 1 : (r2 == r12 ? 0 : -1))
            if (r12 >= 0) goto L93
            float r11 = r11.f21918
            float r11 = -r11
            float r11 = r11 / r2
            int r2 = (r11 > r8 ? 1 : (r11 == r8 ? 0 : -1))
            if (r2 >= 0) goto L93
            r10 = r9
            r8 = r11
        L93:
            int r9 = r9 + 1
            r2 = 0
            goto L45
        L97:
            if (r10 <= r7) goto Lad
            飘花落叶言子苏哲兰世楪.飘花落叶言子楪世苏兰哲[] r2 = r0.f21910
            r2 = r2[r10]
            飘花落叶言子苏哲兰世楪.飘花落叶言子楪世兰苏哲 r5 = r2.f21919
            r5.f21892 = r7
            r2.m13359(r6)
            飘花落叶言子苏哲兰世楪.飘花落叶言子楪世兰苏哲 r5 = r2.f21919
            r5.f21892 = r10
            r5.m13324(r0, r2)
            goto Lad
        Lac:
            r3 = r5
        Lad:
            r2 = 0
            goto L13
        Lb0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p206.C7906.m13345(飘花落叶言子苏哲兰世楪.飘花落叶言子楪世苏兰哲):void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final void m13346() {
        int i = this.f21900 * 2;
        this.f21900 = i;
        this.f21910 = (C7907[]) Arrays.copyOf(this.f21910, i);
        C7823 c7823 = this.f21906;
        c7823.f21368 = (C7904[]) Arrays.copyOf((C7904[]) c7823.f21368, this.f21900);
        int i2 = this.f21900;
        this.f21913 = new boolean[i2];
        this.f21899 = i2;
        this.f21912 = i2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final void m13347() {
        C7905 c7905 = this.f21901;
        if (c7905.mo13329()) {
            m13352();
            return;
        }
        if (!this.f21909) {
            m13344(c7905);
            return;
        }
        for (int i = 0; i < this.f21911; i++) {
            if (!this.f21910[i].f21915) {
                m13344(c7905);
                return;
            }
        }
        m13352();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m13348(C7907 c7907) {
        int i;
        if (c7907.f21915) {
            c7907.f21919.m13325(this, c7907.f21918);
        } else {
            C7907[] c7907Arr = this.f21910;
            int i2 = this.f21911;
            c7907Arr[i2] = c7907;
            C7904 c7904 = c7907.f21919;
            c7904.f21892 = i2;
            this.f21911 = i2 + 1;
            c7904.m13324(this, c7907);
        }
        if (this.f21903) {
            int i3 = 0;
            while (i3 < this.f21911) {
                if (this.f21910[i3] == null) {
                    System.out.println("WTF");
                }
                C7907 c79072 = this.f21910[i3];
                if (c79072 != null && c79072.f21915) {
                    c79072.f21919.m13325(this, c79072.f21918);
                    ((C2185) this.f21906.f21369).m3980(c79072);
                    this.f21910[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.f21911;
                        if (i4 >= i) {
                            break;
                        }
                        C7907[] c7907Arr2 = this.f21910;
                        int i6 = i4 - 1;
                        C7907 c79073 = c7907Arr2[i4];
                        c7907Arr2[i6] = c79073;
                        C7904 c79042 = c79073.f21919;
                        if (c79042.f21892 == i4) {
                            c79042.f21892 = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.f21910[i5] = null;
                    }
                    this.f21911 = i - 1;
                    i3--;
                }
                i3++;
            }
            this.f21903 = false;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m13349(C7904 c7904, C7904 c79042, int i, int i2) {
        C7907 c7907M13351 = m13351();
        C7904 c7904M13343 = m13343();
        c7904M13343.f21886 = 0;
        c7907M13351.m13355(c7904, c79042, c7904M13343, i);
        if (i2 != 8) {
            c7907M13351.f21916.m13367(m13353(i2), (int) (c7907M13351.f21916.m13363(c7904M13343) * (-1.0f)));
        }
        m13338(c7907M13351);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final C7904 m13350(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.f21914 + 1 >= this.f21899) {
            m13346();
        }
        if (!(obj instanceof C7876)) {
            return null;
        }
        C7876 c7876 = (C7876) obj;
        C7904 c7904 = c7876.f21769;
        if (c7904 == null) {
            c7876.m13250();
            c7904 = c7876.f21769;
        }
        int i = c7904.f21891;
        C7823 c7823 = this.f21906;
        if (i != -1 && i <= this.f21902 && ((C7904[]) c7823.f21368)[i] != null) {
            return c7904;
        }
        if (i != -1) {
            c7904.m13326();
        }
        int i2 = this.f21902 + 1;
        this.f21902 = i2;
        this.f21914++;
        c7904.f21891 = i2;
        c7904.f21888 = SolverVariable$Type.UNRESTRICTED;
        ((C7904[]) c7823.f21368)[i2] = c7904;
        return c7904;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final C7907 m13351() {
        Object obj;
        C7823 c7823 = this.f21906;
        C2185 c2185 = (C2185) c7823.f21369;
        int i = c2185.f6456;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = c2185.f6457;
            obj = objArr[i2];
            objArr[i2] = null;
            c2185.f6456 = i2;
        } else {
            obj = null;
        }
        C7907 c7907 = (C7907) obj;
        if (c7907 == null) {
            return new C7907(c7823);
        }
        c7907.f21919 = null;
        c7907.f21916.m13364();
        c7907.f21918 = 0.0f;
        c7907.f21915 = false;
        return c7907;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void m13352() {
        for (int i = 0; i < this.f21911; i++) {
            C7907 c7907 = this.f21910[i];
            c7907.f21919.f21885 = c7907.f21918;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final C7904 m13353(int i) {
        if (this.f21914 + 1 >= this.f21899) {
            m13346();
        }
        C7904 c7904M13340 = m13340(SolverVariable$Type.ERROR);
        float[] fArr = c7904M13340.f21887;
        int i2 = this.f21902 + 1;
        this.f21902 = i2;
        this.f21914++;
        c7904M13340.f21891 = i2;
        c7904M13340.f21886 = i;
        ((C7904[]) this.f21906.f21368)[i2] = c7904M13340;
        C7905 c7905 = this.f21901;
        c7905.f21897.f14160 = c7904M13340;
        Arrays.fill(fArr, 0.0f);
        fArr[c7904M13340.f21886] = 1.0f;
        c7905.m13333(c7904M13340);
        return c7904M13340;
    }
}
