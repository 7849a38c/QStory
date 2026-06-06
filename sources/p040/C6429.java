package p040;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import java.io.File;
import p010.AbstractC6151;
import p027.DialogC6296;

/* JADX INFO: renamed from: 飘花落叶言世哲苏兰楪子.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6429 implements TextWatcher {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ File f17622;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ DialogC6296 f17623;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ EditText f17624;

    public C6429(EditText editText, File file, DialogC6296 dialogC6296) {
        this.f17624 = editText;
        this.f17622 = file;
        this.f17623 = dialogC6296;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (!editable.toString().contains(AbstractC3056.m6668(-3540498219343826611L)) || editable.toString().equals(AbstractC3056.m6668(-3540498958078201523L))) {
            return;
        }
        EditText editText = this.f17624;
        String strReplace = editText.getText().toString().replace(AbstractC3056.m6668(-3540498219343826611L), AbstractC3056.m6668(-3540498958078201523L));
        StringBuilder sb = new StringBuilder();
        File file = this.f17622;
        sb.append(file.getParentFile());
        sb.append(AbstractC3056.m6668(-3540499374690029235L));
        sb.append(strReplace);
        boolean zExists = new File(sb.toString()).exists();
        DialogC6296 dialogC6296 = this.f17623;
        if (zExists) {
            dialogC6296.dismiss();
            AbstractC3065.m6851(file.getAbsolutePath(), strReplace);
            return;
        }
        if (file.renameTo(new File(file.getParentFile() + AbstractC3056.m6668(-3540499374690029235L) + strReplace))) {
            dialogC6296.dismiss();
        } else {
            editText.setText(strReplace);
            AbstractC6151.m11561(AbstractC3056.m6668(-3540492391073205939L));
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
