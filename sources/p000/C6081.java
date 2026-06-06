package p000;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* JADX INFO: renamed from: 飘花落叶言世兰哲子楪苏.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6081 implements InterfaceC6080 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public InterfaceC6080 f16634;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6086 f16635;

    public C6081(InterfaceC6086 interfaceC6086) {
        this.f16635 = interfaceC6086;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final synchronized InterfaceC6080 m11386(SSLSocket sSLSocket) {
        try {
            if (this.f16634 == null && this.f16635.mo11379(sSLSocket)) {
                this.f16634 = this.f16635.mo11378(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f16634;
    }

    @Override // p000.InterfaceC6080
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11380(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        InterfaceC6080 interfaceC6080M11386 = m11386(sSLSocket);
        if (interfaceC6080M11386 != null) {
            interfaceC6080M11386.mo11380(sSLSocket, str, list);
        }
    }

    @Override // p000.InterfaceC6080
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final String mo11381(SSLSocket sSLSocket) {
        InterfaceC6080 interfaceC6080M11386 = m11386(sSLSocket);
        if (interfaceC6080M11386 != null) {
            return interfaceC6080M11386.mo11381(sSLSocket);
        }
        return null;
    }

    @Override // p000.InterfaceC6080
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final boolean mo11382(SSLSocket sSLSocket) {
        return this.f16635.mo11379(sSLSocket);
    }

    @Override // p000.InterfaceC6080
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final boolean mo11383() {
        return true;
    }
}
