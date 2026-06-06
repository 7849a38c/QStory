package p209;

import p195.AbstractC7829;

/* JADX INFO: renamed from: 飘花落叶言子苏哲楪兰世.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7912 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final float f21935;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final float f21936;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final float f21937;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final float f21938;

    static {
        m13372(0.0f);
        m13372(0.5f);
        f21937 = 0.5f;
        m13372(-1.0f);
        f21936 = -1.0f;
        m13372(1.0f);
        f21935 = 1.0f;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static String m13371(float f) {
        if (f == 0.0f) {
            return "LineHeightStyle.Alignment.Top";
        }
        if (f == f21937) {
            return "LineHeightStyle.Alignment.Center";
        }
        if (f == f21936) {
            return "LineHeightStyle.Alignment.Proportional";
        }
        if (f == f21935) {
            return "LineHeightStyle.Alignment.Bottom";
        }
        return "LineHeightStyle.Alignment(topPercentage = " + f + ')';
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m13372(float f) {
        if ((0.0f > f || f > 1.0f) && f != -1.0f) {
            AbstractC7829.m13156("topRatio should be in [0..1] range or -1");
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7912) {
            return Float.compare(this.f21938, ((C7912) obj).f21938) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f21938);
    }

    public final String toString() {
        return m13371(this.f21938);
    }
}
