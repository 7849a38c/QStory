package p047;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import kotlin.collections.AbstractC4346;

/* JADX INFO: renamed from: 飘花落叶言世子兰楪哲苏.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6504 extends AbstractC6490 {
    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC6504(Field field, boolean z) {
        Type genericType = field.getGenericType();
        genericType.getClass();
        super(field, genericType, z ? field.getDeclaringClass() : null, new Type[0]);
    }

    @Override // p047.InterfaceC6485
    public Object call(Object[] objArr) {
        objArr.getClass();
        mo11956(objArr);
        return ((Field) this.f17802).get(this.f17800 != null ? AbstractC4346.m8849(objArr) : null);
    }
}
