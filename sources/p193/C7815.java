package p193;

import android.graphics.Paint;
import android.text.TextPaint;
import androidx.compose.runtime.C1362;
import androidx.compose.ui.graphics.AbstractC1581;
import androidx.compose.ui.graphics.AbstractC1598;
import androidx.compose.ui.graphics.C1570;
import androidx.compose.ui.graphics.C1599;
import androidx.compose.ui.graphics.C1609;
import androidx.compose.ui.graphics.drawscope.AbstractC1505;
import androidx.compose.ui.graphics.drawscope.C1509;
import androidx.compose.ui.graphics.drawscope.C1510;
import io.ktor.util.C4210;
import kotlin.jvm.internal.AbstractC4394;
import p112.C7322;
import p209.C7926;

/* JADX INFO: renamed from: 飘花落叶言子苏世兰楪哲.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7815 extends TextPaint {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public AbstractC1598 f21340;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public C1599 f21341;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public C1570 f21342;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f21343;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public C7926 f21344;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public C1609 f21345;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public C7322 f21346;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public C1362 f21347;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public AbstractC1505 f21348;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m13141(C1570 c1570) {
        if (c1570 == null || AbstractC4394.m8917(this.f21342, c1570)) {
            return;
        }
        this.f21342 = c1570;
        if (c1570.equals(C1570.f4615)) {
            clearShadowLayer();
            return;
        }
        C1570 c15702 = this.f21342;
        float f = c15702.f4616;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, Float.intBitsToFloat((int) (c15702.f4617 >> 32)), Float.intBitsToFloat((int) (this.f21342.f4617 & 4294967295L)), AbstractC1581.m2863(this.f21342.f4618));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m13142(AbstractC1505 abstractC1505) {
        if (abstractC1505 == null || AbstractC4394.m8917(this.f21348, abstractC1505)) {
            return;
        }
        this.f21348 = abstractC1505;
        if (abstractC1505.equals(C1510.f4294)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(abstractC1505 instanceof C1509)) {
            C4210.m8621();
            return;
        }
        m13146().m2958(1);
        C1509 c1509 = (C1509) abstractC1505;
        m13146().m2957(c1509.f4293);
        C1609 c1609M13146 = m13146();
        ((Paint) c1609M13146.f4715).setStrokeMiter(c1509.f4292);
        m13146().m2955(c1509.f4290);
        m13146().m2956(c1509.f4291);
        m13146().m2961(null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m13143(long j) {
        C1599 c1599 = this.f21341;
        if ((c1599 == null ? false : C1599.m2939(c1599.f4699, j)) || j == 16) {
            return;
        }
        this.f21341 = new C1599(j);
        setColor(AbstractC1581.m2863(j));
        this.f21347 = null;
        this.f21340 = null;
        this.f21346 = null;
        setShader(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m13144(androidx.compose.ui.graphics.AbstractC1598 r4, long r5, float r7) {
        /*
            r3 = this;
            r0 = 0
            if (r4 != 0) goto Ld
            r3.f21347 = r0
            r3.f21340 = r0
            r3.f21346 = r0
            r3.setShader(r0)
            return
        Ld:
            boolean r1 = r4 instanceof androidx.compose.ui.graphics.C1571
            if (r1 == 0) goto L1d
            androidx.compose.ui.graphics.飘花落叶言子世兰苏哲楪 r4 = (androidx.compose.ui.graphics.C1571) r4
            long r4 = r4.f4619
            long r4 = com.bumptech.glide.AbstractC3056.m6660(r7, r4)
            r3.m13143(r4)
            return
        L1d:
            boolean r1 = r4 instanceof androidx.compose.ui.graphics.AbstractC1574
            if (r1 == 0) goto L6d
            androidx.compose.ui.graphics.飘花落叶言子楪兰世苏哲 r1 = r3.f21340
            boolean r1 = kotlin.jvm.internal.AbstractC4394.m8917(r1, r4)
            if (r1 == 0) goto L37
            飘花落叶言子世哲兰楪苏.飘花落叶言子楪世兰苏哲 r1 = r3.f21346
            if (r1 != 0) goto L2f
            r1 = 0
            goto L35
        L2f:
            long r1 = r1.f19531
            boolean r1 = p112.C7322.m12489(r1, r5)
        L35:
            if (r1 != 0) goto L54
        L37:
            r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 == 0) goto L54
            r3.f21340 = r4
            飘花落叶言子世哲兰楪苏.飘花落叶言子楪世兰苏哲 r1 = new 飘花落叶言子世哲兰楪苏.飘花落叶言子楪世兰苏哲
            r1.<init>(r5)
            r3.f21346 = r1
            io.modelcontextprotocol.kotlin.sdk.shared.飘花落叶言子楪世兰苏哲 r1 = new io.modelcontextprotocol.kotlin.sdk.shared.飘花落叶言子楪世兰苏哲
            r1.<init>(r4, r5)
            androidx.compose.runtime.飘花落叶言子楪兰苏哲世 r4 = androidx.compose.runtime.AbstractC1367.m2486(r1)
            r3.f21347 = r4
        L54:
            androidx.compose.ui.graphics.飘花落叶言子楪苏世兰哲 r4 = r3.m13146()
            androidx.compose.runtime.飘花落叶言子楪兰苏哲世 r5 = r3.f21347
            if (r5 == 0) goto L63
            java.lang.Object r5 = r5.getValue()
            android.graphics.Shader r5 = (android.graphics.Shader) r5
            goto L64
        L63:
            r5 = r0
        L64:
            r4.m2962(r5)
            r3.f21341 = r0
            p193.AbstractC7825.m13152(r3, r7)
            return
        L6d:
            io.ktor.util.C4210.m8621()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p193.C7815.m13144(androidx.compose.ui.graphics.飘花落叶言子楪兰世苏哲, long, float):void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m13145(int i) {
        if (i == this.f21343) {
            return;
        }
        m13146().m2960(i);
        this.f21343 = i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C1609 m13146() {
        C1609 c1609 = this.f21345;
        if (c1609 != null) {
            return c1609;
        }
        C1609 c16092 = new C1609(this);
        this.f21345 = c16092;
        return c16092;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m13147(C7926 c7926) {
        if (c7926 == null || AbstractC4394.m8917(this.f21344, c7926)) {
            return;
        }
        this.f21344 = c7926;
        int i = c7926.f21963;
        setUnderlineText((i | 1) == i);
        int i2 = this.f21344.f21963;
        setStrikeThruText((i2 | 2) == i2);
    }
}
