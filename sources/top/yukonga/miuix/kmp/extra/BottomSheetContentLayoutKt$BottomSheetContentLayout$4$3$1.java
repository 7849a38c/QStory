package top.yukonga.miuix.kmp.extra;

import androidx.compose.runtime.InterfaceC1397;
import androidx.compose.runtime.InterfaceC1398;
import androidx.navigationevent.compose.AbstractC2437;
import kotlin.AbstractC5185;
import kotlin.C5176;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4357;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC5401;
import kotlinx.coroutines.channels.InterfaceC5207;
import p052.InterfaceC6554;
import p063.InterfaceC6862;

/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6862(c = "top.yukonga.miuix.kmp.extra.BottomSheetContentLayoutKt$BottomSheetContentLayout$4$3$1", f = "BottomSheetContentLayout.kt", l = {}, m = "invokeSuspend", v = 2)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 3, 0})
final class BottomSheetContentLayoutKt$BottomSheetContentLayout$4$3$1 extends SuspendLambda implements InterfaceC6554 {
    final /* synthetic */ boolean $allowDismiss;
    final /* synthetic */ InterfaceC1397 $dimAlpha;
    final /* synthetic */ InterfaceC5207 $dragSnapChannel;
    final /* synthetic */ AbstractC2437 $navigationEventState;
    final /* synthetic */ InterfaceC1398 $sheetHeightPx;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetContentLayoutKt$BottomSheetContentLayout$4$3$1(AbstractC2437 abstractC2437, InterfaceC1398 interfaceC1398, boolean z, InterfaceC5207 interfaceC5207, InterfaceC1397 interfaceC1397, InterfaceC4357<? super BottomSheetContentLayoutKt$BottomSheetContentLayout$4$3$1> interfaceC4357) {
        super(2, interfaceC4357);
        this.$navigationEventState = abstractC2437;
        this.$sheetHeightPx = interfaceC1398;
        this.$allowDismiss = z;
        this.$dragSnapChannel = interfaceC5207;
        this.$dimAlpha = interfaceC1397;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4357<C5176> create(Object obj, InterfaceC4357<?> interfaceC4357) {
        return new BottomSheetContentLayoutKt$BottomSheetContentLayout$4$3$1(this.$navigationEventState, this.$sheetHeightPx, this.$allowDismiss, this.$dragSnapChannel, this.$dimAlpha, interfaceC4357);
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(InterfaceC5401 interfaceC5401, InterfaceC4357<? super C5176> interfaceC4357) {
        return ((BottomSheetContentLayoutKt$BottomSheetContentLayout$4$3$1) create(interfaceC5401, interfaceC4357)).invokeSuspend(C5176.f14739);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC5185.m10210(obj);
        this.$navigationEventState.getClass();
        throw null;
    }
}
