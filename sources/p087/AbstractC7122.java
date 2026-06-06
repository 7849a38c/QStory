package p087;

import java.util.Iterator;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7183;
import p090.InterfaceC7184;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子苏世哲兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7122 extends AbstractC7110 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7123 f19068;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC7122(InterfaceC7180 interfaceC7180) {
        super(interfaceC7180);
        interfaceC7180.getClass();
        this.f19068 = new C7123(interfaceC7180.getDescriptor());
    }

    @Override // p087.AbstractC7101, p089.InterfaceC7180
    public final Object deserialize(InterfaceC7183 interfaceC7183) {
        return m12376(interfaceC7183, null);
    }

    @Override // p089.InterfaceC7180
    public final InterfaceC7187 getDescriptor() {
        return this.f19068;
    }

    @Override // p087.AbstractC7110, p089.InterfaceC7180
    public final void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        int iMo12364 = mo12364(obj);
        C7123 c7123 = this.f19068;
        InterfaceC7184 interfaceC7184Mo10712 = interfaceC7182.mo10712(c7123, iMo12364);
        mo12366(interfaceC7184Mo10712, obj, iMo12364);
        interfaceC7184Mo10712.mo6801(c7123);
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final Iterator mo12371(Object obj) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final int mo12372(Object obj) {
        AbstractC7124 abstractC7124 = (AbstractC7124) obj;
        abstractC7124.getClass();
        return abstractC7124.mo12368();
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo12373() {
        return (AbstractC7124) mo12365(mo12367());
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final Object mo12374(Object obj) {
        AbstractC7124 abstractC7124 = (AbstractC7124) obj;
        abstractC7124.getClass();
        return abstractC7124.mo12370();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public abstract void mo12366(InterfaceC7184 interfaceC7184, Object obj, int i);

    @Override // p087.AbstractC7110
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final void mo12375(Object obj, int i, Object obj2) {
        ((AbstractC7124) obj).getClass();
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public abstract Object mo12367();
}
