package p088;

import io.ktor.util.C4206;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Function;
import kotlin.collections.AbstractC4343;
import kotlin.jvm.internal.AbstractC4394;
import p054.InterfaceC6563;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲楪子.飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177(with = C7146.class)
public final class C7148 extends AbstractC7172 implements Map<String, AbstractC7172>, InterfaceC6563 {
    public static final C7149 Companion = new C7149();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Map f19120;

    public C7148(Map map) {
        map.getClass();
        this.f19120 = map;
    }

    @Override // java.util.Map
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC7172 compute(String str, BiFunction<? super String, ? super AbstractC7172, ? extends AbstractC7172> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC7172 computeIfAbsent(String str, Function<? super String, ? extends AbstractC7172> function) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC7172 computeIfPresent(String str, BiFunction<? super String, ? super AbstractC7172, ? extends AbstractC7172> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        if (!(obj instanceof String)) {
            return false;
        }
        return this.f19120.containsKey((String) obj);
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (!(obj instanceof AbstractC7172)) {
            return false;
        }
        return this.f19120.containsValue((AbstractC7172) obj);
    }

    @Override // java.util.Map
    public final Set<Map.Entry<String, AbstractC7172>> entrySet() {
        return this.f19120.entrySet();
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        return AbstractC4394.m8917(this.f19120, obj);
    }

    @Override // java.util.Map
    public final AbstractC7172 get(Object obj) {
        if (!(obj instanceof String)) {
            return null;
        }
        return (AbstractC7172) this.f19120.get((String) obj);
    }

    @Override // java.util.Map
    public final int hashCode() {
        return this.f19120.hashCode();
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f19120.isEmpty();
    }

    @Override // java.util.Map
    public final Set<String> keySet() {
        return this.f19120.keySet();
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC7172 merge(String str, AbstractC7172 abstractC7172, BiFunction<? super AbstractC7172, ? super AbstractC7172, ? extends AbstractC7172> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC7172 put(String str, AbstractC7172 abstractC7172) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void putAll(Map<? extends String, ? extends AbstractC7172> map) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC7172 putIfAbsent(String str, AbstractC7172 abstractC7172) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final AbstractC7172 remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ AbstractC7172 replace(String str, AbstractC7172 abstractC7172) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final void replaceAll(BiFunction<? super String, ? super AbstractC7172, ? extends AbstractC7172> biFunction) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final int size() {
        return this.f19120.size();
    }

    public final String toString() {
        return AbstractC4343.m8813(this.f19120.entrySet(), ",", "{", "}", new C4206(28), 24);
    }

    @Override // java.util.Map
    public final Collection<AbstractC7172> values() {
        return this.f19120.values();
    }

    @Override // java.util.Map
    public final boolean remove(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Map
    public final /* bridge */ /* synthetic */ boolean replace(String str, AbstractC7172 abstractC7172, AbstractC7172 abstractC71722) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
