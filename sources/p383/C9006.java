package p383;

import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9006 {
    public static final C9014 Companion = new C9014();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C9003 f25300;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f25301;

    public /* synthetic */ C9006(int i, String str, C9003 c9003) {
        if (2 != (i & 2)) {
            AbstractC7140.m12394(i, 2, C9015.f25311.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.f25301 = AbstractC3056.m6668(-3540498958078201523L);
        } else {
            this.f25301 = str;
        }
        this.f25300 = c9003;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9006)) {
            return false;
        }
        C9006 c9006 = (C9006) obj;
        return AbstractC4394.m8917(this.f25301, c9006.f25301) && AbstractC4394.m8917(this.f25300, c9006.f25300);
    }

    public final int hashCode() {
        return this.f25300.hashCode() + (this.f25301.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540646636233707187L));
        AbstractC6133.m11531(sb, this.f25301, -3540646125132598963L);
        sb.append(this.f25300);
        sb.append(')');
        return sb.toString();
    }

    public C9006(String str, C9003 c9003) {
        AbstractC6133.m11546(-3540639845890412211L, -3540645605441556147L, str);
        this.f25301 = str;
        this.f25300 = c9003;
    }
}
