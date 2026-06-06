package androidx.compose.ui.text;

import p205.C7894;
import p205.C7896;
import p209.C7921;
import p209.C7923;
import p209.C7928;

/* JADX INFO: renamed from: androidx.compose.ui.text.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2056 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final /* synthetic */ int f6091 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final long f6092;

    static {
        C7896[] c7896Arr = C7894.f21868;
        f6092 = C7894.f21867;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C2064 m3773(C2064 c2064, int i, int i2, long j, C7923 c7923, C2055 c2055, C7928 c7928, int i3, int i4, C7921 c7921) {
        long j2;
        int i5 = i;
        int i6 = i2;
        long j3 = j;
        C7923 c79232 = c7923;
        C2055 c20552 = c2055;
        C7928 c79282 = c7928;
        int i7 = i3;
        int i8 = i4;
        C7921 c79212 = c7921;
        if (i5 == 0 || i5 == c2064.f6112) {
            C7896[] c7896Arr = C7894.f21868;
            if ((j3 & 1095216660480L) == 0) {
                j2 = 0;
            } else {
                j2 = 0;
                if (C7894.m13304(j3, c2064.f6110)) {
                }
            }
            if ((c79232 == null || c79232.equals(c2064.f6109)) && ((i6 == 0 || i6 == c2064.f6111) && ((c20552 == null || c20552.equals(c2064.f6108)) && ((c79282 == null || c79282.equals(c2064.f6107)) && ((i7 == 0 || i7 == c2064.f6114) && ((i8 == 0 || i8 == c2064.f6113) && (c79212 == null || c79212.equals(c2064.f6115)))))))) {
                return c2064;
            }
        } else {
            j2 = 0;
        }
        C7896[] c7896Arr2 = C7894.f21868;
        if ((j3 & 1095216660480L) == j2) {
            j3 = c2064.f6110;
        }
        if (c79232 == null) {
            c79232 = c2064.f6109;
        }
        if (i5 == 0) {
            i5 = c2064.f6112;
        }
        if (i6 == 0) {
            i6 = c2064.f6111;
        }
        C2055 c20553 = c2064.f6108;
        if (c20553 != null && c20552 == null) {
            c20552 = c20553;
        }
        if (c79282 == null) {
            c79282 = c2064.f6107;
        }
        if (i7 == 0) {
            i7 = c2064.f6114;
        }
        if (i8 == 0) {
            i8 = c2064.f6113;
        }
        if (c79212 == null) {
            c79212 = c2064.f6115;
        }
        return new C2064(i5, i6, j3, c79232, c20552, c79282, i7, i8, c79212);
    }
}
