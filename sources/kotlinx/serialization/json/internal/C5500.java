package kotlinx.serialization.json.internal;

import java.util.List;
import kotlin.collections.AbstractC4338;
import kotlin.collections.AbstractC4343;
import p088.AbstractC7155;
import p088.AbstractC7164;
import p088.AbstractC7172;
import p088.C7148;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: kotlinx.serialization.json.internal.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5500 extends C5502 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public int f15214;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final int f15215;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final List f15216;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final C7148 f15217;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5500(AbstractC7155 abstractC7155, C7148 c7148) {
        super(abstractC7155, c7148, (String) null, 12);
        abstractC7155.getClass();
        this.f15217 = c7148;
        List listM8804 = AbstractC4343.m8804(c7148.f19120.keySet());
        this.f15216 = listM8804;
        this.f15215 = listM8804.size() * 2;
        this.f15214 = -1;
    }

    @Override // kotlinx.serialization.json.internal.C5502
    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public final C7148 mo10648() {
        return this.f15217;
    }

    @Override // kotlinx.serialization.json.internal.C5502, kotlinx.serialization.json.internal.AbstractC5491
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰 */
    public final AbstractC7172 mo10648() {
        return this.f15217;
    }

    @Override // kotlinx.serialization.json.internal.C5502, kotlinx.serialization.json.internal.AbstractC5491
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final AbstractC7172 mo10651(String str) {
        str.getClass();
        return this.f15214 % 2 == 0 ? AbstractC7164.m12406(str) : (AbstractC7172) AbstractC4338.m8780(str, this.f15217);
    }

    @Override // kotlinx.serialization.json.internal.C5502, kotlinx.serialization.json.internal.AbstractC5491, p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo6877(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
    }

    @Override // kotlinx.serialization.json.internal.C5502, p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏 */
    public final int mo10672(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        int i = this.f15214;
        if (i >= this.f15215 - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.f15214 = i2;
        return i2;
    }

    @Override // kotlinx.serialization.json.internal.C5502, kotlinx.serialization.json.internal.AbstractC5491
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final String mo10657(InterfaceC7187 interfaceC7187, int i) {
        interfaceC7187.getClass();
        return (String) this.f15216.get(i / 2);
    }
}
