package p049;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4344;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.name.C4687;

/* JADX INFO: renamed from: 飘花落叶言世子兰苏哲楪.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6518 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final LinkedHashSet f17834;

    static {
        Set<PrimitiveType> set = PrimitiveType.NUMBER_TYPES;
        ArrayList arrayList = new ArrayList(AbstractC4344.m8832(set, 10));
        for (PrimitiveType primitiveType : set) {
            primitiveType.getClass();
            arrayList.add(AbstractC6522.f17856.m9331(primitiveType.getTypeName()));
        }
        ArrayList<C4686> arrayListM8821 = AbstractC4343.m8821(AbstractC4343.m8821(AbstractC4343.m8821(arrayList, AbstractC6523.f17883.m9329()), AbstractC6523.f17901.m9329()), AbstractC6523.f17906.m9329());
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (C4686 c4686 : arrayListM8821) {
            c4686.getClass();
            linkedHashSet.add(new C4687(c4686.m9330(), c4686.f13692.m9328()));
        }
        f17834 = linkedHashSet;
    }
}
