package p045;

import com.alibaba.fastjson2.C2941;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.AbstractC4343;
import kotlin.collections.EmptySet;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4485;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.name.C4687;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.C4777;
import kotlin.reflect.jvm.internal.impl.storage.C4844;
import kotlin.text.AbstractC5138;
import kotlin.text.AbstractC5143;
import p079.AbstractC6985;
import p079.C6984;
import p079.C7000;
import p080.InterfaceC7018;
import p392.AbstractC9121;

/* JADX INFO: renamed from: 飘花落叶言世子兰哲楪苏.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6463 implements InterfaceC7018 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC4485 f17748;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C4844 f17749;

    public C6463(C4844 c4844, C6984 c6984) {
        c6984.getClass();
        this.f17749 = c4844;
        this.f17748 = c6984;
    }

    @Override // p080.InterfaceC7018
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final AbstractC6985 mo8974(C4687 c4687) {
        C4686 c4686;
        C6466 c6466M11949;
        c4687.getClass();
        if (!c4687.f13693 && !c4687.m9338()) {
            String str = c4687.f13694.f13692.f13689;
            if (AbstractC5143.m10171(str, "Function", false) && (c6466M11949 = C6467.f17754.m11949(str, (c4686 = c4687.f13695))) != null) {
                AbstractC6469 abstractC6469 = c6466M11949.f17753;
                int i = c6466M11949.f17752;
                List list = (List) AbstractC9121.m14670(this.f17748.mo9072(c4686).f18815, C7000.f18814[0]);
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (obj instanceof C4777) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                if (AbstractC4343.m8830(arrayList2) == null) {
                    return new C6461(this.f17749, (C4777) AbstractC4343.m8827(arrayList), abstractC6469, i);
                }
                C2941.m6336();
            }
        }
        return null;
    }

    @Override // p080.InterfaceC7018
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final boolean mo8975(C4686 c4686, C4690 c4690) {
        c4686.getClass();
        c4690.getClass();
        String strM9345 = c4690.m9345();
        strM9345.getClass();
        return (AbstractC5138.m10125(strM9345, "Function", false) || AbstractC5138.m10125(strM9345, "KFunction", false) || AbstractC5138.m10125(strM9345, "SuspendFunction", false) || AbstractC5138.m10125(strM9345, "KSuspendFunction", false)) && C6467.f17754.m11949(strM9345, c4686) != null;
    }

    @Override // p080.InterfaceC7018
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Collection mo8976(C4686 c4686) {
        c4686.getClass();
        return EmptySet.INSTANCE;
    }
}
