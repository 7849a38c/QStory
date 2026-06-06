package p056;

import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪苏兰子世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6833 implements InterfaceC6832 {
    public static final C6837 Companion = new C6837();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f18281;

    public /* synthetic */ C6833(int i, long j) {
        if (1 == (i & 1)) {
            this.f18281 = j;
        } else {
            AbstractC7140.m12394(i, 1, C6838.f18284.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6833) && this.f18281 == ((C6833) obj).f18281;
    }

    public final int hashCode() {
        return Long.hashCode(this.f18281);
    }

    public final String toString() {
        return "NumberId(value=" + this.f18281 + ')';
    }

    public C6833(long j) {
        this.f18281 = j;
    }
}
