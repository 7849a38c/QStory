package p383;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import java.util.List;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.AbstractC4394;
import p089.InterfaceC7177;
import p332.C8797;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9034 {
    public static final C9031 Companion = new C9031();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final InterfaceC5183[] f25331 = {null, AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C8797(11)), null, null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f25332;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C9033 f25333;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final List f25334;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C9033 f25335;

    public /* synthetic */ C9034(int i, C9033 c9033, List list, C9033 c90332, int i2) {
        if ((i & 1) == 0) {
            this.f25335 = null;
        } else {
            this.f25335 = c9033;
        }
        if ((i & 2) == 0) {
            this.f25334 = null;
        } else {
            this.f25334 = list;
        }
        if ((i & 4) == 0) {
            this.f25333 = null;
        } else {
            this.f25333 = c90332;
        }
        if ((i & 8) == 0) {
            this.f25332 = 0;
        } else {
            this.f25332 = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9034)) {
            return false;
        }
        C9034 c9034 = (C9034) obj;
        return AbstractC4394.m8917(this.f25335, c9034.f25335) && AbstractC4394.m8917(this.f25334, c9034.f25334) && AbstractC4394.m8917(this.f25333, c9034.f25333) && this.f25332 == c9034.f25332;
    }

    public final int hashCode() {
        C9033 c9033 = this.f25335;
        int iHashCode = (c9033 == null ? 0 : Long.hashCode(c9033.f25330)) * 31;
        List list = this.f25334;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        C9033 c90332 = this.f25333;
        return Integer.hashCode(this.f25332) + ((iHashCode2 + (c90332 != null ? Long.hashCode(c90332.f25330) : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540640752128511667L));
        sb.append(this.f25335);
        sb.append(AbstractC3056.m6668(-3540641147265502899L));
        sb.append(this.f25334);
        sb.append(AbstractC3056.m6668(-3540641078546026163L));
        sb.append(this.f25333);
        sb.append(AbstractC3056.m6668(-3540644677728620211L));
        return AbstractC0053.m154(sb, this.f25332, ')');
    }

    public C9034(C9033 c9033, List list, C9033 c90332, int i) {
        this.f25335 = c9033;
        this.f25334 = list;
        this.f25333 = c90332;
        this.f25332 = i;
    }
}
