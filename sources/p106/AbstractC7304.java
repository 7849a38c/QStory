package p106;

import android.view.KeyEvent;
import androidx.compose.ui.InterfaceC2129;
import p052.InterfaceC6554;

/* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7304 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final InterfaceC2129 m12475(InterfaceC2129 interfaceC2129, InterfaceC6554 interfaceC6554) {
        return interfaceC2129.mo3856(new C7305(null, interfaceC6554));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final InterfaceC2129 m12476(InterfaceC6554 interfaceC6554) {
        return new C7305(interfaceC6554, null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final int m12477(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final long m12478(KeyEvent keyEvent) {
        return m12479(keyEvent.getKeyCode());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final long m12479(int i) {
        long j = ((long) i) << 32;
        int i2 = AbstractC7307.f19458;
        return j;
    }
}
