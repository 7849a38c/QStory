package p087;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子苏哲楪兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7137 implements InterfaceC7187, InterfaceC7116 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Set f19099;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f19100;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC7187 f19101;

    public C7137(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        this.f19101 = interfaceC7187;
        this.f19100 = interfaceC7187.mo12356() + '?';
        this.f19099 = AbstractC7140.m12389(interfaceC7187);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C7137) {
            return AbstractC4394.m8917(this.f19101, ((C7137) obj).f19101);
        }
        return false;
    }

    @Override // p091.InterfaceC7187
    public final List getAnnotations() {
        return this.f19101.getAnnotations();
    }

    @Override // p091.InterfaceC7187
    public final AbstractC4921 getKind() {
        return this.f19101.getKind();
    }

    public final int hashCode() {
        return this.f19101.hashCode() * 31;
    }

    @Override // p091.InterfaceC7187
    public final boolean isInline() {
        return this.f19101.isInline();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f19101);
        sb.append('?');
        return sb.toString();
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo12353(int i) {
        return this.f19101.mo12353(i);
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final int mo12354() {
        return this.f19101.mo12354();
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12355(String str) {
        str.getClass();
        return this.f19101.mo12355(str);
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean mo12384() {
        return true;
    }

    @Override // p087.InterfaceC7116
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Set mo12379() {
        return this.f19099;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final String mo12356() {
        return this.f19100;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final InterfaceC7187 mo12357(int i) {
        return this.f19101.mo12357(i);
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final List mo12358(int i) {
        return this.f19101.mo12358(i);
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo12359(int i) {
        return this.f19101.mo12359(i);
    }
}
