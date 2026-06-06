package p056;

import androidx.activity.AbstractC0053;
import kotlin.jvm.internal.AbstractC4394;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言世子苏兰哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6583 implements InterfaceC6728 {
    public static final C6584 Companion = new C6584();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f17964;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f17965;

    public /* synthetic */ C6583(int i, String str, String str2) {
        this.f17965 = (i & 1) == 0 ? null : str;
        if ((i & 2) == 0) {
            this.f17964 = "text";
        } else {
            this.f17964 = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6583) && AbstractC4394.m8917(this.f17965, ((C6583) obj).f17965);
    }

    public final int hashCode() {
        String str = this.f17965;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return AbstractC0053.m155(new StringBuilder("TextContent(text="), this.f17965, ')');
    }
}
