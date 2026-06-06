package p020;

import java.io.IOException;
import p005.C6096;
import p005.C6098;
import p005.C6105;
import p005.C6119;
import p005.InterfaceC6107;
import p015.C6197;
import p015.C6208;
import p015.C6219;
import p015.C6221;
import p021.AbstractC6257;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰苏子哲楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6248 implements InterfaceC6107 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ C6249 f17214;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C6119 f17215;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public boolean f17216;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C6219 f17217;

    public AbstractC6248(C6249 c6249, C6219 c6219) {
        c6219.getClass();
        this.f17214 = c6249;
        this.f17217 = c6219;
        this.f17215 = new C6119(((C6105) c6249.f17221.f320).f16682.mo10874());
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final C6096 mo10874() {
        return this.f17215;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m11726(C6221 c6221) {
        C6197 c6197;
        C6208 c6208;
        c6221.getClass();
        C6249 c6249 = this.f17214;
        int i = c6249.f17220;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            C5880.m11225(c6249.f17220, "state: ");
            return;
        }
        C6119 c6119 = this.f17215;
        C6096 c6096 = c6119.f16703;
        c6119.f16703 = C6096.f16652;
        c6096.mo11461();
        c6096.mo11460();
        c6249.f17220 = 6;
        if (c6221.size() <= 0 || (c6197 = c6249.f17223) == null || (c6208 = c6197.f16986) == null) {
            return;
        }
        AbstractC6257.m11744(c6208, this.f17217, c6221);
    }

    @Override // p005.InterfaceC6107
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public long mo10875(C6098 c6098, long j) throws IOException {
        C6249 c6249 = this.f17214;
        c6098.getClass();
        try {
            return ((C6105) c6249.f17221.f320).mo10875(c6098, j);
        } catch (IOException e) {
            c6249.f17222.mo11602();
            this.m11726(C6249.f17218);
            throw e;
        }
    }
}
