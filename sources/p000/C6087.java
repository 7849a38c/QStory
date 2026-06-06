package p000;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* JADX INFO: renamed from: 飘花落叶言世兰哲子楪苏.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6087 implements InterfaceC6086 {
    @Override // p000.InterfaceC6086
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final InterfaceC6080 mo11378(SSLSocket sSLSocket) {
        return new C6085();
    }

    @Override // p000.InterfaceC6086
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final boolean mo11379(SSLSocket sSLSocket) {
        return C6085.f16641 && Conscrypt.isConscrypt(sSLSocket);
    }
}
