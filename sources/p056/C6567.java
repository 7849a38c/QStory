package p056;

import java.util.List;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.AbstractC4394;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言世子兰楪哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6567 {
    public static final C6568 Companion = new C6568();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final InterfaceC5183[] f17945 = {null, AbstractC5186.m10211(LazyThreadSafetyMode.PUBLICATION, new C6627(28)), null};

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f17946;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final List f17947;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7148 f17948;

    public C6567(int i, String str, List list, C7148 c7148) {
        this.f17948 = (i & 1) == 0 ? AbstractC6598.f17980 : c7148;
        this.f17947 = (i & 2) == 0 ? null : list;
        if ((i & 4) == 0) {
            this.f17946 = "object";
        } else {
            this.f17946 = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6567)) {
            return false;
        }
        C6567 c6567 = (C6567) obj;
        return AbstractC4394.m8917(this.f17948, c6567.f17948) && AbstractC4394.m8917(this.f17947, c6567.f17947);
    }

    public final int hashCode() {
        int iHashCode = this.f17948.f19120.hashCode() * 31;
        List list = this.f17947;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        return "Input(properties=" + this.f17948 + ", required=" + this.f17947 + ')';
    }
}
