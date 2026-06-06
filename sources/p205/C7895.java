package p205;

import androidx.activity.AbstractC0053;
import p204.InterfaceC7887;

/* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7895 implements InterfaceC7887 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final float f21870;

    public C7895(float f) {
        this.f21870 = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7895) && Float.compare(this.f21870, ((C7895) obj).f21870) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f21870);
    }

    public final String toString() {
        return AbstractC0053.m157(new StringBuilder("LinearFontScaleConverter(fontScale="), this.f21870, ')');
    }

    @Override // p204.InterfaceC7887
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final float mo13272(float f) {
        return f * this.f21870;
    }

    @Override // p204.InterfaceC7887
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final float mo13273(float f) {
        return f / this.f21870;
    }
}
