package kotlin.reflect.jvm.internal.impl.resolve.constants;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4476;
import kotlin.reflect.jvm.internal.impl.descriptors.InterfaceC4485;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4881;
import p049.AbstractC6523;
import p049.AbstractC6526;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.resolve.constants.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C4752 extends AbstractC4767 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC6554 f13894;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4752(List list, InterfaceC6554 interfaceC6554) {
        super(list);
        list.getClass();
        this.f13894 = interfaceC6554;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.AbstractC4767
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final AbstractC4881 mo9501(InterfaceC4485 interfaceC4485) {
        InterfaceC4476 interfaceC4476Mo9221;
        interfaceC4485.getClass();
        AbstractC4881 abstractC4881 = (AbstractC4881) this.f13894.invoke(interfaceC4485);
        if (!AbstractC6526.m11971(abstractC4881) && (((interfaceC4476Mo9221 = abstractC4881.mo9732().mo9221()) == null || AbstractC6526.m11981(interfaceC4476Mo9221) == null) && !AbstractC6526.m11968(abstractC4881, AbstractC6523.f17913.f13692) && !AbstractC6526.m11968(abstractC4881, AbstractC6523.f17912.f13692) && !AbstractC6526.m11968(abstractC4881, AbstractC6523.f17916.f13692))) {
            AbstractC6526.m11968(abstractC4881, AbstractC6523.f17917.f13692);
        }
        return abstractC4881;
    }
}
