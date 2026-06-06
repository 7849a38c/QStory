package p291;

import com.alibaba.fastjson2.AbstractC2896;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.Optional;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子兰哲楪苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8455 extends AbstractC8456 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C8455 f23396 = new C8455(null, null);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Locale f23397;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f23398;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Type f23399;

    public C8455(Type type) {
        this.f23399 = type;
        this.f23398 = null;
        this.f23397 = null;
    }

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲 */
    public final void mo5633(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            abstractC2896.mo5922();
            return;
        }
        Optional optional = (Optional) obj;
        if (!optional.isPresent()) {
            abstractC2896.mo5922();
        } else {
            Object obj3 = optional.get();
            abstractC2896.m6031(obj3.getClass()).mo5633(abstractC2896, obj3, obj2, null, j);
        }
    }

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public final void mo5634(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            abstractC2896.mo5922();
            return;
        }
        Optional optional = (Optional) obj;
        if (!optional.isPresent()) {
            abstractC2896.mo5922();
            return;
        }
        Object obj3 = optional.get();
        Class<?> cls = obj3.getClass();
        String str = this.f23398;
        InterfaceC8528 interfaceC8528M14055 = str != null ? AbstractC8499.m14055(null, null, str, this.f23397, cls) : null;
        if (interfaceC8528M14055 == null) {
            interfaceC8528M14055 = abstractC2896.m6031(cls);
        }
        interfaceC8528M14055.mo5634(abstractC2896, obj3, obj2, this.f23399, 0L);
    }

    public C8455(String str, Locale locale) {
        this.f23398 = str;
        this.f23397 = locale;
    }
}
