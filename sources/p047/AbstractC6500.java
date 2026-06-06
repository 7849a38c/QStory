package p047;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Arrays;
import kotlin.C5175;
import kotlin.collections.AbstractC4346;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世子兰楪哲苏.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6500 extends AbstractC6490 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final boolean f17812;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final /* synthetic */ int f17813 = 0;

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC6500(Field field, boolean z, boolean z2) {
        Class cls = Void.TYPE;
        cls.getClass();
        Class<?> declaringClass = z2 ? field.getDeclaringClass() : null;
        Type genericType = field.getGenericType();
        genericType.getClass();
        super(field, cls, declaringClass, new Type[]{genericType});
        this.f17812 = z;
    }

    @Override // p047.InterfaceC6485
    public Object call(Object[] objArr) throws IllegalAccessException {
        objArr.getClass();
        mo11956(objArr);
        ((Field) this.f17802).set(this.f17800 != null ? AbstractC4346.m8849(objArr) : null, AbstractC4346.m8855(objArr));
        return C5175.f14739;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public Object m11958(Object obj, Object[] objArr) {
        objArr.getClass();
        return this.f17812 ? C5175.f14739 : ((Method) this.f17802).invoke(obj, Arrays.copyOf(objArr, objArr.length));
    }

    @Override // p047.AbstractC6490
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public void mo11956(Object[] objArr) {
        switch (this.f17813) {
            case 0:
                objArr.getClass();
                super.mo11956(objArr);
                if (this.f17812 && AbstractC4346.m8855(objArr) == null) {
                    C5880.m11230("null is not allowed as a value for this property.");
                    break;
                }
                break;
            default:
                super.mo11956(objArr);
                break;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC6500(Method method, boolean z, Type[] typeArr) {
        Type genericReturnType = method.getGenericReturnType();
        genericReturnType.getClass();
        super(method, genericReturnType, z ? method.getDeclaringClass() : null, typeArr);
        this.f17812 = genericReturnType.equals(Void.TYPE);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AbstractC6500(Method method, boolean z, int i) {
        z = (i & 2) != 0 ? !Modifier.isStatic(method.getModifiers()) : z;
        Type[] genericParameterTypes = method.getGenericParameterTypes();
        genericParameterTypes.getClass();
        this(method, z, genericParameterTypes);
    }
}
