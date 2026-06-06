package p031;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.davemorrissey.labs.subscaleview.R;
import p027.DialogC6295;
import p053.AbstractC6557;

/* JADX INFO: renamed from: 飘花落叶言世哲子苏兰楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogC6309 extends DialogC6295 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final ProgressBar f17403;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final TextView f17404;

    public DialogC6309(Activity activity) {
        super(activity, R.style.dialog_backgroundDimEnabled);
        View viewInflate = AbstractC6557.m12029(activity).inflate(R.layout.simple_loading_dialog_layout, (ViewGroup) null, false);
        this.f17404 = (TextView) viewInflate.findViewById(R.id.simple_loading_title_text);
        this.f17403 = (ProgressBar) viewInflate.findViewById(R.id.simple_loading);
        setContentView(viewInflate);
        m11800((int) (((double) m11801()) * 0.82d));
    }
}
