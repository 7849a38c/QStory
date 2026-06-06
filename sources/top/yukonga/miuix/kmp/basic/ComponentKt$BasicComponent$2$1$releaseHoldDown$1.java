package top.yukonga.miuix.kmp.basic;

import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6858;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "top.yukonga.miuix.kmp.basic.ComponentKt$BasicComponent$2$1", f = "Component.kt", l = {137}, m = "invokeSuspend$releaseHoldDown", v = 2)
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
public final class ComponentKt$BasicComponent$2$1$releaseHoldDown$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public ComponentKt$BasicComponent$2$1$releaseHoldDown$1(InterfaceC4356<? super ComponentKt$BasicComponent$2$1$releaseHoldDown$1> interfaceC4356) {
        super(interfaceC4356);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ComponentKt$BasicComponent$2$1.invokeSuspend$releaseHoldDown(null, null, this);
    }
}
