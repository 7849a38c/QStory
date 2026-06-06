package p056;

import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6609 implements InterfaceC6732 {
    public static final C6610 Companion = new C6610();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f17990;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6779 f17991;

    public /* synthetic */ C6609(int i, InterfaceC6779 interfaceC6779, String str) {
        if (1 != (i & 1)) {
            AbstractC7140.m12394(i, 1, C6614.f17999.getDescriptor());
            throw null;
        }
        this.f17991 = interfaceC6779;
        if ((i & 2) == 0) {
            this.f17990 = "resource";
        } else {
            this.f17990 = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6609) && AbstractC4394.m8917(this.f17991, ((C6609) obj).f17991);
    }

    public final int hashCode() {
        return this.f17991.hashCode();
    }

    public final String toString() {
        return "EmbeddedResource(resource=" + this.f17991 + ')';
    }
}
