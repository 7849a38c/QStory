package p056;

import io.modelcontextprotocol.kotlin.sdk.ErrorCode$Defined;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子哲楪兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6670 implements InterfaceC6657 {
    public static final C6669 Companion = new C6669();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7148 f18078;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18079;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6723 f18080;

    public C6670(int i, InterfaceC6723 interfaceC6723, String str, C7148 c7148) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C6672.f18082.getDescriptor());
            throw null;
        }
        this.f18080 = interfaceC6723;
        this.f18079 = str;
        if ((i & 4) == 0) {
            this.f18078 = AbstractC6598.f17980;
        } else {
            this.f18078 = c7148;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6670)) {
            return false;
        }
        C6670 c6670 = (C6670) obj;
        return AbstractC4394.m8917(this.f18080, c6670.f18080) && AbstractC4394.m8917(this.f18079, c6670.f18079) && AbstractC4394.m8917(this.f18078, c6670.f18078);
    }

    public final int hashCode() {
        return this.f18078.f19120.hashCode() + AbstractC6133.m11539(this.f18080.hashCode() * 31, 31, this.f18079);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("JSONRPCError(code=");
        sb.append(this.f18080);
        sb.append(", message=");
        sb.append(this.f18079);
        sb.append(", data=");
        return AbstractC6133.m11552(sb, this.f18078, ')');
    }

    public C6670(ErrorCode$Defined errorCode$Defined, String str) {
        C7148 c7148 = AbstractC6598.f17980;
        errorCode$Defined.getClass();
        c7148.getClass();
        this.f18080 = errorCode$Defined;
        this.f18079 = str;
        this.f18078 = c7148;
    }
}
