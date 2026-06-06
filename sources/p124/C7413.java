package p124;

import androidx.collection.C0276;
import bsh.C2632;

/* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7413 extends AbstractC7412 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public C7416 f20108;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public int f20109;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public int f20110;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C7407 f20111;

    public C7413(C7407 c7407, int i) {
        super(i, c7407.size());
        this.f20111 = c7407;
        this.f20109 = c7407.m12584();
        this.f20110 = -1;
        m12619();
    }

    @Override // p124.AbstractC7412, java.util.ListIterator
    public final void add(Object obj) {
        m12620();
        int i = this.f20107;
        C7407 c7407 = this.f20111;
        c7407.add(i, obj);
        this.f20107++;
        this.f20106 = c7407.size();
        this.f20109 = c7407.m12584();
        this.f20110 = -1;
        m12619();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        m12620();
        if (!hasNext()) {
            C2632.m5291();
            return null;
        }
        int i = this.f20107;
        this.f20110 = i;
        C7416 c7416 = this.f20108;
        C7407 c7407 = this.f20111;
        if (c7416 == null) {
            Object[] objArr = c7407.f20094;
            this.f20107 = i + 1;
            return objArr[i];
        }
        if (c7416.hasNext()) {
            this.f20107++;
            return c7416.next();
        }
        Object[] objArr2 = c7407.f20094;
        int i2 = this.f20107;
        this.f20107 = i2 + 1;
        return objArr2[i2 - c7416.f20106];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        m12620();
        if (!hasPrevious()) {
            C2632.m5291();
            return null;
        }
        int i = this.f20107;
        this.f20110 = i - 1;
        C7416 c7416 = this.f20108;
        C7407 c7407 = this.f20111;
        if (c7416 == null) {
            Object[] objArr = c7407.f20094;
            int i2 = i - 1;
            this.f20107 = i2;
            return objArr[i2];
        }
        int i3 = c7416.f20106;
        if (i <= i3) {
            this.f20107 = i - 1;
            return c7416.previous();
        }
        Object[] objArr2 = c7407.f20094;
        int i4 = i - 1;
        this.f20107 = i4;
        return objArr2[i4 - i3];
    }

    @Override // p124.AbstractC7412, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        m12620();
        int i = this.f20110;
        if (i == -1) {
            C2632.m5296();
            return;
        }
        C7407 c7407 = this.f20111;
        c7407.remove(i);
        int i2 = this.f20110;
        if (i2 < this.f20107) {
            this.f20107 = i2;
        }
        this.f20106 = c7407.size();
        this.f20109 = c7407.m12584();
        this.f20110 = -1;
        m12619();
    }

    @Override // p124.AbstractC7412, java.util.ListIterator
    public final void set(Object obj) {
        m12620();
        int i = this.f20110;
        if (i == -1) {
            C2632.m5296();
            return;
        }
        C7407 c7407 = this.f20111;
        c7407.set(i, obj);
        this.f20109 = c7407.m12584();
        m12619();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m12619() {
        C7407 c7407 = this.f20111;
        Object[] objArr = c7407.f20093;
        if (objArr == null) {
            this.f20108 = null;
            return;
        }
        int size = (c7407.size() - 1) & (-32);
        int i = this.f20107;
        if (i > size) {
            i = size;
        }
        int i2 = (c7407.f20091 / 5) + 1;
        C7416 c7416 = this.f20108;
        if (c7416 == null) {
            this.f20108 = new C7416(objArr, i, size, i2);
            return;
        }
        c7416.f20107 = i;
        c7416.f20106 = size;
        c7416.f20118 = i2;
        if (c7416.f20117.length < i2) {
            c7416.f20117 = new Object[i2];
        }
        c7416.f20117[0] = objArr;
        ?? r0 = i == size ? 1 : 0;
        c7416.f20116 = r0;
        c7416.m12622(i - r0, 1);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12620() {
        if (this.f20109 == this.f20111.m12584()) {
            return;
        }
        C0276.m839();
    }
}
