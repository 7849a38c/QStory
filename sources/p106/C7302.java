package p106;

import android.view.KeyEvent;
import androidx.compose.ui.AbstractC2128;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7302 extends AbstractC2128 implements InterfaceC7303 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public InterfaceC6554 f19453;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public InterfaceC6554 f19454;

    @Override // p106.InterfaceC7303
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏 */
    public final boolean mo1280(KeyEvent keyEvent) {
        InterfaceC6554 interfaceC6554 = this.f19453;
        if (interfaceC6554 != null) {
            return ((Boolean) interfaceC6554.invoke(new C7306(keyEvent))).booleanValue();
        }
        return false;
    }

    @Override // p106.InterfaceC7303
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public final boolean mo1285(KeyEvent keyEvent) {
        InterfaceC6554 interfaceC6554 = this.f19454;
        if (interfaceC6554 != null) {
            return ((Boolean) interfaceC6554.invoke(new C7306(keyEvent))).booleanValue();
        }
        return false;
    }
}
