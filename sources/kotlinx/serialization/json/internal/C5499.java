package kotlinx.serialization.json.internal;

import p088.AbstractC7155;
import p088.AbstractC7172;
import p091.InterfaceC7187;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: kotlinx.serialization.json.internal.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5499 extends AbstractC5491 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final AbstractC7172 f15213;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5499(AbstractC7155 abstractC7155, AbstractC7172 abstractC7172, String str) {
        super(abstractC7155, str);
        abstractC7155.getClass();
        abstractC7172.getClass();
        this.f15213 = abstractC7172;
        this.f15181.add("primitive");
    }

    @Override // kotlinx.serialization.json.internal.AbstractC5491
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰 */
    public final AbstractC7172 mo10648() {
        return this.f15213;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC5491
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final AbstractC7172 mo10651(String str) {
        str.getClass();
        if (str == "primitive") {
            return this.f15213;
        }
        C5880.m11230("This input can only handle primitives with 'primitive' tag");
        return null;
    }

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏 */
    public final int mo10672(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        return 0;
    }
}
