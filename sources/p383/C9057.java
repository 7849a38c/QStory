package p383;

import com.bumptech.glide.AbstractC3056;
import java.util.List;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import p089.InterfaceC7177;
import p332.C8797;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9057 {
    public static final C9002 Companion = new C9002();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final InterfaceC5183[] f25364 = {AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C8797(12))};

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final List f25365;

    public C9057(int i, List list) {
        if ((i & 1) == 0) {
            this.f25365 = EmptyList.INSTANCE;
        } else {
            this.f25365 = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9057) && AbstractC4394.m8917(this.f25365, ((C9057) obj).f25365);
    }

    public final int hashCode() {
        return this.f25365.hashCode();
    }

    public final String toString() {
        return AbstractC3056.m6668(-3540648152357162675L) + this.f25365 + ')';
    }
}
