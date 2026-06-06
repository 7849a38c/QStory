package top.suzhelan.qstory.ui.activity;

import com.bumptech.glide.AbstractC3056;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.C5266;
import lin.xposed.hook.view.main.itemview.info.DirectoryUiInfo;
import p052.InterfaceC6554;
import p354.C8881;
import p354.C8887;
import top.suzhelan.qstory.ui.viewmodel.SettingPageTransitionDirection;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 50)
final /* synthetic */ class SettingActivityKt$SettingRoute$1$2$1$5$2$1 extends FunctionReferenceImpl implements InterfaceC6554 {
    public SettingActivityKt$SettingRoute$1$2$1$5$2$1(Object obj) {
        super(1, obj, C8887.class, AbstractC3056.m6668(-3540787932067810995L), AbstractC3056.m6668(-3540787859053366963L), 0);
    }

    public final void invoke(DirectoryUiInfo directoryUiInfo) {
        AbstractC3056.m6668(-3540416735224286899L);
        directoryUiInfo.getClass();
        C8887 c8887 = (C8887) this.receiver;
        c8887.getClass();
        AbstractC3056.m6668(-3540717460244418227L);
        C5266 c5266 = c8887.f25052;
        while (true) {
            Object value = c5266.getValue();
            DirectoryUiInfo directoryUiInfo2 = directoryUiInfo;
            if (c5266.m10308(value, C8881.m14520((C8881) value, directoryUiInfo2, -1, 0, false, SettingPageTransitionDirection.Forward, null, null, null, 473))) {
                return;
            } else {
                directoryUiInfo = directoryUiInfo2;
            }
        }
    }

    @Override // p052.InterfaceC6554
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((DirectoryUiInfo) obj);
        return C5175.f14739;
    }
}
