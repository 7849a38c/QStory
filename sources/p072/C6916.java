package p072;

import androidx.compose.runtime.tooling.AbstractC1295;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世楪哲子兰苏.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6916 extends AbstractC1295 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ int f18466;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ C6917 f18467;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6916(C6917 c6917, int i) {
        super(1);
        this.f18466 = i;
        this.f18467 = c6917;
    }

    @Override // androidx.compose.runtime.tooling.AbstractC1295
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo2291(String[] strArr) {
        int i = this.f18466;
        C6917 c6917 = this.f18467;
        switch (i) {
            case 0:
                if (strArr == null) {
                    C5880.m11230("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1.visitEnd must not be null");
                } else {
                    c6917.f18468.f18459 = strArr;
                }
                break;
            default:
                if (strArr == null) {
                    C5880.m11230("Argument for @NotNull parameter 'data' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2.visitEnd must not be null");
                } else {
                    c6917.f18468.f18458 = strArr;
                }
                break;
        }
    }
}
