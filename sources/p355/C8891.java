package p355;

import com.bumptech.glide.AbstractC3056;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import p007.AbstractC6133;
import p015.InterfaceC6225;

/* JADX INFO: renamed from: 飘花落叶言苏哲楪子世兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8891 implements InterfaceC6225 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final List f25056;

    public C8891(List list) {
        AbstractC3056.m6668(-3540783881913650867L);
        list.getClass();
        this.f25056 = list;
    }

    @Override // p015.InterfaceC6225
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final List mo11642(String str) throws UnknownHostException {
        List listMo11642;
        AbstractC3056.m6668(-3540783847553912499L);
        str.getClass();
        Iterator it = this.f25056.iterator();
        Exception e = null;
        while (it.hasNext()) {
            try {
                listMo11642 = ((InterfaceC6225) it.next()).mo11642(str);
            } catch (Exception e2) {
                e = e2;
            }
            if (!listMo11642.isEmpty()) {
                return listMo11642;
            }
        }
        StringBuilder sb = new StringBuilder();
        AbstractC6133.m11544(-3540783791719337651L, sb, str);
        sb.append(AbstractC3056.m6668(-3540784229806001843L));
        sb.append(e != null ? e.getMessage() : null);
        throw new UnknownHostException(sb.toString());
    }
}
