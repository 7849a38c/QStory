package p040;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import p027.DialogC6296;

/* JADX INFO: renamed from: 飘花落叶言世哲苏兰楪子.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C6430 implements TextWatcher {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ Button f17625;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ Button f17626;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ String f17627;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ DialogC6296 f17628;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ EditText f17629;

    public C6430(EditText editText, String str, DialogC6296 dialogC6296, Button button, Button button2) {
        this.f17629 = editText;
        this.f17627 = str;
        this.f17628 = dialogC6296;
        this.f17626 = button;
        this.f17625 = button2;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean zContains = editable.toString().contains(AbstractC3056.m6668(-3540498219343826611L));
        DialogC6296 dialogC6296 = this.f17628;
        if (zContains && !editable.toString().equals(AbstractC3056.m6668(-3540498958078201523L))) {
            AbstractC3065.m6825(this.f17627, this.f17629.getText().toString().replace(AbstractC3056.m6668(-3540498219343826611L), AbstractC3056.m6668(-3540498958078201523L)));
            dialogC6296.dismiss();
        } else {
            this.f17626.setText(AbstractC3056.m6668(-3540471070855548595L));
            String strM6668 = AbstractC3056.m6668(-3540493031023333043L);
            Button button = this.f17625;
            button.setText(strM6668);
            button.setOnClickListener(new ViewOnClickListenerC3182(dialogC6296, 17));
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
