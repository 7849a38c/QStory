package p190;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.DialogInterfaceC0104;

/* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class DialogInterfaceOnKeyListenerC7794 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, InterfaceC7784 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public DialogInterfaceC0104 f21214;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public C7774 f21215;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public SubMenuC7770 f21216;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        SubMenuC7770 subMenuC7770 = this.f21216;
        C7774 c7774 = this.f21215;
        if (c7774.f21134 == null) {
            c7774.f21134 = new C7775(c7774);
        }
        subMenuC7770.m13121(c7774.f21134.getItem(i), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f21215.mo612(this.f21216, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        SubMenuC7770 subMenuC7770 = this.f21216;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.f21214.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.f21214.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                subMenuC7770.m13113(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return subMenuC7770.performShortcut(i, keyEvent, 0);
    }

    @Override // p190.InterfaceC7784
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo189(MenuC7797 menuC7797, boolean z) {
        DialogInterfaceC0104 dialogInterfaceC0104;
        if ((z || menuC7797 == this.f21216) && (dialogInterfaceC0104 = this.f21214) != null) {
            dialogInterfaceC0104.dismiss();
        }
    }

    @Override // p190.InterfaceC7784
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final boolean mo196(MenuC7797 menuC7797) {
        return false;
    }
}
