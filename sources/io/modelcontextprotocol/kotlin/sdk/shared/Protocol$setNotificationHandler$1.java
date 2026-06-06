package io.modelcontextprotocol.kotlin.sdk.shared;

import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p052.InterfaceC6550;
import p052.InterfaceC6554;
import p056.AbstractC6600;
import p056.C6656;
import p056.InterfaceC6809;
import p063.InterfaceC6858;
import p088.AbstractC7155;
import p088.AbstractC7172;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "io.modelcontextprotocol.kotlin.sdk.shared.Protocol$setNotificationHandler$1", f = "Protocol.kt", l = {}, m = "invokeSuspend")
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"L飘花落叶言世子楪兰苏哲/飘花落叶言子哲世兰苏楪;", "it", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(L飘花落叶言世子楪兰苏哲/飘花落叶言子哲世兰苏楪;)V"}, k = 3, mv = {2, 1, 0})
final class Protocol$setNotificationHandler$1 extends SuspendLambda implements InterfaceC6550 {
    final /* synthetic */ InterfaceC6554 $handler;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Protocol$setNotificationHandler$1(InterfaceC6554 interfaceC6554, InterfaceC4356<? super Protocol$setNotificationHandler$1> interfaceC4356) {
        super(2, interfaceC4356);
        this.$handler = interfaceC6554;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
        Protocol$setNotificationHandler$1 protocol$setNotificationHandler$1 = new Protocol$setNotificationHandler$1(this.$handler, interfaceC4356);
        protocol$setNotificationHandler$1.L$0 = obj;
        return protocol$setNotificationHandler$1;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(C6656 c6656, InterfaceC4356<? super C5175> interfaceC4356) {
        return ((Protocol$setNotificationHandler$1) create(c6656, interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            C5880.m11233("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC5184.m10206(obj);
        C6656 c6656 = (C6656) this.L$0;
        InterfaceC6554 interfaceC6554 = this.$handler;
        String[] strArr = AbstractC6600.f17983;
        c6656.getClass();
        AbstractC7155 abstractC7155M8753 = AbstractC4310.m8753();
        AbstractC7172 abstractC7172 = c6656.f18063;
        abstractC7155M8753.getClass();
        InterfaceC6809 interfaceC6809 = (InterfaceC6809) abstractC7155M8753.m12401(InterfaceC6809.Companion.serializer(), abstractC7172);
        interfaceC6809.getClass();
        interfaceC6554.invoke(interfaceC6809);
        return C5175.f14739;
    }
}
