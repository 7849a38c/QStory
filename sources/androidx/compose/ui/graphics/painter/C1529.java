package androidx.compose.ui.graphics.painter;

import androidx.activity.AbstractC0053;
import androidx.compose.ui.graphics.C1607;
import androidx.compose.ui.graphics.C1610;
import androidx.compose.ui.graphics.drawscope.InterfaceC1504;
import kotlin.jvm.internal.AbstractC4394;
import p205.C7901;
import p205.C7903;
import p253.AbstractC8186;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.painter.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1529 extends AbstractC1528 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final long f4423;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C1610 f4424;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final long f4425;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final int f4426;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public float f4427;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public C1607 f4428;

    public C1529(C1610 c1610) {
        int i;
        long width = (((long) c1610.f4718.getWidth()) << 32) | (((long) c1610.f4718.getHeight()) & 4294967295L);
        this.f4424 = c1610;
        this.f4423 = width;
        this.f4426 = 1;
        int i2 = (int) (width >> 32);
        if (i2 < 0 || (i = (int) (width & 4294967295L)) < 0 || i2 > c1610.f4718.getWidth() || i > c1610.f4718.getHeight()) {
            C5880.m11230("Failed requirement.");
            throw null;
        }
        this.f4425 = width;
        this.f4427 = 1.0f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1529)) {
            return false;
        }
        C1529 c1529 = (C1529) obj;
        return AbstractC4394.m8917(this.f4424, c1529.f4424) && C7903.m13323(0L, 0L) && C7901.m13316(this.f4423, c1529.f4423) && this.f4426 == c1529.f4426;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f4426) + AbstractC0053.m141(AbstractC0053.m141(this.f4424.hashCode() * 31, 31, 0L), 31, this.f4423);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BitmapPainter(image=");
        sb.append(this.f4424);
        sb.append(", srcOffset=");
        sb.append((Object) C7903.m13320(0L));
        sb.append(", srcSize=");
        sb.append((Object) C7901.m13315(this.f4423));
        sb.append(", filterQuality=");
        int i = this.f4426;
        sb.append((Object) (i == 0 ? "None" : i == 1 ? "Low" : i == 2 ? "Medium" : i == 3 ? "High" : "Unknown"));
        sb.append(')');
        return sb.toString();
    }

    @Override // androidx.compose.ui.graphics.painter.AbstractC1528
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo2797(InterfaceC1504 interfaceC1504) {
        int iRound = Math.round(Float.intBitsToFloat((int) (interfaceC1504.mo2695() >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (interfaceC1504.mo2695() & 4294967295L)));
        float f = this.f4427;
        C1607 c1607 = this.f4428;
        int i = this.f4426;
        InterfaceC1504.m2689(interfaceC1504, this.f4424, this.f4423, (((long) iRound) << 32) | (((long) iRound2) & 4294967295L), f, c1607, i, 328);
    }

    @Override // androidx.compose.ui.graphics.painter.AbstractC1528
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final long mo2798() {
        return AbstractC8186.m13653(this.f4425);
    }

    @Override // androidx.compose.ui.graphics.painter.AbstractC1528
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo2800(C1607 c1607) {
        this.f4428 = c1607;
    }

    @Override // androidx.compose.ui.graphics.painter.AbstractC1528
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo2801(float f) {
        this.f4427 = f;
    }
}
