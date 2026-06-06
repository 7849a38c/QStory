package p056;

import io.modelcontextprotocol.kotlin.sdk.LoggingLevel;
import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪子世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6799 implements InterfaceC6836 {
    public static final C6800 Companion = new C6800();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final InterfaceC5183[] f18245 = {AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(16)), null, null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC6812 f18246;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7148 f18247;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final LoggingLevel f18248;

    public C6799(int i, LoggingLevel loggingLevel, C7148 c7148, InterfaceC6812 interfaceC6812) {
        if (1 != (i & 1)) {
            AbstractC7140.m12394(i, 1, C6801.f18249.getDescriptor());
            throw null;
        }
        this.f18248 = loggingLevel;
        if ((i & 2) == 0) {
            this.f18247 = AbstractC6598.f17980;
        } else {
            this.f18247 = c7148;
        }
        if ((i & 4) == 0) {
            this.f18246 = Method$Defined.LoggingSetLevel;
        } else {
            this.f18246 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6799)) {
            return false;
        }
        C6799 c6799 = (C6799) obj;
        return this.f18248 == c6799.f18248 && AbstractC4394.m8917(this.f18247, c6799.f18247);
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f18246;
    }

    public final int hashCode() {
        return this.f18247.f19120.hashCode() + (this.f18248.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SetLevelRequest(level=");
        sb.append(this.f18248);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18247, ')');
    }
}
