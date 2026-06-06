package p128;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言子兰世哲楪苏.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7465 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final View f20213;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final HashMap f20214 = new HashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ArrayList f20212 = new ArrayList();

    public C7465(View view) {
        this.f20213 = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C7465)) {
            return false;
        }
        C7465 c7465 = (C7465) obj;
        return this.f20213 == c7465.f20213 && this.f20214.equals(c7465.f20214);
    }

    public final int hashCode() {
        return this.f20214.hashCode() + (this.f20213.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbM11553 = AbstractC6133.m11553("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n", "    view = ");
        sbM11553.append(this.f20213);
        sbM11553.append("\n");
        String strConcat = sbM11553.toString().concat("    values:");
        HashMap map = this.f20214;
        for (String str : map.keySet()) {
            strConcat = strConcat + "    " + str + ": " + map.get(str) + "\n";
        }
        return strConcat;
    }
}
