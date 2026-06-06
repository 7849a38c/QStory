package p221;

import java.nio.ByteBuffer;
import java.security.MessageDigest;
import p222.AbstractC7984;
import p286.InterfaceC8389;

/* JADX INFO: renamed from: 飘花落叶言楪世哲兰子苏.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7974 implements InterfaceC8389 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC8389 f22053;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f22054;

    public C7974(int i, InterfaceC8389 interfaceC8389) {
        this.f22054 = i;
        this.f22053 = interfaceC8389;
    }

    @Override // p286.InterfaceC8389
    public final boolean equals(Object obj) {
        if (!(obj instanceof C7974)) {
            return false;
        }
        C7974 c7974 = (C7974) obj;
        return this.f22054 == c7974.f22054 && this.f22053.equals(c7974.f22053);
    }

    @Override // p286.InterfaceC8389
    public final int hashCode() {
        return AbstractC7984.m13436(this.f22054, this.f22053);
    }

    @Override // p286.InterfaceC8389
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo6410(MessageDigest messageDigest) {
        this.f22053.mo6410(messageDigest);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.f22054).array());
    }
}
