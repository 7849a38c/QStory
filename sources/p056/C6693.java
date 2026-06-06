package p056;

import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6693 {
    public static final C6696 Companion = new C6696();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Boolean f18113;

    public /* synthetic */ C6693(int i, Boolean bool) {
        if (1 == (i & 1)) {
            this.f18113 = bool;
        } else {
            AbstractC7140.m12394(i, 1, C6695.f18117.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6693) && AbstractC4394.m8917(this.f18113, ((C6693) obj).f18113);
    }

    public final int hashCode() {
        Boolean bool = this.f18113;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public final String toString() {
        return "Roots(listChanged=" + this.f18113 + ')';
    }
}
