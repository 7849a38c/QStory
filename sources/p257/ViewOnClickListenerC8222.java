package p257;

import android.view.View;
import android.widget.EditText;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.BaseDialog$BUTTON_SELECT_RESULT;
import com.kongzue.dialogx.interfaces.InterfaceC3736;
import com.kongzue.dialogx.interfaces.InterfaceC3743;
import com.kongzue.dialogx.interfaces.InterfaceC3749;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC8222 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8205 f22698;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22699;

    public /* synthetic */ ViewOnClickListenerC8222(C8205 c8205, int i) {
        this.f22699 = i;
        this.f22698 = c8205;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f22699;
        C8205 c8205 = this.f22698;
        switch (i) {
            case 0:
                C8204 c8204 = c8205.f22640;
                BaseDialog$BUTTON_SELECT_RESULT baseDialog$BUTTON_SELECT_RESULT = BaseDialog$BUTTON_SELECT_RESULT.NONE;
                c8204.getClass();
                EditText editText = c8205.f22645;
                if (editText != null) {
                    c8204.m8067(editText, false);
                }
                c8204.getClass();
                AbstractC3737.m8049(view);
                InterfaceC3736 interfaceC3736 = c8204.f22623;
                if (interfaceC3736 != null) {
                    if (interfaceC3736 instanceof InterfaceC3743) {
                        if (!((InterfaceC3743) c8204.f22623).mo8075(c8204.f22615, view, editText != null ? editText.getText().toString() : "")) {
                            c8205.m13716(view);
                        }
                        break;
                    } else if ((interfaceC3736 instanceof InterfaceC3749) && !((InterfaceC3749) interfaceC3736).onClick(c8204.f22615, view)) {
                        c8205.m13716(view);
                        break;
                    }
                } else {
                    c8205.m13716(view);
                    break;
                }
                break;
            case 1:
                C8204 c82042 = c8205.f22640;
                BaseDialog$BUTTON_SELECT_RESULT baseDialog$BUTTON_SELECT_RESULT2 = BaseDialog$BUTTON_SELECT_RESULT.NONE;
                c82042.getClass();
                EditText editText2 = c8205.f22645;
                if (editText2 != null) {
                    c82042.m8067(editText2, false);
                }
                c82042.getClass();
                AbstractC3737.m8049(view);
                InterfaceC3749 interfaceC3749 = c82042.f22622;
                if (interfaceC3749 == null) {
                    c8205.m13716(view);
                } else if (!(interfaceC3749 instanceof InterfaceC3743)) {
                    if (!interfaceC3749.onClick(c82042.f22615, view)) {
                        c8205.m13716(view);
                    }
                } else if (!((InterfaceC3743) c82042.f22622).mo8075(c82042.f22615, view, editText2 != null ? editText2.getText().toString() : "")) {
                    c8205.m13716(view);
                }
                break;
            case 2:
                C8204 c82043 = c8205.f22640;
                BaseDialog$BUTTON_SELECT_RESULT baseDialog$BUTTON_SELECT_RESULT3 = BaseDialog$BUTTON_SELECT_RESULT.NONE;
                c82043.getClass();
                EditText editText3 = c8205.f22645;
                if (editText3 != null) {
                    c82043.m8067(editText3, false);
                }
                c82043.getClass();
                AbstractC3737.m8049(view);
                InterfaceC3749 interfaceC37492 = c82043.f22621;
                if (interfaceC37492 == null) {
                    c8205.m13716(view);
                } else if (!(interfaceC37492 instanceof InterfaceC3743)) {
                    if (!interfaceC37492.onClick(c82043.f22615, view)) {
                        c8205.m13716(view);
                    }
                } else if (!((InterfaceC3743) c82043.f22621).mo8075(c82043.f22615, view, editText3 != null ? editText3.getText().toString() : "")) {
                    c8205.m13716(view);
                }
                break;
            default:
                c8205.f22640.getClass();
                c8205.m13716(view);
                break;
        }
    }
}
