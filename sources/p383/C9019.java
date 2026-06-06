package p383;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9019 {
    public static final C9020 Companion = new C9020();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f25313;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f25314;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f25315;

    public C9019(int i, String str, String str2) {
        AbstractC6133.m11546(-3540639884545117875L, -3540639845890412211L, str);
        str2.getClass();
        this.f25315 = str;
        this.f25314 = str2;
        this.f25313 = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9019)) {
            return false;
        }
        C9019 c9019 = (C9019) obj;
        return AbstractC4394.m8917(this.f25315, c9019.f25315) && AbstractC4394.m8917(this.f25314, c9019.f25314) && this.f25313 == c9019.f25313;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25313) + AbstractC6133.m11539(this.f25315.hashCode() * 31, 31, this.f25314);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540639794350804659L));
        AbstractC6133.m11531(sb, this.f25315, -3540640185192828595L);
        AbstractC6133.m11531(sb, this.f25314, -3540426257166782131L);
        return AbstractC0053.m154(sb, this.f25313, ')');
    }

    public /* synthetic */ C9019(int i, int i2, String str, String str2) {
        if (7 != (i & 7)) {
            AbstractC7140.m12394(i, 7, C9021.f25316.getDescriptor());
            throw null;
        }
        this.f25315 = str;
        this.f25314 = str2;
        this.f25313 = i2;
    }
}
