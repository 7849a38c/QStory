package p031;

import android.content.Context;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.HandlerC0103;
import com.davemorrissey.labs.subscaleview.R;
import lin.xposed.hook.javaplugin.view.RunnableC5540;
import p027.DialogC6295;

/* JADX INFO: renamed from: 飘花落叶言世哲子苏兰楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogC6308 extends DialogC6295 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public boolean f17396;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final ProgressBar f17397;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public long f17398;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final HandlerC0103 f17399;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final TextView f17400;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final TextView f17401;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final TextView f17402;

    public DialogC6308(Context context) {
        super(context, R.style.dialog_backgroundDimEnabled);
        this.f17396 = false;
        this.f17399 = new HandlerC0103(this, Looper.getMainLooper());
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.new_simple_loading_dialog_layout, (ViewGroup) null, false);
        this.f17402 = (TextView) viewInflate.findViewById(R.id.new_simple_loading_title_text);
        this.f17401 = (TextView) viewInflate.findViewById(R.id.new_simple_loading_runtime);
        this.f17397 = (ProgressBar) viewInflate.findViewById(R.id.new_simple_loading);
        this.f17400 = (TextView) viewInflate.findViewById(R.id.new_simple_loading_info_text);
        setContentView(viewInflate);
        m11800((int) (((double) m11801()) * 0.8d));
    }

    @Override // p027.DialogC6295, android.app.Dialog
    public final void onStop() {
        super.onStop();
        this.f17396 = true;
    }

    @Override // android.app.Dialog
    public final void show() {
        super.show();
        this.f17398 = System.currentTimeMillis();
        new Thread(new RunnableC5540(this, 1)).start();
    }
}
