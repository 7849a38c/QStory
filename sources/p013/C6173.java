package p013;

import java.net.Proxy;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import p015.C6209;
import p015.C6219;
import p017.AbstractC6235;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲苏子.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6173 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public List f16857;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f16858;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final List f16859;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean f16860;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C5851 f16861;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6209 f16862;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final ArrayList f16863;

    public C6173(C6209 c6209, C5851 c5851, C6174 c6174, boolean z) {
        List listM11709;
        c5851.getClass();
        this.f16862 = c6209;
        this.f16861 = c5851;
        this.f16860 = z;
        EmptyList emptyList = EmptyList.INSTANCE;
        this.f16859 = emptyList;
        this.f16857 = emptyList;
        this.f16863 = new ArrayList();
        C6219 c6219 = c6209.f17053;
        c6219.getClass();
        URI uriM11674 = c6219.m11674();
        if (uriM11674.getHost() == null) {
            listM11709 = AbstractC6235.m11709(new Proxy[]{Proxy.NO_PROXY});
        } else {
            List<Proxy> listSelect = c6209.f17054.select(uriM11674);
            listM11709 = (listSelect == null || listSelect.isEmpty()) ? AbstractC6235.m11709(new Proxy[]{Proxy.NO_PROXY}) : AbstractC6235.m11711(listSelect);
        }
        this.f16859 = listM11709;
        this.f16858 = 0;
        listM11709.getClass();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean m11612() {
        return this.f16858 < this.f16859.size() || !this.f16863.isEmpty();
    }
}
