package p383;

import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9056 {
    public static final C8997 Companion = new C8997();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8995 f25362;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C9052 f25363;

    public /* synthetic */ C9056(int i, C9052 c9052, C8995 c8995) {
        if ((i & 1) == 0) {
            this.f25363 = null;
        } else {
            this.f25363 = c9052;
        }
        if ((i & 2) == 0) {
            this.f25362 = null;
        } else {
            this.f25362 = c8995;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9056)) {
            return false;
        }
        C9056 c9056 = (C9056) obj;
        return AbstractC4394.m8917(this.f25363, c9056.f25363) && AbstractC4394.m8917(this.f25362, c9056.f25362);
    }

    public final int hashCode() {
        C9052 c9052 = this.f25363;
        int iHashCode = (c9052 == null ? 0 : c9052.f25358.hashCode()) * 31;
        C8995 c8995 = this.f25362;
        return iHashCode + (c8995 != null ? c8995.f25289.hashCode() : 0);
    }

    public final String toString() {
        return AbstractC3056.m6668(-3540647744335269555L) + this.f25363 + AbstractC3056.m6668(-3540647658435923635L) + this.f25362 + ')';
    }
}
