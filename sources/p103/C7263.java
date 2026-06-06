package p103;

import bsh.C2632;
import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: renamed from: 飘花落叶言世苏楪兰子哲.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7263 implements Iterator {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final int f19367;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C7270 f19368;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public boolean f19369;

    public C7263(C7270 c7270) {
        this.f19368 = c7270;
        this.f19367 = ((AbstractList) c7270).modCount;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f19369;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f19369) {
            C2632.m5291();
            return null;
        }
        this.f19369 = true;
        m12457();
        return this.f19368.f19377;
    }

    @Override // java.util.Iterator
    public final void remove() {
        m12457();
        this.f19368.clear();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12457() {
        C7270 c7270 = this.f19368;
        int i = ((AbstractList) c7270).modCount;
        int i2 = this.f19367;
        if (i == i2) {
            return;
        }
        throw new ConcurrentModificationException("ModCount: " + ((AbstractList) c7270).modCount + "; expected: " + i2);
    }
}
