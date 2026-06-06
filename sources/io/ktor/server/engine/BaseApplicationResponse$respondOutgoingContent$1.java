package io.ktor.server.engine;

import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6858;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "io.ktor.server.engine.BaseApplicationResponse", f = "BaseApplicationResponse.kt", l = {117, 126, 134, 144, 153, 156}, m = "respondOutgoingContent$suspendImpl")
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class BaseApplicationResponse$respondOutgoingContent$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC4107 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseApplicationResponse$respondOutgoingContent$1(AbstractC4107 abstractC4107, InterfaceC4356<? super BaseApplicationResponse$respondOutgoingContent$1> interfaceC4356) {
        super(interfaceC4356);
        this.this$0 = abstractC4107;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return AbstractC4107.m8520(this.this$0, null, this);
    }
}
