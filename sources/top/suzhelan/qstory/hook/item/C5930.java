package top.suzhelan.qstory.hook.item;

import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子苏世楪哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5930 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final double f16118;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final double f16119;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final double f16120;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final double f16121;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f16122;

    public C5930(String str, double d, double d2, double d3, double d4) {
        AbstractC3056.m6668(-3540478612818120371L);
        this.f16122 = str;
        this.f16121 = d;
        this.f16120 = d2;
        this.f16119 = d3;
        this.f16118 = d4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5930)) {
            return false;
        }
        C5930 c5930 = (C5930) obj;
        return AbstractC4394.m8917(this.f16122, c5930.f16122) && Double.compare(this.f16121, c5930.f16121) == 0 && Double.compare(this.f16120, c5930.f16120) == 0 && Double.compare(this.f16119, c5930.f16119) == 0 && Double.compare(this.f16118, c5930.f16118) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f16118) + ((Double.hashCode(this.f16119) + ((Double.hashCode(this.f16120) + ((Double.hashCode(this.f16121) + (this.f16122.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540568729821925043L));
        AbstractC6133.m11531(sb, this.f16122, -3540569223743164083L);
        sb.append(this.f16121);
        sb.append(AbstractC3056.m6668(-3540569163613621939L));
        sb.append(this.f16120);
        sb.append(AbstractC3056.m6668(-3540569137843818163L));
        sb.append(this.f16119);
        sb.append(AbstractC3056.m6668(-3540569077714276019L));
        sb.append(this.f16118);
        sb.append(')');
        return sb.toString();
    }
}
