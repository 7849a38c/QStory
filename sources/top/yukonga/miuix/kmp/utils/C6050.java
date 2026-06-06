package top.yukonga.miuix.kmp.utils;

import kotlin.jvm.internal.Ref$LongRef;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.utils.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C6050 implements InterfaceC6554 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Ref$LongRef f16547;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C6069 f16548;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16549;

    public /* synthetic */ C6050(Ref$LongRef ref$LongRef, C6069 c6069, int i) {
        this.f16549 = i;
        this.f16547 = ref$LongRef;
        this.f16548 = c6069;
    }

    @Override // p052.InterfaceC6554
    public final Object invoke(Object obj) {
        boolean zInvokeSuspend$lambda$0;
        int i = this.f16549;
        C6069 c6069 = this.f16548;
        Ref$LongRef ref$LongRef = this.f16547;
        long jLongValue = ((Long) obj).longValue();
        switch (i) {
            case 0:
                zInvokeSuspend$lambda$0 = MiuixOverscrollEffect$startSpringAnimationX$1.invokeSuspend$lambda$0(ref$LongRef, c6069, jLongValue);
                break;
            default:
                zInvokeSuspend$lambda$0 = MiuixOverscrollEffect$startSpringAnimationY$1.invokeSuspend$lambda$0(ref$LongRef, c6069, jLongValue);
                break;
        }
        return Boolean.valueOf(zInvokeSuspend$lambda$0);
    }
}
