package p271;

import androidx.collection.C0276;
import com.google.gson.JsonParseException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.HashMap;
import p007.AbstractC6133;
import p175.AbstractC7734;
import p259.C8241;
import p269.AbstractC8264;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8292 extends AbstractC8310 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final HashMap f22909;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final HashMap f22910;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Object[] f22911;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Constructor f22912;

    static {
        HashMap map = new HashMap();
        map.put(Byte.TYPE, (byte) 0);
        map.put(Short.TYPE, (short) 0);
        map.put(Integer.TYPE, 0);
        map.put(Long.TYPE, 0L);
        map.put(Float.TYPE, Float.valueOf(0.0f));
        map.put(Double.TYPE, Double.valueOf(0.0d));
        map.put(Character.TYPE, (char) 0);
        map.put(Boolean.TYPE, Boolean.FALSE);
        f22909 = map;
    }

    public C8292(Class cls, C8308 c8308, boolean z) {
        super(c8308);
        this.f22910 = new HashMap();
        AbstractC7734 abstractC7734 = AbstractC8264.f22883;
        Constructor constructorMo13050 = abstractC7734.mo13050(cls);
        this.f22912 = constructorMo13050;
        if (z) {
            C8291.m13820(null, constructorMo13050);
        } else {
            AbstractC8264.m13812(constructorMo13050);
        }
        String[] strArrMo13048 = abstractC7734.mo13048(cls);
        for (int i = 0; i < strArrMo13048.length; i++) {
            this.f22910.put(strArrMo13048[i], Integer.valueOf(i));
        }
        Class<?>[] parameterTypes = this.f22912.getParameterTypes();
        this.f22911 = new Object[parameterTypes.length];
        for (int i2 = 0; i2 < parameterTypes.length; i2++) {
            this.f22911[i2] = f22909.get(parameterTypes[i2]);
        }
    }

    @Override // p271.AbstractC8310
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void mo13823(Object obj, C8241 c8241, C8309 c8309) {
        Object[] objArr = (Object[]) obj;
        String str = c8309.f22932;
        Integer num = (Integer) this.f22910.get(str);
        if (num == null) {
            throw new IllegalStateException("Could not find the index in the constructor '" + AbstractC8264.m13816(this.f22912) + "' for field with name '" + str + "', unable to determine which argument in the constructor the field corresponds to. This is unexpected behavior, as we expect the RecordComponents to have the same names as the fields in the Java class, and that the order of the RecordComponents is the same as the order of the canonical constructor parameters.");
        }
        int iIntValue = num.intValue();
        Object objMo7336 = c8309.f22936.mo7336(c8241);
        if (objMo7336 != null || !c8309.f22935) {
            objArr[iIntValue] = objMo7336;
        } else {
            StringBuilder sbM11550 = AbstractC6133.m11550("null is not allowed as value for record component '", str, "' of primitive type; at path ");
            sbM11550.append(c8241.m13787(false));
            throw new JsonParseException(sbM11550.toString());
        }
    }

    @Override // p271.AbstractC8310
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final Object mo13824(Object obj) {
        Object[] objArr = (Object[]) obj;
        Constructor constructor = this.f22912;
        try {
            return constructor.newInstance(objArr);
        } catch (IllegalAccessException e) {
            AbstractC7734 abstractC7734 = AbstractC8264.f22883;
            C0276.m847("Unexpected IllegalAccessException occurred (Gson 2.13.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
            return null;
        } catch (IllegalArgumentException e2) {
            e = e2;
            throw new RuntimeException("Failed to invoke constructor '" + AbstractC8264.m13816(constructor) + "' with args " + Arrays.toString(objArr), e);
        } catch (InstantiationException e3) {
            e = e3;
            throw new RuntimeException("Failed to invoke constructor '" + AbstractC8264.m13816(constructor) + "' with args " + Arrays.toString(objArr), e);
        } catch (InvocationTargetException e4) {
            C0276.m847("Failed to invoke constructor '" + AbstractC8264.m13816(constructor) + "' with args " + Arrays.toString(objArr), e4.getCause());
            return null;
        }
    }

    @Override // p271.AbstractC8310
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Object mo13825() {
        return (Object[]) this.f22911.clone();
    }
}
