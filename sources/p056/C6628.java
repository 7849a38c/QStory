package p056;

import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6628 implements InterfaceC6792 {
    public static final C6620 Companion = new C6620();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7148 f18022;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6629 f18023;

    public C6628(int i, C6629 c6629, C7148 c7148) {
        if (1 != (i & 1)) {
            AbstractC7140.m12394(i, 1, C6621.f18013.getDescriptor());
            throw null;
        }
        this.f18023 = c6629;
        if ((i & 2) == 0) {
            this.f18022 = AbstractC6598.f17980;
        } else {
            this.f18022 = c7148;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6628)) {
            return false;
        }
        C6628 c6628 = (C6628) obj;
        return AbstractC4394.m8917(this.f18023, c6628.f18023) && AbstractC4394.m8917(this.f18022, c6628.f18022);
    }

    public final int hashCode() {
        return this.f18022.f19120.hashCode() + (this.f18023.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompleteResult(completion=");
        sb.append(this.f18023);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18022, ')');
    }
}
