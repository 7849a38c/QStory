package p323;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言苏世兰楪哲子.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8728 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final float f24613;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final float f24614;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final float f24615;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f24616;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f24617;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f24618;

    public C8728(int i, int i2, int i3, float f, float f2, float f3) {
        this.f24618 = i;
        this.f24617 = i2;
        this.f24616 = i3;
        this.f24615 = f;
        this.f24614 = f2;
        this.f24613 = f3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8728)) {
            return false;
        }
        C8728 c8728 = (C8728) obj;
        return this.f24618 == c8728.f24618 && this.f24617 == c8728.f24617 && this.f24616 == c8728.f24616 && Float.compare(this.f24615, c8728.f24615) == 0 && Float.compare(this.f24614, c8728.f24614) == 0 && Float.compare(this.f24613, c8728.f24613) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f24613) + AbstractC0053.m144(AbstractC0053.m144(AbstractC0053.m143(this.f24616, AbstractC0053.m143(this.f24617, Integer.hashCode(this.f24618) * 31, 31), 31), this.f24615, 31), this.f24614, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540559920844000947L));
        AbstractC6133.m11533(sb, this.f24618, -3540559826354720435L);
        AbstractC6133.m11533(sb, this.f24617, -3540559744750341811L);
        AbstractC6133.m11533(sb, this.f24616, -3540559706095636147L);
        sb.append(this.f24615);
        sb.append(AbstractC3056.m6668(-3540559667440930483L));
        sb.append(this.f24614);
        sb.append(AbstractC3056.m6668(-3540560161362169523L));
        return AbstractC0053.m157(sb, this.f24613, ')');
    }
}
