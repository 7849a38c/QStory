package kotlin.reflect.jvm.internal.impl.km;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4345;
import p085.C7053;
import p085.C7054;
import p086.C7061;
import p086.InterfaceC7060;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.km.飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes2.dex */
public final class C4537 implements InterfaceC4529 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final ArrayList f13228;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ArrayList f13231 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ArrayList f13230 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ArrayList f13229 = new ArrayList(0);

    public C4537() {
        InterfaceC7060.f18960.getClass();
        List listM12378 = C7061.m12378();
        ArrayList arrayList = new ArrayList(AbstractC4345.m8822(listM12378, 10));
        Iterator it = listM12378.iterator();
        while (it.hasNext()) {
            ((C7054) ((InterfaceC7060) it.next())).getClass();
            arrayList.add(new C7053());
        }
        this.f13228 = arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.km.InterfaceC4529
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final ArrayList mo9128() {
        return this.f13229;
    }

    @Override // kotlin.reflect.jvm.internal.impl.km.InterfaceC4529
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final ArrayList mo9129() {
        return this.f13231;
    }

    @Override // kotlin.reflect.jvm.internal.impl.km.InterfaceC4529
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final ArrayList mo9130() {
        return this.f13230;
    }
}
