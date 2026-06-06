package p073;

import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4892;
import p052.InterfaceC6539;
import p097.InterfaceC7216;

/* JADX INFO: renamed from: 飘花落叶言世楪哲子苏兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public final class C6926 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final List f18492;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f18493 = 1;

    public C6926(List list, C6934 c6934) {
        this.f18492 = list;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = this.f18493;
        List<InterfaceC7216> list = this.f18492;
        switch (i) {
            case 0:
                ArrayList arrayList = new ArrayList();
                for (InterfaceC7216 interfaceC7216 : list) {
                    interfaceC7216.getClass();
                    AbstractC4881 abstractC4881M9814 = AbstractC4892.m9814((AbstractC4881) interfaceC7216);
                    if (abstractC4881M9814 != null) {
                        arrayList.add(abstractC4881M9814);
                    }
                }
                return arrayList;
            default:
                return list;
        }
    }

    public C6926(List list) {
        this.f18492 = list;
    }
}
