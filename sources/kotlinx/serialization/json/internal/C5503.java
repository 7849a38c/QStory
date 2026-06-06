package kotlinx.serialization.json.internal;

import p088.AbstractC7155;
import p088.AbstractC7172;
import p088.C7153;
import p091.InterfaceC7187;

/* JADX INFO: renamed from: kotlinx.serialization.json.internal.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5503 extends AbstractC5491 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public int f15224;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final C7153 f15225;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final int f15226;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5503(AbstractC7155 abstractC7155, C7153 c7153) {
        super(abstractC7155, null);
        abstractC7155.getClass();
        c7153.getClass();
        this.f15225 = c7153;
        this.f15226 = c7153.f19128.size();
        this.f15224 = -1;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC5491
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰 */
    public final AbstractC7172 mo10648() {
        return this.f15225;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC5491
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final AbstractC7172 mo10651(String str) {
        str.getClass();
        return (AbstractC7172) this.f15225.f19128.get(Integer.parseInt(str));
    }

    @Override // p090.InterfaceC7185
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏 */
    public final int mo10672(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        int i = this.f15224;
        if (i >= this.f15226 - 1) {
            return -1;
        }
        int i2 = i + 1;
        this.f15224 = i2;
        return i2;
    }

    @Override // kotlinx.serialization.json.internal.AbstractC5491
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final String mo10657(InterfaceC7187 interfaceC7187, int i) {
        interfaceC7187.getClass();
        return String.valueOf(i);
    }
}
