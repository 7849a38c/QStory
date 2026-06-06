package p383;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9003 {
    public static final C9004 Companion = new C9004();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f25294;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final long f25295;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f25296;

    public /* synthetic */ C9003(int i, int i2, long j, String str) {
        this.f25296 = (i & 1) == 0 ? 0 : i2;
        if ((i & 2) == 0) {
            this.f25295 = 0L;
        } else {
            this.f25295 = j;
        }
        if ((i & 4) == 0) {
            this.f25294 = AbstractC3056.m6668(-3540498958078201523L);
        } else {
            this.f25294 = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9003)) {
            return false;
        }
        C9003 c9003 = (C9003) obj;
        return this.f25296 == c9003.f25296 && this.f25295 == c9003.f25295 && AbstractC4394.m8917(this.f25294, c9003.f25294);
    }

    public final int hashCode() {
        return this.f25294.hashCode() + AbstractC0053.m141(Integer.hashCode(this.f25296) * 31, 31, this.f25295);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540645699930836659L));
        AbstractC6133.m11533(sb, this.f25296, -3540647044255600307L);
        AbstractC6133.m11532(sb, this.f25295, -3540646180967173811L);
        return AbstractC0053.m155(sb, this.f25294, ')');
    }

    public C9003(int i, long j, String str) {
        AbstractC3056.m6668(-3540645760060378803L);
        str.getClass();
        this.f25296 = i;
        this.f25295 = j;
        this.f25294 = str;
    }
}
