package p091;

import java.util.List;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.InterfaceC5092;
import kotlin.reflect.jvm.internal.types.AbstractC4921;

/* JADX INFO: renamed from: 飘花落叶言世苏兰楪子哲.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7190 implements InterfaceC7187 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f19199;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC5092 f19200;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C7186 f19201;

    public C7190(C7186 c7186, InterfaceC5092 interfaceC5092) {
        interfaceC5092.getClass();
        this.f19201 = c7186;
        this.f19200 = interfaceC5092;
        this.f19199 = c7186.f19181 + '<' + interfaceC5092.getSimpleName() + '>';
    }

    public final boolean equals(Object obj) {
        C7190 c7190 = obj instanceof C7190 ? (C7190) obj : null;
        return c7190 != null && this.f19201.equals(c7190.f19201) && AbstractC4394.m8917(c7190.f19200, this.f19200);
    }

    @Override // p091.InterfaceC7187
    public final List getAnnotations() {
        return this.f19201.f19178;
    }

    @Override // p091.InterfaceC7187
    public final AbstractC4921 getKind() {
        return this.f19201.f19180;
    }

    public final int hashCode() {
        return this.f19199.hashCode() + (this.f19200.hashCode() * 31);
    }

    @Override // p091.InterfaceC7187
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.f19200 + ", original: " + this.f19201 + ')';
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo12353(int i) {
        return this.f19201.f19176[i];
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final int mo12354() {
        return this.f19201.f19179;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final int mo12355(String str) {
        str.getClass();
        return this.f19201.mo12355(str);
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final boolean mo12384() {
        return false;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final String mo12356() {
        return this.f19199;
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final InterfaceC7187 mo12357(int i) {
        return this.f19201.f19183[i];
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final List mo12358(int i) {
        return this.f19201.f19182[i];
    }

    @Override // p091.InterfaceC7187
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo12359(int i) {
        return this.f19201.f19186[i];
    }
}
