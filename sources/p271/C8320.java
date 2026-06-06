package p271;

import com.google.gson.AbstractC3250;
import com.google.gson.C3252;
import com.google.gson.InterfaceC3248;
import com.google.gson.internal.AbstractC3220;
import java.util.concurrent.ConcurrentHashMap;
import p035.C6335;
import p232.C8060;
import p260.C8242;
import p267.InterfaceC8262;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8320 implements InterfaceC3248 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final C8319 f22955;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final ConcurrentHashMap f22956 = new ConcurrentHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C8060 f22957;

    static {
        int i = 0;
        f22955 = new C8319(i);
        new C8319(i);
    }

    public C8320(C8060 c8060) {
        this.f22957 = c8060;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final AbstractC3250 m13832(C8060 c8060, C3252 c3252, C8242 c8242, InterfaceC8262 interfaceC8262, boolean z) {
        AbstractC3250 abstractC3250Mo7334;
        Object objMo4472 = c8060.m13508(new C8242(interfaceC8262.value()), true).mo4472();
        boolean zNullSafe = interfaceC8262.nullSafe();
        if (objMo4472 instanceof AbstractC3250) {
            abstractC3250Mo7334 = (AbstractC3250) objMo4472;
        } else {
            if (!(objMo4472 instanceof InterfaceC3248)) {
                C6335.m11890("Invalid attempt to bind an instance of ", objMo4472.getClass().getName(), " as a @JsonAdapter for ", AbstractC3220.m7329(c8242.f22813), ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
                return null;
            }
            InterfaceC3248 interfaceC3248 = (InterfaceC3248) objMo4472;
            if (z) {
                InterfaceC3248 interfaceC32482 = (InterfaceC3248) this.f22956.putIfAbsent(c8242.f22814, interfaceC3248);
                if (interfaceC32482 != null) {
                    interfaceC3248 = interfaceC32482;
                }
            }
            abstractC3250Mo7334 = interfaceC3248.mo7334(c3252, c8242);
        }
        return (abstractC3250Mo7334 == null || !zNullSafe) ? abstractC3250Mo7334 : abstractC3250Mo7334.m7346();
    }

    @Override // com.google.gson.InterfaceC3248
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final AbstractC3250 mo7334(C3252 c3252, C8242 c8242) {
        InterfaceC8262 interfaceC8262 = (InterfaceC8262) c8242.f22814.getAnnotation(InterfaceC8262.class);
        if (interfaceC8262 == null) {
            return null;
        }
        return m13832(this.f22957, c3252, c8242, interfaceC8262, true);
    }
}
