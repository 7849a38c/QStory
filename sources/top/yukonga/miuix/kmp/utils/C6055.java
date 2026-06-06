package top.yukonga.miuix.kmp.utils;

import androidx.compose.ui.input.pointer.InterfaceC1635;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import kotlin.C5175;
import kotlin.coroutines.InterfaceC4356;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.AbstractC5398;

/* JADX INFO: renamed from: top.yukonga.miuix.kmp.utils.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6055 implements PointerInputEventHandler {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ AbstractC6054 f16572;

    public C6055(AbstractC6054 abstractC6054) {
        this.f16572 = abstractC6054;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(InterfaceC1635 interfaceC1635, InterfaceC4356 interfaceC4356) throws Throwable {
        AbstractC6054 abstractC6054 = this.f16572;
        Object objM10503 = AbstractC5398.m10503(new AbstractPressableNode$clickPointerInput$2(interfaceC1635, abstractC6054, new AbstractPressableNode$clickPointerInput$onPress$1(abstractC6054, null), null), interfaceC4356);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        C5175 c5175 = C5175.f14739;
        if (objM10503 != coroutineSingletons) {
            objM10503 = c5175;
        }
        return objM10503 == coroutineSingletons ? objM10503 : c5175;
    }
}
