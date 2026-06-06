package p056;

import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪世哲子苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6736 {
    public static final C6745 Companion = new C6745();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Boolean f18170;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18171;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18172;

    public /* synthetic */ C6736(int i, String str, String str2, Boolean bool) {
        if (7 != (i & 7)) {
            AbstractC7140.m12394(i, 7, C6746.f18180.getDescriptor());
            throw null;
        }
        this.f18172 = str;
        this.f18171 = str2;
        this.f18170 = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6736)) {
            return false;
        }
        C6736 c6736 = (C6736) obj;
        return AbstractC4394.m8917(this.f18172, c6736.f18172) && AbstractC4394.m8917(this.f18171, c6736.f18171) && AbstractC4394.m8917(this.f18170, c6736.f18170);
    }

    public final int hashCode() {
        int iHashCode = this.f18172.hashCode() * 31;
        String str = this.f18171;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f18170;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "PromptArgument(name=" + this.f18172 + ", description=" + this.f18171 + ", required=" + this.f18170 + ')';
    }
}
