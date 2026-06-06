package p392;

import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.function.Predicate;
import p391.AbstractC9112;
import p393.AbstractC9123;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言苏楪哲兰子世.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C9114 extends AbstractC9123 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final /* synthetic */ int f25483 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public Class f25484;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public String f25485;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static C9114 m14646(Class cls) {
        C9114 c9114 = new C9114();
        c9114.f25509 = cls;
        if (c9114.f25508 == null) {
            c9114.f25508 = cls.getName();
        }
        return c9114;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static void m14647(Object obj, String str, Object obj2) {
        C9114 c9114M14646 = m14646(obj.getClass());
        c9114M14646.f25485 = str;
        c9114M14646.f25484 = obj2.getClass();
        try {
            ((Field) c9114M14646.m14683()).set(obj, obj2);
        } catch (IllegalAccessException e) {
            C5880.m11235(e);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static Object m14648(Class cls, String str, Object obj) {
        C9114 c9114M14646 = m14646(obj.getClass());
        c9114M14646.f25485 = str;
        c9114M14646.f25484 = cls;
        return c9114M14646.m14649(obj);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final Object m14649(Object obj) {
        try {
            return ((Field) m14683()).get(obj);
        } catch (IllegalAccessException e) {
            C5880.m11235(e);
            return null;
        }
    }

    @Override // p393.AbstractC9123
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final AbstractC9123 mo14650() {
        String strMo14651 = mo14651();
        HashMap map = AbstractC9123.f25504;
        List list = map.containsKey(strMo14651) ? (List) map.get(strMo14651) : null;
        if (list != null && !list.isEmpty()) {
            this.f25507 = list;
            return this;
        }
        this.f25507.addAll(Arrays.asList(this.f25509.getDeclaredFields()));
        final int i = 0;
        this.f25507.removeIf(new Predicate(this) { // from class: 飘花落叶言苏楪哲兰子世.飘花落叶言子楪世兰苏哲

            /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
            public final /* synthetic */ C9114 f25486;

            {
                this.f25486 = this;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i2 = i;
                C9114 c9114 = this.f25486;
                Field field = (Field) obj;
                switch (i2) {
                    case 0:
                        if (c9114.f25484 != null && !AbstractC9112.m14643(field.getType(), c9114.f25484)) {
                            break;
                        }
                        break;
                    default:
                        if (c9114.f25485 != null && !field.getName().equals(c9114.f25485)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        final int i2 = 1;
        this.f25507.removeIf(new Predicate(this) { // from class: 飘花落叶言苏楪哲兰子世.飘花落叶言子楪世兰苏哲

            /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
            public final /* synthetic */ C9114 f25486;

            {
                this.f25486 = this;
            }

            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                int i22 = i2;
                C9114 c9114 = this.f25486;
                Field field = (Field) obj;
                switch (i22) {
                    case 0:
                        if (c9114.f25484 != null && !AbstractC9112.m14643(field.getType(), c9114.f25484)) {
                            break;
                        }
                        break;
                    default:
                        if (c9114.f25485 != null && !field.getName().equals(c9114.f25485)) {
                            break;
                        }
                        break;
                }
                return true;
            }
        });
        map.put(mo14651(), this.f25507);
        return this;
    }

    @Override // p393.AbstractC9123
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String mo14651() {
        return "field:" + this.f25508 + " " + this.f25484 + " " + this.f25485;
    }
}
