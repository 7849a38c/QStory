package p385;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.compose.foundation.lazy.C0756;
import androidx.compose.foundation.text.C1011;
import androidx.compose.material.ripple.RunnableC1107;
import androidx.recyclerview.widget.AbstractC2484;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.davemorrissey.labs.subscaleview.R;
import java.util.LinkedHashSet;
import p053.AbstractC6557;
import p217.AbstractC7964;
import p253.AbstractC8186;
import p315.C8668;
import p323.C8730;
import p343.C8822;
import p386.C9091;
import top.suzhelan.plugin.sdk.online.manager.AbstractC5803;
import top.suzhelan.plugin.sdk.online.presenter.C5804;
import top.suzhelan.plugin.sdk.online.widget.CustomRecycleView;
import top.suzhelan.qstory.hook.item.C5880;
import top.suzhelan.qstory.hook.item.chat.ViewOnClickListenerC5830;

/* JADX INFO: renamed from: 飘花落叶言苏楪兰世哲子.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C9089 extends AbstractC7964 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public String f25396;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C5804 f25397;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public String f25398;

    public C9089(C5804 c5804) {
        c5804.getClass();
        this.f25397 = c5804;
        this.f25398 = "time";
        this.f25396 = "";
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public static final void m14595(TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        for (TextView textView6 : AbstractC8186.m13658(textView, textView2, textView3, textView4)) {
            textView6.setTypeface(textView6.getTypeface(), textView6.equals(textView5) ? 1 : 0);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public final void m14596(TextView textView) {
        String str = this.f25398;
        switch (str.hashCode()) {
            case -938285885:
                if (str.equals("random")) {
                    textView.setText("排序：随机脚本");
                    break;
                }
                break;
            case 3560141:
                if (str.equals("time")) {
                    textView.setText("排序：按时间");
                }
                break;
            case 31392744:
                if (str.equals("download_desc")) {
                    textView.setText("排序：下载量由高到低");
                    break;
                }
                break;
            case 1109388858:
                if (str.equals("download_asc")) {
                    textView.setText("排序：下载量由低到高");
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final void m14597(String str, CustomRecycleView customRecycleView, ProgressBar progressBar) {
        progressBar.setVisibility(0);
        C5804 c5804 = this.f25397;
        C9091 c9091 = new C9091(c5804);
        customRecycleView.setAdapter(c9091);
        while (customRecycleView.getItemDecorationCount() > 0) {
            customRecycleView.m4724();
        }
        customRecycleView.m4721(new C8730(customRecycleView.getResources().getDimensionPixelSize(R.dimen.plugin_grid_spacing), 1));
        c5804.m11159(str, new C0756(c9091, progressBar, this, 10));
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世 */
    public final AbstractC2484 mo13415(Context context, ViewGroup viewGroup, int i) {
        View viewInflate = AbstractC6557.m12029(viewGroup.getContext()).inflate(R.layout.item_online_pager, viewGroup, false);
        viewInflate.getClass();
        return new C8668(viewInflate);
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世 */
    public final void mo13417(AbstractC2484 abstractC2484, int i, Object obj) {
        C8668 c8668 = (C8668) abstractC2484;
        String str = (String) obj;
        if (str == null) {
            C5880.m11233("Check failed.");
            return;
        }
        c8668.m14339(R.id.tv_page_title, "类别:".concat(str));
        CustomRecycleView customRecycleView = (CustomRecycleView) c8668.m14340(R.id.rv_plugin_list);
        ProgressBar progressBar = (ProgressBar) c8668.m14340(R.id.pb_loading);
        TextView textView = (TextView) c8668.m14340(R.id.tv_sort);
        ((EditText) c8668.m14340(R.id.et_search)).addTextChangedListener(new C8822(this, str, customRecycleView, progressBar, 1));
        m14596(textView);
        textView.setOnClickListener(new ViewOnClickListenerC5830(this, textView, str, customRecycleView, progressBar, 2));
        TextView textView2 = (TextView) c8668.m14340(R.id.btn_message);
        TextView textView3 = (TextView) c8668.m14340(R.id.tv_message_badge);
        int i2 = 1;
        textView2.setOnClickListener(new ViewOnClickListenerC9088(this, i2));
        C9090 c9090 = new C9090(textView3);
        LinkedHashSet linkedHashSet = AbstractC5803.f15914;
        synchronized (linkedHashSet) {
            linkedHashSet.add(c9090);
        }
        AbstractC5803.f15913.post(new RunnableC1107(c9090, 10));
        C9091 c9091 = new C9091(this.f25397);
        customRecycleView.setAdapter(c9091);
        customRecycleView.setLayoutManager(new StaggeredGridLayoutManager(1));
        while (customRecycleView.getItemDecorationCount() > 0) {
            customRecycleView.m4724();
        }
        customRecycleView.m4721(new C8730(customRecycleView.getResources().getDimensionPixelSize(R.dimen.plugin_grid_spacing), i2));
        this.f25397.m11159(str, new C1011(c9091, c8668, str, progressBar, this, 2));
    }
}
