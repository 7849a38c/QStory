package androidx.compose.material3;

import androidx.compose.animation.core.InterfaceC0349;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import com.alibaba.fastjson2.C2941;
import kotlin.AbstractC5184;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref$FloatRef;
import p063.InterfaceC6858;
import p205.C7897;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC6858(c = "androidx.compose.material3.AppBarKt", f = "AppBar.kt", l = {2424, 2440}, m = "settleAppBarBottom")
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final class AppBarKt$settleAppBarBottom$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public AppBarKt$settleAppBarBottom$1(InterfaceC4356<? super AppBarKt$settleAppBarBottom$1> interfaceC4356) {
        super(interfaceC4356);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$FloatRef ref$FloatRef;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        int i2 = AbstractC1178.f3383;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
        } else {
            this = new AppBarKt$settleAppBarBottom$1(this);
        }
        Object obj2 = this.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            AbstractC5184.m10206(obj2);
            throw null;
        }
        if (i3 == 1) {
            Ref$FloatRef ref$FloatRef2 = (Ref$FloatRef) this.L$2;
            InterfaceC0349 interfaceC0349 = (InterfaceC0349) this.L$1;
            if (this.L$0 != null) {
                C2941.m6336();
                return null;
            }
            AbstractC5184.m10206(obj2);
            if (interfaceC0349 != null) {
                throw null;
            }
            ref$FloatRef = ref$FloatRef2;
        } else {
            if (i3 != 2) {
                C5880.m11233("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ref$FloatRef = (Ref$FloatRef) this.L$0;
            AbstractC5184.m10206(obj2);
        }
        return new C7897(AbstractC0455.m1149(0.0f, ref$FloatRef.element));
    }
}
