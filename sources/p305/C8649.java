package p305;

import android.graphics.RectF;
import androidx.activity.AbstractC0053;
import java.util.Arrays;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8649 implements InterfaceC8630 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final float f24334;

    public C8649(float f) {
        this.f24334 = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8649) && this.f24334 == ((C8649) obj).f24334;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f24334)});
    }

    public final String toString() {
        return AbstractC0053.m147(new StringBuilder(), "%", (int) (this.f24334 * 100.0f));
    }

    @Override // p305.InterfaceC8630
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final float mo14292(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f24334;
    }
}
