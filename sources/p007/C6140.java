package p007;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.view.main.SearchHelper$MatchType;

/* JADX INFO: renamed from: 飘花落叶言世兰子哲楪苏.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6140 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final Object f16737;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final SearchHelper$MatchType f16738;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f16739;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f16740;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f16741;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f16742;

    public C6140(String str, String str2, String str3, int i, SearchHelper$MatchType searchHelper$MatchType, Object obj) {
        AbstractC3056.m6668(-3540425140475285171L);
        AbstractC3056.m6668(-3540425088935677619L);
        AbstractC3056.m6668(-3540425050280971955L);
        searchHelper$MatchType.getClass();
        AbstractC3056.m6668(-3540424990151429811L);
        this.f16742 = str;
        this.f16741 = str2;
        this.f16740 = str3;
        this.f16739 = i;
        this.f16738 = searchHelper$MatchType;
        this.f16737 = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6140)) {
            return false;
        }
        C6140 c6140 = (C6140) obj;
        return AbstractC4394.m8917(this.f16742, c6140.f16742) && AbstractC4394.m8917(this.f16741, c6140.f16741) && AbstractC4394.m8917(this.f16740, c6140.f16740) && this.f16739 == c6140.f16739 && this.f16738 == c6140.f16738 && AbstractC4394.m8917(this.f16737, c6140.f16737);
    }

    public final int hashCode() {
        int iHashCode = this.f16742.hashCode() * 31;
        String str = this.f16741;
        return this.f16737.hashCode() + ((this.f16738.hashCode() + AbstractC0053.m143(this.f16739, AbstractC6133.m11539((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.f16740), 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540423285049413299L));
        AbstractC6133.m11531(sb, this.f16742, -3540423190560132787L);
        AbstractC6133.m11531(sb, this.f16741, -3540423126135623347L);
        AbstractC6133.m11531(sb, this.f16740, -3540423057416146611L);
        AbstractC6133.m11533(sb, this.f16739, -3540423555632352947L);
        sb.append(this.f16738);
        sb.append(AbstractC3056.m6668(-3540423499797778099L));
        sb.append(this.f16737);
        sb.append(')');
        return sb.toString();
    }
}
