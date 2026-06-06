package p056;

import io.modelcontextprotocol.kotlin.sdk.Role;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪世兰子苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6730 {
    public static final C6734 Companion = new C6734();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final InterfaceC5183[] f18164 = {AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(21)), null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC6732 f18165;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Role f18166;

    public /* synthetic */ C6730(int i, Role role, InterfaceC6732 interfaceC6732) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C6733.f18168.getDescriptor());
            throw null;
        }
        this.f18166 = role;
        this.f18165 = interfaceC6732;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6730)) {
            return false;
        }
        C6730 c6730 = (C6730) obj;
        return this.f18166 == c6730.f18166 && AbstractC4394.m8917(this.f18165, c6730.f18165);
    }

    public final int hashCode() {
        return this.f18165.hashCode() + (this.f18166.hashCode() * 31);
    }

    public final String toString() {
        return "PromptMessage(role=" + this.f18166 + ", content=" + this.f18165 + ')';
    }
}
