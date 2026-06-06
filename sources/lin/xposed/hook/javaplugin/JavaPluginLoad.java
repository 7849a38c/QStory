package lin.xposed.hook.javaplugin;

import android.app.Activity;
import android.content.Context;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.load.engine.C3004;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import io.ktor.client.plugins.AbstractC3932;
import lin.xposed.hook.javaplugin.dialog.PluginDialog;
import lin.xposed.hook.util.qq.QQEnvTool;
import p010.AbstractC6151;
import p010.AbstractC6154;
import p257.C8223;
import p257.RunnableC8230;
import p319.C8681;
import p319.C8682;
import top.suzhelan.plugin.sdk.online.net.PluginSdkConfig;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class JavaPluginLoad {
    public static void showOnlinePluginDialog(Context context) {
        try {
            PluginSdkConfig.setDOWNLOAD_DIR(AbstractC3932.m8321(AbstractC3056.m6668(-3540491394640793267L)));
            PluginSdkConfig.setINSTALL_DIR(AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540491364576022195L)));
            PluginSdkConfig.setUSER_UIN(QQEnvTool.getCurrentUin());
            PluginSdkConfig.setUSER_NICKNAME(QQEnvTool.getCurrentAccountNickName());
            C3004 c3004 = new C3004((Activity) context, 5);
            C8223 c8223 = (C8223) c3004.f9535;
            int i = 0;
            c8223.f22706 = new C8681(c3004, (byte) 0);
            if (c8223.f22708 != null) {
                AbstractC3737.m8043(new RunnableC8230(c8223, i));
            }
            C8682 c8682 = new C8682(c3004, 4);
            c8223.f22700 = c8682;
            if (c8223.f11579) {
                c8682.mo8079(c8223.f22701);
            }
            c8223.m13732();
        } catch (Exception e) {
            AbstractC6151.m11561(e);
            String strM6668 = AbstractC3056.m6668(-3540491437590466227L);
            String str = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
        }
    }

    public static void showPluginDialog(Context context) {
        try {
            new PluginDialog(context).show();
        } catch (Exception e) {
            AbstractC6151.m11561(e);
            String strM6668 = AbstractC3056.m6668(-3540491437590466227L);
            String str = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
        }
    }
}
