package androidx.compose.runtime.snapshots;

import java.util.Collection;
import java.util.List;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: androidx.compose.runtime.snapshots.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1284 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Collection f3756;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f3757;

    public /* synthetic */ C1284(Collection collection, int i) {
        this.f3757 = i;
        this.f3756 = collection;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        boolean zRetainAll;
        int i = this.f3757;
        Collection<?> collection = this.f3756;
        switch (i) {
            case 0:
                zRetainAll = ((List) obj).retainAll(collection);
                break;
            case 1:
                zRetainAll = collection.contains(obj);
                break;
            default:
                zRetainAll = collection.contains(obj);
                break;
        }
        return Boolean.valueOf(zRetainAll);
    }
}
