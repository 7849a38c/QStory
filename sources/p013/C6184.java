package p013;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import p012.AbstractC6164;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲苏子.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6184 extends AbstractC6164 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final /* synthetic */ C6185 f16925;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC6171 f16926;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6184(String str, InterfaceC6171 interfaceC6171, C6185 c6185) {
        super(str);
        this.f16926 = interfaceC6171;
        this.f16925 = c6185;
    }

    @Override // p012.AbstractC6164
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final long mo11595() throws InterruptedException {
        C6172 c6172;
        InterfaceC6171 interfaceC6171 = this.f16926;
        try {
            c6172 = interfaceC6171.mo11603();
        } catch (Throwable th) {
            c6172 = new C6172(interfaceC6171, th, 2);
        }
        C6185 c6185 = this.f16925;
        if (!((CopyOnWriteArrayList) c6185.f16928).contains(interfaceC6171)) {
            return -1L;
        }
        ((LinkedBlockingDeque) c6185.f16927).put(c6172);
        return -1L;
    }
}
