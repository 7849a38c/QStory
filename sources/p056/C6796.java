package p056;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪哲苏兰子世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6796 implements InterfaceC6823 {
    public static final C6793 Companion = new C6793();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18242;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18243;

    public /* synthetic */ C6796(int i, String str, String str2) {
        if (1 != (i & 1)) {
            AbstractC7140.m12394(i, 1, C6794.f18240.getDescriptor());
            throw null;
        }
        this.f18243 = str;
        if ((i & 2) == 0) {
            this.f18242 = "ref/resource";
        } else {
            this.f18242 = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6796) && AbstractC4394.m8917(this.f18243, ((C6796) obj).f18243);
    }

    public final int hashCode() {
        return this.f18243.hashCode();
    }

    public final String toString() {
        return AbstractC0053.m155(new StringBuilder("ResourceReference(uri="), this.f18243, ')');
    }
}
