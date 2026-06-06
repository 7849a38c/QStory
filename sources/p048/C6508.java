package p048;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import java.util.Iterator;
import p054.InterfaceC6563;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世子兰楪苏哲.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6508 implements Iterable, InterfaceC6563 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final int f17819;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final int f17820;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final int f17821;

    public C6508(int i, int i2, int i3) {
        if (i3 == 0) {
            C5880.m11230("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            C5880.m11230("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.f17821 = i;
        this.f17819 = AbstractC0455.m1155(i, i2, i3);
        this.f17820 = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C6508)) {
            return false;
        }
        if (isEmpty() && ((C6508) obj).isEmpty()) {
            return true;
        }
        C6508 c6508 = (C6508) obj;
        return this.f17821 == c6508.f17821 && this.f17819 == c6508.f17819 && this.f17820 == c6508.f17820;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f17821 * 31) + this.f17819) * 31) + this.f17820;
    }

    public boolean isEmpty() {
        int i = this.f17819;
        int i2 = this.f17820;
        int i3 = this.f17821;
        return i2 > 0 ? i3 > i : i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C6513(this.f17821, this.f17819, this.f17820);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.f17819;
        int i2 = this.f17820;
        int i3 = this.f17821;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
