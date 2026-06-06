package p056;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪哲兰子苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6784 {
    public static final C6783 Companion = new C6783();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String f18227;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f18228;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18229;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18230;

    public /* synthetic */ C6784(String str, String str2, String str3, int i, String str4) {
        if (15 != (i & 15)) {
            AbstractC7140.m12394(i, 15, C6795.f18241.getDescriptor());
            throw null;
        }
        this.f18230 = str;
        this.f18229 = str2;
        this.f18228 = str3;
        this.f18227 = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6784)) {
            return false;
        }
        C6784 c6784 = (C6784) obj;
        return AbstractC4394.m8917(this.f18230, c6784.f18230) && AbstractC4394.m8917(this.f18229, c6784.f18229) && AbstractC4394.m8917(this.f18228, c6784.f18228) && AbstractC4394.m8917(this.f18227, c6784.f18227);
    }

    public final int hashCode() {
        int iM11539 = AbstractC6133.m11539(this.f18230.hashCode() * 31, 31, this.f18229);
        String str = this.f18228;
        int iHashCode = (iM11539 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f18227;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ResourceTemplate(uriTemplate=");
        sb.append(this.f18230);
        sb.append(", name=");
        sb.append(this.f18229);
        sb.append(", description=");
        sb.append(this.f18228);
        sb.append(", mimeType=");
        return AbstractC0053.m155(sb, this.f18227, ')');
    }
}
