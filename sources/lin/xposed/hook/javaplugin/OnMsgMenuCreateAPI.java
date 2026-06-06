package lin.xposed.hook.javaplugin;

import android.view.View;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import io.ktor.util.C4210;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.reflect.jvm.internal.AbstractC5061;
import lin.xposed.hook.javaplugin.bean.MessageData;
import lin.xposed.hook.javaplugin.controller.PluginLoader;
import lin.xposed.hook.javaplugin.controller.PluginManager;
import p010.C6157;
import p024.AbstractC6287;
import p026.AbstractC6294;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;
import p037.C6357;
import p392.C9122;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class OnMsgMenuCreateAPI extends AbstractC6294 {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadHook$0(XC_MethodHook.MethodHookParam methodHookParam) {
        Iterator<PluginLoader> it = PluginManager.getAllRunningPluginLoader().iterator();
        while (it.hasNext()) {
            it.next().msgMenuItemMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$loadHook$1(PluginLoader pluginLoader, String str, MessageData messageData) {
        PluginCallback.onMsgMenuCallback(pluginLoader, str, messageData);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$loadHook$2(XC_MethodHook.MethodHookParam methodHookParam) {
        List list = (List) AbstractC6313.m11825(List.class, methodHookParam.args[0]);
        Object objM11825 = AbstractC6313.m11825(AbstractC6314.m11833(AbstractC3056.m6668(-3540511898814664371L)), list.get(0));
        final MessageData message = ((PluginMessageCallbackAPI) AbstractC6287.f17373.get(PluginMessageCallbackAPI.class)).parseMessage(XposedHelpers.callMethod(objM11825, AbstractC3056.m6668(-3540515309018697395L), new Object[0]));
        for (final PluginLoader pluginLoader : PluginManager.getAllRunningPluginLoader()) {
            PluginCallback.onCreateMenu(pluginLoader, message);
            Iterator<Map.Entry<String, String>> it = pluginLoader.msgMenuItemMap.entrySet().iterator();
            while (it.hasNext()) {
                final String key = it.next().getKey();
                list.add(0, C6357.m11914(objM11825, key, R.mipmap.ic_launcher_round, new Callable() { // from class: lin.xposed.hook.javaplugin.飘花落叶言子楪世苏兰哲
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return OnMsgMenuCreateAPI.lambda$loadHook$1(pluginLoader, key, message);
                    }
                }));
            }
        }
    }

    @Override // p026.AbstractC6292
    public void loadHook(ClassLoader classLoader) {
        Method methodM11822;
        C9122 c9122M14678 = C9122.m14678(AbstractC3056.m6668(-3540511314699112115L));
        c9122M14678.m14682(classLoader.loadClass(AbstractC3056.m6668(-3540511314699112115L)));
        XposedBridge.hookMethod((Method) c9122M14678.m14683(), new C6157(new C4210(), 1));
        if (AbstractC6336.f17459 > 5028) {
            C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540511314699112115L));
            String strM6668 = AbstractC3056.m6668(-3540511632526692019L);
            C1245 c1245 = c6312M11820.f17407;
            c1245.f3617 = strM6668;
            c1245.f3618 = new Class[]{Object.class, View.class};
            methodM11822 = c6312M11820.m11822();
        } else {
            C6312 c6312M118202 = C6312.m11820(AbstractC3056.m6668(-3540511598166953651L));
            String strM66682 = AbstractC3056.m6668(-3540511632526692019L);
            C1245 c12452 = c6312M118202.f17407;
            c12452.f3617 = strM66682;
            c12452.f3618 = new Class[]{Object.class};
            methodM11822 = c6312M118202.m11822();
        }
        AbstractC5061.m10019(methodM11822, new C5553(0));
    }
}
