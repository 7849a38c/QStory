package top.suzhelan.qstory.ui.activity;

import android.view.View;
import com.bumptech.glide.AbstractC3056;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import lin.xposed.hook.view.main.itemview.info.ItemUiInfo;
import p026.AbstractC6289;
import p026.AbstractC6292;
import p052.InterfaceC6550;
import p354.C8887;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 50)
final /* synthetic */ class SettingActivityKt$SettingRoute$1$2$1$5$4$1 extends FunctionReferenceImpl implements InterfaceC6550 {
    public SettingActivityKt$SettingRoute$1$2$1$5$4$1(Object obj) {
        super(2, obj, C8887.class, AbstractC3056.m6668(-3540786592038014643L), AbstractC3056.m6668(-3540786523318537907L), 0);
    }

    public final void invoke(ItemUiInfo itemUiInfo, View view) {
        View.OnClickListener onClickListenerMo11192;
        AbstractC3056.m6668(-3540416735224286899L);
        itemUiInfo.getClass();
        AbstractC3056.m6668(-3540417254915329715L);
        view.getClass();
        ((C8887) this.receiver).getClass();
        AbstractC3056.m6668(-3540715742257499827L);
        AbstractC3056.m6668(-3540715712192728755L);
        AbstractC6292 abstractC6292 = itemUiInfo.item;
        AbstractC6289 abstractC6289 = abstractC6292 instanceof AbstractC6289 ? (AbstractC6289) abstractC6292 : null;
        if (abstractC6289 == null || (onClickListenerMo11192 = abstractC6289.mo11192()) == null) {
            return;
        }
        onClickListenerMo11192.onClick(view);
    }

    @Override // p052.InterfaceC6550
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((ItemUiInfo) obj, (View) obj2);
        return C5175.f14739;
    }
}
