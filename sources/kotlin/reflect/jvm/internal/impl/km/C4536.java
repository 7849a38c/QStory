package kotlin.reflect.jvm.internal.impl.km;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4344;
import p085.C7049;
import p085.C7050;
import p086.C7057;
import p086.InterfaceC7056;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.km.飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4536 implements InterfaceC4528 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final ArrayList f13224;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ArrayList f13227 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ArrayList f13226 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ArrayList f13225 = new ArrayList(0);

    public C4536() {
        InterfaceC7056.f18964.getClass();
        List listM12352 = C7057.m12352();
        ArrayList arrayList = new ArrayList(AbstractC4344.m8832(listM12352, 10));
        Iterator it = listM12352.iterator();
        while (it.hasNext()) {
            ((C7050) ((InterfaceC7056) it.next())).getClass();
            arrayList.add(new C7049());
        }
        this.f13224 = arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.km.InterfaceC4528
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final ArrayList mo9138() {
        return this.f13225;
    }

    @Override // kotlin.reflect.jvm.internal.impl.km.InterfaceC4528
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final ArrayList mo9139() {
        return this.f13227;
    }

    @Override // kotlin.reflect.jvm.internal.impl.km.InterfaceC4528
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final ArrayList mo9140() {
        return this.f13226;
    }
}
