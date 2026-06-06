package androidx.window.layout;

import p147.C7562;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: androidx.window.layout.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2588 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C2589 f7761;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C2589 f7762;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7562 f7763;

    public C2588(C7562 c7562, C2589 c2589, C2589 c25892) {
        this.f7763 = c7562;
        this.f7762 = c2589;
        this.f7761 = c25892;
        if (c7562.m12751() == 0 && c7562.m12752() == 0) {
            C5880.m11230("Bounds must be non zero");
            throw null;
        }
        if (c7562.f20485 == 0 || c7562.f20484 == 0) {
            return;
        }
        C5880.m11230("Bounding rectangle must start at the top or left window edge for folding features");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (C2588.class.equals(obj != null ? obj.getClass() : null)) {
            obj.getClass();
            C2588 c2588 = (C2588) obj;
            return this.f7763.equals(c2588.f7763) && this.f7762 == c2588.f7762 && this.f7761 == c2588.f7761;
        }
        return false;
    }

    public final int hashCode() {
        return this.f7761.hashCode() + ((this.f7762.hashCode() + (this.f7763.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return C2588.class.getSimpleName() + " { " + this.f7763 + ", type=" + this.f7762 + ", state=" + this.f7761 + " }";
    }
}
