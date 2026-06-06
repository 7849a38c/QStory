package top.yukonga.miuix.kmp.utils;

import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6858;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "top.yukonga.miuix.kmp.utils.OverscrollNode", f = "Overscroll.kt", l = {408, 414}, m = "onPostFling-RZ2iAVY", v = 2)
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class OverscrollNode$onPostFling$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C6061 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverscrollNode$onPostFling$1(C6061 c6061, InterfaceC4356<? super OverscrollNode$onPostFling$1> interfaceC4356) {
        super(interfaceC4356);
        this.this$0 = c6061;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.mo1245(0L, 0L, this);
    }
}
