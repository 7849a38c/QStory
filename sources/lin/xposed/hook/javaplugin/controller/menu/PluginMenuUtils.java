package lin.xposed.hook.javaplugin.controller.menu;

import lin.xposed.hook.javaplugin.controller.PluginLoader;

/* JADX INFO: compiled from: r8-map-id-cb39a6809a634dd4ad3d163e22b2e3b526599fa3253f8854b17de2b335a1a776 */
/* JADX INFO: loaded from: classes2.dex */
public class PluginMenuUtils {
    public void addItemCallbackToPlugin(PluginLoader pluginLoader, String str, String str2) {
        pluginLoader.dialogItemMap.put(str, str2);
    }
}
