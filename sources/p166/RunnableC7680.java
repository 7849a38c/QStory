package p166;

import android.os.Handler;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import p167.AbstractC7705;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰世楪.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC7680 extends AbstractC7705 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final WeakReference f20868;

    public RunnableC7680(EditText editText) {
        this.f20868 = new WeakReference(editText);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C7682.m12946((EditText) this.f20868.get(), 1);
    }

    @Override // p167.AbstractC7705
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo12945() {
        Handler handler;
        EditText editText = (EditText) this.f20868.get();
        if (editText == null || (handler = editText.getHandler()) == null) {
            return;
        }
        handler.post(this);
    }
}
