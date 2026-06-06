package p008;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.AbstractComponentCallbacksC2338;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import java.util.ArrayList;
import lin.xposed.hook.view.main.MainSettingActivity;
import lin.xposed.hook.view.main.itemview.info.DirectoryUiInfo;
import lin.xposed.hook.view.main.itemview.info.ItemUiInfoGroupWrapper;
import p007.C6128;
import p007.C6145;
import p217.AbstractC7964;

/* JADX INFO: renamed from: 飘花落叶言世兰子哲苏楪.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6148 extends AbstractComponentCallbacksC2338 {

    /* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰, reason: contains not printable characters */
    public static DirectoryUiInfo f16768;

    /* JADX INFO: renamed from: 飘花落叶言子苏哲楪兰世, reason: contains not printable characters */
    public ArrayList f16769;

    public C6148(DirectoryUiInfo directoryUiInfo) {
        f16768 = directoryUiInfo;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC2338
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲 */
    public final void mo4437() {
        ((MainSettingActivity) m4426()).setTitleCenterText(m4448(R.string.app_name));
        this.f6878 = true;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC2338
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世 */
    public final View mo4445(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.item_list_layout, viewGroup, false);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.item_list_view);
        C6145 c6145 = new C6145();
        Bundle bundle2 = this.f6904;
        if (bundle2 != null && bundle2.containsKey(AbstractC3056.m6668(-3540444858670141107L))) {
            if (this.f16769 == null) {
                this.f16769 = new ArrayList();
                for (ItemUiInfoGroupWrapper itemUiInfoGroupWrapper : f16768.groupWrapperList) {
                    this.f16769.add(itemUiInfoGroupWrapper);
                    this.f16769.addAll(itemUiInfoGroupWrapper.getDirectoryUIInfoList());
                }
                this.f16769.addAll(f16768.uiInfoList);
            }
            ArrayList arrayList = this.f16769;
            AbstractC3056.m6668(-3540421790400794291L);
            arrayList.getClass();
            AbstractC7964.m13418(c6145, arrayList);
            ArrayList arrayList2 = C6145.f16764;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
        }
        recyclerView.setAdapter(c6145);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(1);
        linearLayoutManager.m4673(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.m4721(new C6128());
        ((MainSettingActivity) m4433()).leftIcon.setOnClickListener(new ViewOnClickListenerC3182(this, 11));
        return viewInflate;
    }

    public C6148() {
    }
}
