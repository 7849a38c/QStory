package p271;

import com.google.gson.AbstractC3250;
import com.google.gson.C3252;
import com.google.gson.InterfaceC3248;
import com.google.gson.internal.AbstractC3220;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import p232.C8060;
import p260.C8242;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8301 implements InterfaceC3248 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C8060 f22913;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f22914;

    public /* synthetic */ C8301(C8060 c8060, int i) {
        this.f22914 = i;
        this.f22913 = c8060;
    }

    @Override // com.google.gson.InterfaceC3248
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final AbstractC3250 mo7334(C3252 c3252, C8242 c8242) {
        Class cls;
        Type[] actualTypeArguments;
        int i = this.f22914;
        C8060 c8060 = this.f22913;
        cls = Object.class;
        switch (i) {
            case 0:
                Type type = c8242.f22813;
                Class cls2 = c8242.f22814;
                if (!Collection.class.isAssignableFrom(cls2)) {
                    return null;
                }
                if (type instanceof WildcardType) {
                    type = ((WildcardType) type).getUpperBounds()[0];
                }
                AbstractC3220.m7325(Collection.class.isAssignableFrom(cls2));
                Type typeM7332 = AbstractC3220.m7332(type, cls2, AbstractC3220.m7328(cls2, Collection.class, type), new HashMap());
                cls = typeM7332 instanceof ParameterizedType ? ((ParameterizedType) typeM7332).getActualTypeArguments()[0] : Object.class;
                return new C8302(new C8315(c3252, c3252.m7353(new C8242(cls)), cls), c8060.m13508(c8242, false));
            default:
                Type type2 = c8242.f22813;
                Class cls3 = c8242.f22814;
                if (!Map.class.isAssignableFrom(cls3)) {
                    return null;
                }
                if (Properties.class.isAssignableFrom(cls3)) {
                    actualTypeArguments = new Type[]{String.class, String.class};
                } else {
                    if (type2 instanceof WildcardType) {
                        type2 = ((WildcardType) type2).getUpperBounds()[0];
                    }
                    AbstractC3220.m7325(Map.class.isAssignableFrom(cls3));
                    Type typeM73322 = AbstractC3220.m7332(type2, cls3, AbstractC3220.m7328(cls3, Map.class, type2), new HashMap());
                    actualTypeArguments = typeM73322 instanceof ParameterizedType ? ((ParameterizedType) typeM73322).getActualTypeArguments() : new Type[]{cls, cls};
                }
                Type type3 = actualTypeArguments[0];
                Type type4 = actualTypeArguments[1];
                return new C8315(this, new C8315(c3252, (type3 == Boolean.TYPE || type3 == Boolean.class) ? AbstractC8323.f22969 : c3252.m7353(new C8242(type3)), type3), new C8315(c3252, c3252.m7353(new C8242(type4)), type4), c8060.m13508(c8242, false));
        }
    }
}
