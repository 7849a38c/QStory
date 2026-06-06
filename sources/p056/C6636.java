package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子兰世苏楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6636 implements InterfaceC6836 {
    public static final C6633 Companion = new C6633();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC6812 f18034;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7148 f18035;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18036;

    public C6636(int i, String str, C7148 c7148, InterfaceC6812 interfaceC6812) {
        this.f18036 = (i & 1) == 0 ? null : str;
        if ((i & 2) == 0) {
            this.f18035 = AbstractC6598.f17980;
        } else {
            this.f18035 = c7148;
        }
        if ((i & 4) == 0) {
            this.f18034 = Method$Defined.ResourcesList;
        } else {
            this.f18034 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6636)) {
            return false;
        }
        C6636 c6636 = (C6636) obj;
        return AbstractC4394.m8917(this.f18036, c6636.f18036) && AbstractC4394.m8917(this.f18035, c6636.f18035);
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f18034;
    }

    public final int hashCode() {
        String str = this.f18036;
        return this.f18035.f19120.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ListResourcesRequest(cursor=");
        sb.append(this.f18036);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18035, ')');
    }
}
