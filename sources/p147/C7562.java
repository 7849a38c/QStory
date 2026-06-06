package p147;

import android.graphics.Rect;
import androidx.activity.AbstractC0053;
import p007.AbstractC6133;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子兰苏哲世楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7562 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f20482;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f20483;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f20484;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f20485;

    static {
        new C7562(0, 0, 0, 0);
    }

    public C7562(int i, int i2, int i3, int i4) {
        this.f20485 = i;
        this.f20484 = i2;
        this.f20483 = i3;
        this.f20482 = i4;
        if (i > i3) {
            C5880.m11232(AbstractC6133.m11559(i, i3, "Left must be less than or equal to right, left: ", ", right: "));
            throw null;
        }
        if (i2 <= i4) {
            return;
        }
        C5880.m11232(AbstractC6133.m11559(i2, i4, "top must be less than or equal to bottom, top: ", ", bottom: "));
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C7562.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        C7562 c7562 = (C7562) obj;
        return this.f20485 == c7562.f20485 && this.f20484 == c7562.f20484 && this.f20483 == c7562.f20483 && this.f20482 == c7562.f20482;
    }

    public final int hashCode() {
        return (((((this.f20485 * 31) + this.f20484) * 31) + this.f20483) * 31) + this.f20482;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C7562.class.getSimpleName());
        sb.append(" { [");
        sb.append(this.f20485);
        sb.append(',');
        sb.append(this.f20484);
        sb.append(',');
        sb.append(this.f20483);
        sb.append(',');
        return AbstractC0053.m147(sb, "] }", this.f20482);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int m12751() {
        return this.f20483 - this.f20485;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int m12752() {
        return this.f20482 - this.f20484;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C7562(Rect rect) {
        this(rect.left, rect.top, rect.right, rect.bottom);
        rect.getClass();
    }
}
