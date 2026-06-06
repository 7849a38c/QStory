package p181;

import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7751 extends AbstractC7755 {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7751)) {
            return false;
        }
        C7751 c7751 = (C7751) obj;
        return AbstractC4394.m8917(this.f21050, c7751.f21050) && AbstractC4394.m8917(this.f21049, c7751.f21049) && AbstractC4394.m8917(this.f21048, c7751.f21048) && AbstractC4394.m8917(this.f21047, c7751.f21047);
    }

    public final int hashCode() {
        return this.f21047.hashCode() + ((this.f21048.hashCode() + ((this.f21049.hashCode() + (this.f21050.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.f21050 + ", topEnd = " + this.f21049 + ", bottomEnd = " + this.f21048 + ", bottomStart = " + this.f21047 + ')';
    }
}
