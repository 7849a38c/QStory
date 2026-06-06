package p257;

import android.view.View;
import com.alibaba.fastjson2.C2941;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.util.C3766;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC8215 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8235 f22675;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22676;

    public /* synthetic */ RunnableC8215(C8235 c8235, int i) {
        this.f22676 = i;
        this.f22675 = c8235;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f22676;
        int i2 = 0;
        C8235 c8235 = this.f22675;
        switch (i) {
            case 0:
                DialogXBaseRelativeLayout dialogXBaseRelativeLayout = c8235.f22740;
                if (dialogXBaseRelativeLayout != null) {
                    dialogXBaseRelativeLayout.setVisibility(8);
                }
                AbstractC3737.m8044(c8235.f22744.m8068());
                break;
            case 1:
                C8236 c8236 = c8235.f22744;
                if (c8236.f22774 == null) {
                    c8236.f22774 = new C8213(c8235, i2);
                }
                c8236.f22774.m13724(c8236);
                c8236.f11578.getClass();
                ArrayList arrayList = c8235.f22743;
                if (arrayList != null) {
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        ((View) it.next()).getClass();
                        C2941.m6336();
                        break;
                    }
                }
                break;
            default:
                C8236 c82362 = c8235.f22744;
                C8236 c82363 = c82362.f22765;
                C8235 c82352 = c82362.f22764;
                C3766 c3766 = new C3766();
                c3766.f11723 = false;
                c3766.m8105(c82363, c82352);
                c8235.f22741 = c3766;
                break;
        }
    }
}
