package io.ktor.network.sockets;

import io.ktor.utils.io.AbstractC4245;
import io.ktor.utils.io.C4248;
import java.net.SocketTimeoutException;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p052.InterfaceC6554;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "()V"}, k = 3, mv = {2, 0, 0})
@InterfaceC6858(c = "io.ktor.network.sockets.CIOWriterKt$attachForWritingDirectImpl$1$timeout$1", f = "CIOWriter.kt", l = {}, m = "invokeSuspend")
public final class CIOWriterKt$attachForWritingDirectImpl$1$timeout$1 extends SuspendLambda implements InterfaceC6554 {
    final /* synthetic */ C4248 $channel;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CIOWriterKt$attachForWritingDirectImpl$1$timeout$1(C4248 c4248, InterfaceC4356<? super CIOWriterKt$attachForWritingDirectImpl$1$timeout$1> interfaceC4356) {
        super(1, interfaceC4356);
        this.$channel = c4248;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(InterfaceC4356<?> interfaceC4356) {
        return new CIOWriterKt$attachForWritingDirectImpl$1$timeout$1(this.$channel, interfaceC4356);
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(InterfaceC4356<? super C5175> interfaceC4356) {
        return ((CIOWriterKt$attachForWritingDirectImpl$1$timeout$1) create(interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            C5880.m11233("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        AbstractC5184.m10206(obj);
        AbstractC4245.m8702(this.$channel, new SocketTimeoutException());
        return C5175.f14739;
    }
}
