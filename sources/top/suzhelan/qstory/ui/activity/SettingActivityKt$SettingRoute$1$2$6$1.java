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
import p391.C9111;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 50)
final /* synthetic */ class SettingActivityKt$SettingRoute$1$2$6$1 extends FunctionReferenceImpl implements InterfaceC6539 {
    public SettingActivityKt$SettingRoute$1$2$6$1(Object obj) {
        super(0, obj, C8887.class, AbstractC3056.m6668(-3540788172585979571L), AbstractC3056.m6668(-3540788090981600947L), 0);
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m11276invoke() {
        Object value;
        C8887 c8887 = (C8887) this.receiver;
        c8887.getClass();
        C6129.f16714.getClass();
        C9111 c9111 = C6129.f16713;
        String strM6668 = AbstractC3056.m6668(-3540423396718562995L);
        c9111.getClass();
        c9111.f25480.remove(strM6668);
        C5266 c5266 = c8887.f25052;
        do {
            value = c5266.getValue();
        } while (!c5266.m10308(value, C8881.m14520((C8881) value, null, 0, 0, false, null, null, EmptyList.INSTANCE, null, 383)));
    }

    @Override // p052.InterfaceC6539
    public /* bridge */ /* synthetic */ Object invoke() {
        m11276invoke();
        return C5175.f14739;
    }
}
