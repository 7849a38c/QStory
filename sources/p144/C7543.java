package p144;

import androidx.activity.AbstractC0053;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import p035.C6335;
import p048.C6515;

/* JADX INFO: renamed from: 飘花落叶言子兰楪苏哲世.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7543 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f20431;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final List f20432;

    public C7543(int i, List list) {
        this.f20432 = list;
        this.f20431 = i;
        if (list.isEmpty() && i == -1) {
            return;
        }
        if (!list.isEmpty()) {
            int size = list.size();
            if (i >= 0 && i < size) {
                return;
            }
        }
        C6335.m11894(AbstractC0053.m148(i, "Invalid 'NavigationEventHistory' state:  'currentIndex' must be within the bounds of 'mergedHistory' (or -1 if empty). Received: currentIndex = '", "', bounds = '"), new C6515(0, list.size() - 1, 1), "'.");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7543.class != obj.getClass()) {
            return false;
        }
        C7543 c7543 = (C7543) obj;
        return this.f20431 == c7543.f20431 && AbstractC4394.m8917(this.f20432, c7543.f20432);
    }

    public final int hashCode() {
        return this.f20432.hashCode() + (this.f20431 * 31);
    }

    public final String toString() {
        return "NavigationEventHistory(currentIndex=" + this.f20431 + ", mergedHistory=" + this.f20432 + ')';
    }

    public C7543() {
        this(-1, EmptyList.INSTANCE);
    }
}
