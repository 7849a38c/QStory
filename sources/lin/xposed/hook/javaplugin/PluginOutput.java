package lin.xposed.hook.javaplugin;

import android.util.Log;
import androidx.activity.AbstractC0053;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import com.bumptech.glide.AbstractC3056;
import lin.xposed.hook.javaplugin.bean.PluginInfo;
import p010.AbstractC6154;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class PluginOutput {
    private final PluginInfo pluginInfo;

    public PluginOutput(PluginInfo pluginInfo) {
        this.pluginInfo = pluginInfo;
    }

    public void e(Throwable th) {
        StringBuilder sbM149 = AbstractC0053.m149(AbstractC6154.m11576().concat(AbstractC3056.m6668(-3540498219343826611L)));
        sbM149.append(Log.getStackTraceString(th));
        AbstractC0455.m1145(this.pluginInfo.getPluginLocalPath() + AbstractC3056.m6668(-3540493572189212339L), sbM149.toString().concat(AbstractC3056.m6668(-3540498219343826611L)), true);
    }

    public void log(Object obj) {
        AbstractC0455.m1145(this.pluginInfo.getPluginLocalPath() + AbstractC3056.m6668(-3540493628023787187L), (AbstractC6154.m11576().concat(AbstractC3056.m6668(-3540498219343826611L)) + obj).concat(AbstractC3056.m6668(-3540498219343826611L)), true);
    }
}
