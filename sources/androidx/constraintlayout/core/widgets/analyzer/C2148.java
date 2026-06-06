package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;
import java.util.Iterator;
import p007.AbstractC6133;
import p203.C7873;
import p203.C7874;
import p203.C7876;

/* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.analyzer.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2148 extends AbstractC2154 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final ArrayList f6340;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public int f6341;

    public C2148(C7874 c7874, int i) {
        C7874 c78742;
        super(c7874);
        ArrayList<AbstractC2154> arrayList = new ArrayList();
        this.f6340 = arrayList;
        this.f6356 = i;
        C7874 c78743 = this.f6360;
        C7874 c7874M13233 = c78743.m13233(i);
        while (true) {
            c78742 = c78743;
            c78743 = c7874M13233;
            if (c78743 == null) {
                break;
            } else {
                c7874M13233 = c78743.m13233(this.f6356);
            }
        }
        this.f6360 = c78742;
        int i2 = this.f6356;
        arrayList.add(i2 == 0 ? c78742.f21718 : i2 == 1 ? c78742.f21717 : null);
        C7874 c7874M13239 = c78742.m13239(this.f6356);
        while (c7874M13239 != null) {
            int i3 = this.f6356;
            arrayList.add(i3 == 0 ? c7874M13239.f21718 : i3 == 1 ? c7874M13239.f21717 : null);
            c7874M13239 = c7874M13239.m13239(this.f6356);
        }
        for (AbstractC2154 abstractC2154 : arrayList) {
            int i4 = this.f6356;
            if (i4 == 0) {
                abstractC2154.f6360.f21720 = this;
            } else if (i4 == 1) {
                abstractC2154.f6360.f21719 = this;
            }
        }
        if (this.f6356 == 0 && ((C7873) this.f6360.f21692).f21676 && arrayList.size() > 1) {
            this.f6360 = ((AbstractC2154) AbstractC6133.m11555(1, arrayList)).f6360;
        }
        int i5 = this.f6356;
        C7874 c78744 = this.f6360;
        this.f6341 = i5 == 0 ? c78744.f21753 : c78744.f21749;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f6356 == 0 ? "horizontal : " : "vertical : ");
        for (AbstractC2154 abstractC2154 : this.f6340) {
            sb.append("<");
            sb.append(abstractC2154);
            sb.append("> ");
        }
        return sb.toString();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void mo3879() {
        this.f6359 = null;
        Iterator it = this.f6340.iterator();
        while (it.hasNext()) {
            ((AbstractC2154) it.next()).mo3879();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void mo3880() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f6340;
            if (i >= arrayList.size()) {
                return;
            }
            ((AbstractC2154) arrayList.get(i)).mo3880();
            i++;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void mo3881() {
        ArrayList arrayList = this.f6340;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC2154) it.next()).mo3881();
        }
        int size = arrayList.size();
        if (size < 1) {
            return;
        }
        C7874 c7874 = ((AbstractC2154) arrayList.get(0)).f6360;
        C7874 c78742 = ((AbstractC2154) arrayList.get(size - 1)).f6360;
        int i = this.f6356;
        C2145 c2145 = this.f6364;
        C2145 c21452 = this.f6362;
        if (i == 0) {
            C7876 c7876 = c7874.f21711;
            C7876 c78762 = c78742.f21701;
            C2145 c2145M3890 = AbstractC2154.m3890(c7876, 0);
            int iM13243 = c7876.m13243();
            C7874 c7874M3883 = m3883();
            if (c7874M3883 != null) {
                iM13243 = c7874M3883.f21711.m13243();
            }
            if (c2145M3890 != null) {
                AbstractC2154.m3888(c21452, c2145M3890, iM13243);
            }
            C2145 c2145M38902 = AbstractC2154.m3890(c78762, 0);
            int iM132432 = c78762.m13243();
            C7874 c7874M3882 = m3882();
            if (c7874M3882 != null) {
                iM132432 = c7874M3882.f21701.m13243();
            }
            if (c2145M38902 != null) {
                AbstractC2154.m3888(c2145, c2145M38902, -iM132432);
            }
        } else {
            C7876 c78763 = c7874.f21710;
            C7876 c78764 = c78742.f21700;
            C2145 c2145M38903 = AbstractC2154.m3890(c78763, 1);
            int iM132433 = c78763.m13243();
            C7874 c7874M38832 = m3883();
            if (c7874M38832 != null) {
                iM132433 = c7874M38832.f21710.m13243();
            }
            if (c2145M38903 != null) {
                AbstractC2154.m3888(c21452, c2145M38903, iM132433);
            }
            C2145 c2145M38904 = AbstractC2154.m3890(c78764, 1);
            int iM132434 = c78764.m13243();
            C7874 c7874M38822 = m3882();
            if (c7874M38822 != null) {
                iM132434 = c7874M38822.f21700.m13243();
            }
            if (c2145M38904 != null) {
                AbstractC2154.m3888(c2145, c2145M38904, -iM132434);
            }
        }
        c21452.f6325 = this;
        c2145.f6325 = this;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00de  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.InterfaceC2147
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo3871(androidx.constraintlayout.core.widgets.analyzer.InterfaceC2147 r27) {
        /*
            Method dump skipped, instruction units count: 954
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.analyzer.C2148.mo3871(androidx.constraintlayout.core.widgets.analyzer.飘花落叶言子楪世哲兰苏):void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final C7874 m3882() {
        ArrayList arrayList = this.f6340;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C7874 c7874 = ((AbstractC2154) arrayList.get(size)).f6360;
            if (c7874.f21740 != 8) {
                return c7874;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final C7874 m3883() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f6340;
            if (i >= arrayList.size()) {
                return null;
            }
            C7874 c7874 = ((AbstractC2154) arrayList.get(i)).f6360;
            if (c7874.f21740 != 8) {
                return c7874;
            }
            i++;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final boolean mo3884() {
        ArrayList arrayList = this.f6340;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((AbstractC2154) arrayList.get(i)).mo3884()) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.AbstractC2154
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final long mo3885() {
        ArrayList arrayList = this.f6340;
        int size = arrayList.size();
        long jMo3885 = 0;
        for (int i = 0; i < size; i++) {
            AbstractC2154 abstractC2154 = (AbstractC2154) arrayList.get(i);
            jMo3885 = ((long) abstractC2154.f6364.f6320) + abstractC2154.mo3885() + jMo3885 + ((long) abstractC2154.f6362.f6320);
        }
        return jMo3885;
    }
}
