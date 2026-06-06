package p205;

import androidx.activity.AbstractC0053;
import p204.InterfaceC7887;
import p392.AbstractC9121;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7889 implements InterfaceC7891 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final float f21861;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final InterfaceC7887 f21862;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final float f21863;

    public C7889(float f, float f2, InterfaceC7887 interfaceC7887) {
        this.f21863 = f;
        this.f21861 = f2;
        this.f21862 = interfaceC7887;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7889)) {
            return false;
        }
        C7889 c7889 = (C7889) obj;
        return Float.compare(this.f21863, c7889.f21863) == 0 && Float.compare(this.f21861, c7889.f21861) == 0 && this.f21862.equals(c7889.f21862);
    }

    public final int hashCode() {
        return this.f21862.hashCode() + AbstractC0053.m144(Float.hashCode(this.f21863) * 31, this.f21861, 31);
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f21863 + ", fontScale=" + this.f21861 + ", converter=" + this.f21862 + ')';
    }

    @Override // p205.InterfaceC7891
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final float mo1246() {
        return this.f21863;
    }

    @Override // p205.InterfaceC7891
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲 */
    public final long mo1330(float f) {
        return AbstractC9121.m14665(this.f21862.mo13273(f), 4294967296L);
    }

    @Override // p205.InterfaceC7891
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世 */
    public final float mo1331(long j) {
        if (C7896.m13305(C7894.m13303(j), 4294967296L)) {
            return this.f21862.mo13272(C7894.m13302(j));
        }
        C5880.m11233("Only Sp can convert to Px");
        return 0.0f;
    }

    @Override // p205.InterfaceC7891
    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲 */
    public final float mo1247() {
        return this.f21861;
    }
}
