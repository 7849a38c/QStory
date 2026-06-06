package p257;

import androidx.recyclerview.widget.C2492;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC8211 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8208 f22666;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22667;

    public /* synthetic */ RunnableC8211(C8208 c8208, int i) {
        this.f22667 = i;
        this.f22666 = c8208;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f22667;
        C8208 c8208 = this.f22666;
        switch (i) {
            case 0:
                C2492 c2492 = c8208.f22653;
                if (c2492 != null) {
                    c2492.m4926();
                }
                break;
            default:
                C2492 c24922 = c8208.f22653;
                if (c24922 != null) {
                    c24922.m4923(null);
                    break;
                }
                break;
        }
    }
}
