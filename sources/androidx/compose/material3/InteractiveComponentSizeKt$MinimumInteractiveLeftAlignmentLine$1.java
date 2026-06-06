package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p052.InterfaceC6550;
import p053.AbstractC6557;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
final /* synthetic */ class InteractiveComponentSizeKt$MinimumInteractiveLeftAlignmentLine$1 extends FunctionReferenceImpl implements InterfaceC6550 {
    public static final InteractiveComponentSizeKt$MinimumInteractiveLeftAlignmentLine$1 INSTANCE = new InteractiveComponentSizeKt$MinimumInteractiveLeftAlignmentLine$1();

    public InteractiveComponentSizeKt$MinimumInteractiveLeftAlignmentLine$1() {
        super(2, AbstractC6557.class, "min", "min(II)I", 1);
    }

    @Override // p052.InterfaceC6550
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((Number) obj).intValue(), ((Number) obj2).intValue());
    }

    public final Integer invoke(int i, int i2) {
        return Integer.valueOf(Math.min(i, i2));
    }
}
