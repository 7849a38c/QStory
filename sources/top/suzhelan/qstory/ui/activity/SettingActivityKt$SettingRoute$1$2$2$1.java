package top.suzhelan.qstory.ui.activity;

import com.bumptech.glide.AbstractC3056;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.flow.C5266;
import p007.C6129;
import p052.InterfaceC6539;
import p354.C8881;
import p354.C8887;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 50)
final /* synthetic */ class SettingActivityKt$SettingRoute$1$2$2$1 extends FunctionReferenceImpl implements InterfaceC6539 {
    public SettingActivityKt$SettingRoute$1$2$2$1(Object obj) {
        super(0, obj, C8887.class, AbstractC3056.m6668(-3540789525500677811L), AbstractC3056.m6668(-3540789972177276595L), 0);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m11275invoke() {
        Object value;
        String strM6668;
        C5266 c5266 = ((C8887) this.receiver).f25052;
        do {
            value = c5266.getValue();
            strM6668 = AbstractC3056.m6668(-3540498958078201523L);
            C6129.f16714.getClass();
        } while (!c5266.m10308(value, C8881.m14520((C8881) value, null, 0, 0, false, null, strM6668, C6129.m11528(), EmptyList.INSTANCE, 47)));
    }

    @Override // p052.InterfaceC6539
    public /* bridge */ /* synthetic */ Object invoke() {
        m11275invoke();
        return C5175.f14739;
    }
}
