package p056;

import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪哲兰苏子世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6786 implements InterfaceC6809 {
    public static final C6782 Companion = new C6782();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC6812 f18231;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7148 f18232;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18233;

    public C6786(int i, String str, C7148 c7148, InterfaceC6812 interfaceC6812) {
        if (1 != (i & 1)) {
            AbstractC7140.m12394(i, 1, C6781.f18226.getDescriptor());
            throw null;
        }
        this.f18233 = str;
        if ((i & 2) == 0) {
            this.f18232 = AbstractC6598.f17980;
        } else {
            this.f18232 = c7148;
        }
        if ((i & 4) == 0) {
            this.f18231 = Method$Defined.NotificationsResourcesUpdated;
        } else {
            this.f18231 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6786)) {
            return false;
        }
        C6786 c6786 = (C6786) obj;
        return AbstractC4394.m8917(this.f18233, c6786.f18233) && AbstractC4394.m8917(this.f18232, c6786.f18232);
    }

    public final int hashCode() {
        return this.f18232.f19120.hashCode() + (this.f18233.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResourceUpdatedNotification(uri=");
        sb.append(this.f18233);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18232, ')');
    }
}
