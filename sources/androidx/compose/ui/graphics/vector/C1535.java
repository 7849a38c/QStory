package androidx.compose.ui.graphics.vector;

import androidx.activity.AbstractC0053;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.vector.飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1535 extends AbstractC1533 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final float f4459;

    public C1535(float f) {
        super(3);
        this.f4459 = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1535) && Float.compare(this.f4459, ((C1535) obj).f4459) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4459);
    }

    public final String toString() {
        return AbstractC0053.m157(new StringBuilder("RelativeVerticalTo(dy="), this.f4459, ')');
    }
}
