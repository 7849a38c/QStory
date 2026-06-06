package androidx.compose.foundation.style;

import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6858;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC6858(c = "androidx.compose.foundation.style.MutableStyleState$processInteractions$2", f = "StyleState.kt", l = {626}, m = "emit", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class MutableStyleState$processInteractions$2$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC0784 this$0;

    public MutableStyleState$processInteractions$2$emit$1(AbstractC0784 abstractC0784, InterfaceC4356<? super MutableStyleState$processInteractions$2$emit$1> interfaceC4356) {
        super(interfaceC4356);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
