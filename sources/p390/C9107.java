package p390;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言苏楪哲世子兰.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C9107 {
    public static final C9108 Companion = new C9108();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f25476;

    public /* synthetic */ C9107(int i, String str) {
        if (1 == (i & 1)) {
            this.f25476 = str;
        } else {
            AbstractC7140.m12394(i, 1, C9109.f25477.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9107) && AbstractC4394.m8917(this.f25476, ((C9107) obj).f25476);
    }

    public final int hashCode() {
        return this.f25476.hashCode();
    }

    public final String toString() {
        return AbstractC0053.m156("ClassInfo(className=", this.f25476, ")");
    }

    public C9107(String str) {
        this.f25476 = str;
    }
}
