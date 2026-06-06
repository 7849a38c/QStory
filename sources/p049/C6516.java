package p049;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4877;
import p052.InterfaceC6539;

/* JADX INFO: renamed from: 飘花落叶言世子兰苏哲楪.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6516 implements InterfaceC6539 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ AbstractC6526 f17831;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17832;

    public /* synthetic */ C6516(AbstractC6526 abstractC6526, int i) {
        this.f17832 = i;
        this.f17831 = abstractC6526;
    }

    @Override // p052.InterfaceC6539
    public final Object invoke() {
        int i = this.f17832;
        AbstractC6526 abstractC6526 = this.f17831;
        switch (i) {
            case 0:
                return Arrays.asList(abstractC6526.m11995().mo9072(AbstractC6522.f17856), abstractC6526.m11995().mo9072(AbstractC6522.f17847), abstractC6526.m11995().mo9072(AbstractC6522.f17851), abstractC6526.m11995().mo9072(AbstractC6522.f17848));
            default:
                EnumMap enumMap = new EnumMap(PrimitiveType.class);
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                for (PrimitiveType primitiveType : PrimitiveType.values()) {
                    String strM9345 = primitiveType.getTypeName().m9345();
                    if (strM9345 == null) {
                        AbstractC6526.m11978(47);
                        throw null;
                    }
                    AbstractC4877 abstractC4877Mo9035 = abstractC6526.m11994(strM9345).mo9035();
                    if (abstractC4877Mo9035 == null) {
                        AbstractC6526.m11978(48);
                        throw null;
                    }
                    String strM93452 = primitiveType.getArrayTypeName().m9345();
                    if (strM93452 == null) {
                        AbstractC6526.m11978(47);
                        throw null;
                    }
                    AbstractC4877 abstractC4877Mo90352 = abstractC6526.m11994(strM93452).mo9035();
                    if (abstractC4877Mo90352 == null) {
                        AbstractC6526.m11978(48);
                        throw null;
                    }
                    enumMap.put(primitiveType, abstractC4877Mo90352);
                    map.put(abstractC4877Mo9035, abstractC4877Mo90352);
                    map2.put(abstractC4877Mo90352, abstractC4877Mo9035);
                }
                return new C6527(enumMap, map, map2);
        }
    }
}
