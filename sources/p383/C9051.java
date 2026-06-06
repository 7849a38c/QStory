package p383;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子苏哲楪兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9051 {
    public static final C9045 Companion = new C9045();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C9050 f25353;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String f25354;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final long f25355;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f25356;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f25357;

    public /* synthetic */ C9051(int i, long j, String str, long j2, String str2, C9050 c9050) {
        if ((i & 1) == 0) {
            this.f25357 = 0L;
        } else {
            this.f25357 = j;
        }
        if ((i & 2) == 0) {
            this.f25356 = AbstractC3056.m6668(-3540498958078201523L);
        } else {
            this.f25356 = str;
        }
        if ((i & 4) == 0) {
            this.f25355 = 0L;
        } else {
            this.f25355 = j2;
        }
        if ((i & 8) == 0) {
            this.f25354 = AbstractC3056.m6668(-3540498958078201523L);
        } else {
            this.f25354 = str2;
        }
        if ((i & 16) == 0) {
            this.f25353 = null;
        } else {
            this.f25353 = c9050;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9051)) {
            return false;
        }
        C9051 c9051 = (C9051) obj;
        return this.f25357 == c9051.f25357 && AbstractC4394.m8917(this.f25356, c9051.f25356) && this.f25355 == c9051.f25355 && AbstractC4394.m8917(this.f25354, c9051.f25354) && AbstractC4394.m8917(this.f25353, c9051.f25353);
    }

    public final int hashCode() {
        int iM11539 = AbstractC6133.m11539(AbstractC0053.m141(AbstractC6133.m11539(Long.hashCode(this.f25357) * 31, 31, this.f25356), 31, this.f25355), 31, this.f25354);
        C9050 c9050 = this.f25353;
        return iM11539 + (c9050 == null ? 0 : c9050.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540649595466174131L));
        AbstractC6133.m11532(sb, this.f25357, -3540646180967173811L);
        AbstractC6133.m11531(sb, this.f25356, -3540650050732707507L);
        AbstractC6133.m11532(sb, this.f25355, -3540646541744426675L);
        AbstractC6133.m11531(sb, this.f25354, -3540649956243426995L);
        sb.append(this.f25353);
        sb.append(')');
        return sb.toString();
    }
}
