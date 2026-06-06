package p056;

import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言世楪苏哲子兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6604 implements InterfaceC6809, InterfaceC6836 {
    public static final C6605 Companion = new C6605();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6812 f17986;

    public /* synthetic */ C6604(int i, InterfaceC6812 interfaceC6812) {
        if (1 == (i & 1)) {
            this.f17986 = interfaceC6812;
        } else {
            AbstractC7140.m12394(i, 1, C6606.f17987.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6604) && AbstractC4394.m8917(this.f17986, ((C6604) obj).f17986);
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f17986;
    }

    public final int hashCode() {
        return this.f17986.hashCode();
    }

    public final String toString() {
        return "UnknownMethodRequestOrNotification(method=" + this.f17986 + ')';
    }
}
