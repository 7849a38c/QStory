package p153;

import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: 飘花落叶言子哲世楪苏兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7596 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public List f20613;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public String f20614;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public String f20615;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7596)) {
            return false;
        }
        C7596 c7596 = (C7596) obj;
        return Objects.equals(this.f20615, c7596.f20615) && Objects.equals(this.f20614, c7596.f20614) && Objects.equals(this.f20613, c7596.f20613);
    }

    public final int hashCode() {
        return Objects.hash(this.f20615, this.f20614, this.f20613);
    }
}
