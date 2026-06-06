package androidx.compose.foundation.gestures;

import kotlin.jvm.internal.Ref$LongRef;
import kotlinx.coroutines.AbstractC5398;
import p052.InterfaceC6550;
import p112.C7325;

/* JADX INFO: renamed from: androidx.compose.foundation.gestures.飘花落叶言子苏兰哲世楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0550 implements InterfaceC6550 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f1583;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f1584 = 1;

    public /* synthetic */ C0550(C0517 c0517) {
        this.f1583 = c0517;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(Object obj, Object obj2) {
        int i = this.f1584;
        Object obj3 = this.f1583;
        switch (i) {
            case 0:
                return ScrollExtensionsKt$animateScrollBy$4.invokeSuspend$lambda$0((Ref$LongRef) obj3, null, (C7325) obj, (C7325) obj2);
            default:
                C0517 c0517 = (C0517) obj3;
                AbstractC5398.m10473(c0517.m3857(), null, null, new ScrollableNode$setScrollSemanticsActions$1$1(c0517, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), null), 3);
                return Boolean.TRUE;
        }
    }

    public /* synthetic */ C0550(Ref$LongRef ref$LongRef, InterfaceC0549 interfaceC0549) {
        this.f1583 = ref$LongRef;
    }
}
