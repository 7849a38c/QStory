package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.jvm.internal.impl.types.AbstractC4913;
import p052.InterfaceC6554;
import p097.InterfaceC7216;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class KotlinTypePreparator$prepareType$1 extends FunctionReferenceImpl implements InterfaceC6554 {
    public KotlinTypePreparator$prepareType$1(Object obj) {
        super(1, obj, C4849.class, "prepareType", "prepareType(Lorg/jetbrains/kotlin/types/model/KotlinTypeMarker;)Lorg/jetbrains/kotlin/types/UnwrappedType;", 0);
    }

    @Override // p052.InterfaceC6554
    public final AbstractC4913 invoke(InterfaceC7216 interfaceC7216) {
        interfaceC7216.getClass();
        return ((C4849) this.receiver).mo9599(interfaceC7216);
    }
}
