package p144;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: 飘花落叶言子兰楪苏哲世.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7555 extends AbstractC7552 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f20471;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7547 f20472;

    public C7555(C7547 c7547, int i) {
        c7547.getClass();
        this.f20472 = c7547;
        this.f20471 = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7555.class != obj.getClass()) {
            return false;
        }
        C7555 c7555 = (C7555) obj;
        return this.f20471 == c7555.f20471 && AbstractC4394.m8917(this.f20472, c7555.f20472);
    }

    public final int hashCode() {
        return this.f20472.hashCode() + (this.f20471 * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InProgress(latestEvent=");
        sb.append(this.f20472);
        sb.append(", direction=");
        return AbstractC0053.m154(sb, this.f20471, ')');
    }
}
