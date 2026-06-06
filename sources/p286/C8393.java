package p286;

import java.security.MessageDigest;
import p222.C7978;

/* JADX INFO: renamed from: 飘花落叶言楪子兰哲苏世.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8393 implements InterfaceC8389 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7978 f23271 = new C7978(0);

    @Override // p286.InterfaceC8389
    public final boolean equals(Object obj) {
        if (obj instanceof C8393) {
            return this.f23271.equals(((C8393) obj).f23271);
        }
        return false;
    }

    @Override // p286.InterfaceC8389
    public final int hashCode() {
        return this.f23271.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f23271 + '}';
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Object m13945(C8394 c8394) {
        C7978 c7978 = this.f23271;
        return c7978.containsKey(c8394) ? c7978.get(c8394) : c8394.f23276;
    }

    @Override // p286.InterfaceC8389
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo6410(MessageDigest messageDigest) {
        int i = 0;
        while (true) {
            C7978 c7978 = this.f23271;
            if (i >= c7978.f994) {
                return;
            }
            C8394 c8394 = (C8394) c7978.m861(i);
            Object objM870 = this.f23271.m870(i);
            InterfaceC8387 interfaceC8387 = c8394.f23275;
            if (c8394.f23273 == null) {
                c8394.f23273 = c8394.f23274.getBytes(InterfaceC8389.f23269);
            }
            interfaceC8387.mo6531(c8394.f23273, objM870, messageDigest);
            i++;
        }
    }
}
