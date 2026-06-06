package p087;

import java.util.Iterator;
import p089.InterfaceC7180;
import p090.InterfaceC7183;
import p090.InterfaceC7185;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7101 implements InterfaceC7180 {
    @Override // p089.InterfaceC7180
    public Object deserialize(InterfaceC7183 interfaceC7183) {
        return m12376(interfaceC7183, null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public abstract void mo12363(InterfaceC7185 interfaceC7185, int i, Object obj);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final Object m12376(InterfaceC7183 interfaceC7183, Object obj) {
        Object objMo12365 = obj != null ? mo12365(obj) : mo12373();
        int iMo12372 = mo12372(objMo12365);
        InterfaceC7185 interfaceC7185Mo6876 = interfaceC7183.mo6876(getDescriptor());
        interfaceC7185Mo6876.getClass();
        while (true) {
            int iMo10672 = interfaceC7185Mo6876.mo10672(getDescriptor());
            if (iMo10672 == -1) {
                interfaceC7185Mo6876.mo6877(getDescriptor());
                return mo12374(objMo12365);
            }
            mo12363(interfaceC7185Mo6876, iMo10672 + iMo12372, objMo12365);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public abstract int mo12364(Object obj);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public abstract Iterator mo12371(Object obj);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public abstract int mo12372(Object obj);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public abstract Object mo12373();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public abstract Object mo12374(Object obj);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public abstract Object mo12365(Object obj);
}
