package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子苏兰世楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6710 implements InterfaceC6836 {
    public static final C6714 Companion = new C6714();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final InterfaceC6812 f18141;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7148 f18142;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C6717 f18143;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6694 f18144;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18145;

    public C6710(int i, String str, C6694 c6694, C6717 c6717, C7148 c7148, InterfaceC6812 interfaceC6812) {
        if (7 != (i & 7)) {
            AbstractC7140.m12394(i, 7, C6713.f18150.getDescriptor());
            throw null;
        }
        this.f18145 = str;
        this.f18144 = c6694;
        this.f18143 = c6717;
        if ((i & 8) == 0) {
            this.f18142 = AbstractC6598.f17980;
        } else {
            this.f18142 = c7148;
        }
        if ((i & 16) == 0) {
            this.f18141 = Method$Defined.Initialize;
        } else {
            this.f18141 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6710)) {
            return false;
        }
        C6710 c6710 = (C6710) obj;
        return AbstractC4394.m8917(this.f18145, c6710.f18145) && AbstractC4394.m8917(this.f18144, c6710.f18144) && AbstractC4394.m8917(this.f18143, c6710.f18143) && AbstractC4394.m8917(this.f18142, c6710.f18142);
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f18141;
    }

    public final int hashCode() {
        return this.f18142.f19120.hashCode() + ((this.f18143.hashCode() + ((this.f18144.hashCode() + (this.f18145.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InitializeRequest(protocolVersion=");
        sb.append(this.f18145);
        sb.append(", capabilities=");
        sb.append(this.f18144);
        sb.append(", clientInfo=");
        sb.append(this.f18143);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18142, ')');
    }
}
