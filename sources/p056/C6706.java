package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import java.util.Map;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子苏世哲楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6706 implements InterfaceC6836 {
    public static final C6707 Companion = new C6707();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final InterfaceC5183[] f18134 = {null, AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(5)), null, null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final InterfaceC6812 f18135;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7148 f18136;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Map f18137;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18138;

    public C6706(int i, String str, Map map, C7148 c7148, InterfaceC6812 interfaceC6812) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C6708.f18139.getDescriptor());
            throw null;
        }
        this.f18138 = str;
        this.f18137 = map;
        if ((i & 4) == 0) {
            this.f18136 = AbstractC6598.f17980;
        } else {
            this.f18136 = c7148;
        }
        if ((i & 8) == 0) {
            this.f18135 = Method$Defined.PromptsGet;
        } else {
            this.f18135 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6706)) {
            return false;
        }
        C6706 c6706 = (C6706) obj;
        return AbstractC4394.m8917(this.f18138, c6706.f18138) && AbstractC4394.m8917(this.f18137, c6706.f18137) && AbstractC4394.m8917(this.f18136, c6706.f18136);
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f18135;
    }

    public final int hashCode() {
        int iHashCode = this.f18138.hashCode() * 31;
        Map map = this.f18137;
        return this.f18136.f19120.hashCode() + ((iHashCode + (map == null ? 0 : map.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("GetPromptRequest(name=");
        sb.append(this.f18138);
        sb.append(", arguments=");
        sb.append(this.f18137);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18136, ')');
    }
}
