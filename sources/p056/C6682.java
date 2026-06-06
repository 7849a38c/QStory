package p056;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6682 implements InterfaceC6779 {
    public static final C6683 Companion = new C6683();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f18100;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18101;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18102;

    public /* synthetic */ C6682(int i, String str, String str2, String str3) {
        if (7 != (i & 7)) {
            AbstractC7140.m12394(i, 7, C6684.f18103.getDescriptor());
            throw null;
        }
        this.f18102 = str;
        this.f18101 = str2;
        this.f18100 = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6682)) {
            return false;
        }
        C6682 c6682 = (C6682) obj;
        return AbstractC4394.m8917(this.f18102, c6682.f18102) && AbstractC4394.m8917(this.f18101, c6682.f18101) && AbstractC4394.m8917(this.f18100, c6682.f18100);
    }

    public final int hashCode() {
        int iM11539 = AbstractC6133.m11539(this.f18102.hashCode() * 31, 31, this.f18101);
        String str = this.f18100;
        return iM11539 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BlobResourceContents(blob=");
        sb.append(this.f18102);
        sb.append(", uri=");
        sb.append(this.f18101);
        sb.append(", mimeType=");
        return AbstractC0053.m155(sb, this.f18100, ')');
    }
}
