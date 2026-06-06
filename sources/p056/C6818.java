package p056;

import io.modelcontextprotocol.kotlin.sdk.LoggingLevel;
import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪子苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6818 implements InterfaceC6809 {
    public static final C6802 Companion = new C6802();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final InterfaceC5183[] f18263 = {AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(15)), null, null, null, null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final InterfaceC6812 f18264;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7148 f18265;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C7148 f18266;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18267;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final LoggingLevel f18268;

    public C6818(int i, LoggingLevel loggingLevel, String str, C7148 c7148, C7148 c71482, InterfaceC6812 interfaceC6812) {
        if (1 != (i & 1)) {
            AbstractC7140.m12394(i, 1, C6803.f18250.getDescriptor());
            throw null;
        }
        this.f18268 = loggingLevel;
        if ((i & 2) == 0) {
            this.f18267 = null;
        } else {
            this.f18267 = str;
        }
        if ((i & 4) == 0) {
            this.f18266 = AbstractC6598.f17980;
        } else {
            this.f18266 = c7148;
        }
        if ((i & 8) == 0) {
            this.f18265 = AbstractC6598.f17980;
        } else {
            this.f18265 = c71482;
        }
        if ((i & 16) == 0) {
            this.f18264 = Method$Defined.NotificationsMessage;
        } else {
            this.f18264 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6818)) {
            return false;
        }
        C6818 c6818 = (C6818) obj;
        return this.f18268 == c6818.f18268 && AbstractC4394.m8917(this.f18267, c6818.f18267) && AbstractC4394.m8917(this.f18266, c6818.f18266) && AbstractC4394.m8917(this.f18265, c6818.f18265);
    }

    public final int hashCode() {
        int iHashCode = this.f18268.hashCode() * 31;
        String str = this.f18267;
        return this.f18265.f19120.hashCode() + AbstractC6133.m11538(this.f18266.f19120, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LoggingMessageNotification(level=");
        sb.append(this.f18268);
        sb.append(", logger=");
        sb.append(this.f18267);
        sb.append(", data=");
        sb.append(this.f18266);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18265, ')');
    }
}
