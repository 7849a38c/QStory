package p056;

import io.modelcontextprotocol.kotlin.sdk.Role;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪兰世苏子哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6756 {
    public static final C6753 Companion = new C6753();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final InterfaceC5183[] f18196 = {AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(24)), null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC6728 f18197;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Role f18198;

    public /* synthetic */ C6756(int i, Role role, InterfaceC6728 interfaceC6728) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C6754.f18194.getDescriptor());
            throw null;
        }
        this.f18198 = role;
        this.f18197 = interfaceC6728;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6756)) {
            return false;
        }
        C6756 c6756 = (C6756) obj;
        return this.f18198 == c6756.f18198 && AbstractC4394.m8917(this.f18197, c6756.f18197);
    }

    public final int hashCode() {
        return this.f18197.hashCode() + (this.f18198.hashCode() * 31);
    }

    public final String toString() {
        return "SamplingMessage(role=" + this.f18198 + ", content=" + this.f18197 + ')';
    }
}
