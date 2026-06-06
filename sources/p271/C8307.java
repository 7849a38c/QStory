package p271;

import com.google.gson.JsonIOException;
import com.google.gson.internal.InterfaceC3237;
import java.lang.reflect.Field;
import p259.C8241;
import p269.AbstractC8264;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8307 extends AbstractC8310 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC3237 f22925;

    public C8307(InterfaceC3237 interfaceC3237, C8308 c8308) {
        super(c8308);
        this.f22925 = interfaceC3237;
    }

    @Override // p271.AbstractC8310
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo13823(Object obj, C8241 c8241, C8309 c8309) throws IllegalAccessException {
        Field field = c8309.f22933;
        Object objMo7336 = c8309.f22936.mo7336(c8241);
        if (objMo7336 == null && c8309.f22935) {
            return;
        }
        if (c8309.f22931) {
            C8291.m13820(obj, field);
        } else if (c8309.f22937) {
            throw new JsonIOException("Cannot set value of 'static final' ".concat(AbstractC8264.m13814(field, false)));
        }
        field.set(obj, objMo7336);
    }

    @Override // p271.AbstractC8310
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final Object mo13825() {
        return this.f22925.mo4472();
    }

    @Override // p271.AbstractC8310
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final Object mo13824(Object obj) {
        return obj;
    }
}
