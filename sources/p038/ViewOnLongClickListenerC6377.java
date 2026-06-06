package p038;

import android.view.View;
import android.widget.EditText;
import com.bumptech.glide.AbstractC3056;
import lin.xposed.hook.util.qq.QQNTSendMsgUtils;
import lin.xposed.hook.util.qq.QQSessionUtils;
import org.json.JSONException;
import org.json.JSONObject;
import p010.AbstractC6151;
import p324.C8745;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnLongClickListenerC6377 implements View.OnLongClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f17518;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17519;

    public /* synthetic */ ViewOnLongClickListenerC6377(C8745 c8745) {
        this.f17519 = 3;
        this.f17518 = c8745;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int i = this.f17519;
        Object obj = this.f17518;
        switch (i) {
            case 0:
                EditText editText = (EditText) obj;
                String string = editText.getText().toString();
                if (!string.isEmpty()) {
                    try {
                        new JSONObject(string);
                        QQNTSendMsgUtils.sendCard(QQSessionUtils.getCurrentContact(), string);
                        editText.setText(AbstractC3056.m6668(-3540498958078201523L));
                    } catch (JSONException unused) {
                        AbstractC6151.m11561(AbstractC3056.m6668(-3540528430143786675L));
                        return false;
                    }
                }
                break;
            case 1:
                EditText editText2 = (EditText) obj;
                String string2 = editText2.getText().toString();
                if (!string2.isEmpty()) {
                    try {
                        new JSONObject(string2);
                        QQNTSendMsgUtils.sendCard(QQSessionUtils.getCurrentContact(), string2);
                        editText2.setText(AbstractC3056.m6668(-3540498958078201523L));
                    } catch (JSONException unused2) {
                        AbstractC6151.m11561(AbstractC3056.m6668(-3540528430143786675L));
                        return false;
                    }
                }
                break;
            case 2:
                EditText editText3 = (EditText) obj;
                String string3 = editText3.getText().toString();
                if (!string3.isEmpty()) {
                    try {
                        new JSONObject(string3);
                        QQNTSendMsgUtils.sendCard(QQSessionUtils.getCurrentContact(), string3);
                        editText3.setText(AbstractC3056.m6668(-3540498958078201523L));
                    } catch (JSONException unused3) {
                        return false;
                    }
                }
                break;
            default:
                ((C8745) obj).f24652.m14384();
                break;
        }
        return true;
    }

    public /* synthetic */ ViewOnLongClickListenerC6377(Object obj, EditText editText, int i) {
        this.f17519 = i;
        this.f17518 = editText;
    }
}
