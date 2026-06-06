package p056;

import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言世子兰苏楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6570 {
    public static final C6571 Companion = new C6571();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C6567 f17950;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f17951;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f17952;

    public /* synthetic */ C6570(int i, String str, String str2, C6567 c6567) {
        if (7 != (i & 7)) {
            AbstractC7140.m12394(i, 7, C6575.f17955.getDescriptor());
            throw null;
        }
        this.f17952 = str;
        this.f17951 = str2;
        this.f17950 = c6567;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6570)) {
            return false;
        }
        C6570 c6570 = (C6570) obj;
        return AbstractC4394.m8917(this.f17952, c6570.f17952) && AbstractC4394.m8917(this.f17951, c6570.f17951) && AbstractC4394.m8917(this.f17950, c6570.f17950);
    }

    public final int hashCode() {
        int iHashCode = this.f17952.hashCode() * 31;
        String str = this.f17951;
        return this.f17950.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "Tool(name=" + this.f17952 + ", description=" + this.f17951 + ", inputSchema=" + this.f17950 + ')';
    }
}
