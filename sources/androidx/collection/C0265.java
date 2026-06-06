package androidx.collection;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.jar.asm.signature.SignatureVisitor;
import p054.InterfaceC6563;
import p236.C8098;

/* JADX INFO: renamed from: androidx.collection.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C0265 implements Map.Entry, InterfaceC6563 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Object f953;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final Object f954;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f955;

    public C0265(C8098 c8098) {
        this.f955 = 2;
        this.f953 = c8098.f22388;
        this.f954 = c8098.f22387;
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        int i = this.f955;
        Object obj2 = this.f953;
        switch (i) {
            case 1:
                Map.Entry entry = obj instanceof Map.Entry ? (Map.Entry) obj : null;
                return entry != null && AbstractC4394.m8917(entry.getKey(), obj2) && AbstractC4394.m8917(entry.getValue(), getValue());
            case 2:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry2 = (Map.Entry) obj;
                return AbstractC4394.m8917(entry2.getKey(), (String) obj2) && AbstractC4394.m8917(entry2.getValue(), (List) this.f954);
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        int i = this.f955;
        Object obj = this.f953;
        switch (i) {
            case 0:
            case 1:
                return obj;
            default:
                return (String) obj;
        }
    }

    @Override // java.util.Map.Entry
    public Object getValue() {
        int i = this.f955;
        Object obj = this.f954;
        switch (i) {
            case 0:
            case 1:
                return obj;
            default:
                return (List) obj;
        }
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        int i = this.f955;
        Object obj = this.f953;
        switch (i) {
            case 1:
                int iHashCode = obj != null ? obj.hashCode() : 0;
                Object value = getValue();
                return iHashCode ^ (value != null ? value.hashCode() : 0);
            case 2:
                return ((List) this.f954).hashCode() ^ ((String) obj).hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Map.Entry
    public Object setValue(Object obj) {
        switch (this.f955) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public String toString() {
        int i = this.f955;
        Object obj = this.f953;
        switch (i) {
            case 1:
                StringBuilder sb = new StringBuilder();
                sb.append(obj);
                sb.append(SignatureVisitor.INSTANCEOF);
                sb.append(getValue());
                return sb.toString();
            case 2:
                return ((String) obj) + SignatureVisitor.INSTANCEOF + ((List) this.f954);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ C0265(Object obj, int i, Object obj2) {
        this.f955 = i;
        this.f953 = obj;
        this.f954 = obj2;
    }
}
