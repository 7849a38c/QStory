package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子兰哲世楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6637 implements InterfaceC6836 {
    public static final C6640 Companion = new C6640();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC6812 f18037;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7148 f18038;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18039;

    public C6637(int i, String str, C7148 c7148, InterfaceC6812 interfaceC6812) {
        this.f18039 = (i & 1) == 0 ? null : str;
        if ((i & 2) == 0) {
            this.f18038 = AbstractC6598.f17980;
        } else {
            this.f18038 = c7148;
        }
        if ((i & 4) == 0) {
            this.f18037 = Method$Defined.ToolsList;
        } else {
            this.f18037 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6637)) {
            return false;
        }
        C6637 c6637 = (C6637) obj;
        return AbstractC4394.m8917(this.f18039, c6637.f18039) && AbstractC4394.m8917(this.f18038, c6637.f18038);
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f18037;
    }

    public final int hashCode() {
        String str = this.f18039;
        return this.f18038.f19120.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListToolsRequest(cursor=");
        sb.append(this.f18039);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18038, ')');
    }
}
