package p183;

import java.util.Iterator;

/* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7761 extends AbstractC7758 implements Iterator {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public C7760 f21063;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ int f21064;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public C7760 f21065;

    public C7761(C7760 c7760, C7760 c77602, int i) {
        this.f21064 = i;
        this.f21065 = c77602;
        this.f21063 = c7760;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f21063 != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C7760 c7760 = this.f21063;
        C7760 c77602 = this.f21065;
        this.f21063 = (c7760 == c77602 || c77602 == null) ? null : m13077(c7760);
        return c7760;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7760 m13077(C7760 c7760) {
        switch (this.f21064) {
            case 0:
                return c7760.f21061;
            default:
                return c7760.f21059;
        }
    }

    @Override // p183.AbstractC7758
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo13076(C7760 c7760) {
        C7760 c77602;
        C7760 c7760M13077 = null;
        if (this.f21065 == c7760 && c7760 == this.f21063) {
            this.f21063 = null;
            this.f21065 = null;
        }
        C7760 c77603 = this.f21065;
        if (c77603 == c7760) {
            switch (this.f21064) {
                case 0:
                    c77602 = c77603.f21059;
                    break;
                default:
                    c77602 = c77603.f21061;
                    break;
            }
            this.f21065 = c77602;
        }
        C7760 c77604 = this.f21063;
        if (c77604 == c7760) {
            C7760 c77605 = this.f21065;
            if (c77604 != c77605 && c77605 != null) {
                c7760M13077 = m13077(c77604);
            }
            this.f21063 = c7760M13077;
        }
    }
}
