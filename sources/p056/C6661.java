package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子哲兰世楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6661 implements InterfaceC6836 {
    public static final C6664 Companion = new C6664();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC6812 f18068;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7148 f18069;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18070;

    public C6661(int i, String str, C7148 c7148, InterfaceC6812 interfaceC6812) {
        this.f18070 = (i & 1) == 0 ? null : str;
        if ((i & 2) == 0) {
            this.f18069 = AbstractC6598.f17980;
        } else {
            this.f18069 = c7148;
        }
        if ((i & 4) == 0) {
            this.f18068 = Method$Defined.PromptsList;
        } else {
            this.f18068 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6661)) {
            return false;
        }
        C6661 c6661 = (C6661) obj;
        return AbstractC4394.m8917(this.f18070, c6661.f18070) && AbstractC4394.m8917(this.f18069, c6661.f18069);
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f18068;
    }

    public final int hashCode() {
        String str = this.f18070;
        return this.f18069.f19120.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListPromptsRequest(cursor=");
        sb.append(this.f18070);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18069, ')');
    }
}
