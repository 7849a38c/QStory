package p190;

import android.view.ActionProvider;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ActionProviderVisibilityListenerC7787 implements ActionProvider.VisibilityListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ActionProvider f21199;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public C5851 f21200;

    public ActionProviderVisibilityListenerC7787(MenuItemC7788 menuItemC7788, ActionProvider actionProvider) {
        this.f21199 = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        C5851 c5851 = this.f21200;
        if (c5851 != null) {
            MenuC7797 menuC7797 = ((C7795) c5851.f16007).f21226;
            menuC7797.f21264 = true;
            menuC7797.m13123(true);
        }
    }
}
