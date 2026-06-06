package p123;

import bsh.C2632;
import java.util.Iterator;
import p054.InterfaceC6563;

/* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7396 implements Iterator, InterfaceC6563 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public int f20069;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public boolean f20070 = true;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final AbstractC7404[] f20071;

    public AbstractC7396(C7403 c7403, AbstractC7404[] abstractC7404Arr) {
        this.f20071 = abstractC7404Arr;
        abstractC7404Arr[0].m12571(c7403.f20081, Integer.bitCount(c7403.f20084) * 2, 0);
        this.f20069 = 0;
        m12545();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f20070;
    }

    @Override // java.util.Iterator
    public Object next() {
        if (!this.f20070) {
            C2632.m5291();
            return null;
        }
        Object next = this.f20071[this.f20069].next();
        m12545();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int m12544(int i) {
        AbstractC7404[] abstractC7404Arr = this.f20071;
        AbstractC7404 abstractC7404 = abstractC7404Arr[i];
        int i2 = abstractC7404.f20086;
        if (i2 < abstractC7404.f20085) {
            return i;
        }
        Object[] objArr = abstractC7404.f20087;
        if (i2 >= objArr.length) {
            return -1;
        }
        int length = objArr.length;
        Object obj = objArr[i2];
        obj.getClass();
        C7403 c7403 = (C7403) obj;
        if (i == 6) {
            AbstractC7404 abstractC74042 = abstractC7404Arr[i + 1];
            Object[] objArr2 = c7403.f20081;
            abstractC74042.m12571(objArr2, objArr2.length, 0);
        } else {
            abstractC7404Arr[i + 1].m12571(c7403.f20081, Integer.bitCount(c7403.f20084) * 2, 0);
        }
        return m12544(i + 1);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m12545() {
        int i = this.f20069;
        AbstractC7404[] abstractC7404Arr = this.f20071;
        AbstractC7404 abstractC7404 = abstractC7404Arr[i];
        if (abstractC7404.f20086 < abstractC7404.f20085) {
            return;
        }
        while (-1 < i) {
            int iM12544 = m12544(i);
            if (iM12544 == -1) {
                AbstractC7404 abstractC74042 = abstractC7404Arr[i];
                int i2 = abstractC74042.f20086;
                Object[] objArr = abstractC74042.f20087;
                if (i2 < objArr.length) {
                    int length = objArr.length;
                    abstractC74042.f20086 = i2 + 1;
                    iM12544 = m12544(i);
                }
            }
            if (iM12544 != -1) {
                this.f20069 = iM12544;
                return;
            }
            if (i > 0) {
                AbstractC7404 abstractC74043 = abstractC7404Arr[i - 1];
                int i3 = abstractC74043.f20086;
                int length2 = abstractC74043.f20087.length;
                abstractC74043.f20086 = i3 + 1;
            }
            abstractC7404Arr[i].m12571(C7403.f20080.f20081, 0, 0);
            i--;
        }
        this.f20070 = false;
    }
}
