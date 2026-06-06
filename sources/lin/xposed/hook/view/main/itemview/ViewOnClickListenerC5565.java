package lin.xposed.hook.view.main.itemview;

import android.view.View;
import lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo;

/* JADX INFO: renamed from: lin.xposed.hook.view.main.itemview.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC5565 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ OtherViewItemInfo f15342;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f15343;

    public /* synthetic */ ViewOnClickListenerC5565(OtherViewItemInfo otherViewItemInfo, int i) {
        this.f15343 = i;
        this.f15342 = otherViewItemInfo;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f15343;
        OtherViewItemInfo otherViewItemInfo = this.f15342;
        switch (i) {
            case 0:
                ((AddQQGroup) otherViewItemInfo).lambda$getOnClick$0(view);
                break;
            case 1:
                CheckCommonGroup.getOnClick$lambda$0((CheckCommonGroup) otherViewItemInfo, view);
                break;
            case 2:
                JumpDataCard.getOnClick$lambda$0((JumpDataCard) otherViewItemInfo, view);
                break;
            default:
                ((Update) otherViewItemInfo).lambda$getOnClick$4(view);
                break;
        }
    }
}
