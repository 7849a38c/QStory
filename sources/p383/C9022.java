package p383;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9022 {
    public static final C9023 Companion = new C9023();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f25317;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f25318;

    public /* synthetic */ C9022(int i, int i2, String str) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C9024.f25319.getDescriptor());
            throw null;
        }
        this.f25318 = str;
        this.f25317 = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9022)) {
            return false;
        }
        C9022 c9022 = (C9022) obj;
        return AbstractC4394.m8917(this.f25318, c9022.f25318) && this.f25317 == c9022.f25317;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25317) + (this.f25318.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540425849144889011L));
        AbstractC6133.m11531(sb, this.f25318, -3540426257166782131L);
        return AbstractC0053.m154(sb, this.f25317, ')');
    }

    public C9022(String str, int i) {
        AbstractC3056.m6668(-3540469155300134579L);
        str.getClass();
        this.f25318 = str;
        this.f25317 = i;
    }
}
