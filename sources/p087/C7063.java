package p087;

import java.util.Map;
import kotlin.jvm.internal.AbstractC4394;
import p054.InterfaceC6563;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7063 implements Map.Entry, InterfaceC6563 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Object f18970;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final Object f18971;

    public C7063(Object obj, Object obj2) {
        this.f18971 = obj;
        this.f18970 = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7063)) {
            return false;
        }
        C7063 c7063 = (C7063) obj;
        return AbstractC4394.m8917(this.f18971, c7063.f18971) && AbstractC4394.m8917(this.f18970, c7063.f18970);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f18971;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f18970;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f18971;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f18970;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "MapEntry(key=" + this.f18971 + ", value=" + this.f18970 + ')';
    }
}
