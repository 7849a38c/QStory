package p383;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9052 {
    public static final C9053 Companion = new C9053();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f25358;

    public /* synthetic */ C9052(int i, String str) {
        if ((i & 1) == 0) {
            this.f25358 = AbstractC3056.m6668(-3540498958078201523L);
        } else {
            this.f25358 = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9052) && AbstractC4394.m8917(this.f25358, ((C9052) obj).f25358);
    }

    public final int hashCode() {
        return this.f25358.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540647821644680883L));
        return AbstractC0053.m155(sb, this.f25358, ')');
    }
}
