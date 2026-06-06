package io.ktor.client.engine.cio;

import io.ktor.client.network.sockets.ConnectTimeoutException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.AbstractC5184;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC6858(c = "io.ktor.client.engine.cio.Endpoint", f = "Endpoint.kt", l = {183}, m = "createPipeline")
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class Endpoint$createPipeline$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C3870 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Endpoint$createPipeline$1(C3870 c3870, InterfaceC4356<? super Endpoint$createPipeline$1> interfaceC4356) {
        super(interfaceC4356);
        this.this$0 = c3870;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws FailToConnectException, ConnectTimeoutException {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        C3870 c3870 = this.this$0;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = C3870.f12085;
        c3870.getClass();
        int i = this.label;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
        } else {
            this = new Endpoint$createPipeline$1(c3870, this);
        }
        Object objM8270 = this.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            AbstractC5184.m10206(objM8270);
            this.L$0 = c3870;
            this.label = 1;
            objM8270 = c3870.m8270(this);
            if (objM8270 == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                C5880.m11233("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            c3870 = (C3870) this.L$0;
            AbstractC5184.m10206(objM8270);
        }
        Pair pair = (Pair) objM8270;
        c3870.getClass();
        throw null;
    }
}
