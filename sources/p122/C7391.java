package p122;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.AbstractC4352;
import kotlin.sequences.C5122;
import p054.InterfaceC6563;
import p115.C7332;
import p123.C7397;
import p123.C7403;
import p125.InterfaceC7417;

/* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7391 extends AbstractC4352 implements InterfaceC7417, Collection, InterfaceC6563 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static final C7391 f20051;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Object f20052;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C7397 f20053;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Object f20054;

    static {
        C7332 c7332 = C7332.f19552;
        f20051 = new C7391(c7332, c7332, C7397.f20072);
    }

    public C7391(Object obj, Object obj2, C7397 c7397) {
        this.f20054 = obj;
        this.f20052 = obj2;
        this.f20053 = c7397;
    }

    @Override // kotlin.collections.AbstractC4334, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f20053.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractC4334
    public final int getSize() {
        C7397 c7397 = this.f20053;
        c7397.getClass();
        return c7397.f20073;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C5122(this.f20054, this.f20053);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7391 m12540(Object obj) {
        C7397 c7397M12546 = this.f20053;
        C7392 c7392 = (C7392) c7397M12546.get(obj);
        if (c7392 == null) {
            return this;
        }
        Object obj2 = c7392.f20056;
        Object obj3 = c7392.f20055;
        C7403 c7403 = c7397M12546.f20074;
        C7403 c7403M12559 = c7403.m12559(obj, obj != null ? obj.hashCode() : 0, 0);
        if (c7403 != c7403M12559) {
            c7397M12546 = c7403M12559 == null ? C7397.f20072 : new C7397(c7403M12559, c7397M12546.f20073 - 1);
        }
        C7332 c7332 = C7332.f19552;
        if (obj2 != c7332) {
            Object obj4 = c7397M12546.get(obj2);
            obj4.getClass();
            c7397M12546 = c7397M12546.m12546(obj2, new C7392(((C7392) obj4).f20056, obj3));
        }
        if (obj3 != c7332) {
            Object obj5 = c7397M12546.get(obj3);
            obj5.getClass();
            c7397M12546 = c7397M12546.m12546(obj3, new C7392(obj2, ((C7392) obj5).f20055));
        }
        Object obj6 = obj2 != c7332 ? this.f20054 : obj3;
        if (obj3 != c7332) {
            obj2 = this.f20052;
        }
        return new C7391(obj6, obj2, c7397M12546);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7391 m12541(Object obj) {
        C7397 c7397 = this.f20053;
        if (c7397.containsKey(obj)) {
            return this;
        }
        if (isEmpty()) {
            return new C7391(obj, obj, c7397.m12546(obj, new C7392()));
        }
        Object obj2 = this.f20052;
        Object obj3 = c7397.get(obj2);
        obj3.getClass();
        return new C7391(this.f20054, obj, c7397.m12546(obj2, new C7392(((C7392) obj3).f20056, obj)).m12546(obj, new C7392(obj2)));
    }
}
