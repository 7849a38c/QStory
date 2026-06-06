package p007;

import android.text.Editable;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: renamed from: 飘花落叶言世兰子哲楪苏.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC6136 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ EditText f16731;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16732;

    public /* synthetic */ ViewOnClickListenerC6136(EditText editText, int i) {
        this.f16732 = i;
        this.f16731 = editText;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f16732;
        EditText editText = this.f16731;
        switch (i) {
            case 0:
                Editable text = editText.getText();
                if (text != null) {
                    text.clear();
                }
                break;
            case 1:
                editText.getText().clear();
                break;
            default:
                editText.getText().clear();
                break;
        }
    }
}
