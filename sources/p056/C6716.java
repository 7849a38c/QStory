package p056;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子苏哲世楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6716 implements InterfaceC6728 {
    public static final C6720 Companion = new C6720();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f18152;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18153;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18154;

    public /* synthetic */ C6716(int i, String str, String str2, String str3) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C6719.f18157.getDescriptor());
            throw null;
        }
        this.f18154 = str;
        this.f18153 = str2;
        if ((i & 4) == 0) {
            this.f18152 = "image";
        } else {
            this.f18152 = str3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6716)) {
            return false;
        }
        C6716 c6716 = (C6716) obj;
        return AbstractC4394.m8917(this.f18154, c6716.f18154) && AbstractC4394.m8917(this.f18153, c6716.f18153);
    }

    public final int hashCode() {
        return this.f18153.hashCode() + (this.f18154.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageContent(data=");
        sb.append(this.f18154);
        sb.append(", mimeType=");
        return AbstractC0053.m155(sb, this.f18153, ')');
    }
}
