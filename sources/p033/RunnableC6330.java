package p033;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.HorizontalScrollView;
import com.davemorrissey.labs.subscaleview.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: 飘花落叶言世哲楪兰子苏.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC6330 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C6323 f17447;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ int f17448;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f17449;

    public /* synthetic */ RunnableC6330(C6323 c6323, int i, int i2) {
        this.f17449 = i2;
        this.f17447 = c6323;
        this.f17448 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f17449;
        int i2 = this.f17448;
        C6323 c6323 = this.f17447;
        switch (i) {
            case 0:
                new Handler(Looper.getMainLooper()).post(new RunnableC6330(c6323, i2, 1));
                break;
            default:
                HorizontalScrollView horizontalScrollView = c6323.f17431;
                ArrayList arrayList = c6323.f17437;
                horizontalScrollView.scrollTo(((View) arrayList.get(i2)).getLeft(), 0);
                ((View) arrayList.get(i2)).setBackground(c6323.getResources().getDrawable(R.drawable.menu_item_base, null));
                break;
        }
    }
}
