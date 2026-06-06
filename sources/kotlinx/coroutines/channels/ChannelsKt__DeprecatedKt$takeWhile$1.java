package kotlinx.coroutines.channels;

import kotlin.C5176;
import kotlin.Metadata;
import kotlin.coroutines.InterfaceC4357;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import p052.InterfaceC6554;
import p063.InterfaceC6862;

/* JADX INFO: compiled from: r8-map-id-447c03deab370cabd87f71de7ff996ccc1a6dc9764ce389c731d875d052048e4 */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC6862(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$takeWhile$1", f = "Deprecated.kt", l = {299, 300, 301}, m = "invokeSuspend", v = 1)
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"E", "Lkotlinx/coroutines/channels/飘花落叶言子楪兰世苏哲;", "Lkotlin/飘花落叶言子楪兰苏哲世;", "<anonymous>", "(Lkotlinx/coroutines/channels/飘花落叶言子楪兰世苏哲;)V"}, k = 3, mv = {2, 2, 0})
final class ChannelsKt__DeprecatedKt$takeWhile$1 extends SuspendLambda implements InterfaceC6554 {
    final /* synthetic */ InterfaceC6554 $predicate;
    final /* synthetic */ InterfaceC5199 $this_takeWhile;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$takeWhile$1(InterfaceC5199 interfaceC5199, InterfaceC6554 interfaceC6554, InterfaceC4357 interfaceC4357) {
        super(2, interfaceC4357);
        this.$this_takeWhile = interfaceC5199;
        this.$predicate = interfaceC6554;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final InterfaceC4357<C5176> create(Object obj, InterfaceC4357<?> interfaceC4357) {
        ChannelsKt__DeprecatedKt$takeWhile$1 channelsKt__DeprecatedKt$takeWhile$1 = new ChannelsKt__DeprecatedKt$takeWhile$1(this.$this_takeWhile, this.$predicate, interfaceC4357);
        channelsKt__DeprecatedKt$takeWhile$1.L$0 = obj;
        return channelsKt__DeprecatedKt$takeWhile$1;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(InterfaceC5196 interfaceC5196, InterfaceC4357 interfaceC4357) {
        return ((ChannelsKt__DeprecatedKt$takeWhile$1) create(interfaceC5196, interfaceC4357)).invokeSuspend(C5176.f14739);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0090 -> B:13:0x003e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.L$0
            kotlinx.coroutines.channels.飘花落叶言子楪兰世苏哲 r0 = (kotlinx.coroutines.channels.InterfaceC5196) r0
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r9.label
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L35
            if (r2 == r6) goto L2d
            if (r2 == r5) goto L23
            if (r2 != r4) goto L1d
            java.lang.Object r2 = r9.L$1
            kotlinx.coroutines.channels.飘花落叶言子楪苏哲兰世 r2 = (kotlinx.coroutines.channels.InterfaceC5212) r2
            kotlin.AbstractC5185.m10210(r10)
            r10 = r2
            goto L3e
        L1d:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            top.suzhelan.qstory.hook.item.C5925.m11311(r9)
            return r3
        L23:
            java.lang.Object r2 = r9.L$2
            java.lang.Object r7 = r9.L$1
            kotlinx.coroutines.channels.飘花落叶言子楪苏哲兰世 r7 = (kotlinx.coroutines.channels.InterfaceC5212) r7
            kotlin.AbstractC5185.m10210(r10)
            goto L73
        L2d:
            java.lang.Object r2 = r9.L$1
            kotlinx.coroutines.channels.飘花落叶言子楪苏哲兰世 r2 = (kotlinx.coroutines.channels.InterfaceC5212) r2
            kotlin.AbstractC5185.m10210(r10)
            goto L50
        L35:
            kotlin.AbstractC5185.m10210(r10)
            kotlinx.coroutines.channels.飘花落叶言子楪兰苏世哲 r10 = r9.$this_takeWhile
            kotlinx.coroutines.channels.飘花落叶言子楪苏哲兰世 r10 = r10.iterator()
        L3e:
            r9.L$0 = r0
            r9.L$1 = r10
            r9.L$2 = r3
            r9.label = r6
            r2 = r10
            kotlinx.coroutines.channels.飘花落叶言子楪世哲兰苏 r2 = (kotlinx.coroutines.channels.C5191) r2
            java.lang.Object r10 = r2.m10264(r9)
            if (r10 != r1) goto L50
            goto L8f
        L50:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L92
            kotlinx.coroutines.channels.飘花落叶言子楪世哲兰苏 r2 = (kotlinx.coroutines.channels.C5191) r2
            java.lang.Object r10 = r2.m10262()
            飘花落叶言世子哲楪兰苏.飘花落叶言子楪哲苏兰世 r7 = r9.$predicate
            r9.L$0 = r0
            r9.L$1 = r2
            r9.L$2 = r10
            r9.label = r5
            java.lang.Object r7 = r7.invoke(r10, r9)
            if (r7 != r1) goto L6f
            goto L8f
        L6f:
            r8 = r2
            r2 = r10
            r10 = r7
            r7 = r8
        L73:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 != 0) goto L7c
            goto L92
        L7c:
            r9.L$0 = r0
            r9.L$1 = r7
            r9.L$2 = r3
            r9.label = r4
            r10 = r0
            kotlinx.coroutines.channels.飘花落叶言子楪苏哲世兰 r10 = (kotlinx.coroutines.channels.AbstractC5211) r10
            kotlinx.coroutines.channels.飘花落叶言子楪世兰苏哲 r10 = r10.f14798
            java.lang.Object r10 = r10.mo8433(r2, r9)
            if (r10 != r1) goto L90
        L8f:
            return r1
        L90:
            r10 = r7
            goto L3e
        L92:
            kotlin.飘花落叶言子楪兰苏哲世 r9 = kotlin.C5176.f14739
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$takeWhile$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
