package p383;

import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9042 {
    public static final C9041 Companion = new C9041();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C9049 f25339;

    public /* synthetic */ C9042(int i, C9049 c9049) {
        if (1 == (i & 1)) {
            this.f25339 = c9049;
        } else {
            AbstractC7140.m12394(i, 1, C9037.f25337.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9042) && AbstractC4394.m8917(this.f25339, ((C9042) obj).f25339);
    }

    public final int hashCode() {
        return this.f25339.hashCode();
    }

    public final String toString() {
        return AbstractC3056.m6668(-3540641714201185971L) + this.f25339 + ')';
    }

    public C9042(C9049 c9049) {
        AbstractC3056.m6668(-3540638862342901427L);
        this.f25339 = c9049;
    }
}
