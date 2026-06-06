package p383;

import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子苏哲世楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9049 {
    public static final C9027 Companion = new C9027();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C9054 f25347;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C9047 f25348;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C9051 f25349;

    public /* synthetic */ C9049(int i, C9051 c9051, C9047 c9047, C9054 c9054) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C9030.f25328.getDescriptor());
            throw null;
        }
        this.f25349 = c9051;
        this.f25348 = c9047;
        if ((i & 4) == 0) {
            this.f25347 = null;
        } else {
            this.f25347 = c9054;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C9049 m14589(C9049 c9049, C9054 c9054) {
        C9051 c9051 = c9049.f25349;
        C9047 c9047 = c9049.f25348;
        c9049.getClass();
        AbstractC3056.m6668(-3540643402123333299L);
        c9051.getClass();
        AbstractC3056.m6668(-3540643350583725747L);
        c9047.getClass();
        return new C9049(c9051, c9047, c9054);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9049)) {
            return false;
        }
        C9049 c9049 = (C9049) obj;
        return AbstractC4394.m8917(this.f25349, c9049.f25349) && AbstractC4394.m8917(this.f25348, c9049.f25348) && AbstractC4394.m8917(this.f25347, c9049.f25347);
    }

    public final int hashCode() {
        int iHashCode = (this.f25348.hashCode() + (this.f25349.hashCode() * 31)) * 31;
        C9054 c9054 = this.f25347;
        return iHashCode + (c9054 == null ? 0 : c9054.hashCode());
    }

    public final String toString() {
        return AbstractC3056.m6668(-3540649913293754035L) + this.f25349 + AbstractC3056.m6668(-3540650364265320115L) + this.f25348 + AbstractC3056.m6668(-3540650252596170419L) + this.f25347 + ')';
    }

    public C9049(C9051 c9051, C9047 c9047, C9054 c9054) {
        AbstractC3056.m6668(-3540643402123333299L);
        AbstractC3056.m6668(-3540643350583725747L);
        this.f25349 = c9051;
        this.f25348 = c9047;
        this.f25347 = c9054;
    }
}
