package p056;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言世楪苏兰哲子, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6601 implements InterfaceC6823 {
    public static final C6602 Companion = new C6602();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f17984;

    public /* synthetic */ C6601(int i, String str) {
        if (1 == (i & 1)) {
            this.f17984 = str;
        } else {
            AbstractC7140.m12394(i, 1, C6603.f17985.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6601) && AbstractC4394.m8917(this.f17984, ((C6601) obj).f17984);
    }

    public final int hashCode() {
        return this.f17984.hashCode();
    }

    public final String toString() {
        return AbstractC0053.m155(new StringBuilder("UnknownReference(type="), this.f17984, ')');
    }
}
