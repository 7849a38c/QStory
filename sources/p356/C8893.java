package p356;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪子兰世.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8893 extends AbstractC8892 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public boolean f25057;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f25058;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f25059;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f25060;

    public C8893(String str, int i, int i2, boolean z) {
        AbstractC3056.m6668(-3540668471847440051L);
        this.f25060 = i;
        this.f25059 = str;
        this.f25058 = i2;
        this.f25057 = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8893)) {
            return false;
        }
        C8893 c8893 = (C8893) obj;
        return this.f25060 == c8893.f25060 && AbstractC4394.m8917(this.f25059, c8893.f25059) && this.f25058 == c8893.f25058 && this.f25057 == c8893.f25057;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f25057) + AbstractC0053.m143(this.f25058, AbstractC6133.m11539(Integer.hashCode(this.f25060) * 31, 31, this.f25059), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540798016651022003L));
        AbstractC6133.m11533(sb, this.f25060, -3540798463327620787L);
        AbstractC6133.m11531(sb, this.f25059, -3540798394608144051L);
        AbstractC6133.m11533(sb, this.f25058, -3540798351658471091L);
        return AbstractC0053.m150(sb, this.f25057, ')');
    }
}
