package p056;

import kotlin.jvm.internal.AbstractC4394;
import p087.AbstractC7140;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言楪兰苏哲子世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6772 {
    public static final C6769 Companion = new C6769();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Boolean f18216;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Boolean f18217;

    public /* synthetic */ C6772(int i, Boolean bool, Boolean bool2) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C6770.f18214.getDescriptor());
            throw null;
        }
        this.f18217 = bool;
        this.f18216 = bool2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6772)) {
            return false;
        }
        C6772 c6772 = (C6772) obj;
        return AbstractC4394.m8917(this.f18217, c6772.f18217) && AbstractC4394.m8917(this.f18216, c6772.f18216);
    }

    public final int hashCode() {
        Boolean bool = this.f18217;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.f18216;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        return "Resources(subscribe=" + this.f18217 + ", listChanged=" + this.f18216 + ')';
    }

    public C6772() {
        this.f18217 = null;
        this.f18216 = null;
    }
}
