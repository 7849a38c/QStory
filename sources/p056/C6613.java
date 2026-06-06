package p056;

import io.modelcontextprotocol.kotlin.sdk.Role;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6613 implements InterfaceC6792 {
    public static final C6617 Companion = new C6617();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final InterfaceC5183[] f17993 = {null, null, AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(3)), null, null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C7148 f17994;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final InterfaceC6728 f17995;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Role f17996;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC6578 f17997;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f17998;

    public C6613(int i, String str, InterfaceC6578 interfaceC6578, Role role, InterfaceC6728 interfaceC6728, C7148 c7148) {
        if (13 != (i & 13)) {
            AbstractC7140.m12394(i, 13, C6618.f18011.getDescriptor());
            throw null;
        }
        this.f17998 = str;
        if ((i & 2) == 0) {
            this.f17997 = null;
        } else {
            this.f17997 = interfaceC6578;
        }
        this.f17996 = role;
        this.f17995 = interfaceC6728;
        if ((i & 16) == 0) {
            this.f17994 = AbstractC6598.f17980;
        } else {
            this.f17994 = c7148;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6613)) {
            return false;
        }
        C6613 c6613 = (C6613) obj;
        return AbstractC4394.m8917(this.f17998, c6613.f17998) && AbstractC4394.m8917(this.f17997, c6613.f17997) && this.f17996 == c6613.f17996 && AbstractC4394.m8917(this.f17995, c6613.f17995) && AbstractC4394.m8917(this.f17994, c6613.f17994);
    }

    public final int hashCode() {
        int iHashCode = this.f17998.hashCode() * 31;
        InterfaceC6578 interfaceC6578 = this.f17997;
        return this.f17994.f19120.hashCode() + ((this.f17995.hashCode() + ((this.f17996.hashCode() + ((iHashCode + (interfaceC6578 == null ? 0 : interfaceC6578.hashCode())) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreateMessageResult(model=");
        sb.append(this.f17998);
        sb.append(", stopReason=");
        sb.append(this.f17997);
        sb.append(", role=");
        sb.append(this.f17996);
        sb.append(", content=");
        sb.append(this.f17995);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f17994, ')');
    }
}
