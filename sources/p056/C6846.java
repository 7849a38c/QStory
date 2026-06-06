package p056;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪苏子哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6846 implements InterfaceC6823 {
    public static final C6845 Companion = new C6845();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18290;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18291;

    public /* synthetic */ C6846(int i, String str, String str2) {
        if (1 != (i & 1)) {
            AbstractC7140.m12394(i, 1, C6841.f18287.getDescriptor());
            throw null;
        }
        this.f18291 = str;
        if ((i & 2) == 0) {
            this.f18290 = "ref/prompt";
        } else {
            this.f18290 = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6846) && AbstractC4394.m8917(this.f18291, ((C6846) obj).f18291);
    }

    public final int hashCode() {
        return this.f18291.hashCode();
    }

    public final String toString() {
        return AbstractC0053.m155(new StringBuilder("PromptReference(name="), this.f18291, ')');
    }
}
