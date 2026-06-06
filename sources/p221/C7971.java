package p221;

import java.security.MessageDigest;
import p222.AbstractC7984;
import p286.InterfaceC8389;

/* JADX INFO: renamed from: 飘花落叶言楪世哲兰子苏.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7971 implements InterfaceC8389 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object f22050;

    public C7971(Object obj) {
        AbstractC7984.m13429(obj, "Argument must not be null");
        this.f22050 = obj;
    }

    @Override // p286.InterfaceC8389
    public final boolean equals(Object obj) {
        if (obj instanceof C7971) {
            return this.f22050.equals(((C7971) obj).f22050);
        }
        return false;
    }

    @Override // p286.InterfaceC8389
    public final int hashCode() {
        return this.f22050.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.f22050 + '}';
    }

    @Override // p286.InterfaceC8389
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo6410(MessageDigest messageDigest) {
        messageDigest.update(this.f22050.toString().getBytes(InterfaceC8389.f23269));
    }
}
