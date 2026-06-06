package p008;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.ViewOnClickListenerC0086;
import androidx.fragment.app.AbstractComponentCallbacksC2338;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import java.util.ArrayList;
import java.util.Iterator;
import lin.xposed.hook.view.main.MainSettingActivity;
import lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo;
import lin.xposed.hook.view.main.itemview.info.ItemUiInfoGroupWrapper;
import lin.xposed.hook.view.main.itemview.info.ItemUiInfoManager;
import p007.C6128;
import p007.C6145;
import p010.AbstractC6154;
import p217.AbstractC7964;

/* JADX INFO: renamed from: 飘花落叶言世兰子哲苏楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6147 extends AbstractComponentCallbacksC2338 {

    /* JADX INFO: renamed from: 飘花落叶言子苏哲世兰楪, reason: contains not printable characters */
    public static ArrayList f16765;

    /* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰, reason: contains not printable characters */
    public static C6147 f16766;

    /* JADX INFO: renamed from: 飘花落叶言子苏哲楪兰世, reason: contains not printable characters */
    public RecyclerView f16767;

    @Override // androidx.fragment.app.AbstractComponentCallbacksC2338
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏 */
    public final void mo4444(Bundle bundle) {
        super.mo4444(bundle);
        f16766 = this;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC2338
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世 */
    public final View mo4445(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.item_list_layout, viewGroup, false);
        this.f16767 = (RecyclerView) viewInflate.findViewById(R.id.item_list_view);
        C6145 c6145 = new C6145();
        if (f16765 == null) {
            f16765 = new ArrayList();
            for (Object obj : ItemUiInfoManager.rootContainer) {
                if (obj instanceof ItemUiInfoGroupWrapper) {
                    ItemUiInfoGroupWrapper itemUiInfoGroupWrapper = (ItemUiInfoGroupWrapper) obj;
                    f16765.add(itemUiInfoGroupWrapper);
                    f16765.addAll(itemUiInfoGroupWrapper.getDirectoryUIInfoList());
                } else {
                    f16765.add(obj);
                }
            }
            Iterator<Class<? extends OtherViewItemInfo>> it = OtherViewItemInfo.OTHER_VIEW_ITEM_INFO_LIST.iterator();
            while (it.hasNext()) {
                try {
                    f16765.add(it.next().getConstructor(Context.class).newInstance(m4433()));
                } catch (Exception e) {
                    AbstractC6154.m11575(e);
                }
            }
        }
        ArrayList arrayList = f16765;
        AbstractC3056.m6668(-3540421790400794291L);
        arrayList.getClass();
        AbstractC7964.m13418(c6145, arrayList);
        ArrayList arrayList2 = C6145.f16764;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        this.f16767.setAdapter(c6145);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.m4673(1);
        this.f16767.setLayoutManager(linearLayoutManager);
        this.f16767.m4721(new C6128());
        ((MainSettingActivity) m4433()).leftIcon.setOnClickListener(new ViewOnClickListenerC0086(this, 3));
        return viewInflate;
    }
}
