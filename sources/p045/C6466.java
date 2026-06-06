package p045;

import androidx.activity.AbstractC0053;

/* JADX INFO: renamed from: 飘花落叶言世子兰哲楪苏.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6466 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f17752;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC6469 f17753;

    public C6466(AbstractC6469 abstractC6469, int i) {
        this.f17753 = abstractC6469;
        this.f17752 = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6466)) {
            return false;
        }
        C6466 c6466 = (C6466) obj;
        return this.f17753.equals(c6466.f17753) && this.f17752 == c6466.f17752;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f17752) + (this.f17753.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KindWithArity(kind=");
        sb.append(this.f17753);
        sb.append(", arity=");
        return AbstractC0053.m154(sb, this.f17752, ')');
    }
}
