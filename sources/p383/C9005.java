package p383;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9005 {
    public static final C9016 Companion = new C9016();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f25297;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C9006 f25298;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f25299;

    public /* synthetic */ C9005(int i, long j, C9006 c9006, int i2) {
        if (2 != (i & 2)) {
            AbstractC7140.m12394(i, 2, C9017.f25312.getDescriptor());
            throw null;
        }
        this.f25299 = (i & 1) == 0 ? 0L : j;
        this.f25298 = c9006;
        if ((i & 4) == 0) {
            this.f25297 = 0;
        } else {
            this.f25297 = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9005)) {
            return false;
        }
        C9005 c9005 = (C9005) obj;
        return this.f25299 == c9005.f25299 && AbstractC4394.m8917(this.f25298, c9005.f25298) && this.f25297 == c9005.f25297;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25297) + ((this.f25298.hashCode() + (Long.hashCode(this.f25299) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540646077887958707L));
        AbstractC6133.m11532(sb, this.f25299, -3540648684933107379L);
        sb.append(this.f25298);
        sb.append(AbstractC3056.m6668(-3540426257166782131L));
        return AbstractC0053.m154(sb, this.f25297, ')');
    }

    public C9005(long j, C9006 c9006, int i) {
        AbstractC3056.m6668(-3540646477319917235L);
        this.f25299 = j;
        this.f25298 = c9006;
        this.f25297 = i;
    }
}
