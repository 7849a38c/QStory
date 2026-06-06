package top.yukonga.miuix.kmp.utils;

import androidx.compose.foundation.gestures.GestureCancellationException;
import kotlin.AbstractC5184;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6858(c = "top.yukonga.miuix.kmp.utils.PressGestureScopeImpl", f = "Pressable.kt", l = {465}, m = "awaitRelease", v = 2)
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final class PressGestureScopeImpl$awaitRelease$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C6058 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PressGestureScopeImpl$awaitRelease$1(C6058 c6058, InterfaceC4356<? super PressGestureScopeImpl$awaitRelease$1> interfaceC4356) {
        super(interfaceC4356);
        this.this$0 = c6058;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        C6058 c6058 = this.this$0;
        c6058.getClass();
        int i = this.label;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
        } else {
            this = new PressGestureScopeImpl$awaitRelease$1(c6058, this);
        }
        Object objMo1321 = this.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        if (i2 == 0) {
            AbstractC5184.m10206(objMo1321);
            this.label = 1;
            objMo1321 = c6058.mo1321(this);
            if (objMo1321 == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                C5880.m11233("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC5184.m10206(objMo1321);
        }
        if (((Boolean) objMo1321).booleanValue()) {
            return C5175.f14739;
        }
        throw new GestureCancellationException("The press gesture was canceled.");
    }
}
