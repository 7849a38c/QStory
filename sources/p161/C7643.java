package p161;

import android.content.res.Resources;
import java.util.Objects;

/* JADX INFO: renamed from: 飘花落叶言子哲楪世兰苏.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7643 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Resources.Theme f20771;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Resources f20772;

    public C7643(Resources resources, Resources.Theme theme) {
        this.f20772 = resources;
        this.f20771 = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C7643.class == obj.getClass()) {
            C7643 c7643 = (C7643) obj;
            if (this.f20772.equals(c7643.f20772) && Objects.equals(this.f20771, c7643.f20771)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f20772, this.f20771);
    }
}
