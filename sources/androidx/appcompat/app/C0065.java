package androidx.appcompat.app;

import android.view.MenuItem;
import android.view.Window;
import androidx.appcompat.widget.InterfaceC0156;
import p190.InterfaceC7792;
import p190.MenuC7797;

/* JADX INFO: renamed from: androidx.appcompat.app.飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0065 implements InterfaceC0156, InterfaceC7792 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ C0060 f141;

    public /* synthetic */ C0065(C0060 c0060) {
        this.f141 = c0060;
    }

    @Override // p190.InterfaceC7792
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public void mo203(MenuC7797 menuC7797) {
        C0060 c0060 = this.f141;
        boolean zM506 = c0060.f127.f612.m506();
        Window.Callback callback = c0060.f126;
        if (zM506) {
            callback.onPanelClosed(108, menuC7797);
        } else if (callback.onPreparePanel(0, null, menuC7797)) {
            callback.onMenuOpened(108, menuC7797);
        }
    }

    @Override // p190.InterfaceC7792
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public boolean mo204(MenuC7797 menuC7797, MenuItem menuItem) {
        return false;
    }
}
