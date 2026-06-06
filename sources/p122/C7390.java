package p122;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.AbstractC4351;
import p054.InterfaceC6562;
import p115.C7332;
import p123.C7395;
import p123.C7397;

/* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7390 extends AbstractC4351 implements Collection, InterfaceC6562 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C7395 f20047;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Object f20048;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public Object f20049;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public C7391 f20050;

    public C7390(C7391 c7391) {
        this.f20050 = c7391;
        this.f20048 = c7391.f20054;
        this.f20049 = c7391.f20052;
        this.f20047 = c7391.f20053.mo2178();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        C7395 c7395 = this.f20047;
        if (c7395.containsKey(obj)) {
            return false;
        }
        if (isEmpty()) {
            this.f20048 = obj;
            this.f20049 = obj;
            c7395.put(obj, new C7392());
            return true;
        }
        V v = c7395.get(this.f20049);
        v.getClass();
        c7395.put(this.f20049, new C7392(((C7392) v).f20056, obj));
        c7395.put(obj, new C7392(this.f20049));
        this.f20049 = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f20047.clear();
        C7332 c7332 = C7332.f19552;
        this.f20048 = c7332;
        this.f20049 = c7332;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f20047.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractC4351
    public final int getSize() {
        return this.f20047.f20065;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C7389(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        C7395 c7395 = this.f20047;
        C7392 c7392 = (C7392) c7395.remove(obj);
        if (c7392 == null) {
            return false;
        }
        Object obj2 = c7392.f20055;
        Object obj3 = c7392.f20056;
        C7332 c7332 = C7332.f19552;
        if (obj3 != c7332) {
            V v = c7395.get(obj3);
            v.getClass();
            c7395.put(obj3, new C7392(((C7392) v).f20056, obj2));
        } else {
            this.f20048 = obj2;
        }
        if (obj2 == c7332) {
            this.f20049 = obj3;
            return true;
        }
        V v2 = c7395.get(obj2);
        v2.getClass();
        c7395.put(obj2, new C7392(obj3, ((C7392) v2).f20055));
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7391 m12539() {
        C7397 c7397Mo2163 = this.f20047.mo2163();
        C7391 c7391 = this.f20050;
        if (c7397Mo2163 != c7391.f20053) {
            c7391 = new C7391(this.f20048, this.f20049, c7397Mo2163);
        }
        this.f20050 = c7391;
        return c7391;
    }
}
