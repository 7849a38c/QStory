package p038;

import java.util.List;
import java.util.concurrent.Callable;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class CallableC6406 implements Callable {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ List f17566;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f17567;

    public /* synthetic */ CallableC6406(C5851 c5851, List list, int i) {
        this.f17567 = i;
        this.f17566 = list;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i = this.f17567;
        List list = this.f17566;
        switch (i) {
            case 0:
                if (list.size() == 1) {
                    C6407.m11927((String) list.get(0));
                }
                break;
            default:
                if (list.size() == 1) {
                    C6407.m11927((String) list.get(0));
                }
                break;
        }
        return null;
    }
}
