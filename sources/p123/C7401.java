package p123;

import java.util.Iterator;
import kotlin.collections.AbstractC4348;

/* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7401 extends AbstractC4348 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C7395 f20079;

    public C7401(C7395 c7395) {
        this.f20079 = c7395;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f20079.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f20079.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        AbstractC7404[] abstractC7404Arr = new AbstractC7404[8];
        for (int i = 0; i < 8; i++) {
            abstractC7404Arr[i] = new C7400(2);
        }
        return new C7402(this.f20079, abstractC7404Arr);
    }

    @Override // kotlin.collections.AbstractC4348
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final int mo8768() {
        return this.f20079.f20065;
    }
}
