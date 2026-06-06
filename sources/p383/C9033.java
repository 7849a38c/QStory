package p383;

import com.bumptech.glide.AbstractC3056;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9033 {
    public static final C9036 Companion = new C9036();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long f25330;

    public /* synthetic */ C9033(int i, long j) {
        if ((i & 1) == 0) {
            this.f25330 = 0L;
        } else {
            this.f25330 = j;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9033) && this.f25330 == ((C9033) obj).f25330;
    }

    public final int hashCode() {
        return Long.hashCode(this.f25330);
    }

    public final String toString() {
        return AbstractC3056.m6668(-3540640850912759475L) + this.f25330 + ')';
    }
}
