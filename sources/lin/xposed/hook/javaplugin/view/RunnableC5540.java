package lin.xposed.hook.javaplugin.view;

import android.os.Message;
import p031.DialogC6308;

/* JADX INFO: renamed from: lin.xposed.hook.javaplugin.view.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC5540 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ DialogC6308 f15293;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f15294;

    public /* synthetic */ RunnableC5540(DialogC6308 dialogC6308, int i) {
        this.f15294 = i;
        this.f15293 = dialogC6308;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f15294;
        DialogC6308 dialogC6308 = this.f15293;
        switch (i) {
            case 0:
                DownloadPluginItemView.lambda$setDownloadClick$1(dialogC6308);
                return;
        }
        while (!dialogC6308.f17396) {
            Message message = new Message();
            message.obj = Long.valueOf(System.currentTimeMillis());
            dialogC6308.f17399.sendMessage(message);
            try {
                Thread.sleep(20L);
            } catch (InterruptedException unused) {
            }
        }
    }
}
