package p144;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.C0073;

/* JADX INFO: renamed from: 飘花落叶言子兰楪苏哲世.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7553 extends AbstractC7551 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public boolean f20466;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final OnBackInvokedCallback f20467;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f20468;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final OnBackInvokedDispatcher f20469;

    public C7553(OnBackInvokedDispatcher onBackInvokedDispatcher, int i) {
        this.f20469 = onBackInvokedDispatcher;
        this.f20468 = i;
        this.f20467 = Build.VERSION.SDK_INT == 33 ? new C0073(this, 2) : new C7549(this);
    }

    @Override // p144.AbstractC7551
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo63(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback = this.f20467;
        if (z && !this.f20466) {
            this.f20469.registerOnBackInvokedCallback(this.f20468, onBackInvokedCallback);
            this.f20466 = true;
        } else {
            if (z || !this.f20466) {
                return;
            }
            this.f20469.unregisterOnBackInvokedCallback(onBackInvokedCallback);
            this.f20466 = false;
        }
    }
}
