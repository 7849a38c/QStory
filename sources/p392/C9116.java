package p392;

import java.lang.reflect.Constructor;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.function.Predicate;
import p391.AbstractC9112;
import p393.AbstractC9123;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言苏楪哲兰子世.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C9116 extends AbstractC9123 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public int f25488;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public Class[] f25489;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static Object m14652(Class cls, Object... objArr) {
        Class[] clsArr = new Class[objArr.length];
        for (int i = 0; i < objArr.length; i++) {
            clsArr[i] = objArr[i].getClass();
        }
        return m14653(objArr, clsArr, cls);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static Object m14653(Object[] objArr, Class[] clsArr, Class cls) {
        C9116 c9116 = new C9116();
        c9116.f25509 = cls;
        if (c9116.f25508 == null) {
            c9116.f25508 = cls.getName();
        }
        c9116.f25489 = clsArr;
        c9116.f25488 = clsArr.length;
        return c9116.m14654(objArr);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final Object m14654(Object... objArr) {
        try {
            return this.f25509.cast(((Constructor) m14683()).newInstance(objArr));
        } catch (Exception e) {
            C5880.m11235(e);
            return null;
        }
    }

    @Override // p393.AbstractC9123
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final AbstractC9123 mo14650() {
        String strMo14651 = mo14651();
        HashMap map = AbstractC9123.f25505;
        List list = map.containsKey(strMo14651) ? (List) map.get(strMo14651) : null;
        if (list != null && !list.isEmpty()) {
            this.f25507 = list;
            return this;
        }
        this.f25507.addAll(Arrays.asList(this.f25509.getDeclaredConstructors()));
        final int i = 0;
        this.f25507.removeIf(new Predicate(this) { // from class: 飘花落叶言苏楪哲兰子世.飘花落叶言子楪世哲苏兰

            /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
            public final /* synthetic */ C9116 f25490;

            {
                this.f25490 = this;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i2 = i;
                C9116 c9116 = this.f25490;
                Constructor constructor = (Constructor) obj;
                switch (i2) {
                    case 0:
                        if (c9116.f25488 == 0 || constructor.getParameterCount() == c9116.f25488) {
                        }
                        break;
                    default:
                        if (c9116.f25489 != null) {
                            Class<?>[] parameterTypes = constructor.getParameterTypes();
                            for (int i3 = 0; i3 < parameterTypes.length; i3++) {
                                Class<?> cls = parameterTypes[i3];
                                Class cls2 = c9116.f25489[i3];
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
        this.f25507.removeIf(new Predicate(this) { // from class: 飘花落叶言苏楪哲兰子世.飘花落叶言子楪世哲苏兰

            /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
            public final /* synthetic */ C9116 f25490;

            {
                this.f25490 = this;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i22 = i2;
                C9116 c9116 = this.f25490;
                Constructor constructor = (Constructor) obj;
                switch (i22) {
                    case 0:
                        if (c9116.f25488 == 0 || constructor.getParameterCount() == c9116.f25488) {
                        }
                        break;
                    default:
                        if (c9116.f25489 != null) {
                            Class<?>[] parameterTypes = constructor.getParameterTypes();
                            for (int i3 = 0; i3 < parameterTypes.length; i3++) {
                                Class<?> cls = parameterTypes[i3];
                                Class cls2 = c9116.f25489[i3];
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
        return null;
    }

    @Override // p393.AbstractC9123
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final String mo14651() {
        return "constructor:" + this.f25508 + " " + this.f25488 + " " + Arrays.toString(this.f25489);
    }
}
