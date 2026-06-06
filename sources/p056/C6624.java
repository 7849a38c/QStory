package p056;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6624 {
    public static final C6688 Companion = new C6688();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18018;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18019;

    public /* synthetic */ C6624(int i, String str, String str2) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C6687.f18105.getDescriptor());
            throw null;
        }
        this.f18019 = str;
        this.f18018 = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6624)) {
            return false;
        }
        C6624 c6624 = (C6624) obj;
        return AbstractC4394.m8917(this.f18019, c6624.f18019) && AbstractC4394.m8917(this.f18018, c6624.f18018);
    }

    public final int hashCode() {
        return this.f18018.hashCode() + (this.f18019.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Argument(name=");
        sb.append(this.f18019);
        sb.append(", value=");
        return AbstractC0053.m155(sb, this.f18018, ')');
    }
}
