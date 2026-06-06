package p056;

import androidx.activity.AbstractC0053;
import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪世苏子哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6750 implements InterfaceC6809 {
    public static final C6739 Companion = new C6739();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final InterfaceC5183[] f18186 = {null, AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(19)), null, null, null, null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final InterfaceC6812 f18187;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final String f18188;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Double f18189;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7148 f18190;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC6832 f18191;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int f18192;

    public C6750(int i, int i2, InterfaceC6832 interfaceC6832, C7148 c7148, Double d, String str, InterfaceC6812 interfaceC6812) {
        if (27 != (i & 27)) {
            AbstractC7140.m12394(i, 27, C6740.f18174.getDescriptor());
            throw null;
        }
        this.f18192 = i2;
        this.f18191 = interfaceC6832;
        if ((i & 4) == 0) {
            this.f18190 = AbstractC6598.f17980;
        } else {
            this.f18190 = c7148;
        }
        this.f18189 = d;
        this.f18188 = str;
        if ((i & 32) == 0) {
            this.f18187 = Method$Defined.NotificationsProgress;
        } else {
            this.f18187 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6750)) {
            return false;
        }
        C6750 c6750 = (C6750) obj;
        return this.f18192 == c6750.f18192 && AbstractC4394.m8917(this.f18191, c6750.f18191) && AbstractC4394.m8917(this.f18190, c6750.f18190) && AbstractC4394.m8917(this.f18189, c6750.f18189) && AbstractC4394.m8917(this.f18188, c6750.f18188);
    }

    public final int hashCode() {
        int iM11538 = AbstractC6133.m11538(this.f18190.f19120, (this.f18191.hashCode() + (Integer.hashCode(this.f18192) * 31)) * 31, 31);
        Double d = this.f18189;
        int iHashCode = (iM11538 + (d == null ? 0 : d.hashCode())) * 31;
        String str = this.f18188;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ProgressNotification(progress=");
        sb.append(this.f18192);
        sb.append(", progressToken=");
        sb.append(this.f18191);
        sb.append(", _meta=");
        sb.append(this.f18190);
        sb.append(", total=");
        sb.append(this.f18189);
        sb.append(", message=");
        return AbstractC0053.m155(sb, this.f18188, ')');
    }
}
