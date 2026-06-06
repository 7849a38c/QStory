package p124;

import bsh.C2632;

/* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7414 extends AbstractC7412 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C7416 f20112;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final Object[] f20113;

    public C7414(int i, int i2, Object[] objArr, int i3, Object[] objArr2) {
        super(i, i2);
        this.f20113 = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.f20112 = new C7416(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            C2632.m5291();
            return null;
        }
        C7416 c7416 = this.f20112;
        if (c7416.hasNext()) {
            this.f20107++;
            return c7416.next();
        }
        int i = this.f20107;
        this.f20107 = i + 1;
        return this.f20113[i - c7416.f20106];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            C2632.m5291();
            return null;
        }
        int i = this.f20107;
        C7416 c7416 = this.f20112;
        int i2 = c7416.f20106;
        if (i <= i2) {
            this.f20107 = i - 1;
            return c7416.previous();
        }
        int i3 = i - 1;
        this.f20107 = i3;
        return this.f20113[i3 - i2];
    }
}
