package p343;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.AbstractC2484;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.DialogX$THEME;
import io.ktor.server.http.content.C4123;
import kotlin.jvm.internal.AbstractC4394;
import p053.AbstractC6557;
import p087.C7064;
import p193.C7823;
import p217.AbstractC7964;
import p257.C8236;
import p315.C8668;
import p319.C8681;
import p323.C8730;
import p341.C8812;
import top.suzhelan.qstory.hook.item.C5880;
import top.suzhelan.qstory.hook.item.chat.ViewOnClickListenerC5830;
import top.suzhelan.sticker.sdk.entity.OnlineStickerInfo;
import top.suzhelan.sticker.sdk.presenter.C5976;
import top.suzhelan.sticker.sdk.widget.CustomRecycleView;

/* JADX INFO: renamed from: 飘花落叶言苏哲世楪子兰.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8821 extends AbstractC7964 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public String f24813;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public String f24814;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C5976 f24815;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final Activity f24816;

    public C8821(C5976 c5976, Activity activity) {
        c5976.getClass();
        this.f24815 = c5976;
        this.f24816 = activity;
        this.f24813 = "latest";
        this.f24814 = "";
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final void m14468(OnlineStickerInfo onlineStickerInfo) {
        Activity activity = this.f24816;
        activity.getClass();
        onlineStickerInfo.getClass();
        C5976 c5976 = this.f24815;
        c5976.getClass();
        C7823 c7823 = new C7823();
        c7823.f21369 = activity;
        c7823.f21367 = onlineStickerInfo;
        c7823.f21368 = c5976;
        C8236 c8236M13741 = C8236.m13741();
        c8236M13741.f11577 = DialogX$THEME.AUTO;
        c8236M13741.f22760 = onlineStickerInfo.getTitle();
        c8236M13741.m13744();
        c8236M13741.f22763 = new C8681(c7823);
        c8236M13741.m13744();
        c8236M13741.m13742();
    }

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final void m14469(String str, CustomRecycleView customRecycleView, ProgressBar progressBar) {
        progressBar.setVisibility(0);
        C5976 c5976 = this.f24815;
        C8812 c8812 = new C8812(c5976);
        c8812.f24799 = new C8824(this, 2);
        c8812.f24797 = new C8824(this, 3);
        customRecycleView.setAdapter(c8812);
        while (customRecycleView.getItemDecorationCount() > 0) {
            customRecycleView.m4724();
        }
        customRecycleView.m4721(new C8730(customRecycleView.getResources().getDimensionPixelSize(R.dimen.sticker_grid_spacing), 2));
        c5976.m11303(str, this.f24813, this.f24814, new C7064(c8812, 6, progressBar));
    }

    @Override // p217.AbstractC7964
    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世 */
    public final AbstractC2484 mo13415(Context context, ViewGroup viewGroup, int i) {
        View viewInflate = AbstractC6557.m12029(context).inflate(R.layout.item_sticker_pager, viewGroup, false);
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
        c8668.m14339(R.id.tv_page_title, str);
        CustomRecycleView customRecycleView = (CustomRecycleView) c8668.m14340(R.id.rv_sticker_list);
        ProgressBar progressBar = (ProgressBar) c8668.m14340(R.id.pb_loading);
        TextView textView = (TextView) c8668.m14340(R.id.tv_sort);
        ((EditText) c8668.m14340(R.id.et_search)).addTextChangedListener(new C8822(this, str, customRecycleView, progressBar, 0));
        String str2 = this.f24813;
        String str3 = "最新发布";
        if (!AbstractC4394.m8917(str2, "latest") && AbstractC4394.m8917(str2, "popular")) {
            str3 = "最多下载";
        }
        textView.setText(str3);
        textView.setOnClickListener(new ViewOnClickListenerC5830(this, textView, str, customRecycleView, progressBar, 1));
        C5976 c5976 = this.f24815;
        C8812 c8812 = new C8812(c5976);
        c8812.f24799 = new C8824(this, 0);
        c8812.f24797 = new C8824(this, 1);
        customRecycleView.setAdapter(c8812);
        customRecycleView.setLayoutManager(new StaggeredGridLayoutManager(2));
        while (customRecycleView.getItemDecorationCount() > 0) {
            customRecycleView.m4724();
        }
        customRecycleView.m4721(new C8730(customRecycleView.getResources().getDimensionPixelSize(R.dimen.sticker_grid_spacing), 2));
        c5976.m11303(str, this.f24813, this.f24814, new C4123(c8812, c8668, str, progressBar));
    }
}
