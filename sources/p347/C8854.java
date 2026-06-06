package p347;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏哲子世楪兰.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C8854 {
    public static final C8848 Companion = new C8848();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final int f24966;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int f24967;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f24968;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f24969;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final long f24970;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f24971;

    public /* synthetic */ C8854(int i, long j, long j2, String str, int i2, int i3, int i4) {
        if (63 != (i & 63)) {
            AbstractC7140.m12394(i, 63, C8849.f24957.getDescriptor());
            throw null;
        }
        this.f24971 = j;
        this.f24970 = j2;
        this.f24969 = str;
        this.f24968 = i2;
        this.f24967 = i3;
        this.f24966 = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8854)) {
            return false;
        }
        C8854 c8854 = (C8854) obj;
        return this.f24971 == c8854.f24971 && this.f24970 == c8854.f24970 && AbstractC4394.m8917(this.f24969, c8854.f24969) && this.f24968 == c8854.f24968 && this.f24967 == c8854.f24967 && this.f24966 == c8854.f24966;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f24966) + AbstractC0053.m143(this.f24967, AbstractC0053.m143(this.f24968, AbstractC6133.m11539(AbstractC0053.m141(Long.hashCode(this.f24971) * 31, 31, this.f24970), 31, this.f24969), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540779857529294515L));
        AbstractC6133.m11532(sb, this.f24971, -3540426257166782131L);
        AbstractC6133.m11532(sb, this.f24970, -3540780312795827891L);
        AbstractC6133.m11531(sb, this.f24969, -3540557571496890035L);
        AbstractC6133.m11533(sb, this.f24968, -3540780248371318451L);
        AbstractC6133.m11533(sb, this.f24967, -3540780239781383859L);
        return AbstractC0053.m154(sb, this.f24966, ')');
    }

    public C8854(long j, long j2, String str, int i) {
        AbstractC3056.m6668(-3540779934838705843L);
        str.getClass();
        this.f24971 = j;
        this.f24970 = j2;
        this.f24969 = str;
        this.f24968 = i;
        this.f24967 = 0;
        this.f24966 = 0;
    }
}
