package p056;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪子苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6819 implements InterfaceC6812 {
    public static final C6822 Companion = new C6822();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final String f18269;

    public /* synthetic */ C6819(int i, String str) {
        if (1 == (i & 1)) {
            this.f18269 = str;
        } else {
            AbstractC7140.m12394(i, 1, C6821.f18270.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6819) && AbstractC4394.m8917(this.f18269, ((C6819) obj).f18269);
    }

    @Override // p056.InterfaceC6812
    public final String getValue() {
        return this.f18269;
    }

    public final int hashCode() {
        return this.f18269.hashCode();
    }

    public final String toString() {
        return AbstractC0053.m155(new StringBuilder("Custom(value="), this.f18269, ')');
    }

    public C6819(String str) {
        str.getClass();
        this.f18269 = str;
    }
}
