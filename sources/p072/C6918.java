package p072;

import androidx.compose.runtime.tooling.AbstractC1295;
import kotlin.reflect.jvm.internal.impl.load.kotlin.InterfaceC4642;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世楪哲子兰苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6918 extends AbstractC1295 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ int f18470;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ InterfaceC4642 f18471;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6918(InterfaceC4642 interfaceC4642, int i) {
        super(1);
        this.f18470 = i;
        this.f18471 = interfaceC4642;
    }

    @Override // androidx.compose.runtime.tooling.AbstractC1295
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo2291(String[] strArr) {
        int i = this.f18470;
        InterfaceC4642 interfaceC4642 = this.f18471;
        switch (i) {
            case 0:
                if (strArr == null) {
                    C5880.m11230("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1.visitEnd must not be null");
                } else {
                    ((C6917) interfaceC4642).f18468.f18459 = strArr;
                }
                break;
            case 1:
                if (strArr == null) {
                    C5880.m11230("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2.visitEnd must not be null");
                } else {
                    ((C6917) interfaceC4642).f18468.f18458 = strArr;
                }
                break;
            default:
                if (strArr == null) {
                    C5880.m11230("Argument for @NotNull parameter 'result' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1.visitEnd must not be null");
                } else {
                    ((C6917) interfaceC4642).f18468.f18460 = strArr;
                }
                break;
        }
    }
}
