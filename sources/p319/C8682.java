package p319;

import android.view.View;
import androidx.compose.runtime.internal.C1251;
import androidx.recyclerview.widget.AbstractC2519;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.bumptech.glide.load.engine.C3004;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.AbstractC3746;
import kotlinx.coroutines.AbstractC5398;
import p035.AbstractC6336;
import p257.C8223;
import p257.C8236;
import p324.C8735;
import p385.C9085;
import top.suzhelan.plugin.sdk.online.manager.AbstractC5803;
import top.suzhelan.plugin.sdk.online.presenter.C5804;
import top.suzhelan.plugin.sdk.online.presenter.C5805;
import top.suzhelan.plugin.sdk.online.presenter.C5806;
import top.suzhelan.qstory.ui.views.CustomRecycleView;
import top.suzhelan.qstory.ui.views.DialogXRecycleView;
import top.suzhelan.sticker.sdk.presenter.C5976;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8682 extends AbstractC3746 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ int f24488;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f24489;

    public /* synthetic */ C8682(Object obj, int i) {
        this.f24488 = i;
        this.f24489 = obj;
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3746
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public void mo8079(AbstractC3737 abstractC3737) {
        switch (this.f24488) {
            case 0:
                AbstractC3056.m6668(-3540417199080754867L);
                ((C8236) abstractC3737).getClass();
                ((C8700) this.f24489).getClass();
                break;
            case 4:
                ((C8223) abstractC3737).getClass();
                AbstractC5803.m11156();
                break;
            default:
                super.mo8079(abstractC3737);
                break;
        }
    }

    @Override // com.kongzue.dialogx.interfaces.AbstractC3746
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo8080(AbstractC3737 abstractC3737) {
        int iM4636;
        int iM46362;
        int i = this.f24488;
        Object obj = this.f24489;
        switch (i) {
            case 0:
                AbstractC3056.m6668(-3540417199080754867L);
                ((C8236) abstractC3737).getClass();
                C8700 c8700 = (C8700) obj;
                c8700.getClass();
                DialogXRecycleView dialogXRecycleView = c8700.f24540;
                AbstractC2519 layoutManager = dialogXRecycleView != null ? dialogXRecycleView.getLayoutManager() : null;
                GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
                if (gridLayoutManager != null && (iM46362 = gridLayoutManager.m4636()) >= 0) {
                    View viewM4988 = gridLayoutManager.m4988(0);
                    C8735 c8735 = C8735.f24637;
                    String strM6668 = AbstractC3056.m6668(-3540562819946925747L);
                    String strValueOf = String.valueOf(iM46362);
                    c8735.getClass();
                    C8735.m14408(strM6668, strValueOf);
                    C8735.m14408(AbstractC3056.m6668(-3540562742637514419L), String.valueOf(viewM4988 != null ? viewM4988.getTop() : 0));
                }
                CustomRecycleView customRecycleView = c8700.f24539;
                AbstractC2519 layoutManager2 = customRecycleView != null ? customRecycleView.getLayoutManager() : null;
                LinearLayoutManager linearLayoutManager = layoutManager2 instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager2 : null;
                if (linearLayoutManager != null && (iM4636 = linearLayoutManager.m4636()) >= 0) {
                    View viewM49882 = linearLayoutManager.m4988(0);
                    C8735 c87352 = C8735.f24637;
                    String strM66682 = AbstractC3056.m6668(-3540563206493982387L);
                    String strValueOf2 = String.valueOf(iM4636);
                    c87352.getClass();
                    C8735.m14408(strM66682, strValueOf2);
                    C8735.m14408(AbstractC3056.m6668(-3540563112004701875L), String.valueOf(viewM49882 != null ? viewM49882.getLeft() : 0));
                }
                c8700.f24540 = null;
                c8700.f24539 = null;
                try {
                    ComponentCallbacks2C3057.m6722(AbstractC6336.f17458).m6723();
                } catch (Exception unused) {
                    return;
                }
                break;
            case 1:
                ((C8236) abstractC3737).getClass();
                C5976 c5976 = (C5976) ((C3004) obj).f9536;
                c5976.f16294 = true;
                AbstractC5398.m10505(c5976.f16292, null);
                break;
            case 2:
                ((C8236) abstractC3737).getClass();
                C5806 c5806 = (C5806) ((C1251) obj).f3628;
                c5806.f15926 = true;
                AbstractC5398.m10505(c5806.f15925, null);
                break;
            case 3:
                ((C8223) abstractC3737).getClass();
                C5805 c5805 = ((C9085) obj).f25378;
                c5805.f15922 = true;
                AbstractC5398.m10505(c5805.f15921, null);
                break;
            default:
                ((C8223) abstractC3737).getClass();
                C5804 c5804 = (C5804) ((C3004) obj).f9536;
                c5804.f15919 = true;
                AbstractC5398.m10505(c5804.f15917, null);
                break;
        }
    }
}
