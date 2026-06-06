package p056;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言世楪子兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6595 implements InterfaceC6728 {
    public static final C6596 Companion = new C6596();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f17978;

    public /* synthetic */ C6595(int i, String str) {
        if (1 == (i & 1)) {
            this.f17978 = str;
        } else {
            AbstractC7140.m12394(i, 1, C6597.f17979.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6595) && AbstractC4394.m8917(this.f17978, ((C6595) obj).f17978);
    }

    public final int hashCode() {
        return this.f17978.hashCode();
    }

    public final String toString() {
        return AbstractC0053.m155(new StringBuilder("UnknownContent(type="), this.f17978, ')');
    }
}
