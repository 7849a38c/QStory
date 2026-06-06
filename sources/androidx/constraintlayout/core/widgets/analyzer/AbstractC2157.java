package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.ConstraintWidget$DimensionBehaviour;
import java.util.ArrayList;
import java.util.HashSet;
import p199.C7861;
import p203.AbstractC7881;
import p203.C7873;
import p203.C7874;
import p203.C7876;
import p203.C7884;

/* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2157 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C2149 f6374 = new C2149();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static void m3898(int i, C7861 c7861, C7874 c7874) {
        float f = c7874.f21742;
        C7876 c7876 = c7874.f21710;
        int iM13244 = c7876.f21761.m13244();
        C7876 c78762 = c7874.f21700;
        int iM132442 = c78762.f21761.m13244();
        int iM13243 = c7876.m13243() + iM13244;
        int iM132432 = iM132442 - c78762.m13243();
        if (iM13244 == iM132442) {
            f = 0.5f;
        } else {
            iM13244 = iM13243;
            iM132442 = iM132432;
        }
        int iM13238 = c7874.m13238();
        int i2 = (iM132442 - iM13244) - iM13238;
        if (iM13244 > iM132442) {
            i2 = (iM13244 - iM132442) - iM13238;
        }
        int i3 = (int) (i2 > 0 ? (f * i2) + 0.5f : f * i2);
        int i4 = iM13244 + i3;
        int i5 = i4 + iM13238;
        if (iM13244 > iM132442) {
            i4 = iM13244 - i3;
            i5 = i4 - iM13238;
        }
        c7874.m13210(i4, i5);
        m3906(i + 1, c7861, c7874);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static void m3899(int i, C7874 c7874, C7861 c7861, C7874 c78742, boolean z) {
        float f = c78742.f21743;
        C7876 c7876 = c78742.f21711;
        int iM13243 = c7876.m13243() + c7876.f21761.m13244();
        C7876 c78762 = c78742.f21701;
        int iM13244 = c78762.f21761.m13244() - c78762.m13243();
        if (iM13244 >= iM13243) {
            int iM13234 = c78742.m13234();
            if (c78742.f21740 != 8) {
                int i2 = c78742.f21731;
                if (i2 == 2) {
                    iM13234 = (int) (c78742.f21743 * 0.5f * (c7874 instanceof C7873 ? c7874.m13234() : c7874.f21692.m13234()));
                } else if (i2 == 0) {
                    iM13234 = iM13244 - iM13243;
                }
                iM13234 = Math.max(c78742.f21726, iM13234);
                int i3 = c78742.f21727;
                if (i3 > 0) {
                    iM13234 = Math.min(i3, iM13234);
                }
            }
            int i4 = iM13243 + ((int) ((f * ((iM13244 - iM13243) - iM13234)) + 0.5f));
            c78742.m13218(i4, iM13234 + i4);
            m3901(i + 1, c7861, c78742, z);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static void m3900(int i, C7861 c7861, C7874 c7874, boolean z) {
        float f = c7874.f21743;
        C7876 c7876 = c7874.f21711;
        int iM13244 = c7876.f21761.m13244();
        C7876 c78762 = c7874.f21701;
        int iM132442 = c78762.f21761.m13244();
        int iM13243 = c7876.m13243() + iM13244;
        int iM132432 = iM132442 - c78762.m13243();
        if (iM13244 == iM132442) {
            f = 0.5f;
        } else {
            iM13244 = iM13243;
            iM132442 = iM132432;
        }
        int iM13234 = c7874.m13234();
        int i2 = (iM132442 - iM13244) - iM13234;
        if (iM13244 > iM132442) {
            i2 = (iM13244 - iM132442) - iM13234;
        }
        int i3 = ((int) (i2 > 0 ? (f * i2) + 0.5f : f * i2)) + iM13244;
        int i4 = i3 + iM13234;
        if (iM13244 > iM132442) {
            i4 = i3 - iM13234;
        }
        c7874.m13218(i3, i4);
        m3901(i + 1, c7861, c7874, z);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static void m3901(int i, C7861 c7861, C7874 c7874, boolean z) {
        C7876 c7876;
        C7876 c78762;
        char c;
        C7876 c78763;
        C7876 c78764;
        if (c7874.f21729) {
            return;
        }
        if (!(c7874 instanceof C7873) && c7874.m13216() && m3903(c7874)) {
            C7873.m13193(c7874, c7861, new C2149());
        }
        C7876 c7876Mo13240 = c7874.mo13240(ConstraintAnchor$Type.LEFT);
        C7876 c7876Mo132402 = c7874.mo13240(ConstraintAnchor$Type.RIGHT);
        int iM13244 = c7876Mo13240.m13244();
        int iM132442 = c7876Mo132402.m13244();
        HashSet<C7876> hashSet = c7876Mo13240.f21766;
        if (hashSet != null && c7876Mo13240.f21764) {
            for (C7876 c78765 : hashSet) {
                C7874 c78742 = c78765.f21763;
                int i2 = i + 1;
                boolean zM3903 = m3903(c78742);
                C7876 c78766 = c78742.f21711;
                C7876 c78767 = c78742.f21701;
                if (c78742.m13216() && zM3903) {
                    c = 0;
                    C7873.m13193(c78742, c7861, new C2149());
                } else {
                    c = 0;
                }
                char c2 = ((c78765 == c78766 && (c78764 = c78767.f21761) != null && c78764.f21764) || (c78765 == c78767 && (c78763 = c78766.f21761) != null && c78763.f21764)) ? (char) 1 : c;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = c78742.f21696[c];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 || zM3903) {
                    if (!c78742.m13216()) {
                        if (c78765 == c78766 && c78767.f21761 == null) {
                            int iM13243 = c78766.m13243() + iM13244;
                            c78742.m13218(iM13243, c78742.m13234() + iM13243);
                            m3901(i2, c7861, c78742, z);
                        } else if (c78765 == c78767 && c78766.f21761 == null) {
                            int iM132432 = iM13244 - c78767.m13243();
                            c78742.m13218(iM132432 - c78742.m13234(), iM132432);
                            m3901(i2, c7861, c78742, z);
                        } else if (c2 != 0 && !c78742.m13230()) {
                            m3900(i2, c7861, c78742, z);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 && c78742.f21727 >= 0 && c78742.f21726 >= 0 && (c78742.f21740 == 8 || (c78742.f21731 == 0 && c78742.f21754 == 0.0f))) {
                    if (!c78742.m13230() && !c78742.f21714 && c2 != 0 && !c78742.m13230()) {
                        m3899(i2, c7874, c7861, c78742, z);
                    }
                }
            }
        }
        if (c7874 instanceof C7884) {
            return;
        }
        HashSet<C7876> hashSet2 = c7876Mo132402.f21766;
        if (hashSet2 != null && c7876Mo132402.f21764) {
            for (C7876 c78768 : hashSet2) {
                C7874 c78743 = c78768.f21763;
                int i3 = i + 1;
                boolean zM39032 = m3903(c78743);
                C7876 c78769 = c78743.f21711;
                C7876 c787610 = c78743.f21701;
                if (c78743.m13216() && zM39032) {
                    C7873.m13193(c78743, c7861, new C2149());
                }
                boolean z2 = (c78768 == c78769 && (c78762 = c787610.f21761) != null && c78762.f21764) || (c78768 == c787610 && (c7876 = c78769.f21761) != null && c7876.f21764);
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = c78743.f21696[0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4 || zM39032) {
                    if (!c78743.m13216()) {
                        if (c78768 == c78769 && c787610.f21761 == null) {
                            int iM132433 = c78769.m13243() + iM132442;
                            c78743.m13218(iM132433, c78743.m13234() + iM132433);
                            m3901(i3, c7861, c78743, z);
                        } else if (c78768 == c787610 && c78769.f21761 == null) {
                            int iM132434 = iM132442 - c787610.m13243();
                            c78743.m13218(iM132434 - c78743.m13234(), iM132434);
                            m3901(i3, c7861, c78743, z);
                        } else if (z2 && !c78743.m13230()) {
                            m3900(i3, c7861, c78743, z);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && c78743.f21727 >= 0 && c78743.f21726 >= 0) {
                    if (c78743.f21740 == 8 || (c78743.f21731 == 0 && c78743.f21754 == 0.0f)) {
                        if (!c78743.m13230() && !c78743.f21714 && z2 && !c78743.m13230()) {
                            m3899(i3, c7874, c7861, c78743, z);
                        }
                    }
                }
            }
        }
        c7874.f21729 = true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static C2156 m3902(C7874 c7874, int i, ArrayList arrayList, C2156 c2156) {
        int i2;
        int i3 = i == 0 ? c7874.f21746 : c7874.f21747;
        if (i3 != -1 && (c2156 == null || i3 != c2156.f6372)) {
            int i4 = 0;
            while (true) {
                if (i4 >= arrayList.size()) {
                    break;
                }
                C2156 c21562 = (C2156) arrayList.get(i4);
                if (c21562.f6372 == i3) {
                    if (c2156 != null) {
                        c2156.m3895(i, c21562);
                        arrayList.remove(c2156);
                    }
                    c2156 = c21562;
                } else {
                    i4++;
                }
            }
        } else if (i3 != -1) {
            return c2156;
        }
        if (c2156 == null) {
            if (c7874 instanceof AbstractC7881) {
                AbstractC7881 abstractC7881 = (AbstractC7881) c7874;
                int i5 = 0;
                while (true) {
                    if (i5 >= abstractC7881.f21845) {
                        i2 = -1;
                        break;
                    }
                    C7874 c78742 = abstractC7881.f21846[i5];
                    if ((i == 0 && (i2 = c78742.f21746) != -1) || (i == 1 && (i2 = c78742.f21747) != -1)) {
                        break;
                    }
                    i5++;
                }
                if (i2 != -1) {
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList.size()) {
                            break;
                        }
                        C2156 c21563 = (C2156) arrayList.get(i6);
                        if (c21563.f6372 == i2) {
                            c2156 = c21563;
                            break;
                        }
                        i6++;
                    }
                }
            }
            if (c2156 == null) {
                c2156 = new C2156();
                c2156.f6373 = new ArrayList();
                c2156.f6370 = null;
                c2156.f6369 = -1;
                int i7 = C2156.f6368;
                C2156.f6368 = i7 + 1;
                c2156.f6372 = i7;
                c2156.f6371 = i;
            }
            arrayList.add(c2156);
        }
        ArrayList arrayList2 = c2156.f6373;
        if (arrayList2.contains(c7874)) {
            return c2156;
        }
        arrayList2.add(c7874);
        if (c7874 instanceof C7884) {
            C7884 c7884 = (C7884) c7874;
            c7884.f21853.m13245(c7884.f21850 == 0 ? 1 : 0, c2156, arrayList);
        }
        int i8 = c2156.f6372;
        if (i == 0) {
            c7874.f21746 = i8;
            c7874.f21711.m13245(i, c2156, arrayList);
            c7874.f21701.m13245(i, c2156, arrayList);
        } else {
            c7874.f21747 = i8;
            c7874.f21710.m13245(i, c2156, arrayList);
            c7874.f21703.m13245(i, c2156, arrayList);
            c7874.f21700.m13245(i, c2156, arrayList);
        }
        c7874.f21699.m13245(i, c2156, arrayList);
        return c2156;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static boolean m3903(C7874 c7874) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2;
        ConstraintWidget$DimensionBehaviour[] constraintWidget$DimensionBehaviourArr = c7874.f21696;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = constraintWidget$DimensionBehaviourArr[0];
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = constraintWidget$DimensionBehaviourArr[1];
        C7874 c78742 = c7874.f21692;
        C7873 c7873 = c78742 != null ? (C7873) c78742 : null;
        if (c7873 != null) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5 = c7873.f21696[0];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        if (c7873 != null) {
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = c7873.f21696[1];
            ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour8 = ConstraintWidget$DimensionBehaviour.FIXED;
        }
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour9 = ConstraintWidget$DimensionBehaviour.FIXED;
        boolean z = constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour9 || c7874.mo13215() || constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || (constraintWidget$DimensionBehaviour3 == (constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) && c7874.f21731 == 0 && c7874.f21754 == 0.0f && c7874.m13227(0)) || (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour2 && c7874.f21731 == 1 && c7874.m13231(0, c7874.m13234()));
        boolean z2 = constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour9 || c7874.mo13214() || constraintWidget$DimensionBehaviour4 == ConstraintWidget$DimensionBehaviour.WRAP_CONTENT || (constraintWidget$DimensionBehaviour4 == (constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT) && c7874.f21723 == 0 && c7874.f21754 == 0.0f && c7874.m13227(1)) || (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour && c7874.f21723 == 1 && c7874.m13231(1, c7874.m13238()));
        return (c7874.f21754 > 0.0f && (z || z2)) || (z && z2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static boolean m3904(ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3, ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4) {
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour5;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour6;
        ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour7 = ConstraintWidget$DimensionBehaviour.FIXED;
        return (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour7 || constraintWidget$DimensionBehaviour3 == (constraintWidget$DimensionBehaviour6 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || (constraintWidget$DimensionBehaviour3 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour6)) || (constraintWidget$DimensionBehaviour4 == constraintWidget$DimensionBehaviour7 || constraintWidget$DimensionBehaviour4 == (constraintWidget$DimensionBehaviour5 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT) || (constraintWidget$DimensionBehaviour4 == ConstraintWidget$DimensionBehaviour.MATCH_PARENT && constraintWidget$DimensionBehaviour2 != constraintWidget$DimensionBehaviour5));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static void m3905(int i, C7874 c7874, C7861 c7861, C7874 c78742) {
        float f = c78742.f21742;
        C7876 c7876 = c78742.f21710;
        int iM13243 = c7876.m13243() + c7876.f21761.m13244();
        C7876 c78762 = c78742.f21700;
        int iM13244 = c78762.f21761.m13244() - c78762.m13243();
        if (iM13244 >= iM13243) {
            int iM13238 = c78742.m13238();
            if (c78742.f21740 != 8) {
                int i2 = c78742.f21723;
                if (i2 == 2) {
                    iM13238 = (int) (f * 0.5f * (c7874 instanceof C7873 ? c7874.m13238() : c7874.f21692.m13238()));
                } else if (i2 == 0) {
                    iM13238 = iM13244 - iM13243;
                }
                iM13238 = Math.max(c78742.f21725, iM13238);
                int i3 = c78742.f21709;
                if (i3 > 0) {
                    iM13238 = Math.min(i3, iM13238);
                }
            }
            int i4 = iM13243 + ((int) ((f * ((iM13244 - iM13243) - iM13238)) + 0.5f));
            c78742.m13210(i4, iM13238 + i4);
            m3906(i + 1, c7861, c78742);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean] */
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static void m3906(int i, C7861 c7861, C7874 c7874) {
        boolean z;
        C7876 c7876;
        C7876 c78762;
        float f;
        C7876 c78763;
        C7876 c78764;
        if (c7874.f21728) {
            return;
        }
        if (!(c7874 instanceof C7873) && c7874.m13216() && m3903(c7874)) {
            C7873.m13193(c7874, c7861, new C2149());
        }
        C7876 c7876Mo13240 = c7874.mo13240(ConstraintAnchor$Type.TOP);
        C7876 c7876Mo132402 = c7874.mo13240(ConstraintAnchor$Type.BOTTOM);
        int iM13244 = c7876Mo13240.m13244();
        int iM132442 = c7876Mo132402.m13244();
        HashSet<C7876> hashSet = c7876Mo13240.f21766;
        char c = 1;
        if (hashSet != null && c7876Mo13240.f21764) {
            for (C7876 c78765 : hashSet) {
                C7874 c78742 = c78765.f21763;
                int i2 = i + 1;
                boolean zM3903 = m3903(c78742);
                C7876 c78766 = c78742.f21710;
                C7876 c78767 = c78742.f21700;
                if (c78742.m13216() && zM3903) {
                    f = 0.0f;
                    C7873.m13193(c78742, c7861, new C2149());
                } else {
                    f = 0.0f;
                }
                char c2 = ((c78765 == c78766 && (c78764 = c78767.f21761) != null && c78764.f21764) || (c78765 == c78767 && (c78763 = c78766.f21761) != null && c78763.f21764)) ? c : (char) 0;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = c78742.f21696[c];
                char c3 = c;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour != constraintWidget$DimensionBehaviour2 || zM3903) {
                    if (!c78742.m13216()) {
                        if (c78765 == c78766 && c78767.f21761 == null) {
                            int iM13243 = c78766.m13243() + iM13244;
                            c78742.m13210(iM13243, c78742.m13238() + iM13243);
                            m3906(i2, c7861, c78742);
                        } else if (c78765 == c78767 && c78766.f21761 == null) {
                            int iM132432 = iM13244 - c78767.m13243();
                            c78742.m13210(iM132432 - c78742.m13238(), iM132432);
                            m3906(i2, c7861, c78742);
                        } else if (c2 != 0 && !c78742.m13217()) {
                            m3898(i2, c7861, c78742);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour == constraintWidget$DimensionBehaviour2 && c78742.f21709 >= 0 && c78742.f21725 >= 0 && ((c78742.f21740 == 8 || (c78742.f21723 == 0 && c78742.f21754 == f)) && !c78742.m13217() && !c78742.f21714 && c2 != 0 && !c78742.m13217())) {
                    m3905(i2, c7874, c7861, c78742);
                }
                c = c3;
            }
        }
        ?? r17 = c;
        if (c7874 instanceof C7884) {
            return;
        }
        HashSet<C7876> hashSet2 = c7876Mo132402.f21766;
        if (hashSet2 != null && c7876Mo132402.f21764) {
            for (C7876 c78768 : hashSet2) {
                C7874 c78743 = c78768.f21763;
                int i3 = i + 1;
                boolean zM39032 = m3903(c78743);
                C7876 c78769 = c78743.f21710;
                C7876 c787610 = c78743.f21700;
                if (c78743.m13216() && zM39032) {
                    C7873.m13193(c78743, c7861, new C2149());
                }
                ?? r11 = ((c78768 == c78769 && (c78762 = c787610.f21761) != null && c78762.f21764) || (c78768 == c787610 && (c7876 = c78769.f21761) != null && c7876.f21764)) ? r17 == true ? 1 : 0 : 0;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour3 = c78743.f21696[r17 == true ? 1 : 0];
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour4 = ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT;
                if (constraintWidget$DimensionBehaviour3 != constraintWidget$DimensionBehaviour4 || zM39032) {
                    if (!c78743.m13216()) {
                        if (c78768 == c78769 && c787610.f21761 == null) {
                            int iM132433 = c78769.m13243() + iM132442;
                            c78743.m13210(iM132433, c78743.m13238() + iM132433);
                            m3906(i3, c7861, c78743);
                        } else if (c78768 == c787610 && c78769.f21761 == null) {
                            int iM132434 = iM132442 - c787610.m13243();
                            c78743.m13210(iM132434 - c78743.m13238(), iM132434);
                            m3906(i3, c7861, c78743);
                        } else if (r11 != 0 && !c78743.m13217()) {
                            m3898(i3, c7861, c78743);
                        }
                    }
                } else if (constraintWidget$DimensionBehaviour3 == constraintWidget$DimensionBehaviour4 && c78743.f21709 >= 0 && c78743.f21725 >= 0 && (c78743.f21740 == 8 || (c78743.f21723 == 0 && c78743.f21754 == 0.0f))) {
                    if (!c78743.m13217() && !c78743.f21714 && r11 != 0 && !c78743.m13217()) {
                        m3905(i3, c7874, c7861, c78743);
                    }
                }
            }
        }
        C7876 c7876Mo132403 = c7874.mo13240(ConstraintAnchor$Type.BASELINE);
        if (c7876Mo132403.f21766 != null && c7876Mo132403.f21764) {
            int iM132443 = c7876Mo132403.m13244();
            for (C7876 c787611 : c7876Mo132403.f21766) {
                C7874 c78744 = c787611.f21763;
                int i4 = i + 1;
                boolean zM39033 = m3903(c78744);
                C7876 c787612 = c78744.f21703;
                if (c78744.m13216() && zM39033) {
                    C7873.m13193(c78744, c7861, new C2149());
                }
                if (c78744.f21696[r17 == true ? 1 : 0] != ConstraintWidget$DimensionBehaviour.MATCH_CONSTRAINT || zM39033) {
                    if (!c78744.m13216()) {
                        if (c787611 == c787612) {
                            int iM132435 = c787611.m13243() + iM132443;
                            if (c78744.f21715) {
                                int i5 = iM132435 - c78744.f21757;
                                int i6 = c78744.f21755 + i5;
                                c78744.f21756 = i5;
                                c78744.f21710.m13251(i5);
                                c78744.f21700.m13251(i6);
                                c787612.m13251(iM132435);
                                z = r17 == true ? 1 : 0;
                                c78744.f21737 = z;
                            } else {
                                z = r17 == true ? 1 : 0;
                            }
                            m3906(i4, c7861, c78744);
                        }
                        r17 = z;
                    }
                }
                z = r17 == true ? 1 : 0;
                r17 = z;
            }
        }
        c7874.f21728 = r17;
    }
}
