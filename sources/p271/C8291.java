package p271;

import androidx.profileinstaller.AbstractC2442;
import com.google.gson.AbstractC3250;
import com.google.gson.C3243;
import com.google.gson.C3252;
import com.google.gson.InterfaceC3245;
import com.google.gson.InterfaceC3248;
import com.google.gson.JsonIOException;
import com.google.gson.ReflectionAccessFilter$FilterResult;
import com.google.gson.internal.AbstractC3220;
import com.google.gson.internal.AbstractC3232;
import com.google.gson.internal.C3221;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.Iterator;
import java.util.List;
import p175.AbstractC7734;
import p232.C8060;
import p260.C8242;
import p269.AbstractC8264;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8291 implements InterfaceC3248 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final List f22904;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C8320 f22905;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final InterfaceC3245 f22906;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C3221 f22907;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C8060 f22908;

    public C8291(C8060 c8060, InterfaceC3245 interfaceC3245, C3221 c3221, C8320 c8320, List list) {
        this.f22908 = c8060;
        this.f22906 = interfaceC3245;
        this.f22907 = c3221;
        this.f22905 = c8320;
        this.f22904 = list;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static void m13819(Class cls, String str, Field field, Field field2) {
        throw new IllegalArgumentException("Class " + cls.getName() + " declares multiple JSON fields named '" + str + "'; conflict is caused by fields " + AbstractC8264.m13815(field) + " and " + AbstractC8264.m13815(field2) + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#".concat("duplicate-fields"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m13820(Object obj, AccessibleObject accessibleObject) {
        if (Modifier.isStatic(((Member) accessibleObject).getModifiers())) {
            obj = null;
        }
        if (!AbstractC3232.f10886.mo7338(obj, accessibleObject)) {
            throw new JsonIOException(AbstractC8264.m13814(accessibleObject, true).concat(" is not accessible and ReflectionAccessFilter does not permit making it accessible. Register a TypeAdapter for the declaring type, adjust the access filter or increase the visibility of the element and its declaring type."));
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean m13821(Field field, boolean z) {
        boolean z2;
        C3221 c3221 = this.f22907;
        c3221.getClass();
        if ((136 & field.getModifiers()) != 0 || field.isSynthetic() || c3221.m7333(field.getType(), z)) {
            z2 = true;
        } else {
            List list = z ? c3221.f10869 : c3221.f10868;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                if (it.hasNext()) {
                    throw AbstractC2442.m4568(it);
                }
            }
            z2 = false;
        }
        return !z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x019d  */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p271.C8308 m13822(com.google.gson.C3252 r29, p260.C8242 r30, java.lang.Class r31, boolean r32, boolean r33) {
        /*
            Method dump skipped, instruction units count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p271.C8291.m13822(com.google.gson.飘花落叶言子楪苏世哲兰, 飘花落叶言楪哲世子苏兰.飘花落叶言子楪世苏哲兰, java.lang.Class, boolean, boolean):飘花落叶言楪哲子苏世兰.飘花落叶言子楪兰哲苏世");
    }

    @Override // com.google.gson.InterfaceC3248
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final AbstractC3250 mo7334(C3252 c3252, C8242 c8242) {
        Class cls = c8242.f22814;
        if (!Object.class.isAssignableFrom(cls)) {
            return null;
        }
        AbstractC7734 abstractC7734 = AbstractC8264.f22883;
        if (!Modifier.isStatic(cls.getModifiers()) && (cls.isAnonymousClass() || cls.isLocalClass())) {
            return new C3243(2);
        }
        ReflectionAccessFilter$FilterResult reflectionAccessFilter$FilterResultM7321 = AbstractC3220.m7321(this.f22904);
        if (reflectionAccessFilter$FilterResultM7321 != ReflectionAccessFilter$FilterResult.BLOCK_ALL) {
            boolean z = reflectionAccessFilter$FilterResultM7321 == ReflectionAccessFilter$FilterResult.BLOCK_INACCESSIBLE;
            return AbstractC8264.f22883.mo13047(cls) ? new C8292(cls, m13822(c3252, c8242, cls, z, true), z) : new C8307(this.f22908.m13508(c8242, true), m13822(c3252, c8242, cls, z, false));
        }
        throw new JsonIOException("ReflectionAccessFilter does not permit using reflection for " + cls + ". Register a TypeAdapter for this type or adjust the access filter.");
    }
}
