package kotlinx.serialization.json.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import p052.InterfaceC6550;
import p091.InterfaceC7187;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class JsonElementMarker$origin$1 extends FunctionReferenceImpl implements InterfaceC6550 {
    public JsonElementMarker$origin$1(Object obj) {
        super(2, obj, C5509.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
    }

    public final Boolean invoke(InterfaceC7187 interfaceC7187, int i) {
        interfaceC7187.getClass();
        C5509 c5509 = (C5509) this.receiver;
        c5509.getClass();
        boolean z = !interfaceC7187.mo12359(i) && interfaceC7187.mo12357(i).mo12384();
        c5509.f15235 = z;
        return Boolean.valueOf(z);
    }

    @Override // p052.InterfaceC6550
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((InterfaceC7187) obj, ((Number) obj2).intValue());
    }
}
