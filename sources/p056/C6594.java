package p056;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言世楪哲苏子兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6594 implements InterfaceC6779 {
    public static final C6591 Companion = new C6591();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f17976;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f17977;

    public /* synthetic */ C6594(int i, String str, String str2) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C6592.f17974.getDescriptor());
            throw null;
        }
        this.f17977 = str;
        this.f17976 = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6594)) {
            return false;
        }
        C6594 c6594 = (C6594) obj;
        return AbstractC4394.m8917(this.f17977, c6594.f17977) && AbstractC4394.m8917(this.f17976, c6594.f17976);
    }

    public final int hashCode() {
        int iHashCode = this.f17977.hashCode() * 31;
        String str = this.f17976;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("UnknownResourceContents(uri=");
        sb.append(this.f17977);
        sb.append(", mimeType=");
        return AbstractC0053.m155(sb, this.f17976, ')');
    }
}
