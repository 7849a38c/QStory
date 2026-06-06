package kotlin.reflect.jvm.internal;

import java.lang.reflect.Field;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.AbstractC4430;
import kotlin.reflect.jvm.internal.impl.load.java.AbstractC4610;
import p253.AbstractC8186;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.飘花落叶言子苏哲楪世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5051 extends AbstractC8186 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Field f14582;

    public C5051(Field field) {
        this.f14582 = field;
    }

    @Override // p253.AbstractC8186
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final String mo10004() {
        StringBuilder sb = new StringBuilder();
        Field field = this.f14582;
        String name = field.getName();
        name.getClass();
        sb.append(AbstractC4610.m9240(name));
        sb.append("()");
        Class<?> type = field.getType();
        type.getClass();
        sb.append(AbstractC4430.m8986(type));
        return sb.toString();
    }
}
