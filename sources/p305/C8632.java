package p305;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8632 implements InterfaceC8630 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final float f24229;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC8630 f24230;

    public C8632(float f, InterfaceC8630 interfaceC8630) {
        while (interfaceC8630 instanceof C8632) {
            interfaceC8630 = ((C8632) interfaceC8630).f24230;
            f += ((C8632) interfaceC8630).f24229;
        }
        this.f24230 = interfaceC8630;
        this.f24229 = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8632)) {
            return false;
        }
        C8632 c8632 = (C8632) obj;
        return this.f24230.equals(c8632.f24230) && this.f24229 == c8632.f24229;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f24230, Float.valueOf(this.f24229)});
    }

    @Override // p305.InterfaceC8630
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final float mo14292(RectF rectF) {
        return Math.max(0.0f, this.f24230.mo14292(rectF) + this.f24229);
    }
}
