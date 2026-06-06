package lin.xposed.hook.javaplugin.controller;

import androidx.compose.material.ripple.RunnableC1107;
import com.bumptech.glide.AbstractC3056;
import io.ktor.client.plugins.AbstractC3932;
import java.io.File;
import java.util.ArrayList;
import lin.xposed.hook.javaplugin.bean.PluginInfo;
import lin.xposed.hook.util.qq.QQEnvTool;
import p026.AbstractC6292;
import p035.AbstractC6336;
import p391.C9111;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class AutoLoadPlugin extends AbstractC6292 {
    private static final String CONFIG_FILE_NAME = AbstractC3056.m6668(-3540496943738539699L);
    private static final C9111 configUtils = new C9111(AbstractC3056.m6668(-3540496943738539699L), 0);

    public static void addAutoLoadPlugin(PluginInfo pluginInfo) {
        C9111 c9111 = configUtils;
        ArrayList arrayListM14641 = c9111.m14641(String.class, AbstractC3056.m6668(-3540496943738539699L));
        if (arrayListM14641.contains(pluginInfo.getPluginID())) {
            return;
        }
        arrayListM14641.add(pluginInfo.getPluginID());
        c9111.m14638(arrayListM14641, AbstractC3056.m6668(-3540496943738539699L));
    }

    public static boolean isAutoLoading(PluginInfo pluginInfo) {
        return configUtils.m14641(String.class, AbstractC3056.m6668(-3540496943738539699L)).contains(pluginInfo.getPluginID());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadHook$0() {
        while (QQEnvTool.getCurrentUin() == null) {
            try {
                Thread.sleep(50L);
            } catch (InterruptedException unused) {
            }
        }
        PluginManager.stopAllPlugin();
        try {
            startAutoLoadPlugin();
        } catch (Exception e) {
            getExceptionCollectionToolInstance().m11799(e);
        }
    }

    public static void removeAutoloadPlugin(PluginInfo pluginInfo) {
        C9111 c9111 = configUtils;
        ArrayList arrayListM14641 = c9111.m14641(String.class, AbstractC3056.m6668(-3540496943738539699L));
        arrayListM14641.remove(pluginInfo.getPluginID());
        c9111.m14638(arrayListM14641, AbstractC3056.m6668(-3540496943738539699L));
    }

    private ArrayList<PluginInfo> scanAllJavaPluginInfo() {
        ArrayList<PluginInfo> arrayList = new ArrayList<>();
        File[] fileArrScanScriptDirectory = scanScriptDirectory();
        if (fileArrScanScriptDirectory != null) {
            for (File file : fileArrScanScriptDirectory) {
                PluginInfo pluginInfoNewPluginInfo = PluginManager.newPluginInfo(file);
                if (pluginInfoNewPluginInfo != null) {
                    arrayList.add(pluginInfoNewPluginInfo);
                }
            }
        }
        return arrayList;
    }

    private File[] scanScriptDirectory() {
        return new File(AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540491364576022195L))).listFiles(new C5531(0));
    }

    @Override // p026.AbstractC6292
    public boolean isLoadedByDefault() {
        return true;
    }

    @Override // p026.AbstractC6292
    public void loadHook(ClassLoader classLoader) {
        if (AbstractC6336.m11896() || AbstractC6336.f17462.equals(AbstractC3056.m6668(-3540505971759795891L))) {
            new Thread(new RunnableC1107(this, 8)).start();
        }
    }

    public void startAutoLoadPlugin() {
        ArrayList arrayListM14641 = configUtils.m14641(String.class, AbstractC3056.m6668(-3540496943738539699L));
        ArrayList arrayList = new ArrayList();
        for (PluginInfo pluginInfo : scanAllJavaPluginInfo()) {
            String pluginID = pluginInfo.getPluginID();
            if (arrayListM14641.contains(pluginID)) {
                arrayList.add(pluginID);
                PluginManager.loadPlugin(null, pluginInfo);
            }
        }
        configUtils.m14638(arrayList, AbstractC3056.m6668(-3540496943738539699L));
    }
}
