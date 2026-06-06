package p160;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: 飘花落叶言子哲兰苏世楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7631 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final LinkedHashMap f20727 = new LinkedHashMap();

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC7631) {
            return AbstractC4394.m8917(this.f20727, ((AbstractC7631) obj).f20727);
        }
        return false;
    }

    public final int hashCode() {
        return this.f20727.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.f20727 + ')';
    }
}
