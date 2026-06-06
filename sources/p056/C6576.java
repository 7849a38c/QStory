package p056;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言世子哲苏楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6576 implements InterfaceC6779 {
    public static final C6573 Companion = new C6573();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f17956;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f17957;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f17958;

    public /* synthetic */ C6576(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            AbstractC7140.m12394(i, 7, C6574.f17954.getDescriptor());
            throw null;
        }
        this.f17958 = str;
        this.f17957 = str2;
        this.f17956 = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6576)) {
            return false;
        }
        C6576 c6576 = (C6576) obj;
        return AbstractC4394.m8917(this.f17958, c6576.f17958) && AbstractC4394.m8917(this.f17957, c6576.f17957) && AbstractC4394.m8917(this.f17956, c6576.f17956);
    }

    public final int hashCode() {
        int iM11539 = AbstractC6133.m11539(this.f17958.hashCode() * 31, 31, this.f17957);
        String str = this.f17956;
        return iM11539 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TextResourceContents(text=");
        sb.append(this.f17958);
        sb.append(", uri=");
        sb.append(this.f17957);
        sb.append(", mimeType=");
        return AbstractC0053.m155(sb, this.f17956, ')');
    }
}
