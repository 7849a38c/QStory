package p087;

import androidx.activity.AbstractC0053;
import io.ktor.util.C4210;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC4343;
import kotlin.jvm.internal.AbstractC4393;
import kotlin.reflect.InterfaceC5086;
import kotlin.reflect.InterfaceC5091;
import kotlin.reflect.InterfaceC5092;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import kotlinx.serialization.MissingFieldException;
import kotlinx.serialization.SerializationException;
import net.bytebuddy.pool.TypePool;
import p000.AbstractC6084;
import p007.AbstractC6133;
import p089.InterfaceC7180;
import p091.InterfaceC7187;
import top.yukonga.miuix.kmp.utils.C6048;

/* JADX INFO: renamed from: 飘花落叶言世苏兰哲子楪.飘花落叶言子苏楪兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC7140 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final InterfaceC7187[] f19108 = new InterfaceC7187[0];

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final InterfaceC7180[] f19107 = new InterfaceC7180[0];

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final Object f19106 = new Object();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final InterfaceC7180 m12385(Object obj, InterfaceC7180... interfaceC7180Arr) throws IllegalAccessException, InvocationTargetException {
        Class[] clsArr;
        try {
            if (interfaceC7180Arr.length == 0) {
                clsArr = new Class[0];
            } else {
                int length = interfaceC7180Arr.length;
                Class[] clsArr2 = new Class[length];
                for (int i = 0; i < length; i++) {
                    clsArr2[i] = InterfaceC7180.class;
                }
                clsArr = clsArr2;
            }
            Object objInvoke = obj.getClass().getDeclaredMethod("serializer", (Class[]) Arrays.copyOf(clsArr, clsArr.length)).invoke(obj, Arrays.copyOf(interfaceC7180Arr, interfaceC7180Arr.length));
            if (objInvoke instanceof InterfaceC7180) {
                return (InterfaceC7180) objInvoke;
            }
            return null;
        } catch (NoSuchMethodException unused) {
            return null;
        } catch (InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause == null) {
                throw e;
            }
            String message = cause.getMessage();
            if (message == null) {
                message = e.getMessage();
            }
            throw new InvocationTargetException(cause, message);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final int m12386(InterfaceC7187 interfaceC7187, InterfaceC7187[] interfaceC7187Arr) {
        interfaceC7187Arr.getClass();
        int iHashCode = (interfaceC7187.mo12356().hashCode() * 31) + Arrays.hashCode(interfaceC7187Arr);
        int iMo12354 = interfaceC7187.mo12354();
        int i = 1;
        while (true) {
            int iHashCode2 = 0;
            if (!(iMo12354 > 0)) {
                break;
            }
            int i2 = iMo12354 - 1;
            int i3 = i * 31;
            String strMo12356 = interfaceC7187.mo12357(interfaceC7187.mo12354() - iMo12354).mo12356();
            if (strMo12356 != null) {
                iHashCode2 = strMo12356.hashCode();
            }
            i = i3 + iHashCode2;
            iMo12354 = i2;
        }
        int iMo123542 = interfaceC7187.mo12354();
        int iHashCode3 = 1;
        while (true) {
            if (!(iMo123542 > 0)) {
                return (((iHashCode * 31) + i) * 31) + iHashCode3;
            }
            int i4 = iMo123542 - 1;
            int i5 = iHashCode3 * 31;
            AbstractC4921 kind = interfaceC7187.mo12357(interfaceC7187.mo12354() - iMo123542).getKind();
            iHashCode3 = i5 + (kind != null ? kind.hashCode() : 0);
            iMo123542 = i4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a3, code lost:
    
        r12 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00af  */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final p089.InterfaceC7180 m12387(java.lang.Class r17, p089.InterfaceC7180... r18) {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p087.AbstractC7140.m12387(java.lang.Class, 飘花落叶言世苏兰子楪哲.飘花落叶言子楪世苏哲兰[]):飘花落叶言世苏兰子楪哲.飘花落叶言子楪世苏哲兰");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final InterfaceC7187[] m12388(List list) {
        InterfaceC7187[] interfaceC7187Arr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (interfaceC7187Arr = (InterfaceC7187[]) list.toArray(new InterfaceC7187[0])) == null) ? f19108 : interfaceC7187Arr;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final Set m12389(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        if (interfaceC7187 instanceof InterfaceC7116) {
            return ((InterfaceC7116) interfaceC7187).mo12379();
        }
        HashSet hashSet = new HashSet(interfaceC7187.mo12354());
        int iMo12354 = interfaceC7187.mo12354();
        for (int i = 0; i < iMo12354; i++) {
            hashSet.add(interfaceC7187.mo12353(i));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C7084 m12390(String str, InterfaceC7180 interfaceC7180) {
        return new C7084(str, new C7083(interfaceC7180));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final String m12391(InterfaceC5092 interfaceC5092) {
        interfaceC5092.getClass();
        String simpleName = interfaceC5092.getSimpleName();
        if (simpleName == null) {
            simpleName = "<local class name not available>";
        }
        return AbstractC0053.m156("Serializer for class '", simpleName, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final InterfaceC5092 m12392(InterfaceC5086 interfaceC5086) {
        InterfaceC5091 interfaceC5091Mo8909 = interfaceC5086.mo8909();
        if (interfaceC5091Mo8909 instanceof InterfaceC5092) {
            return (InterfaceC5092) interfaceC5091Mo8909;
        }
        if (!(interfaceC5091Mo8909 instanceof AbstractC4393)) {
            C4210.m8614(interfaceC5091Mo8909, "Only KClass supported as classifier, got ");
            return null;
        }
        throw new IllegalArgumentException("Captured type parameter " + interfaceC5091Mo8909 + " from generic non-reified function. Such functionality cannot be supported because " + interfaceC5091Mo8909 + " is erased, either specify serializer explicitly or make calling function inline with reified " + interfaceC5091Mo8909 + TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final String m12393(InterfaceC7187 interfaceC7187) {
        return AbstractC4343.m8813(AbstractC6084.m11422(0, interfaceC7187.mo12354()), ", ", interfaceC7187.mo12356() + '(', ")", new C6048(interfaceC7187, 2), 24);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final void m12394(int i, int i2, InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = (~i) & i2;
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(interfaceC7187.mo12353(i4));
            }
            i3 >>>= 1;
        }
        throw new MissingFieldException(arrayList, interfaceC7187.mo12356());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final void m12395(String str, InterfaceC5092 interfaceC5092) {
        String string;
        interfaceC5092.getClass();
        String str2 = "in the polymorphic scope of '" + interfaceC5092.getSimpleName() + '\'';
        if (str == null) {
            string = AbstractC6133.m11558(TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH, "Class discriminator was missing and no default serializers were registered ", str2);
        } else {
            StringBuilder sbM11551 = AbstractC6133.m11551("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            AbstractC6133.m11530(sbM11551, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbM11551.append(interfaceC5092.getSimpleName());
            sbM11551.append("' has to be sealed and '@Serializable'.");
            string = sbM11551.toString();
        }
        throw new SerializationException(string);
    }
}
