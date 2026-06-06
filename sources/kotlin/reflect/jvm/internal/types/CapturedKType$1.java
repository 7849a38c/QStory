package kotlin.reflect.jvm.internal.types;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError;
import p052.InterfaceC6539;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
final /* synthetic */ class CapturedKType$1 extends FunctionReferenceImpl implements InterfaceC6539 {
    public static final CapturedKType$1 INSTANCE = new CapturedKType$1();

    public CapturedKType$1() {
        super(0, AbstractC4921.class, "javaTypeNotSupported", "javaTypeNotSupported()Ljava/lang/Void;", 1);
    }

    @Override // p052.InterfaceC6539
    public final Void invoke() {
        throw new KotlinReflectionInternalError("javaType for captured types is not supported");
    }
}
