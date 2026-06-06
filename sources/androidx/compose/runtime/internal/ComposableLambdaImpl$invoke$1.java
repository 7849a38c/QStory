package androidx.compose.runtime.internal;

import androidx.compose.runtime.InterfaceC1373;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.jvm.internal.AdaptedFunctionReference;
import p052.InterfaceC6550;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class ComposableLambdaImpl$invoke$1 extends AdaptedFunctionReference implements InterfaceC6550 {
    public ComposableLambdaImpl$invoke$1(Object obj) {
        super(2, obj, C1242.class, "invoke", "invoke(Landroidx/compose/runtime/Composer;I)Ljava/lang/Object;", 8);
    }

    @Override // p052.InterfaceC6550
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((InterfaceC1373) obj, ((Number) obj2).intValue());
        return C5175.f14739;
    }

    public final void invoke(InterfaceC1373 interfaceC1373, int i) {
        ((C1242) this.receiver).m2137(interfaceC1373, i);
    }
}
