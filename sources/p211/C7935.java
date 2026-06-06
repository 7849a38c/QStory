package p211;

import androidx.activity.AbstractC0053;
import androidx.compose.ui.graphics.vector.C1543;

/* JADX INFO: renamed from: 飘花落叶言子苏楪兰世哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7935 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f21975;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C1543 f21976;

    public C7935(C1543 c1543, int i) {
        this.f21976 = c1543;
        this.f21975 = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7935)) {
            return false;
        }
        C7935 c7935 = (C7935) obj;
        return this.f21976.equals(c7935.f21976) && this.f21975 == c7935.f21975;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f21975) + (this.f21976.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageVectorEntry(imageVector=");
        sb.append(this.f21976);
        sb.append(", configFlags=");
        return AbstractC0053.m154(sb, this.f21975, ')');
    }
}
