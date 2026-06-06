package p123;

import androidx.compose.ui.graphics.vector.C1541;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.AbstractC4351;

/* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7393 extends AbstractC4351 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C7395 f20057;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f20058;

    public /* synthetic */ C7393(int i, C7395 c7395) {
        this.f20058 = i;
        this.f20057 = c7395;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.f20058) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.f20058) {
            case 0:
                this.f20057.clear();
                break;
            default:
                this.f20057.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.f20058) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                C7395 c7395 = this.f20057;
                Object obj2 = c7395.get(key);
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && c7395.containsKey(entry.getKey());
            default:
                return this.f20057.containsKey(obj);
        }
    }

    @Override // kotlin.collections.AbstractC4351
    public final int getSize() {
        switch (this.f20058) {
        }
        return this.f20057.f20065;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f20058) {
            case 0:
                return new C1541(this.f20057);
            default:
                AbstractC7404[] abstractC7404Arr = new AbstractC7404[8];
                for (int i = 0; i < 8; i++) {
                    abstractC7404Arr[i] = new C7400(1);
                }
                return new C7402(this.f20057, abstractC7404Arr);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        switch (this.f20058) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return this.f20057.remove(entry.getKey(), entry.getValue());
            default:
                C7395 c7395 = this.f20057;
                if (!c7395.containsKey(obj)) {
                    return false;
                }
                c7395.remove(obj);
                return true;
        }
    }
}
