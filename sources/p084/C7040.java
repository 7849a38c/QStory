package p084;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4480;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4485;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import p049.AbstractC6523;
import p052.InterfaceC6554;
import p053.AbstractC6557;
import p079.AbstractC6973;
import p098.C7236;

/* JADX INFO: renamed from: 飘花落叶言世楪苏哲子兰.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public final class C7040 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static final C7040 f18920 = new C7040();

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        AbstractC4881 type;
        InterfaceC4485 interfaceC4485 = (InterfaceC4485) obj;
        Map map = AbstractC7039.f18919;
        interfaceC4485.getClass();
        InterfaceC4480 interfaceC4480M12026 = AbstractC6557.m12026(AbstractC7041.f18923, interfaceC4485.mo9071().m11997(AbstractC6523.f17889));
        return (interfaceC4480M12026 == null || (type = ((AbstractC6973) interfaceC4480M12026).getType()) == null) ? C7236.m12444(ErrorTypeKind.UNMAPPED_ANNOTATION_TARGET_TYPE, new String[0]) : type;
    }
}
