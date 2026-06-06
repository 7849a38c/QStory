package io.ktor.server.cio;

import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6858;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "io.ktor.server.cio.CIOApplicationEngine", f = "CIOApplicationEngine.kt", l = {69, 73}, m = "startSuspend")
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class CIOApplicationEngine$startSuspend$1 extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C4080 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CIOApplicationEngine$startSuspend$1(C4080 c4080, InterfaceC4356<? super CIOApplicationEngine$startSuspend$1> interfaceC4356) {
        super(interfaceC4356);
        this.this$0 = c4080;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m8491(false, this);
    }
}
