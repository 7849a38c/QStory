package p123;

import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import p054.InterfaceC6559;
import p115.C7332;
import p115.C7333;

/* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C7395 extends AbstractMap implements Map, InterfaceC6559 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public int f20063;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public Object f20064;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public int f20065;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public C7332 f20066 = new C7332();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public C7403 f20067;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public C7397 f20068;

    public C7395(C7397 c7397) {
        this.f20068 = c7397;
        this.f20067 = c7397.f20074;
        this.f20065 = c7397.f20073;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.f20067 = C7403.f20080;
        m12543(0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        return this.f20067.m12550(obj, obj != null ? obj.hashCode() : 0, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new C7393(0, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        return this.f20067.m12567(obj, obj != null ? obj.hashCode() : 0, 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return new C7393(1, this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        this.f20064 = null;
        this.f20067 = this.f20067.m12569(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        return this.f20064;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        C7397 c7397Mo2163 = null;
        C7397 c7397 = map instanceof C7397 ? (C7397) map : null;
        if (c7397 == null) {
            C7395 c7395 = map instanceof C7395 ? (C7395) map : null;
            if (c7395 != null) {
                c7397Mo2163 = c7395.mo2163();
            }
        } else {
            c7397Mo2163 = c7397;
        }
        if (c7397Mo2163 == null) {
            super.putAll(map);
            return;
        }
        C7333 c7333 = new C7333();
        c7333.f19553 = 0;
        int i = this.f20065;
        C7403 c7403 = this.f20067;
        C7403 c74032 = c7397Mo2163.f20074;
        c74032.getClass();
        this.f20067 = c7403.m12561(c74032, 0, c7333, this);
        int i2 = (c7397Mo2163.f20073 + i) - c7333.f19553;
        if (i != i2) {
            m12543(i2);
        }
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        int i = this.f20065;
        C7403 c7403M12564 = this.f20067.m12564(obj != null ? obj.hashCode() : 0, obj, obj2, 0, this);
        if (c7403M12564 == null) {
            c7403M12564 = C7403.f20080;
        }
        this.f20067 = c7403M12564;
        return i != this.f20065;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f20065;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        return new C7401(this);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m12543(int i) {
        this.f20065 = i;
        this.f20063++;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public /* bridge */ C7397 mo2163() {
        return mo2163();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public C7397 mo2163() {
        C7403 c7403 = this.f20067;
        C7397 c7397 = this.f20068;
        if (c7403 != c7397.f20074) {
            this.f20066 = new C7332();
            c7397 = new C7397(this.f20067, this.f20065);
        }
        this.f20068 = c7397;
        return c7397;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object remove(Object obj) {
        this.f20064 = null;
        C7403 c7403M12560 = this.f20067.m12560(obj != null ? obj.hashCode() : 0, obj, 0, this);
        if (c7403M12560 == null) {
            c7403M12560 = C7403.f20080;
        }
        this.f20067 = c7403M12560;
        return this.f20064;
    }
}
