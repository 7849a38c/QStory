package p038;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.ui.platform.RunnableC1898;
import p037.InterfaceC6352;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6395 implements InterfaceC6352 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ C6394 f17550;

    public C6395(C6394 c6394) {
        this.f17550 = c6394;
    }

    @Override // p037.InterfaceC6352
    public final void hide() {
        if (this.f17550.f17374.booleanValue()) {
            new Handler(Looper.getMainLooper()).post(new RunnableC1898(11));
        }
    }

    @Override // p037.InterfaceC6352
    public final void show() {
        if (this.f17550.f17374.booleanValue()) {
            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC1898(12), 300L);
        }
    }
}
