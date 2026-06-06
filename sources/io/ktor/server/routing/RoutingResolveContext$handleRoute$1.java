package io.ktor.server.routing;

import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4357;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6862;

/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6862(c = "io.ktor.server.routing.RoutingResolveContext", f = "RoutingResolveContext.kt", l = {98, 158}, m = "handleRoute")
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class RoutingResolveContext$handleRoute$1 extends ContinuationImpl {
    double D$0;
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C4142 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoutingResolveContext$handleRoute$1(C4142 c4142, InterfaceC4357<? super RoutingResolveContext$handleRoute$1> interfaceC4357) {
        super(interfaceC4357);
        this.this$0 = c4142;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m8531(null, 0, null, 0.0d, this);
    }
}
