package androidx.compose.ui.graphics.vector;

import androidx.core.view.C2268;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Map;
import p054.InterfaceC6563;
import p123.AbstractC7404;
import p123.C7394;
import p123.C7395;
import p123.C7399;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.vector.飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1541 implements Iterator, InterfaceC6563 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Object f4479;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f4480 = 0;

    public C1541(C7395 c7395) {
        AbstractC7404[] abstractC7404Arr = new AbstractC7404[8];
        for (int i = 0; i < 8; i++) {
            abstractC7404Arr[i] = new C7399(this);
        }
        this.f4479 = new C7394(c7395, abstractC7404Arr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f4480;
        Object obj = this.f4479;
        switch (i) {
            case 0:
                return ((Iterator) obj).hasNext();
            case 1:
                return ((Enumeration) obj).hasMoreElements();
            case 2:
                return ((C2268) obj).hasNext();
            default:
                return ((C7394) obj).f20070;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f4480;
        Object obj = this.f4479;
        switch (i) {
            case 0:
                return (AbstractC1538) ((Iterator) obj).next();
            case 1:
                return ((Enumeration) obj).nextElement();
            case 2:
                return ((C2268) obj).next();
            default:
                return (Map.Entry) ((C7394) obj).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f4480) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException();
            default:
                ((C7394) this.f4479).remove();
                return;
        }
    }

    public C1541(Object[] objArr) {
        objArr.getClass();
        this.f4479 = new C2268(objArr);
    }

    public C1541(Enumeration enumeration) {
        this.f4479 = enumeration;
    }

    public C1541(C1540 c1540) {
        this.f4479 = c1540.f4469.iterator();
    }
}
