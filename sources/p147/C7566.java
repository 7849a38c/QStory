package p147;

import androidx.window.core.VerificationMode;
import com.alibaba.fastjson2.AbstractC2904;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: 飘花落叶言子兰苏哲世楪.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7566 extends AbstractC2904 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C7563 f20492;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final VerificationMode f20493;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Object f20494;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7566(Object obj, VerificationMode verificationMode, C7563 c7563) {
        super(16);
        obj.getClass();
        verificationMode.getClass();
        this.f20494 = obj;
        this.f20493 = verificationMode;
        this.f20492 = c7563;
    }

    @Override // com.alibaba.fastjson2.AbstractC2904
    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲 */
    public final AbstractC2904 mo6273(String str, InterfaceC6554 interfaceC6554) {
        Object obj = this.f20494;
        return ((Boolean) interfaceC6554.invoke(obj)).booleanValue() ? this : new C7564(obj, str, this.f20492, this.f20493);
    }

    @Override // com.alibaba.fastjson2.AbstractC2904
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final Object mo6283() {
        return this.f20494;
    }
}
