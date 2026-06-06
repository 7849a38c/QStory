package kotlinx.serialization.protobuf.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import p052.InterfaceC6550;
import p091.C7194;
import p091.InterfaceC7187;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class ProtobufDecoder$elementMarker$1 extends FunctionReferenceImpl implements InterfaceC6550 {
    public ProtobufDecoder$elementMarker$1(Object obj) {
        super(2, obj, C5520.class, "readIfAbsent", "readIfAbsent(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Z", 0);
    }

    public final Boolean invoke(InterfaceC7187 interfaceC7187, int i) {
        interfaceC7187.getClass();
        C5520 c5520 = (C5520) this.receiver;
        c5520.getClass();
        boolean z = false;
        if (!interfaceC7187.mo12359(i)) {
            InterfaceC7187 interfaceC7187Mo12357 = interfaceC7187.mo12357(i);
            AbstractC4921 kind = interfaceC7187Mo12357.getKind();
            if (AbstractC4394.m8917(kind, C7194.f19214) || AbstractC4394.m8917(kind, C7194.f19211)) {
                c5520.f15260 = false;
            } else if (interfaceC7187Mo12357.mo12384()) {
                c5520.f15260 = true;
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }

    @Override // p052.InterfaceC6550
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke((InterfaceC7187) obj, ((Number) obj2).intValue());
    }
}
