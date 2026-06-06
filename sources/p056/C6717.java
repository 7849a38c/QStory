package p056;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子苏哲兰世楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6717 {
    public static final C6718 Companion = new C6718();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18155;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18156;

    public /* synthetic */ C6717(int i, String str, String str2) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C6715.f18151.getDescriptor());
            throw null;
        }
        this.f18156 = str;
        this.f18155 = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6717)) {
            return false;
        }
        C6717 c6717 = (C6717) obj;
        return AbstractC4394.m8917(this.f18156, c6717.f18156) && AbstractC4394.m8917(this.f18155, c6717.f18155);
    }

    public final int hashCode() {
        return this.f18155.hashCode() + (this.f18156.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Implementation(name=");
        sb.append(this.f18156);
        sb.append(", version=");
        return AbstractC0053.m155(sb, this.f18155, ')');
    }

    public C6717() {
        this.f18156 = "mcp-ktor";
        this.f18155 = "0.5.0";
    }
}
