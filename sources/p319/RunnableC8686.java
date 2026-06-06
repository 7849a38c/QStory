package p319;

import androidx.recyclerview.widget.AbstractC2519;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bumptech.glide.AbstractC3056;
import java.util.Iterator;
import java.util.List;
import p253.AbstractC8186;
import p323.AbstractC8725;
import p323.C8726;
import p324.C8735;
import top.suzhelan.qstory.ui.views.CustomRecycleView;
import top.suzhelan.qstory.ui.views.DialogXRecycleView;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC8686 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8700 f24494;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f24495;

    public /* synthetic */ RunnableC8686(C8700 c8700, int i) {
        this.f24495 = i;
        this.f24494 = c8700;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayoutManager linearLayoutManager;
        int i = this.f24495;
        int i2 = 0;
        C8700 c8700 = this.f24494;
        switch (i) {
            case 0:
                DialogXRecycleView dialogXRecycleView = c8700.f24540;
                AbstractC2519 layoutManager = dialogXRecycleView != null ? dialogXRecycleView.getLayoutManager() : null;
                linearLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.m4674(0, 0);
                    return;
                }
                return;
            case 1:
                DialogXRecycleView dialogXRecycleView2 = c8700.f24540;
                if (dialogXRecycleView2 != null) {
                    dialogXRecycleView2.m4736(0);
                    return;
                }
                return;
            case 2:
                int size = c8700.f24542.f22043.size();
                C8735 c8735 = C8735.f24637;
                String strM6668 = AbstractC3056.m6668(-3540562819946925747L);
                String strM66682 = AbstractC3056.m6668(-3540563043285225139L);
                c8735.getClass();
                int i3 = Integer.parseInt(C8735.m14406(strM6668, strM66682));
                if (size <= 8 || i3 < 0 || i3 >= size) {
                    return;
                }
                int i4 = Integer.parseInt(C8735.m14406(AbstractC3056.m6668(-3540562742637514419L), AbstractC3056.m6668(-3540499731172314803L)));
                DialogXRecycleView dialogXRecycleView3 = c8700.f24540;
                AbstractC2519 layoutManager2 = dialogXRecycleView3 != null ? dialogXRecycleView3.getLayoutManager() : null;
                linearLayoutManager = layoutManager2 instanceof GridLayoutManager ? (GridLayoutManager) layoutManager2 : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.m4674(i3, i4);
                    return;
                }
                return;
            default:
                List list = c8700.f24541.f22043;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if ((((AbstractC8725) it.next()) instanceof C8726) && (i2 = i2 + 1) < 0) {
                            AbstractC8186.m13662();
                            throw null;
                        }
                    }
                }
                C8735 c87352 = C8735.f24637;
                String strM66683 = AbstractC3056.m6668(-3540563206493982387L);
                String strM66684 = AbstractC3056.m6668(-3540563043285225139L);
                c87352.getClass();
                int i5 = Integer.parseInt(C8735.m14406(strM66683, strM66684));
                if (i2 <= 4 || i5 < 0 || i5 >= c8700.f24541.f22043.size()) {
                    return;
                }
                int i6 = Integer.parseInt(C8735.m14406(AbstractC3056.m6668(-3540563112004701875L), AbstractC3056.m6668(-3540499731172314803L)));
                CustomRecycleView customRecycleView = c8700.f24539;
                AbstractC2519 layoutManager3 = customRecycleView != null ? customRecycleView.getLayoutManager() : null;
                linearLayoutManager = layoutManager3 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager3 : null;
                if (linearLayoutManager != null) {
                    linearLayoutManager.m4674(i5, i6);
                    return;
                }
                return;
        }
    }
}
