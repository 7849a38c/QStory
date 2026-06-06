package androidx.compose.ui.graphics.vector;

import androidx.activity.AbstractC0053;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.vector.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1555 extends AbstractC1533 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final float f4558;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final float f4559;

    public C1555(float f, float f2) {
        super(3);
        this.f4559 = f;
        this.f4558 = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1555)) {
            return false;
        }
        C1555 c1555 = (C1555) obj;
        return Float.compare(this.f4559, c1555.f4559) == 0 && Float.compare(this.f4558, c1555.f4558) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4558) + (Float.hashCode(this.f4559) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MoveTo(x=");
        sb.append(this.f4559);
        sb.append(", y=");
        return AbstractC0053.m157(sb, this.f4558, ')');
    }
}
