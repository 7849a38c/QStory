package p007;

import android.view.View;
import android.widget.EditText;
import com.bumptech.glide.AbstractC3065;

/* JADX INFO: renamed from: 飘花落叶言世兰子哲楪苏.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ViewOnClickListenerC6135 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ EditText f16728;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ String f16729;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16730;

    public /* synthetic */ ViewOnClickListenerC6135(EditText editText, String str, int i) {
        this.f16730 = i;
        this.f16728 = editText;
        this.f16729 = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f16730;
        String str = this.f16729;
        EditText editText = this.f16728;
        switch (i) {
            case 0:
                editText.setText(str);
                editText.setSelection(str.length());
                break;
            default:
                AbstractC3065.m6853(str, editText.getText().toString());
                break;
        }
    }
}
