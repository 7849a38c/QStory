package p209;

import androidx.activity.AbstractC0053;

/* JADX INFO: renamed from: 飘花落叶言子苏哲楪兰世.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7922 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7922 f21952 = new C7922(1.0f, 0.0f);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final float f21953;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final float f21954;

    public C7922(float f, float f2) {
        this.f21954 = f;
        this.f21953 = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7922)) {
            return false;
        }
        C7922 c7922 = (C7922) obj;
        return this.f21954 == c7922.f21954 && this.f21953 == c7922.f21953;
    }

    public final int hashCode() {
        return Float.hashCode(this.f21953) + (Float.hashCode(this.f21954) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextGeometricTransform(scaleX=");
        sb.append(this.f21954);
        sb.append(", skewX=");
        return AbstractC0053.m157(sb, this.f21953, ')');
    }
}
