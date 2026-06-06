package androidx.compose.foundation.text.input.internal;

import kotlin.C5175;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.InterfaceC5400;
import kotlinx.coroutines.flow.InterfaceC5293;
import p052.InterfaceC6550;
import p063.InterfaceC6858;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/飘花落叶言子世楪哲兰苏;)V"}, k = 3, mv = {2, 1, 0})
@InterfaceC6858(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1", f = "AndroidTextInputSession.android.kt", l = {114, 115}, m = "invokeSuspend", v = 1)
public final class AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1 extends SuspendLambda implements InterfaceC6550 {
    final /* synthetic */ InterfaceC0875 $composeImm;
    final /* synthetic */ InterfaceC5293 $it;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1(InterfaceC5293 interfaceC5293, InterfaceC0875 interfaceC0875, InterfaceC4356<? super AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1> interfaceC4356) {
        super(2, interfaceC4356);
        this.$it = interfaceC5293;
        this.$composeImm = interfaceC0875;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C5175 invokeSuspend$lambda$0(long j) {
        return C5175.f14739;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4356<C5175> create(Object obj, InterfaceC4356<?> interfaceC4356) {
        return new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1(this.$it, this.$composeImm, interfaceC4356);
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(InterfaceC5400 interfaceC5400, InterfaceC4356<? super C5175> interfaceC4356) {
        return ((AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1) create(interfaceC5400, interfaceC4356)).invokeSuspend(C5175.f14739);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0047, code lost:
    
        if (r7.mo8463(r1, r6) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1b
            if (r1 == r4) goto L17
            if (r1 == r3) goto L13
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            top.suzhelan.qstory.hook.item.C5880.m11233(r6)
            return r2
        L13:
            kotlin.AbstractC5184.m10206(r7)
            goto L4a
        L17:
            kotlin.AbstractC5184.m10206(r7)
            goto L3a
        L1b:
            kotlin.AbstractC5184.m10206(r7)
            androidx.compose.foundation.text.input.internal.飘花落叶言子楪世苏哲兰 r7 = new androidx.compose.foundation.text.input.internal.飘花落叶言子楪世苏哲兰
            r7.<init>(r4)
            r6.label = r4
            kotlin.coroutines.飘花落叶言子楪苏世兰哲 r1 = r6.getContext()
            androidx.compose.runtime.飘花落叶言子世兰楪苏哲 r1 = androidx.compose.runtime.AbstractC1367.m2482(r1)
            androidx.compose.runtime.飘花落叶言子世兰楪哲苏 r4 = new androidx.compose.runtime.飘花落叶言子世兰楪哲苏
            r5 = 0
            r4.<init>(r7, r5)
            java.lang.Object r7 = r1.mo2295(r4, r6)
            if (r7 != r0) goto L3a
            goto L49
        L3a:
            kotlinx.coroutines.flow.飘花落叶言子哲苏世兰楪 r7 = r6.$it
            androidx.compose.foundation.text.input.internal.飘花落叶言子楪世兰苏哲 r1 = new androidx.compose.foundation.text.input.internal.飘花落叶言子楪世兰苏哲
            r1.<init>(r2)
            r6.label = r3
            java.lang.Object r6 = r7.mo8463(r1, r6)
            if (r6 != r0) goto L4a
        L49:
            return r0
        L4a:
            io.ktor.util.C4210.m8612()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
