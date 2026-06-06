package p104;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.collections.AbstractC4346;
import kotlin.reflect.jvm.internal.impl.types.C4912;

/* JADX INFO: renamed from: 飘花落叶言世苏楪子兰哲.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7277 extends AbstractC7279 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public int f19384;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public Object[] f19385;

    @Override // p104.AbstractC7279
    public final Object get(int i) {
        return AbstractC4346.m8845(i, this.f19385);
    }

    @Override // p104.AbstractC7279, java.lang.Iterable
    public final Iterator iterator() {
        return new C7278(this);
    }

    @Override // p104.AbstractC7279
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void mo12473(int i, C4912 c4912) {
        Object[] objArr = this.f19385;
        if (objArr.length <= i) {
            int length = objArr.length;
            do {
                length *= 2;
            } while (length <= i);
            this.f19385 = Arrays.copyOf(this.f19385, length);
        }
        Object[] objArr2 = this.f19385;
        if (objArr2[i] == null) {
            this.f19384++;
        }
        objArr2[i] = c4912;
    }

    @Override // p104.AbstractC7279
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int mo12474() {
        return this.f19384;
    }
}
