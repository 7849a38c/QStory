package p087;

import java.util.Iterator;
import p089.InterfaceC7180;
import p090.InterfaceC7182;
import p090.InterfaceC7184;
import p090.InterfaceC7185;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7110 extends AbstractC7101 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC7180 f19053;

    public AbstractC7110(InterfaceC7180 interfaceC7180) {
        this.f19053 = interfaceC7180;
    }

    @Override // p089.InterfaceC7180
    public void serialize(InterfaceC7182 interfaceC7182, Object obj) {
        int iMo12364 = mo12364(obj);
        InterfaceC7187 descriptor = getDescriptor();
        InterfaceC7184 interfaceC7184Mo10712 = interfaceC7182.mo10712(descriptor, iMo12364);
        Iterator itMo12371 = mo12371(obj);
        for (int i = 0; i < iMo12364; i++) {
            interfaceC7184Mo10712.mo6791(getDescriptor(), i, this.f19053, itMo12371.next());
        }
        interfaceC7184Mo10712.mo6801(descriptor);
    }

    @Override // p087.AbstractC7101
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public void mo12363(InterfaceC7185 interfaceC7185, int i, Object obj) {
        mo12375(obj, i, interfaceC7185.mo6874(getDescriptor(), i, this.f19053, null));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public abstract void mo12375(Object obj, int i, Object obj2);
}
