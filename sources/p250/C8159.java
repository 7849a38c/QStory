package p250;

import io.ktor.util.C4210;
import java.math.BigInteger;

/* JADX INFO: renamed from: 飘花落叶言楪兰子苏世哲.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8159 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public BigInteger f22500;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C8159 m13575(BigInteger bigInteger) {
        C8159 c8159 = new C8159();
        if (bigInteger.signum() >= 0) {
            c8159.f22500 = bigInteger;
            return c8159;
        }
        C4210.m8614(bigInteger, "Attempt to construct ConfigMemorySize with negative number: ");
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8159) {
            return ((C8159) obj).f22500.equals(this.f22500);
        }
        return false;
    }

    public final int hashCode() {
        return this.f22500.hashCode();
    }

    public final String toString() {
        return "ConfigMemorySize(" + this.f22500 + ")";
    }
}
