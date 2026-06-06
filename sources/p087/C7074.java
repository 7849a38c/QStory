package p087;

import androidx.activity.AbstractC0053;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import kotlin.text.AbstractC5138;
import p091.C7194;
import p091.InterfaceC7187;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7074 implements InterfaceC7187 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC7187 f18992;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC7187 f18993;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f18994;

    public C7074(String str, InterfaceC7187 interfaceC7187, InterfaceC7187 interfaceC71872) {
        this.f18994 = str;
        this.f18993 = interfaceC7187;
        this.f18992 = interfaceC71872;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7074)) {
            return false;
        }
        C7074 c7074 = (C7074) obj;
        return this.f18994.equals(c7074.f18994) && this.f18993.equals(c7074.f18993) && this.f18992.equals(c7074.f18992);
    }

    @Override // p091.InterfaceC7187
    public final AbstractC4921 getKind() {
        return C7194.f19214;
    }

    public final int hashCode() {
        return this.f18992.hashCode() + ((this.f18993.hashCode() + (this.f18994.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return this.f18994 + '(' + this.f18993 + ", " + this.f18992 + ')';
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo12353(int i) {
        return String.valueOf(i);
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final int mo12354() {
        return 2;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12355(String str) {
        str.getClass();
        Integer numM10136 = AbstractC5138.m10136(str);
        if (numM10136 != null) {
            return numM10136.intValue();
        }
        C5880.m11230(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final String mo12356() {
        return this.f18994;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final InterfaceC7187 mo12357(int i) {
        if (i < 0) {
            C5880.m11232(AbstractC0053.m146(AbstractC0053.m148(i, "Illegal index ", ", "), this.f18994, " expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.f18993;
        }
        if (i2 == 1) {
            return this.f18992;
        }
        C5880.m11233("Unreached");
        return null;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final List mo12358(int i) {
        if (i >= 0) {
            return EmptyList.INSTANCE;
        }
        C5880.m11232(AbstractC0053.m146(AbstractC0053.m148(i, "Illegal index ", ", "), this.f18994, " expects only non-negative indices"));
        return null;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo12359(int i) {
        if (i >= 0) {
            return false;
        }
        C5880.m11232(AbstractC0053.m146(AbstractC0053.m148(i, "Illegal index ", ", "), this.f18994, " expects only non-negative indices"));
        return false;
    }
}
