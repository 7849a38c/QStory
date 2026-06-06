package p056;

import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6607 implements InterfaceC6792 {
    public static final C6611 Companion = new C6611();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7148 f17988;

    public C6607(int i, C7148 c7148) {
        if ((i & 1) == 0) {
            this.f17988 = AbstractC6598.f17980;
        } else {
            this.f17988 = c7148;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6607) && AbstractC4394.m8917(this.f17988, ((C6607) obj).f17988);
    }

    public final int hashCode() {
        return this.f17988.f19120.hashCode();
    }

    public final String toString() {
        return AbstractC6133.m11552(new StringBuilder("EmptyRequestResult(_meta="), this.f17988, ')');
    }

    public C6607() {
        C7148 c7148 = AbstractC6598.f17980;
        c7148.getClass();
        this.f17988 = c7148;
    }
}
