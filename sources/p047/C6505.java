package p047;

import java.lang.reflect.Field;
import kotlin.C5175;
import kotlin.collections.AbstractC4346;

/* JADX INFO: renamed from: 飘花落叶言世子兰楪哲苏.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6505 extends AbstractC6500 implements InterfaceC6486 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final Object f17817;

    public C6505(Field field, boolean z, Object obj) {
        super(field, z, false);
        this.f17817 = obj;
    }

    @Override // p047.AbstractC6500, p047.InterfaceC6485
    public final Object call(Object[] objArr) throws IllegalAccessException {
        objArr.getClass();
        mo11956(objArr);
        ((Field) this.f17802).set(this.f17817, AbstractC4346.m8849(objArr));
        return C5175.f14739;
    }
}
