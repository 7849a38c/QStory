package p209;

import p205.C7894;
import p205.C7896;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言子苏哲楪兰世.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7923 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7923 f21955 = new C7923(AbstractC9121.m14668(0), AbstractC9121.m14668(0));

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final long f21956;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f21957;

    public C7923(long j, long j2) {
        this.f21957 = j;
        this.f21956 = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7923)) {
            return false;
        }
        C7923 c7923 = (C7923) obj;
        return C7894.m13304(this.f21957, c7923.f21957) && C7894.m13304(this.f21956, c7923.f21956);
    }

    public final int hashCode() {
        C7896[] c7896Arr = C7894.f21868;
        return Long.hashCode(this.f21956) + (Long.hashCode(this.f21957) * 31);
    }

    public final String toString() {
        return "TextIndent(firstLine=" + ((Object) C7894.m13301(this.f21957)) + ", restLine=" + ((Object) C7894.m13301(this.f21956)) + ')';
    }
}
