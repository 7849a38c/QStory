package p038;

import java.util.ArrayList;
import java.util.concurrent.Callable;
import p033.AbstractC6329;
import p175.AbstractC7734;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CallableC6382 implements Callable {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f17527;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f17528;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f17529;

    public /* synthetic */ CallableC6382(ArrayList arrayList, ArrayList arrayList2, int i) {
        this.f17529 = i;
        this.f17528 = arrayList;
        this.f17527 = arrayList2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f17529;
        ArrayList arrayList = this.f17527;
        ArrayList arrayList2 = this.f17528;
        switch (i) {
            case 0:
                if (arrayList2.size() == 1 && arrayList.size() == 1) {
                    AbstractC6329.m11883(AbstractC7734.m13018(), (String) arrayList2.get(0), (String) arrayList.get(0));
                } else {
                    AbstractC6329.m11884(arrayList2, arrayList, AbstractC7734.m13018());
                }
                break;
            default:
                if (arrayList2.size() == 1 && arrayList.size() == 1) {
                    AbstractC6329.m11883(AbstractC7734.m13018(), (String) arrayList2.get(0), (String) arrayList.get(0));
                } else {
                    AbstractC6329.m11884(arrayList2, arrayList, AbstractC7734.m13018());
                }
                break;
        }
        return null;
    }
}
