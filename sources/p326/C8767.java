package p326;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言苏世哲兰楪子.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8767 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f24704;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f24705;

    public C8767(String str, String str2) {
        AbstractC3056.m6668(-3540513157240082099L);
        AbstractC3056.m6668(-3540551910729993907L);
        this.f24705 = str;
        this.f24704 = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8767)) {
            return false;
        }
        C8767 c8767 = (C8767) obj;
        return AbstractC4394.m8917(this.f24705, c8767.f24705) && AbstractC4394.m8917(this.f24704, c8767.f24704);
    }

    public final int hashCode() {
        return this.f24704.hashCode() + (this.f24705.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540551884960190131L));
        AbstractC6133.m11531(sb, this.f24705, -3540551756111171251L);
        return AbstractC0053.m155(sb, this.f24704, ')');
    }
}
