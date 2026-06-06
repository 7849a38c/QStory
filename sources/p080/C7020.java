package p080;

import java.util.Collection;
import kotlin.collections.EmptyList;
import kotlin.reflect.jvm.internal.impl.name.C4690;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.C4793;
import p079.AbstractC6985;

/* JADX INFO: renamed from: 飘花落叶言世楪子苏哲兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7020 implements InterfaceC7019, InterfaceC7017 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f18867;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C7020 f18866 = new C7020(0);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C7020 f18865 = new C7020(1);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C7020 f18864 = new C7020(2);

    public /* synthetic */ C7020(int i) {
        this.f18867 = i;
    }

    @Override // p080.InterfaceC7019
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public Collection mo8968(AbstractC6985 abstractC6985) {
        return EmptyList.INSTANCE;
    }

    @Override // p080.InterfaceC7019
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public Collection mo8969(AbstractC6985 abstractC6985) {
        abstractC6985.getClass();
        return EmptyList.INSTANCE;
    }

    @Override // p080.InterfaceC7019
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public Collection mo8970(C4690 c4690, AbstractC6985 abstractC6985) {
        c4690.getClass();
        abstractC6985.getClass();
        return EmptyList.INSTANCE;
    }

    @Override // p080.InterfaceC7019
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public Collection mo8971(AbstractC6985 abstractC6985) {
        return EmptyList.INSTANCE;
    }

    @Override // p080.InterfaceC7017
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public boolean mo8972(AbstractC6985 abstractC6985, C4793 c4793) {
        int i = this.f18867;
        abstractC6985.getClass();
        switch (i) {
            case 1:
                return true;
            default:
                return !c4793.getAnnotations().mo9528(AbstractC7016.f18863);
        }
    }
}
