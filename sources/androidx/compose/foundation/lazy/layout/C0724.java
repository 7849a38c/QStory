package androidx.compose.foundation.lazy.layout;

import androidx.activity.AbstractC0053;
import p176.AbstractC7736;

/* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0724 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f2033;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f2034;

    public C0724(int i, int i2) {
        this.f2034 = i;
        this.f2033 = i2;
        if (!(i >= 0)) {
            AbstractC7736.m13056("negative start index");
        }
        if (i2 >= i) {
            return;
        }
        AbstractC7736.m13056("end index greater than start");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0724)) {
            return false;
        }
        C0724 c0724 = (C0724) obj;
        return this.f2034 == c0724.f2034 && this.f2033 == c0724.f2033;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2033) + (Integer.hashCode(this.f2034) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Interval(start=");
        sb.append(this.f2034);
        sb.append(", end=");
        return AbstractC0053.m154(sb, this.f2033, ')');
    }
}
