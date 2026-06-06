package top.yukonga.miuix.kmp.basic;

import com.android.dx.io.Opcodes;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6858;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "top.yukonga.miuix.kmp.basic.SnackbarHostState", f = "Snackbar.kt", l = {422, Opcodes.REM_FLOAT_2ADDR}, m = "showSnackbar", v = 2)
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class SnackbarHostState$showSnackbar$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AbstractC5984 this$0;

    public SnackbarHostState$showSnackbar$1(AbstractC5984 abstractC5984, InterfaceC4356<? super SnackbarHostState$showSnackbar$1> interfaceC4356) {
        super(interfaceC4356);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        throw null;
    }
}
