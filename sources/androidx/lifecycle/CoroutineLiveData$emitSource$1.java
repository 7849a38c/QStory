package androidx.lifecycle;

import com.android.dx.io.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6858;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC6858(c = "androidx.lifecycle.CoroutineLiveData", f = "CoroutineLiveData.kt", l = {Opcodes.AND_INT_LIT8, Opcodes.OR_INT_LIT8}, m = "emitSource$lifecycle_livedata", v = 1)
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class CoroutineLiveData$emitSource$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC2410 this$0;

    public CoroutineLiveData$emitSource$1(AbstractC2410 abstractC2410, InterfaceC4356<? super CoroutineLiveData$emitSource$1> interfaceC4356) {
        super(interfaceC4356);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
