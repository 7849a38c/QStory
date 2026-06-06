package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;
import p190.AbstractC7778;
import p190.InterfaceC7772;
import p190.InterfaceC7796;

/* JADX INFO: renamed from: androidx.appcompat.widget.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0205 extends AbstractViewOnTouchListenerC0164 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ View f806;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f807 = 1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0205(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f806 = actionMenuItemView;
    }

    @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0164
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public boolean mo618() {
        switch (this.f807) {
            case 0:
                C0197 c0197 = ((C0206) this.f806).f808;
                if (c0197.f782 != null) {
                    return false;
                }
                c0197.m703();
                return true;
            default:
                return super.mo618();
        }
    }

    @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0164
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final boolean mo525() {
        InterfaceC7772 interfaceC7772Mo526;
        int i = this.f807;
        View view = this.f806;
        switch (i) {
            case 0:
                ((C0206) view).f808.m702();
                break;
            default:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) view;
                InterfaceC7796 interfaceC7796 = actionMenuItemView.f363;
                if (interfaceC7796 == null || !interfaceC7796.mo458(actionMenuItemView.f368) || (interfaceC7772Mo526 = mo526()) == null || !interfaceC7772Mo526.mo645()) {
                }
                break;
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC0164
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final InterfaceC7772 mo526() {
        C0203 c0203;
        int i = this.f807;
        View view = this.f806;
        switch (i) {
            case 0:
                C0203 c02032 = ((C0206) view).f808.f784;
                if (c02032 == null) {
                    return null;
                }
                return c02032.m13105();
            default:
                AbstractC7778 abstractC7778 = ((ActionMenuItemView) view).f361;
                if (abstractC7778 == null || (c0203 = ((C0207) abstractC7778).f809.f783) == null) {
                    return null;
                }
                return c0203.m13105();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0205(C0206 c0206, C0206 c02062) {
        super(c02062);
        this.f806 = c0206;
    }
}
