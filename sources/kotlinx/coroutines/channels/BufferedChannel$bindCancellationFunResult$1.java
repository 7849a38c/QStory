package kotlinx.coroutines.channels;

import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4359;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p052.InterfaceC6547;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class BufferedChannel$bindCancellationFunResult$1 extends FunctionReferenceImpl implements InterfaceC6547 {
    public BufferedChannel$bindCancellationFunResult$1(Object obj) {
        super(3, obj, C5189.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
    }

    @Override // p052.InterfaceC6547
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        m10213invoke5_sEAP8((Throwable) obj, ((C5201) obj2).f14791, (InterfaceC4359) obj3);
        return C5175.f14739;
    }

    /* JADX INFO: renamed from: invoke-5_sEAP8, reason: not valid java name */
    public final void m10213invoke5_sEAP8(Throwable th, Object obj, InterfaceC4359 interfaceC4359) {
        ((C5189) this.receiver).getClass();
        throw null;
    }
}
