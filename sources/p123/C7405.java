package p123;

import java.util.Iterator;
import java.util.Map;
import kotlin.collections.AbstractC4352;
import p125.InterfaceC7417;

/* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7405 extends AbstractC4352 implements InterfaceC7417 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C7397 f20088;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f20089;

    public /* synthetic */ C7405(C7397 c7397, int i) {
        this.f20089 = i;
        this.f20088 = c7397;
    }

    @Override // kotlin.collections.AbstractC4334, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        int i = this.f20089;
        C7397 c7397 = this.f20088;
        switch (i) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = c7397.get(entry.getKey());
                return obj2 != null ? obj2.equals(entry.getValue()) : entry.getValue() == null && c7397.containsKey(entry.getKey());
            default:
                return c7397.containsKey(obj);
        }
    }

    @Override // kotlin.collections.AbstractC4334
    public final int getSize() {
        int i = this.f20089;
        C7397 c7397 = this.f20088;
        switch (i) {
            case 0:
                c7397.getClass();
                break;
            default:
                c7397.getClass();
                break;
        }
        return c7397.f20073;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.f20089) {
            case 0:
                C7403 c7403 = this.f20088.f20074;
                AbstractC7404[] abstractC7404Arr = new AbstractC7404[8];
                for (int i = 0; i < 8; i++) {
                    abstractC7404Arr[i] = new C7400(0);
                }
                return new C7406(c7403, abstractC7404Arr);
            default:
                C7403 c74032 = this.f20088.f20074;
                AbstractC7404[] abstractC7404Arr2 = new AbstractC7404[8];
                for (int i2 = 0; i2 < 8; i2++) {
                    abstractC7404Arr2[i2] = new C7400(1);
                }
                return new C7406(c74032, abstractC7404Arr2);
        }
    }
}
