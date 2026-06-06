package p266;

import java.util.HashMap;
import p263.C8251;

/* JADX INFO: renamed from: 飘花落叶言楪哲兰苏子世.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8259 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8251 f22875;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final double f22876;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final double f22877;

    public C8259(double d, double d2, C8251 c8251) {
        this.f22877 = d;
        this.f22876 = d2;
        this.f22875 = c8251;
        new HashMap();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8259)) {
            return false;
        }
        C8259 c8259 = (C8259) obj;
        return Double.compare(this.f22877, c8259.f22877) == 0 && Double.compare(this.f22876, c8259.f22876) == 0 && this.f22875.equals(c8259.f22875);
    }

    public final int hashCode() {
        return ((Double.hashCode(this.f22876) + (Double.hashCode(this.f22877) * 31)) * 31) + this.f22875.f22856;
    }

    public final String toString() {
        return "TonalPalette(hue=" + this.f22877 + ", chroma=" + this.f22876 + ", keyColor=" + this.f22875 + ")";
    }
}
