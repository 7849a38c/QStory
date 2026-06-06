package p087;

import androidx.core.view.C2268;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.collections.AbstractC4343;
import kotlin.collections.C4341;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import kotlin.text.C5148;
import p091.C7192;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7104 extends C7125 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final InterfaceC5183 f19039;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final C7192 f19040;

    public C7104(String str, int i) {
        super(str, null, i);
        this.f19040 = C7192.f19209;
        this.f19039 = AbstractC5186.m10210(new C5148(i, str, this));
    }

    @Override // p087.C7125
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof InterfaceC7187)) {
            return false;
        }
        InterfaceC7187 interfaceC7187 = (InterfaceC7187) obj;
        return interfaceC7187.getKind() == C7192.f19209 && this.f19075.equals(interfaceC7187.mo12356()) && AbstractC4394.m8917(AbstractC7140.m12389(this), AbstractC7140.m12389(interfaceC7187));
    }

    @Override // p087.C7125, p091.InterfaceC7187
    public final AbstractC4921 getKind() {
        return this.f19040;
    }

    @Override // p087.C7125
    public final int hashCode() {
        int iHashCode = this.f19075.hashCode();
        C2268 c2268 = new C2268(this);
        int iHashCode2 = 1;
        while (c2268.hasNext()) {
            int i = iHashCode2 * 31;
            String str = (String) c2268.next();
            iHashCode2 = i + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // p087.C7125
    public final String toString() {
        return AbstractC4343.m8813(new C4341(this, 4), ", ", this.f19075.concat("("), ")", null, 56);
    }

    @Override // p087.C7125, p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final InterfaceC7187 mo12357(int i) {
        return ((InterfaceC7187[]) this.f19039.getValue())[i];
    }
}
