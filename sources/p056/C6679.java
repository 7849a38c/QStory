package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6679 implements InterfaceC6836 {
    public static final C6680 Companion = new C6680();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final InterfaceC6812 f18095;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7148 f18096;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7148 f18097;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18098;

    public C6679(int i, String str, C7148 c7148, C7148 c71482, InterfaceC6812 interfaceC6812) {
        if (1 != (i & 1)) {
            AbstractC7140.m12394(i, 1, C6681.f18099.getDescriptor());
            throw null;
        }
        this.f18098 = str;
        if ((i & 2) == 0) {
            this.f18097 = AbstractC6598.f17980;
        } else {
            this.f18097 = c7148;
        }
        if ((i & 4) == 0) {
            this.f18096 = AbstractC6598.f17980;
        } else {
            this.f18096 = c71482;
        }
        if ((i & 8) == 0) {
            this.f18095 = Method$Defined.ToolsCall;
        } else {
            this.f18095 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6679)) {
            return false;
        }
        C6679 c6679 = (C6679) obj;
        return AbstractC4394.m8917(this.f18098, c6679.f18098) && AbstractC4394.m8917(this.f18097, c6679.f18097) && AbstractC4394.m8917(this.f18096, c6679.f18096);
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f18095;
    }

    public final int hashCode() {
        return this.f18096.f19120.hashCode() + AbstractC6133.m11538(this.f18097.f19120, this.f18098.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CallToolRequest(name=");
        sb.append(this.f18098);
        sb.append(", arguments=");
        sb.append(this.f18097);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18096, ')');
    }
}
