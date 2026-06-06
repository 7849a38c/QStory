package p056;

import androidx.activity.AbstractC0053;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6726 implements InterfaceC6723 {
    public static final C6725 Companion = new C6725();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final int f18161;

    public /* synthetic */ C6726(int i, int i2) {
        if (1 == (i & 1)) {
            this.f18161 = i2;
        } else {
            AbstractC7140.m12394(i, 1, C6721.f18158.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6726) && this.f18161 == ((C6726) obj).f18161;
    }

    @Override // p056.InterfaceC6723
    public final int getCode() {
        return this.f18161;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f18161);
    }

    public final String toString() {
        return AbstractC0053.m154(new StringBuilder("Unknown(code="), this.f18161, ')');
    }

    public C6726(int i) {
        this.f18161 = i;
    }
}
