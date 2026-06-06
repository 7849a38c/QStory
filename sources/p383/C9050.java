package p383;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子苏哲楪世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9050 {
    public static final C9043 Companion = new C9043();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f25350;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f25351;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f25352;

    public /* synthetic */ C9050(int i, int i2, long j, String str) {
        this.f25352 = (i & 1) == 0 ? 0L : j;
        this.f25351 = (i & 2) == 0 ? 0 : i2;
        if ((i & 4) == 0) {
            this.f25350 = AbstractC3056.m6668(-3540498958078201523L);
        } else {
            this.f25350 = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9050)) {
            return false;
        }
        C9050 c9050 = (C9050) obj;
        return this.f25352 == c9050.f25352 && this.f25351 == c9050.f25351 && AbstractC4394.m8917(this.f25350, c9050.f25350);
    }

    public final int hashCode() {
        return this.f25350.hashCode() + AbstractC0053.m143(this.f25351, Long.hashCode(this.f25352) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540649745790029491L));
        AbstractC6133.m11532(sb, this.f25352, -3540650935495970483L);
        AbstractC6133.m11533(sb, this.f25351, -3540649647005781683L);
        return AbstractC0053.m155(sb, this.f25350, ')');
    }
}
