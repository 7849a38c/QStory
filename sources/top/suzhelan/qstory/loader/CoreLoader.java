package top.suzhelan.qstory.loader;

import com.alibaba.fastjson2.InterfaceC2915;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import java.util.Collection;
import lin.xposed.hook.loader.config.AbstractC5554;
import p009.InterfaceC6149;
import p024.AbstractC6286;
import p024.AbstractC6287;
import p026.AbstractC6289;
import p026.AbstractC6292;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class CoreLoader {
    public static void collectHookItemException(Object obj, Throwable th) {
        ((AbstractC6292) obj).getExceptionCollectionToolInstance().m11799(th);
    }

    public static Collection<AbstractC6292> getHookItems() {
        return AbstractC6287.f17373.values();
    }

    public static boolean isEnabled(Object obj) {
        return ((AbstractC6289) obj).f17374.booleanValue();
    }

    public static boolean isLoadedByDefault(Object obj) {
        return ((AbstractC6292) obj).isLoadedByDefault();
    }

    public static boolean isMethodCacheReady() {
        return AbstractC6287.m11796();
    }

    public static boolean isSwitchHookItem(Object obj) {
        return obj instanceof AbstractC6289;
    }

    public static void loadHookItemConfig() {
        AbstractC5554.m10833();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void scanMethodCache() {
        JSONObject jSONObjectM6316 = InterfaceC2915.m6316(AbstractC6286.f17369.m14639(AbstractC3056.m6668(-3540440452033695411L), AbstractC3056.m6668(-3540475241268793011L)));
        for (AbstractC6292 abstractC6292 : AbstractC6287.f17373.values()) {
            if (abstractC6292 instanceof InterfaceC6149) {
                InterfaceC6149 interfaceC6149 = (InterfaceC6149) abstractC6292;
                try {
                    if (jSONObjectM6316.containsKey(abstractC6292.getItemPath())) {
                        JSONObject jSONObject = jSONObjectM6316.getJSONObject(abstractC6292.getItemPath());
                        C3069 c3069 = new C3069(2);
                        c3069.m6901(jSONObject);
                        interfaceC6149.mo11178(c3069);
                    }
                } catch (Exception e) {
                    abstractC6292.getExceptionCollectionToolInstance().m11799(e);
                }
            }
        }
    }

    public static void startLoadHook(Object obj) {
        ((AbstractC6292) obj).startLoadHook();
    }
}
