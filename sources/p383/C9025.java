package p383;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C9025 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f25320;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f25321;

    public C9025(int i, int i2) {
        this.f25321 = i;
        this.f25320 = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9025)) {
            return false;
        }
        C9025 c9025 = (C9025) obj;
        return this.f25321 == c9025.f25321 && this.f25320 == c9025.f25320;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25320) + (Integer.hashCode(this.f25321) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540644995556200115L));
        AbstractC6133.m11533(sb, this.f25321, -3540644931131690675L);
        return AbstractC0053.m154(sb, this.f25320, ')');
    }
}
