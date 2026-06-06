package p040;

import android.text.Editable;
import android.text.TextWatcher;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;

/* JADX INFO: renamed from: 飘花落叶言世哲苏兰楪子.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C6432 implements TextWatcher {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ String f17634;

    public C6432(String str) {
        this.f17634 = str;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        if (!editable.toString().contains(AbstractC3056.m6668(-3540498219343826611L)) || editable.toString().equals(AbstractC3056.m6668(-3540498958078201523L))) {
            return;
        }
        AbstractC3065.m6853(this.f17634, editable.toString().replace(AbstractC3056.m6668(-3540498219343826611L), AbstractC3056.m6668(-3540498958078201523L)));
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
