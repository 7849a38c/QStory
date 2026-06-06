package p073;

import kotlin.C5175;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.C4409;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4479;
import kotlin.reflect.jvm.internal.impl.name.C4686;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.resolve.ReturnValueStatus;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.AbstractC4772;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4913;
import p052.InterfaceC6554;
import p079.C7002;
import p082.C7031;

/* JADX INFO: renamed from: 飘花落叶言世楪哲子苏兰.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: loaded from: classes2.dex */
public final class C6930 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f18505;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final C6930 f18503 = new C6930(0);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final C6930 f18504 = new C6930(1);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static final C6930 f18502 = new C6930(2);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static final C6930 f18501 = new C6930(3);

    public /* synthetic */ C6930(int i) {
        this.f18505 = i;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        switch (this.f18505) {
            case 0:
                InterfaceC4479 interfaceC4479 = (InterfaceC4479) obj;
                interfaceC4479.getClass();
                C7002 c7002Mo9042 = interfaceC4479.mo9042();
                c7002Mo9042.getClass();
                return c7002Mo9042.getType();
            case 1:
                InterfaceC4479 interfaceC44792 = (InterfaceC4479) obj;
                interfaceC44792.getClass();
                AbstractC4881 returnType = interfaceC44792.getReturnType();
                returnType.getClass();
                return returnType;
            case 2:
                AbstractC4913 abstractC4913 = (AbstractC4913) obj;
                abstractC4913.getClass();
                return Boolean.valueOf(abstractC4913 instanceof C7031);
            case 3:
                InterfaceC4476 interfaceC4476Mo9221 = ((AbstractC4913) obj).mo9732().mo9221();
                if (interfaceC4476Mo9221 == null) {
                    return Boolean.FALSE;
                }
                C4690 name = interfaceC4476Mo9221.getName();
                C4686 c4686 = C4409.f12978;
                return Boolean.valueOf(AbstractC4394.m8917(name, c4686.f13692.m9328()) && AbstractC4394.m8917(AbstractC4772.m9511(interfaceC4476Mo9221), c4686));
            default:
                C6929 c6929 = (C6929) obj;
                c6929.getClass();
                String strConcat = "java/util/".concat("Spliterator");
                C6921 c6921 = AbstractC6937.f18519;
                c6929.m12202(strConcat, c6921, c6921);
                ReturnValueStatus returnValueStatus = ReturnValueStatus.MustUse;
                return C5175.f14739;
        }
    }
}
