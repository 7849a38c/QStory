package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪苏世子哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6828 implements InterfaceC6836 {
    public static final C6844 Companion = new C6844();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC6812 f18276;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7148 f18277;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18278;

    public C6828(int i, String str, C7148 c7148, InterfaceC6812 interfaceC6812) {
        if (1 != (i & 1)) {
            AbstractC7140.m12394(i, 1, C6843.f18289.getDescriptor());
            throw null;
        }
        this.f18278 = str;
        if ((i & 2) == 0) {
            this.f18277 = AbstractC6598.f17980;
        } else {
            this.f18277 = c7148;
        }
        if ((i & 4) == 0) {
            this.f18276 = Method$Defined.ResourcesRead;
        } else {
            this.f18276 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6828)) {
            return false;
        }
        C6828 c6828 = (C6828) obj;
        return AbstractC4394.m8917(this.f18278, c6828.f18278) && AbstractC4394.m8917(this.f18277, c6828.f18277);
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f18276;
    }

    public final int hashCode() {
        return this.f18277.f19120.hashCode() + (this.f18278.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ReadResourceRequest(uri=");
        sb.append(this.f18278);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18277, ')');
    }
}
