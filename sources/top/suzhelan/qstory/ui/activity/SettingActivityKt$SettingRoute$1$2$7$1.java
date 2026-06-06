package top.suzhelan.qstory.ui.activity;

import com.bumptech.glide.AbstractC3056;
import io.ktor.util.C4210;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.C5266;
import lin.xposed.hook.view.main.itemview.info.DirectoryUiInfo;
import p007.C6129;
import p007.C6140;
import p052.InterfaceC6554;
import p354.AbstractC8888;
import p354.C8881;
import p354.C8887;
import top.suzhelan.qstory.ui.viewmodel.SettingPageTransitionDirection;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 50)
final /* synthetic */ class SettingActivityKt$SettingRoute$1$2$7$1 extends FunctionReferenceImpl implements InterfaceC6554 {
    public SettingActivityKt$SettingRoute$1$2$7$1(Object obj) {
        super(1, obj, C8887.class, AbstractC3056.m6668(-3540788511888395955L), AbstractC3056.m6668(-3540788413104148147L), 0);
    }

    public final void invoke(C6140 c6140) {
        Object value;
        C8881 c8881M14520;
        AbstractC3056.m6668(-3540416735224286899L);
        c6140.getClass();
        C8887 c8887 = (C8887) this.receiver;
        c8887.getClass();
        AbstractC3056.m6668(-3540486378118991539L);
        C6129 c6129 = C6129.f16714;
        String str = c6140.f16742;
        c6129.getClass();
        C6129.m11527(str);
        C5266 c5266 = c8887.f25052;
        do {
            value = c5266.getValue();
            C8881 c8881 = (C8881) value;
            int i = AbstractC8888.f25053[c6140.f16738.ordinal()];
            if (i == 1 || i == 2) {
                Object obj = c6140.f16737;
                DirectoryUiInfo directoryUiInfo = obj instanceof DirectoryUiInfo ? (DirectoryUiInfo) obj : null;
                if (directoryUiInfo == null) {
                    String strM6668 = AbstractC3056.m6668(-3540498958078201523L);
                    C6129.f16714.getClass();
                    c8881M14520 = C8881.m14520(c8881, null, 0, 0, false, null, strM6668, C6129.m11528(), EmptyList.INSTANCE, 47);
                } else {
                    int i2 = c6140.f16739;
                    DirectoryUiInfo directoryUiInfo2 = c8881.f25038;
                    SettingPageTransitionDirection settingPageTransitionDirection = AbstractC4394.m8917(directoryUiInfo2 != null ? directoryUiInfo2.getItemName() : null, directoryUiInfo.getItemName()) ? c8881.f25034 : SettingPageTransitionDirection.Forward;
                    String strM66682 = AbstractC3056.m6668(-3540498958078201523L);
                    C6129.f16714.getClass();
                    c8881M14520 = C8881.m14520(c8881, directoryUiInfo, i2, 0, false, settingPageTransitionDirection, strM66682, C6129.m11528(), EmptyList.INSTANCE, 9);
                }
            } else {
                if (i != 3) {
                    C4210.m8621();
                    return;
                }
                int i3 = c6140.f16739;
                SettingPageTransitionDirection settingPageTransitionDirection2 = SettingPageTransitionDirection.Backward;
                String strM66683 = AbstractC3056.m6668(-3540498958078201523L);
                C6129.f16714.getClass();
                c8881M14520 = C8881.m14520(c8881, null, i3, 0, false, settingPageTransitionDirection2, strM66683, C6129.m11528(), EmptyList.INSTANCE, 9);
            }
        } while (!c5266.m10308(value, c8881M14520));
    }

    @Override // p052.InterfaceC6554
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C6140) obj);
        return C5175.f14739;
    }
}
