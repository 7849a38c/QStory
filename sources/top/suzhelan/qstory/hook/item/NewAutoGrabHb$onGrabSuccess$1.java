package top.suzhelan.qstory.hook.item;

import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6858;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "top.suzhelan.qstory.hook.item.NewAutoGrabHb", f = "NewAutoGrabHb.kt", l = {373}, m = "onGrabSuccess", v = 2)
@Metadata(k = 3, mv = {2, 3, 0}, xi = 50)
final class NewAutoGrabHb$onGrabSuccess$1 extends ContinuationImpl {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$16;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C5944 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewAutoGrabHb$onGrabSuccess$1(C5944 c5944, InterfaceC4356<? super NewAutoGrabHb$onGrabSuccess$1> interfaceC4356) {
        super(interfaceC4356);
        this.this$0 = c5944;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m11265(null, null, null, 0, this);
    }
}
