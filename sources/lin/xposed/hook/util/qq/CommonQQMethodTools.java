package lin.xposed.hook.util.qq;

import android.os.Bundle;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import java.lang.reflect.Method;
import java.util.List;
import p032.AbstractC6314;
import p032.C6312;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class CommonQQMethodTools {

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public static class LegacyQQ {
        public static Class<?> getMessageClass() {
            return AbstractC6314.m11833(AbstractC3056.m6668(-3540512757808123571L));
        }

        public static Class<?> getMessageRecordClass() {
            return AbstractC6314.m11833(AbstractC3056.m6668(-3540447422765616819L));
        }
    }

    public static Class<?> getAIOContactClass() {
        return AbstractC6314.m11833(AbstractC3056.m6668(-3540467325644066483L));
    }

    public static Class<?> getAIOMsgItemClass() {
        return AbstractC6314.m11833(AbstractC3056.m6668(-3540511898814664371L));
    }

    public static Class<?> getMsgRecordClass() {
        return AbstractC6314.m11833(AbstractC3056.m6668(-3540447250966924979L));
    }

    public static Method getQQNTAIOMsgItemViewMethod() {
        C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540464967707020979L));
        Class[] clsArr = {Integer.TYPE, Object.class, List.class, Bundle.class};
        C1245 c1245 = c6312M11820.f17407;
        c1245.f3618 = clsArr;
        c1245.f3616 = Void.TYPE;
        return c6312M11820.m11822();
    }
}
