package p383;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9008 {
    public static final C9009 Companion = new C9009();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int f25303;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final long f25304;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final long f25305;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f25306;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f25307;

    public /* synthetic */ C9008(int i, String str, String str2, long j, long j2, int i2) {
        this.f25307 = (i & 1) == 0 ? AbstractC3056.m6668(-3540498958078201523L) : str;
        if ((i & 2) == 0) {
            this.f25306 = AbstractC3056.m6668(-3540498958078201523L);
        } else {
            this.f25306 = str2;
        }
        if ((i & 4) == 0) {
            this.f25305 = 0L;
        } else {
            this.f25305 = j;
        }
        if ((i & 8) == 0) {
            this.f25304 = 0L;
        } else {
            this.f25304 = j2;
        }
        if ((i & 16) == 0) {
            this.f25303 = 0;
        } else {
            this.f25303 = i2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9008)) {
            return false;
        }
        C9008 c9008 = (C9008) obj;
        return AbstractC4394.m8917(this.f25307, c9008.f25307) && AbstractC4394.m8917(this.f25306, c9008.f25306) && this.f25305 == c9008.f25305 && this.f25304 == c9008.f25304 && this.f25303 == c9008.f25303;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f25303) + AbstractC0053.m141(AbstractC0053.m141(AbstractC6133.m11539(this.f25307.hashCode() * 31, 31, this.f25306), 31, this.f25305), 31, this.f25304);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540646636233707187L));
        AbstractC6133.m11531(sb, this.f25307, -3540646541744426675L);
        AbstractC6133.m11531(sb, this.f25306, -3540647044255600307L);
        AbstractC6133.m11532(sb, this.f25305, -3540646997010960051L);
        AbstractC6133.m11532(sb, this.f25304, -3540426257166782131L);
        return AbstractC0053.m154(sb, this.f25303, ')');
    }

    public C9008(String str, String str2, long j, long j2, int i) {
        AbstractC6133.m11546(-3540639845890412211L, -3540646687773314739L, str);
        str2.getClass();
        this.f25307 = str;
        this.f25306 = str2;
        this.f25305 = j;
        this.f25304 = j2;
        this.f25303 = i;
    }
}
