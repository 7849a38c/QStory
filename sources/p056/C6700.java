package p056;

import androidx.window.area.C2558;
import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6700 implements InterfaceC6809 {
    public static final C6699 Companion = new C6699();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final InterfaceC5183[] f18119 = {AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C2558(26)), null, null, null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final InterfaceC6812 f18120;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7148 f18121;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18122;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6832 f18123;

    public C6700(int i, InterfaceC6832 interfaceC6832, String str, C7148 c7148, InterfaceC6812 interfaceC6812) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C6702.f18128.getDescriptor());
            throw null;
        }
        this.f18123 = interfaceC6832;
        this.f18122 = str;
        if ((i & 4) == 0) {
            this.f18121 = AbstractC6598.f17980;
        } else {
            this.f18121 = c7148;
        }
        if ((i & 8) == 0) {
            this.f18120 = Method$Defined.NotificationsCancelled;
        } else {
            this.f18120 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6700)) {
            return false;
        }
        C6700 c6700 = (C6700) obj;
        return AbstractC4394.m8917(this.f18123, c6700.f18123) && AbstractC4394.m8917(this.f18122, c6700.f18122) && AbstractC4394.m8917(this.f18121, c6700.f18121);
    }

    public final int hashCode() {
        int iHashCode = this.f18123.hashCode() * 31;
        String str = this.f18122;
        return this.f18121.f19120.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CancelledNotification(requestId=");
        sb.append(this.f18123);
        sb.append(", reason=");
        sb.append(this.f18122);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18121, ')');
    }

    public C6700(InterfaceC6832 interfaceC6832, String str) {
        C7148 c7148 = AbstractC6598.f17980;
        interfaceC6832.getClass();
        c7148.getClass();
        this.f18123 = interfaceC6832;
        this.f18122 = str;
        this.f18121 = c7148;
        this.f18120 = Method$Defined.NotificationsCancelled;
    }
}
