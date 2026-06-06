package p324;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言苏世兰楪子哲.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8741 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public long f24643;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public String f24644;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public String f24645;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public String f24646;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public String f24647;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8741)) {
            return false;
        }
        C8741 c8741 = (C8741) obj;
        return this.f24647.equals(c8741.f24647) && this.f24646.equals(c8741.f24646) && this.f24645.equals(c8741.f24645) && this.f24644.equals(c8741.f24644) && this.f24643 == c8741.f24643;
    }

    public final int hashCode() {
        return Long.hashCode(this.f24643) + AbstractC6133.m11539(AbstractC6133.m11539(AbstractC0053.m143(1, AbstractC6133.m11539(this.f24647.hashCode() * 31, 31, this.f24646), 31), 31, this.f24645), 31, this.f24644);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540557665986170547L));
        AbstractC6133.m11531(sb, this.f24647, -3540557605856628403L);
        sb.append(this.f24646);
        sb.append(AbstractC3056.m6668(-3540557571496890035L));
        sb.append(1);
        sb.append(AbstractC3056.m6668(-3540557537137151667L));
        AbstractC6133.m11531(sb, this.f24645, -3540557507072380595L);
        AbstractC6133.m11531(sb, this.f24644, -3540652185331453619L);
        sb.append(this.f24643);
        sb.append(')');
        return sb.toString();
    }
}
