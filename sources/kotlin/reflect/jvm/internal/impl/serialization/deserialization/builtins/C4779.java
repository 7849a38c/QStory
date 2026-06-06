package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import kotlin.reflect.jvm.internal.impl.name.C4685;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.protobuf.C4724;
import kotlin.reflect.jvm.internal.impl.protobuf.C4725;
import kotlin.text.AbstractC5138;
import net.bytebuddy.pool.TypePool;
import p074.AbstractC6941;
import p099.AbstractC7238;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4779 extends AbstractC7238 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static final C4779 f13918;

    static {
        C4725 c4725 = new C4725();
        AbstractC6941.m12210(c4725);
        C4724 c4724 = AbstractC6941.f18535;
        c4724.getClass();
        C4724 c47242 = AbstractC6941.f18533;
        c47242.getClass();
        C4724 c47243 = AbstractC6941.f18534;
        c47243.getClass();
        C4724 c47244 = AbstractC6941.f18532;
        c47244.getClass();
        C4724 c47245 = AbstractC6941.f18531;
        c47245.getClass();
        C4724 c47246 = AbstractC6941.f18530;
        c47246.getClass();
        C4724 c47247 = AbstractC6941.f18537;
        c47247.getClass();
        C4724 c47248 = AbstractC6941.f18540;
        c47248.getClass();
        C4724 c47249 = AbstractC6941.f18536;
        c47249.getClass();
        C4724 c472410 = AbstractC6941.f18541;
        c472410.getClass();
        C4724 c472411 = AbstractC6941.f18538;
        c472411.getClass();
        C4724 c472412 = AbstractC6941.f18539;
        c472412.getClass();
        f13918 = new C4779(c4725, c4724, c47242, c47243, c47244, c47245, c47246, c47247, c47248, c47249, c472410, c472411, c472412);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static String m9521(C4686 c4686) {
        String strM9345;
        c4686.getClass();
        StringBuilder sb = new StringBuilder();
        C4685 c4685 = c4686.f13692;
        sb.append(AbstractC5138.m10129(c4685.f13689, TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH, '/'));
        sb.append('/');
        if (c4685.m9324()) {
            strM9345 = "default-package";
        } else {
            strM9345 = c4685.m9328().m9345();
            strM9345.getClass();
        }
        sb.append(strM9345.concat(".kotlin_builtins"));
        return sb.toString();
    }
}
