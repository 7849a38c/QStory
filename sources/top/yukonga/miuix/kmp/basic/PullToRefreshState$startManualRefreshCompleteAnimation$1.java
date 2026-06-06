package top.yukonga.miuix.kmp.basic;

import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6858;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "top.yukonga.miuix.kmp.basic.PullToRefreshState", f = "PullToRefresh.kt", l = {373, 379}, m = "startManualRefreshCompleteAnimation", v = 2)
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class PullToRefreshState$startManualRefreshCompleteAnimation$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC5994 this$0;

    public PullToRefreshState$startManualRefreshCompleteAnimation$1(AbstractC5994 abstractC5994, InterfaceC4356<? super PullToRefreshState$startManualRefreshCompleteAnimation$1> interfaceC4356) {
        super(interfaceC4356);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
