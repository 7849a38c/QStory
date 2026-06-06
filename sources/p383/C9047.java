package p383;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import p007.AbstractC6133;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪世子兰哲.飘花落叶言子苏世楪兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9047 {
    public static final C9048 Companion = new C9048();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final long f25342;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f25343;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f25344;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f25345;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f25346;

    public /* synthetic */ C9047(int i, int i2, int i3, int i4, int i5, long j) {
        if ((i & 1) == 0) {
            this.f25346 = 0;
        } else {
            this.f25346 = i2;
        }
        if ((i & 2) == 0) {
            this.f25345 = 0;
        } else {
            this.f25345 = i3;
        }
        if ((i & 4) == 0) {
            this.f25344 = 0;
        } else {
            this.f25344 = i4;
        }
        if ((i & 8) == 0) {
            this.f25343 = 0;
        } else {
            this.f25343 = i5;
        }
        if ((i & 16) == 0) {
            this.f25342 = 0L;
        } else {
            this.f25342 = j;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9047)) {
            return false;
        }
        C9047 c9047 = (C9047) obj;
        return this.f25346 == c9047.f25346 && this.f25345 == c9047.f25345 && this.f25344 == c9047.f25344 && this.f25343 == c9047.f25343 && this.f25342 == c9047.f25342;
    }

    public final int hashCode() {
        return Long.hashCode(this.f25342) + AbstractC0053.m143(this.f25343, AbstractC0053.m143(this.f25344, AbstractC0053.m143(this.f25345, Integer.hashCode(this.f25346) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(AbstractC3056.m6668(-3540651055755054771L));
        AbstractC6133.m11533(sb, this.f25346, -3540650935495970483L);
        AbstractC6133.m11533(sb, this.f25345, -3540651442302111411L);
        AbstractC6133.m11533(sb, this.f25344, -3540426257166782131L);
        AbstractC6133.m11533(sb, this.f25343, -3540647044255600307L);
        sb.append(this.f25342);
        sb.append(')');
        return sb.toString();
    }
}
