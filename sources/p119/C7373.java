package p119;

import androidx.activity.AbstractC0053;
import androidx.compose.ui.text.C2068;
import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7373 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public C2068 f19999;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C2068 f20000;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public boolean f19998 = false;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public C7368 f19997 = null;

    public C7373(C2068 c2068, C2068 c20682) {
        this.f20000 = c2068;
        this.f19999 = c20682;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7373)) {
            return false;
        }
        C7373 c7373 = (C7373) obj;
        return this.f20000.equals(c7373.f20000) && AbstractC4394.m8917(this.f19999, c7373.f19999) && this.f19998 == c7373.f19998 && AbstractC4394.m8917(this.f19997, c7373.f19997);
    }

    public final int hashCode() {
        int iM140 = AbstractC0053.m140((this.f19999.hashCode() + (this.f20000.hashCode() * 31)) * 31, 31, this.f19998);
        C7368 c7368 = this.f19997;
        return iM140 + (c7368 == null ? 0 : c7368.hashCode());
    }

    public final String toString() {
        return "TextSubstitutionValue(original=" + ((Object) this.f20000) + ", substitution=" + ((Object) this.f19999) + ", isShowingSubstitution=" + this.f19998 + ", layoutCache=" + this.f19997 + ')';
    }
}
