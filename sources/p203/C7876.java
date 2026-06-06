package p203;

import androidx.constraintlayout.core.SolverVariable$Type;
import androidx.constraintlayout.core.widgets.ConstraintAnchor$Type;
import androidx.constraintlayout.core.widgets.analyzer.AbstractC2157;
import androidx.constraintlayout.core.widgets.analyzer.C2156;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p206.C7904;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子苏兰楪哲世.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7876 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public C7876 f21761;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final ConstraintAnchor$Type f21762;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7874 f21763;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public boolean f21764;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f21765;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public C7904 f21769;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public HashSet f21766 = null;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public int f21768 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public int f21767 = Integer.MIN_VALUE;

    public C7876(C7874 c7874, ConstraintAnchor$Type constraintAnchor$Type) {
        this.f21763 = c7874;
        this.f21762 = constraintAnchor$Type;
    }

    public final String toString() {
        return this.f21763.f21752 + ":" + this.f21762.toString();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C7876 m13242() {
        ConstraintAnchor$Type constraintAnchor$Type = this.f21762;
        int iOrdinal = constraintAnchor$Type.ordinal();
        C7874 c7874 = this.f21763;
        switch (iOrdinal) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return c7874.f21701;
            case 2:
                return c7874.f21700;
            case 3:
                return c7874.f21711;
            case 4:
                return c7874.f21710;
            default:
                C5880.m11224(constraintAnchor$Type.name());
                return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int m13243() {
        C7876 c7876;
        if (this.f21763.f21740 == 8) {
            return 0;
        }
        int i = this.f21767;
        return (i == Integer.MIN_VALUE || (c7876 = this.f21761) == null || c7876.f21763.f21740 != 8) ? this.f21768 : i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int m13244() {
        if (this.f21764) {
            return this.f21765;
        }
        return 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m13245(int i, C2156 c2156, ArrayList arrayList) {
        HashSet hashSet = this.f21766;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                AbstractC2157.m3902(((C7876) it.next()).f21763, i, arrayList, c2156);
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean m13246(C7876 c7876, int i, int i2, boolean z) {
        if (c7876 == null) {
            m13253();
            return true;
        }
        if (!z && !m13252(c7876)) {
            return false;
        }
        this.f21761 = c7876;
        if (c7876.f21766 == null) {
            c7876.f21766 = new HashSet();
        }
        HashSet hashSet = this.f21761.f21766;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.f21768 = i;
        this.f21767 = i2;
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13247(C7876 c7876, int i) {
        m13246(c7876, i, Integer.MIN_VALUE, false);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final boolean m13248() {
        return this.f21761 != null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final boolean m13249() {
        HashSet hashSet = this.f21766;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((C7876) it.next()).m13242().m13248()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final void m13250() {
        C7904 c7904 = this.f21769;
        if (c7904 == null) {
            this.f21769 = new C7904(SolverVariable$Type.UNRESTRICTED);
        } else {
            c7904.m13326();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m13251(int i) {
        this.f21765 = i;
        this.f21764 = true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0070 A[RETURN] */
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m13252(p203.C7876 r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L5
            goto L72
        L5:
            飘花落叶言子苏兰楪哲世.飘花落叶言子楪世兰苏哲 r1 = r5.f21763
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r5 = r5.f21762
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r2 = r4.f21762
            r3 = 1
            if (r5 != r2) goto L1d
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r5 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE
            if (r2 != r5) goto L70
            boolean r5 = r1.f21715
            if (r5 == 0) goto L72
            飘花落叶言子苏兰楪哲世.飘花落叶言子楪世兰苏哲 r4 = r4.f21763
            boolean r4 = r4.f21715
            if (r4 != 0) goto L70
            goto L72
        L1d:
            int r4 = r2.ordinal()
            switch(r4) {
                case 0: goto L72;
                case 1: goto L5a;
                case 2: goto L42;
                case 3: goto L5a;
                case 4: goto L42;
                case 5: goto L39;
                case 6: goto L2c;
                case 7: goto L72;
                case 8: goto L72;
                default: goto L24;
            }
        L24:
            java.lang.String r4 = r2.name()
            top.suzhelan.qstory.hook.item.C5880.m11224(r4)
            return r0
        L2c:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE
            if (r5 == r4) goto L72
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_X
            if (r5 == r4) goto L72
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_Y
            if (r5 == r4) goto L72
            goto L70
        L39:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT
            if (r5 == r4) goto L72
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT
            if (r5 != r4) goto L70
            goto L72
        L42:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP
            if (r5 == r4) goto L4d
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM
            if (r5 != r4) goto L4b
            goto L4d
        L4b:
            r4 = r0
            goto L4e
        L4d:
            r4 = r3
        L4e:
            boolean r1 = r1 instanceof p203.C7884
            if (r1 == 0) goto L59
            if (r4 != 0) goto L70
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_Y
            if (r5 != r4) goto L72
            goto L70
        L59:
            return r4
        L5a:
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT
            if (r5 == r4) goto L65
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT
            if (r5 != r4) goto L63
            goto L65
        L63:
            r4 = r0
            goto L66
        L65:
            r4 = r3
        L66:
            boolean r1 = r1 instanceof p203.C7884
            if (r1 == 0) goto L71
            if (r4 != 0) goto L70
            androidx.constraintlayout.core.widgets.ConstraintAnchor$Type r4 = androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_X
            if (r5 != r4) goto L72
        L70:
            return r3
        L71:
            return r4
        L72:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p203.C7876.m13252(飘花落叶言子苏兰楪哲世.飘花落叶言子楪世哲苏兰):boolean");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m13253() {
        HashSet hashSet;
        C7876 c7876 = this.f21761;
        if (c7876 != null && (hashSet = c7876.f21766) != null) {
            hashSet.remove(this);
            if (this.f21761.f21766.size() == 0) {
                this.f21761.f21766 = null;
            }
        }
        this.f21766 = null;
        this.f21761 = null;
        this.f21768 = 0;
        this.f21767 = Integer.MIN_VALUE;
        this.f21764 = false;
        this.f21765 = 0;
    }
}
