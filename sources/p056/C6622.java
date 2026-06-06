package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6622 implements InterfaceC6836 {
    public static final C6623 Companion = new C6623();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final InterfaceC6812 f18014;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7148 f18015;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6624 f18016;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6823 f18017;

    public C6622(int i, InterfaceC6823 interfaceC6823, C6624 c6624, C7148 c7148, InterfaceC6812 interfaceC6812) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C6690.f18111.getDescriptor());
            throw null;
        }
        this.f18017 = interfaceC6823;
        this.f18016 = c6624;
        if ((i & 4) == 0) {
            this.f18015 = AbstractC6598.f17980;
        } else {
            this.f18015 = c7148;
        }
        if ((i & 8) == 0) {
            this.f18014 = Method$Defined.CompletionComplete;
        } else {
            this.f18014 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6622)) {
            return false;
        }
        C6622 c6622 = (C6622) obj;
        return AbstractC4394.m8917(this.f18017, c6622.f18017) && AbstractC4394.m8917(this.f18016, c6622.f18016) && AbstractC4394.m8917(this.f18015, c6622.f18015);
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f18014;
    }

    public final int hashCode() {
        return this.f18015.f19120.hashCode() + ((this.f18016.hashCode() + (this.f18017.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompleteRequest(ref=");
        sb.append(this.f18017);
        sb.append(", argument=");
        sb.append(this.f18016);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18015, ')');
    }
}
