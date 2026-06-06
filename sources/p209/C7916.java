package p209;

import androidx.activity.AbstractC0053;
import androidx.compose.ui.graphics.AbstractC1574;
import androidx.compose.ui.graphics.AbstractC1598;
import androidx.compose.ui.graphics.C1599;
import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: 飘花落叶言子苏哲楪兰世.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7916 implements InterfaceC7918 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final float f21943;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC1574 f21944;

    public C7916(AbstractC1574 abstractC1574, float f) {
        this.f21944 = abstractC1574;
        this.f21943 = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7916)) {
            return false;
        }
        C7916 c7916 = (C7916) obj;
        return AbstractC4394.m8917(this.f21944, c7916.f21944) && Float.compare(this.f21943, c7916.f21943) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f21943) + (this.f21944.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(value=");
        sb.append(this.f21944);
        sb.append(", alpha=");
        return AbstractC0053.m157(sb, this.f21943, ')');
    }

    @Override // p209.InterfaceC7918
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final AbstractC1598 mo13375() {
        return this.f21944;
    }

    @Override // p209.InterfaceC7918
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final long mo13376() {
        int i = C1599.f4698;
        return C1599.f4696;
    }

    @Override // p209.InterfaceC7918
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final float mo13377() {
        return this.f21943;
    }
}
