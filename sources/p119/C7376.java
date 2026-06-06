package p119;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7376 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public String f20007;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f20008;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public boolean f20006 = false;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public C7367 f20005 = null;

    public C7376(String str, String str2) {
        this.f20008 = str;
        this.f20007 = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7376)) {
            return false;
        }
        C7376 c7376 = (C7376) obj;
        return AbstractC4394.m8917(this.f20008, c7376.f20008) && AbstractC4394.m8917(this.f20007, c7376.f20007) && this.f20006 == c7376.f20006 && AbstractC4394.m8917(this.f20005, c7376.f20005);
    }

    public final int hashCode() {
        int iM140 = AbstractC0053.m140(AbstractC6133.m11539(this.f20008.hashCode() * 31, 31, this.f20007), 31, this.f20006);
        C7367 c7367 = this.f20005;
        return iM140 + (c7367 == null ? 0 : c7367.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextSubstitution(layoutCache=");
        sb.append(this.f20005);
        sb.append(", isShowingSubstitution=");
        return AbstractC0053.m150(sb, this.f20006, ')');
    }
}
