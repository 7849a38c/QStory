package top.suzhelan.qstory.ui.activity;

import com.bumptech.glide.AbstractC3056;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.C5266;
import lin.xposed.hook.loader.config.AbstractC5554;
import lin.xposed.hook.view.main.itemview.info.ItemUiInfo;
import p026.AbstractC6289;
import p026.AbstractC6292;
import p052.InterfaceC6550;
import p331.C8795;
import p336.AbstractC8801;
import p342.C8817;
import p354.C8881;
import p354.C8887;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 50)
final /* synthetic */ class SettingActivityKt$SettingRoute$1$2$1$5$3$1 extends FunctionReferenceImpl implements InterfaceC6550 {
    public SettingActivityKt$SettingRoute$1$2$1$5$3$1(Object obj) {
        super(2, obj, C8887.class, AbstractC3056.m6668(-3540785896253312691L), AbstractC3056.m6668(-3540786372994682547L), 0);
    }

    public final void invoke(ItemUiInfo itemUiInfo, boolean z) {
        Object value;
        C8881 c8881;
        AbstractC3056.m6668(-3540416735224286899L);
        itemUiInfo.getClass();
        C8887 c8887 = (C8887) this.receiver;
        c8887.getClass();
        AbstractC3056.m6668(-3540715742257499827L);
        AbstractC6292 abstractC6292 = itemUiInfo.item;
        AbstractC6289 abstractC6289 = abstractC6292 instanceof AbstractC6289 ? (AbstractC6289) abstractC6292 : null;
        if (abstractC6289 == null) {
            return;
        }
        C8795 c8795 = new C8795();
        c8795.f24758 = AbstractC3056.m6668(-3540499731172314803L);
        c8795.f24757 = AbstractC3056.m6668(-3540653606965628595L);
        c8795.f24756 = 0;
        c8795.f24755 = AbstractC3056.m6668(-3540653606965628595L);
        C8795 c87952 = (C8795) new C8817().m14462(C8795.class, AbstractC3056.m6668(-3540653632735432371L));
        if (c87952 != null) {
            c8795 = c87952;
        }
        AbstractC8801 abstractC8801 = abstractC6289 instanceof AbstractC8801 ? (AbstractC8801) abstractC6289 : null;
        if (abstractC8801 == null || abstractC8801.mo11257(c8795)) {
            abstractC6289.f17374 = Boolean.valueOf(z);
            AbstractC5554.m10832(abstractC6289);
            if (z) {
                try {
                    abstractC6289.startLoadHook();
                } catch (Exception e) {
                    abstractC6289.getExceptionCollectionToolInstance().m11799(e);
                }
            }
            C5266 c5266 = c8887.f25052;
            do {
                value = c5266.getValue();
                c8881 = (C8881) value;
            } while (!c5266.m10308(value, C8881.m14520(c8881, null, 0, c8881.f25036 + 1, false, null, null, null, null, 503)));
        }
    }

    @Override // p052.InterfaceC6550
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((ItemUiInfo) obj, ((Boolean) obj2).booleanValue());
        return C5175.f14739;
    }
}
