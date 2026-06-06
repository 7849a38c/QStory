package p056;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪哲世子兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6777 {
    public static final C6778 Companion = new C6778();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String f18221;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f18222;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18223;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18224;

    public /* synthetic */ C6777(String str, String str2, String str3, int i, String str4) {
        if (15 != (i & 15)) {
            AbstractC7140.m12394(i, 15, C6790.f18238.getDescriptor());
            throw null;
        }
        this.f18224 = str;
        this.f18223 = str2;
        this.f18222 = str3;
        this.f18221 = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6777)) {
            return false;
        }
        C6777 c6777 = (C6777) obj;
        return AbstractC4394.m8917(this.f18224, c6777.f18224) && AbstractC4394.m8917(this.f18223, c6777.f18223) && AbstractC4394.m8917(this.f18222, c6777.f18222) && AbstractC4394.m8917(this.f18221, c6777.f18221);
    }

    public final int hashCode() {
        int iM11539 = AbstractC6133.m11539(this.f18224.hashCode() * 31, 31, this.f18223);
        String str = this.f18222;
        int iHashCode = (iM11539 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f18221;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Resource(uri=");
        sb.append(this.f18224);
        sb.append(", name=");
        sb.append(this.f18223);
        sb.append(", description=");
        sb.append(this.f18222);
        sb.append(", mimeType=");
        return AbstractC0053.m155(sb, this.f18221, ')');
    }
}
