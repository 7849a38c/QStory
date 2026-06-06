package p183;

import java.util.Iterator;

/* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7759 extends AbstractC7758 implements Iterator {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public boolean f21056 = true;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C7757 f21057;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public C7760 f21058;

    public C7759(C7757 c7757) {
        this.f21057 = c7757;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f21056) {
            return this.f21057.f21055 != null;
        }
        C7760 c7760 = this.f21058;
        return (c7760 == null || c7760.f21061 == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f21056) {
            this.f21056 = false;
            this.f21058 = this.f21057.f21055;
        } else {
            C7760 c7760 = this.f21058;
            this.f21058 = c7760 != null ? c7760.f21061 : null;
        }
        return this.f21058;
    }

    @Override // p183.AbstractC7758
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo13076(C7760 c7760) {
        C7760 c77602 = this.f21058;
        if (c7760 == c77602) {
            C7760 c77603 = c77602.f21059;
            this.f21058 = c77603;
            this.f21056 = c77603 == null;
        }
    }
}
