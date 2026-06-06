package androidx.compose.runtime;

import com.android.dx.io.Opcodes;
import com.bumptech.glide.AbstractC3054;
import kotlin.AbstractC5184;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.C5443;
import p052.InterfaceC6539;
import p063.InterfaceC6858;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC6858(c = "androidx.compose.runtime.ProduceStateScopeImpl", f = "ProduceState.kt", l = {Opcodes.ADD_INT_LIT16}, m = "awaitDispose", v = 1)
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final class ProduceStateScopeImpl$awaitDispose$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C1387 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProduceStateScopeImpl$awaitDispose$1(C1387 c1387, InterfaceC4356<? super ProduceStateScopeImpl$awaitDispose$1> interfaceC4356) {
        super(interfaceC4356);
        this.this$0 = c1387;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        C1387 c1387 = this.this$0;
        c1387.getClass();
        int i = this.label;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
        } else {
            this = new ProduceStateScopeImpl$awaitDispose$1(c1387, this);
        }
        Object obj2 = this.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        InterfaceC6539 interfaceC6539 = null;
        try {
            if (i2 == 0) {
                AbstractC5184.m10206(obj2);
                this.L$0 = null;
                this.label = 1;
                C5443 c5443 = new C5443(1, AbstractC3054.m6602(this));
                c5443.m10539();
                if (c5443.m10536() == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    C5880.m11233("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                interfaceC6539 = (InterfaceC6539) this.L$0;
                AbstractC5184.m10206(obj2);
            }
            throw new KotlinNothingValueException();
        } catch (Throwable th) {
            interfaceC6539.invoke();
            throw th;
        }
    }
}
