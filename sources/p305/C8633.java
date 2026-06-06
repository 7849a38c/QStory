package p305;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8633 implements InterfaceC8630 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final float f24231;

    public C8633(float f) {
        this.f24231 = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8633) && this.f24231 == ((C8633) obj).f24231;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f24231)});
    }

    public final String toString() {
        return this.f24231 + "px";
    }

    @Override // p305.InterfaceC8630
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final float mo14292(RectF rectF) {
        return this.f24231;
    }
}
