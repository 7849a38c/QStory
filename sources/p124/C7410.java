package p124;

import bsh.C2632;

/* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7410 extends AbstractC7412 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final Object f20104;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ int f20105 = 1;

    public C7410(Object[] objArr, int i, int i2) {
        super(i, i2);
        this.f20104 = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.f20105;
        Object obj = this.f20104;
        switch (i) {
            case 0:
                if (!hasNext()) {
                    C2632.m5291();
                } else {
                    int i2 = this.f20107;
                    this.f20107 = i2 + 1;
                }
                break;
            default:
                if (!hasNext()) {
                    C2632.m5291();
                } else {
                    this.f20107++;
                }
                break;
        }
        return null;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.f20105;
        Object obj = this.f20104;
        switch (i) {
            case 0:
                if (!hasPrevious()) {
                    C2632.m5291();
                } else {
                    int i2 = this.f20107 - 1;
                    this.f20107 = i2;
                }
                break;
            default:
                if (!hasPrevious()) {
                    C2632.m5291();
                } else {
                    this.f20107--;
                }
                break;
        }
        return null;
    }

    public C7410(Object obj, int i) {
        super(i, 1);
        this.f20104 = obj;
    }
}
