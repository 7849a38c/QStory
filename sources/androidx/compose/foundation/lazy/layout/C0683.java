package androidx.compose.foundation.lazy.layout;

import androidx.activity.compose.C0002;
import androidx.collection.AbstractC0285;
import androidx.collection.C0235;
import androidx.compose.runtime.AbstractC1367;
import androidx.compose.runtime.C1324;
import androidx.compose.runtime.C1334;
import androidx.compose.runtime.C1369;
import androidx.compose.runtime.C1389;
import androidx.compose.runtime.InterfaceC1373;
import androidx.compose.runtime.internal.C1242;
import java.util.Map;
import p052.InterfaceC6539;
import p052.InterfaceC6554;
import p116.AbstractC7344;
import p116.C7335;
import p116.C7340;
import p116.InterfaceC7334;
import p116.InterfaceC7336;
import p116.InterfaceC7341;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0683 implements InterfaceC7341, InterfaceC7336 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C7335 f1907;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C0235 f1908;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C7340 f1909;

    public C0683(InterfaceC7341 interfaceC7341, Map map, C7335 c7335) {
        C0723 c0723 = new C0723(interfaceC7341, 3);
        C1334 c1334 = AbstractC7344.f19578;
        this.f1909 = new C7340(map, c0723);
        this.f1907 = c7335;
        C0235 c0235 = AbstractC0285.f997;
        this.f1908 = new C0235();
    }

    @Override // p116.InterfaceC7341
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final InterfaceC7334 mo1471(String str, InterfaceC6539 interfaceC6539) {
        return this.f1909.mo1471(str, interfaceC6539);
    }

    @Override // p116.InterfaceC7336
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void mo1472(Object obj, C1242 c1242, InterfaceC1373 interfaceC1373, int i) {
        int i2;
        C1324 c1324 = (C1324) interfaceC1373;
        c1324.m2381(-858296452);
        if ((i & 6) == 0) {
            i2 = (c1324.m2368(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c1324.m2368(c1242) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= c1324.m2368(this) ? 256 : 128;
        }
        if (c1324.m2333(i2 & 1, (i2 & 147) != 146)) {
            this.f1907.mo1472(obj, c1242, c1324, i2 & 126);
            boolean zM2368 = c1324.m2368(this) | c1324.m2368(obj);
            Object objM2335 = c1324.m2335();
            if (zM2368 || objM2335 == C1369.f3973) {
                objM2335 = new C0002(this, 11, obj);
                c1324.m2376(objM2335);
            }
            AbstractC1367.m2475(obj, (InterfaceC6554) objM2335, c1324);
        } else {
            c1324.m2329();
        }
        C1389 c1389M2365 = c1324.m2365();
        if (c1389M2365 != null) {
            c1389M2365.f4033 = new C0695(this, obj, c1242, i, 1);
        }
    }

    @Override // p116.InterfaceC7341
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Object mo1473(String str) {
        return this.f1909.mo1473(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
    @Override // p116.InterfaceC7341
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map mo1474() {
        /*
            r14 = this;
            androidx.collection.飘花落叶言子世兰楪哲苏 r0 = r14.f1908
            java.lang.Object[] r1 = r0.f1000
            long[] r0 = r0.f1001
            int r2 = r0.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L51
            r3 = 0
            r4 = r3
        Ld:
            r5 = r0[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L4c
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L27:
            if (r9 >= r7) goto L4a
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L46
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]
            飘花落叶言子世哲苏兰楪.飘花落叶言子楪世兰苏哲 r11 = r14.f1907
            androidx.collection.飘花落叶言子世兰楪苏哲 r12 = r11.f19556
            java.lang.Object r12 = r12.m757(r10)
            if (r12 != 0) goto L46
            java.util.Map r11 = r11.f19558
            r11.remove(r10)
        L46:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L27
        L4a:
            if (r7 != r8) goto L51
        L4c:
            if (r4 == r2) goto L51
            int r4 = r4 + 1
            goto Ld
        L51:
            飘花落叶言子世哲苏兰楪.飘花落叶言子楪苏世兰哲 r14 = r14.f1909
            java.util.Map r14 = r14.mo1474()
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.layout.C0683.mo1474():java.util.Map");
    }

    @Override // p116.InterfaceC7341
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean mo1475(Object obj) {
        return this.f1909.mo1475(obj);
    }
}
