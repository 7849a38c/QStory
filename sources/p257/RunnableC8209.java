package p257;

import android.widget.LinearLayout;
import androidx.appcompat.app.RunnableC0062;
import androidx.lifecycle.Lifecycle$State;
import androidx.recyclerview.widget.C2492;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import java.util.ArrayList;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC8209 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C2492 f22663;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22664;

    public /* synthetic */ RunnableC8209(C2492 c2492, int i) {
        this.f22664 = i;
        this.f22663 = c2492;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayout linearLayout;
        int i = this.f22664;
        int i2 = 4;
        C2492 c2492 = this.f22663;
        switch (i) {
            case 0:
                C8208 c8208 = (C8208) c2492.f7462;
                if (c8208.f22658 == null) {
                    c8208.f22658 = new C8213(c2492, i2);
                }
                c8208.f22658.m13724(c8208.f22656);
                c8208.m8059(Lifecycle$State.RESUMED);
                break;
            default:
                C8208 c82082 = (C8208) c2492.f7462;
                if (c82082.f22658 == null) {
                    c82082.f22658 = new C8213(c2492, i2);
                }
                c82082.f22658.m13725(c82082.f22656);
                AbstractC3737.m8042(c2492.m4921(null), new RunnableC0062(this, 24));
                ArrayList arrayList = C8208.f22649;
                if (arrayList != null) {
                    int iIndexOf = arrayList.indexOf(c82082.f22656);
                    for (int i3 = 0; i3 < iIndexOf; i3++) {
                        C8208 c82083 = (C8208) C8208.f22649.get(i3);
                        C2492 c24922 = c82083.f22653;
                        if (c24922 != null && (linearLayout = (LinearLayout) c24922.f7460) != null) {
                            linearLayout.post(new RunnableC8212(c82083, linearLayout, 1));
                        }
                    }
                }
                break;
        }
    }
}
