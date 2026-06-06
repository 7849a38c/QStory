package top.suzhelan.qstory.ui.activity;

import android.view.View;
import com.bumptech.glide.AbstractC3056;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import lin.xposed.hook.view.main.itemview.base.OtherViewItemInfo;
import p052.InterfaceC6550;
import p354.C8887;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 50)
final /* synthetic */ class SettingActivityKt$SettingRoute$1$2$1$5$5$1 extends FunctionReferenceImpl implements InterfaceC6550 {
    public SettingActivityKt$SettingRoute$1$2$1$5$5$1(Object obj) {
        super(2, obj, C8887.class, AbstractC3056.m6668(-3540789452486233779L), AbstractC3056.m6668(-3540789396651658931L), 0);
    }

    public final void invoke(OtherViewItemInfo otherViewItemInfo, View view) {
        AbstractC3056.m6668(-3540416735224286899L);
        otherViewItemInfo.getClass();
        AbstractC3056.m6668(-3540417254915329715L);
        view.getClass();
        ((C8887) this.receiver).getClass();
        AbstractC3056.m6668(-3540715664948088499L);
        AbstractC3056.m6668(-3540715712192728755L);
        otherViewItemInfo.getOnClick().onClick(view);
    }

    @Override // p052.InterfaceC6550
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((OtherViewItemInfo) obj, (View) obj2);
        return C5175.f14739;
    }
}
