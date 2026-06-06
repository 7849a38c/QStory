package p280;

import bsh.util.ValueReferenceMap$Type;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Objects;
import java.util.function.Function;

/* JADX INFO: renamed from: 飘花落叶言楪子世哲兰苏.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8367 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public int f23110;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ValueReferenceMap$Type f23114;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Function f23115;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final HashMap f23113 = new HashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final HashMap f23112 = new HashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final ReferenceQueue f23111 = new ReferenceQueue();

    public C8367(Function function, ValueReferenceMap$Type valueReferenceMap$Type) {
        Objects.requireNonNull(valueReferenceMap$Type, "type must not be null");
        this.f23115 = function;
        this.f23114 = valueReferenceMap$Type;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final synchronized Object m13851(Object obj) {
        Object obj2;
        try {
            Objects.requireNonNull(obj, "key must not be null");
            int i = this.f23110 + 1;
            this.f23110 = i;
            if (i == 1000) {
                HashMap map = this.f23112;
                while (true) {
                    Reference referencePoll = this.f23111.poll();
                    if (referencePoll == null) {
                        break;
                    }
                    Object obj3 = map.get(referencePoll);
                    if (obj3 != null) {
                        this.f23113.remove(obj3);
                    }
                    map.remove(referencePoll);
                }
                this.f23110 = 0;
            }
            Reference reference = (Reference) this.f23113.get(obj);
            if (reference != null && (obj2 = reference.get()) != null) {
                return obj2;
            }
            Object objApply = this.f23115.apply(obj);
            Objects.requireNonNull(objApply, "ValueReference cache create value may not return null.");
            Reference weakReference = this.f23114 == ValueReferenceMap$Type.Weak ? new WeakReference(objApply, this.f23111) : new SoftReference(objApply, this.f23111);
            this.f23113.put(obj, weakReference);
            this.f23112.put(weakReference, obj);
            return objApply;
        } catch (Throwable th) {
            throw th;
        }
    }
}
