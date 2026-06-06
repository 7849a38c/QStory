package top.suzhelan.qstory.ui.activity;

import com.bumptech.glide.AbstractC3056;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.C5266;
import p007.C6132;
import p052.InterfaceC6542;
import p354.C8885;
import p354.C8891;

/* JADX INFO: compiled from: r8-map-id-cb39a6809a634dd4ad3d163e22b2e3b526599fa3253f8854b17de2b335a1a776 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 50)
final /* synthetic */ class SettingActivityKt$SettingRoute$1$2$2$1 extends FunctionReferenceImpl implements InterfaceC6542 {
    public SettingActivityKt$SettingRoute$1$2$2$1(Object obj) {
        super(0, obj, C8891.class, AbstractC3056.m6668(-3937287998836835751L), AbstractC3056.m6668(-3937287964477097383L), 0);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m11275invoke() {
        Object value;
        String strM6668;
        C5266 c5266 = ((C8891) this.receiver).f25055;
        do {
            value = c5266.getValue();
            strM6668 = AbstractC3056.m6668(-3937561979095614887L);
            C6132.f16715.getClass();
        } while (!c5266.m10308(value, C8885.m14524((C8885) value, null, 0, 0, false, null, strM6668, C6132.m11528(), EmptyList.INSTANCE, 47)));
    }

    @Override // p052.InterfaceC6542
    public /* bridge */ /* synthetic */ Object invoke() {
        m11275invoke();
        return C5175.f14739;
    }
}
