package p257;

import android.view.View;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.BaseDialog$BUTTON_SELECT_RESULT;
import lin.xposed.hook.javaplugin.view.C5548;
import p319.C8680;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC8231 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8235 f22729;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22730;

    public /* synthetic */ ViewOnClickListenerC8231(C8235 c8235, int i) {
        this.f22730 = i;
        this.f22729 = c8235;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f22730;
        C8235 c8235 = this.f22729;
        switch (i) {
            case 0:
                AbstractC3737.m8049(view);
                C8236 c8236 = c8235.f22744;
                BaseDialog$BUTTON_SELECT_RESULT baseDialog$BUTTON_SELECT_RESULT = BaseDialog$BUTTON_SELECT_RESULT.NONE;
                C5548 c5548 = c8236.f22758;
                if (c5548 == null) {
                    c8236.m13745();
                } else if (!c5548.onClick(c8236.f22765, view)) {
                    c8236.m13745();
                }
                break;
            case 1:
                AbstractC3737.m8049(view);
                C8236 c82362 = c8235.f22744;
                BaseDialog$BUTTON_SELECT_RESULT baseDialog$BUTTON_SELECT_RESULT2 = BaseDialog$BUTTON_SELECT_RESULT.NONE;
                c82362.m13745();
                break;
            case 2:
                AbstractC3737.m8049(view);
                C8236 c82363 = c8235.f22744;
                BaseDialog$BUTTON_SELECT_RESULT baseDialog$BUTTON_SELECT_RESULT3 = BaseDialog$BUTTON_SELECT_RESULT.NONE;
                C8680 c8680 = c82363.f22770;
                if (c8680 == null) {
                    c82363.m13745();
                } else if (!c8680.onClick(c82363.f22765, view)) {
                    c82363.m13745();
                }
                break;
            case 3:
                c8235.m13740(view);
                break;
            default:
                c8235.f22740.callOnClick();
                break;
        }
    }
}
