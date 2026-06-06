package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.C5175;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.selects.InterfaceC5367;
import p052.InterfaceC6547;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
final /* synthetic */ class JobSupport$onAwaitInternal$1 extends FunctionReferenceImpl implements InterfaceC6547 {
    public static final JobSupport$onAwaitInternal$1 INSTANCE = new JobSupport$onAwaitInternal$1();

    public JobSupport$onAwaitInternal$1() {
        super(3, C5459.class, "onAwaitInternalRegFunc", "onAwaitInternalRegFunc(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
    }

    public final void invoke(C5459 c5459, InterfaceC5367 interfaceC5367, Object obj) {
        Object objM10578;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C5459.f15112;
        do {
            objM10578 = c5459.m10578();
            if (!(objM10578 instanceof InterfaceC5469)) {
                if (!(objM10578 instanceof C5429)) {
                    objM10578 = AbstractC5398.m10476(objM10578);
                }
                interfaceC5367.mo10407(objM10578);
                return;
            }
        } while (c5459.m10571(objM10578) < 0);
        interfaceC5367.mo10409(AbstractC5398.m10493(c5459, new C5464(c5459, interfaceC5367)));
    }

    @Override // p052.InterfaceC6547
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((C5459) obj, (InterfaceC5367) obj2, obj3);
        return C5175.f14739;
    }
}
