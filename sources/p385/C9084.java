package p385;

import android.view.View;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.TextView;
import kotlin.C5175;
import kotlin.jvm.internal.AbstractC4394;
import p052.InterfaceC6550;
import top.suzhelan.plugin.sdk.online.widget.CustomRecycleView;

/* JADX INFO: renamed from: 飘花落叶言苏楪兰世哲子.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9084 implements InterfaceC6550 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ ProgressBar f25369;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ CustomRecycleView f25370;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final /* synthetic */ PopupWindow f25371;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ View f25372;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ String f25373;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ C9089 f25374;

    public /* synthetic */ C9084(C9089 c9089, View view, String str, CustomRecycleView customRecycleView, ProgressBar progressBar, PopupWindow popupWindow) {
        this.f25374 = c9089;
        this.f25372 = view;
        this.f25373 = str;
        this.f25370 = customRecycleView;
        this.f25369 = progressBar;
        this.f25371 = popupWindow;
    }

    @Override // p052.InterfaceC6550
    public final Object invoke(Object obj, Object obj2) {
        String str = (String) obj;
        str.getClass();
        ((TextView) obj2).getClass();
        C9089 c9089 = this.f25374;
        if (!AbstractC4394.m8917(c9089.f25398, str)) {
            c9089.f25398 = str;
            c9089.m14596((TextView) this.f25372);
            c9089.m14597(this.f25373, this.f25370, this.f25369);
        }
        this.f25371.dismiss();
        return C5175.f14739;
    }
}
