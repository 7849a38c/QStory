package p246;

import androidx.activity.AbstractC0053;
import kotlin.coroutines.AbstractC4358;
import kotlin.jvm.internal.AbstractC4394;
import p075.C6957;

/* JADX INFO: renamed from: 飘花落叶言楪兰哲苏子世.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8151 extends AbstractC4358 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final C6957 f22489 = new C6957(18);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final String f22490;

    public C8151(String str) {
        super(f22489);
        this.f22490 = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8151) && AbstractC4394.m8917(this.f22490, ((C8151) obj).f22490);
    }

    public final int hashCode() {
        return this.f22490.hashCode();
    }

    public final String toString() {
        return AbstractC0053.m155(new StringBuilder("PluginName("), this.f22490, ')');
    }
}
