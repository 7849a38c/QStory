package p392;

import androidx.activity.AbstractC0053;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.function.Predicate;
import p391.AbstractC9112;
import p393.AbstractC9123;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言苏楪哲兰子世.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C9122 extends AbstractC9123 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static final /* synthetic */ int f25498 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public String f25499;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public Integer f25500;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public Class f25501;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public Class[] f25502;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static C9122 m14677(Class cls) {
        C9122 c9122 = new C9122();
        c9122.f25509 = cls;
        if (c9122.f25508 == null) {
            c9122.f25508 = cls.getName();
        }
        return c9122;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static C9122 m14678(String str) {
        return m14677(AbstractC9118.m14655(str));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static C9122 m14679(Object obj) {
        return m14677(obj.getClass());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final Object m14680(Object obj, Object... objArr) {
        try {
            return ((Method) m14683()).invoke(obj, objArr);
        } catch (Exception e) {
            C5880.m11235(e);
            return null;
        }
    }

    @Override // p393.AbstractC9123
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final AbstractC9123 mo14650() {
        String strMo14651 = mo14651();
        HashMap map = AbstractC9123.f25503;
        List list = map.containsKey(strMo14651) ? (List) map.get(strMo14651) : null;
        if (list != null && !list.isEmpty()) {
            this.f25507 = list;
            return this;
        }
        this.f25507.addAll(Arrays.asList(this.f25509.getDeclaredMethods()));
        final int i = 0;
        this.f25507.removeIf(new Predicate(this) { // from class: 飘花落叶言苏楪哲兰子世.飘花落叶言子楪苏世兰哲

            /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
            public final /* synthetic */ C9122 f25495;

            {
                this.f25495 = this;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i2 = i;
                C9122 c9122 = this.f25495;
                Method method = (Method) obj;
                switch (i2) {
                    case 0:
                        if (c9122.f25499 == null || method.getName().equals(c9122.f25499)) {
                        }
                        break;
                    case 1:
                        if (c9122.f25501 == null || AbstractC9112.m14643(method.getReturnType(), c9122.f25501)) {
                        }
                        break;
                    case 2:
                        if (c9122.f25500 == null || method.getParameterCount() == c9122.f25500.intValue()) {
                        }
                        break;
                    default:
                        if (c9122.f25502 != null) {
                            Class<?>[] parameterTypes = method.getParameterTypes();
                            for (int i3 = 0; i3 < parameterTypes.length; i3++) {
                                Class<?> cls = parameterTypes[i3];
                                Class cls2 = c9122.f25502[i3];
                                if (cls2 != AbstractC9121.class && !AbstractC9112.m14643(cls, cls2)) {
                                }
                            }
                        }
                        break;
                }
                return false;
            }
        });
        final int i2 = 1;
        this.f25507.removeIf(new Predicate(this) { // from class: 飘花落叶言苏楪哲兰子世.飘花落叶言子楪苏世兰哲

            /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
            public final /* synthetic */ C9122 f25495;

            {
                this.f25495 = this;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i22 = i2;
                C9122 c9122 = this.f25495;
                Method method = (Method) obj;
                switch (i22) {
                    case 0:
                        if (c9122.f25499 == null || method.getName().equals(c9122.f25499)) {
                        }
                        break;
                    case 1:
                        if (c9122.f25501 == null || AbstractC9112.m14643(method.getReturnType(), c9122.f25501)) {
                        }
                        break;
                    case 2:
                        if (c9122.f25500 == null || method.getParameterCount() == c9122.f25500.intValue()) {
                        }
                        break;
                    default:
                        if (c9122.f25502 != null) {
                            Class<?>[] parameterTypes = method.getParameterTypes();
                            for (int i3 = 0; i3 < parameterTypes.length; i3++) {
                                Class<?> cls = parameterTypes[i3];
                                Class cls2 = c9122.f25502[i3];
                                if (cls2 != AbstractC9121.class && !AbstractC9112.m14643(cls, cls2)) {
                                }
                            }
                        }
                        break;
                }
                return false;
            }
        });
        final int i3 = 2;
        this.f25507.removeIf(new Predicate(this) { // from class: 飘花落叶言苏楪哲兰子世.飘花落叶言子楪苏世兰哲

            /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
            public final /* synthetic */ C9122 f25495;

            {
                this.f25495 = this;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i22 = i3;
                C9122 c9122 = this.f25495;
                Method method = (Method) obj;
                switch (i22) {
                    case 0:
                        if (c9122.f25499 == null || method.getName().equals(c9122.f25499)) {
                        }
                        break;
                    case 1:
                        if (c9122.f25501 == null || AbstractC9112.m14643(method.getReturnType(), c9122.f25501)) {
                        }
                        break;
                    case 2:
                        if (c9122.f25500 == null || method.getParameterCount() == c9122.f25500.intValue()) {
                        }
                        break;
                    default:
                        if (c9122.f25502 != null) {
                            Class<?>[] parameterTypes = method.getParameterTypes();
                            for (int i32 = 0; i32 < parameterTypes.length; i32++) {
                                Class<?> cls = parameterTypes[i32];
                                Class cls2 = c9122.f25502[i32];
                                if (cls2 != AbstractC9121.class && !AbstractC9112.m14643(cls, cls2)) {
                                }
                            }
                        }
                        break;
                }
                return false;
            }
        });
        final int i4 = 3;
        this.f25507.removeIf(new Predicate(this) { // from class: 飘花落叶言苏楪哲兰子世.飘花落叶言子楪苏世兰哲

            /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
            public final /* synthetic */ C9122 f25495;

            {
                this.f25495 = this;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i22 = i4;
                C9122 c9122 = this.f25495;
                Method method = (Method) obj;
                switch (i22) {
                    case 0:
                        if (c9122.f25499 == null || method.getName().equals(c9122.f25499)) {
                        }
                        break;
                    case 1:
                        if (c9122.f25501 == null || AbstractC9112.m14643(method.getReturnType(), c9122.f25501)) {
                        }
                        break;
                    case 2:
                        if (c9122.f25500 == null || method.getParameterCount() == c9122.f25500.intValue()) {
                        }
                        break;
                    default:
                        if (c9122.f25502 != null) {
                            Class<?>[] parameterTypes = method.getParameterTypes();
                            for (int i32 = 0; i32 < parameterTypes.length; i32++) {
                                Class<?> cls = parameterTypes[i32];
                                Class cls2 = c9122.f25502[i32];
                                if (cls2 != AbstractC9121.class && !AbstractC9112.m14643(cls, cls2)) {
                                }
                            }
                        }
                        break;
                }
                return false;
            }
        });
        map.put(mo14651(), this.f25507);
        return this;
    }

    @Override // p393.AbstractC9123
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final String mo14651() {
        StringBuilder sb = new StringBuilder("method:");
        sb.append(this.f25508);
        sb.append(" ");
        sb.append(this.f25501);
        sb.append(" ");
        sb.append(this.f25499);
        sb.append("(");
        sb.append(this.f25500);
        return AbstractC0053.m146(sb, Arrays.toString(this.f25502), ")");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final Object m14681(Object obj, Object... objArr) {
        try {
            return ((Method) m14683()).invoke(obj, objArr);
        } catch (Exception e) {
            C5880.m11235(e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m14682(Class... clsArr) {
        this.f25502 = clsArr;
        this.f25500 = Integer.valueOf(clsArr.length);
    }
}
