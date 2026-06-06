package lin.xposed.hook.javaplugin.controller;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import bsh.BshMethod;
import bsh.Interpreter;
import bsh.NameSpace;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedBridge;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import lin.xposed.hook.javaplugin.api.QQNTPluginMethod;
import lin.xposed.hook.javaplugin.bean.PluginInfo;
import lin.xposed.hook.util.qq.QQEnvTool;
import p032.AbstractC6314;
import p035.AbstractC6336;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class PluginLoader {
    private final PluginInfo pluginInfo;
    public final Map<String, BshMethod> methodCache = new HashMap();
    public final Map<String, String> dialogItemMap = new LinkedHashMap();
    public final Map<String, String> temporaryItemMap = new LinkedHashMap();
    public final Map<String, String> msgMenuItemMap = new LinkedHashMap();

    public PluginLoader(PluginInfo pluginInfo) {
        this.pluginInfo = pluginInfo;
        Interpreter interpreter = new Interpreter();
        interpreter.setClassLoader(new FixClassLoader(0));
        pluginInfo.setInterpreter(interpreter);
    }

    private void registerDataStorageMethod(NameSpace nameSpace, QQNTPluginMethod qQNTPluginMethod) {
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496235068935859L), String.class, String.class, String.class), qQNTPluginMethod));
        String strM6668 = AbstractC3056.m6668(-3540496209299132083L);
        Class cls = Integer.TYPE;
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(strM6668, String.class, String.class, cls), qQNTPluginMethod));
        String strM66682 = AbstractC3056.m6668(-3540496162054491827L);
        Class cls2 = Boolean.TYPE;
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(strM66682, String.class, String.class, cls2), qQNTPluginMethod));
        String strM66683 = AbstractC3056.m6668(-3540496664565665459L);
        Class cls3 = Long.TYPE;
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(strM66683, String.class, String.class, cls3), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496630205927091L), String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496630205927091L), String.class, String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496604436123315L), String.class, String.class, cls), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496557191483059L), String.class, String.class, cls2), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496509946842803L), String.class, String.class, cls3), qQNTPluginMethod));
        String strM66684 = AbstractC3056.m6668(-3540496475587104435L);
        Class cls4 = Float.TYPE;
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(strM66684, String.class, String.class, cls4), qQNTPluginMethod));
        String strM66685 = AbstractC3056.m6668(-3540496436932398771L);
        Class cls5 = Double.TYPE;
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(strM66685, String.class, String.class, cls5), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540428791197486771L), String.class, String.class, cls4), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540428735362911923L), String.class, String.class, cls5), qQNTPluginMethod));
    }

    private void registerFileMethod(NameSpace nameSpace, QQNTPluginMethod qQNTPluginMethod) {
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427773290237619L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427717455662771L), String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540428198491999923L), String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540428121182588595L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540428043873177267L), String.class, byte[].class), qQNTPluginMethod));
    }

    private static void registerGetInfoMethod(NameSpace nameSpace, QQNTPluginMethod qQNTPluginMethod) {
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496853544226483L), String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496810594553523L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496754759978675L), null), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540497231501348531L), String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540497188551675571L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540497089767427763L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540485132578475699L), null), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540497033932852915L), null), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540497497789320883L), null), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540497399005073075L), null), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540497356055400115L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540497300220825267L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540497776962195123L), null), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540497721127620275L), String.class, String.class, Integer.TYPE), qQNTPluginMethod));
    }

    private void registerHttpMethod(NameSpace nameSpace, QQNTPluginMethod qQNTPluginMethod) {
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540428838442127027L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540428838442127027L), String.class, Map.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429353838202547L), String.class, Map.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429353838202547L), String.class, Map.class, Map.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429315183496883L), String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429315183496883L), String.class, Map.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429276528791219L), String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429276528791219L), String.class, String.class, Map.class), qQNTPluginMethod));
    }

    private void registerMenuMethod(NameSpace nameSpace, QQNTPluginMethod qQNTPluginMethod) {
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540495981665865395L), String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540495981665865395L), String.class, String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540495947306127027L), String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496406867627699L), String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496406867627699L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496376802856627L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496286608543411L), String.class, String.class), qQNTPluginMethod));
    }

    private void registerOcrMethod(NameSpace nameSpace, QQNTPluginMethod qQNTPluginMethod) {
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540428537794416307L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540428460485004979L), String.class), qQNTPluginMethod));
    }

    private void registerOtherMethod(NameSpace nameSpace, QQNTPluginMethod qQNTPluginMethod) {
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427455462657715L), Object.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540507878725275315L), null), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427962268798643L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427940793962163L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427906434223795L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427872074485427L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427837714747059L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427833419779763L), Throwable.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427790470106803L), Object.class), qQNTPluginMethod));
    }

    private void registerPluginImports() {
        this.pluginInfo.getInterpreter().getNameSpace().importPackage(AbstractC3056.m6668(-3540428374585659059L));
    }

    private void registerPluginInterfaces() {
        NameSpace nameSpace = this.pluginInfo.getInterpreter().getNameSpace();
        QQNTPluginMethod qQNTPluginMethod = new QQNTPluginMethod(this);
        registerGetInfoMethod(nameSpace, qQNTPluginMethod);
        registerSendMsgMethod(nameSpace, qQNTPluginMethod);
        registerSKeyMethod(nameSpace, qQNTPluginMethod);
        registerTroopMethod(nameSpace, qQNTPluginMethod);
        registerMenuMethod(nameSpace, qQNTPluginMethod);
        registerDataStorageMethod(nameSpace, qQNTPluginMethod);
        registerHttpMethod(nameSpace, qQNTPluginMethod);
        registerOtherMethod(nameSpace, qQNTPluginMethod);
        registerFileMethod(nameSpace, qQNTPluginMethod);
        registerOcrMethod(nameSpace, qQNTPluginMethod);
    }

    private void registerPluginVariables() {
        NameSpace nameSpace = this.pluginInfo.getInterpreter().getNameSpace();
        nameSpace.setVariable(AbstractC3056.m6668(-3540495801277238963L), AbstractC6336.f17458);
        nameSpace.setVariable(AbstractC3056.m6668(-3540495766917500595L), this.pluginInfo.getPluginID());
        nameSpace.setVariable(AbstractC3056.m6668(-3540495745442664115L), AbstractC6336.f17458.getClassLoader());
        nameSpace.setVariable(AbstractC3056.m6668(-3540495698198023859L), this.pluginInfo.getPluginLocalPath());
        nameSpace.setVariable(AbstractC3056.m6668(-3540495663838285491L), QQEnvTool.getCurrentUin());
    }

    private void registerSKeyMethod(NameSpace nameSpace, QQNTPluginMethod qQNTPluginMethod) {
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540428709593108147L), null), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540428653758533299L), null), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540428576449121971L), null), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429074665328307L), null), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429040305589939L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429018830753459L), null), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540428967291145907L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540428915751538355L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540428868506898099L), String.class), qQNTPluginMethod));
    }

    private void registerSendMsgMethod(NameSpace nameSpace, QQNTPluginMethod qQNTPluginMethod) {
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540516765012610739L), String.class, String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429220694216371L), String.class, String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429186334478003L), String.class, String.class, String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429134794870451L), String.class, String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429628716109491L), String.class, String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429590061403827L), String.class), qQNTPluginMethod));
        String strM6668 = AbstractC3056.m6668(-3540429590061403827L);
        Class cls = Integer.TYPE;
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(strM6668, String.class, cls), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429568586567347L), String.class, Object.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429508457025203L), String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429474097286835L), Object.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429474097286835L), Object.class, cls, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429444032515763L), String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540429383902973619L), String.class, String.class, Object.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427687390891699L), String.class, String.class, cls), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427657326120627L), String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427597196578483L), String.class, String.class, cls), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427575721742003L), String.class, String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427515592199859L), String.class, String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540427489822396083L), Object.class, String.class), qQNTPluginMethod));
    }

    private void registerTroopMethod(NameSpace nameSpace, QQNTPluginMethod qQNTPluginMethod) {
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540495655248350899L), String.class, String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540495620888612531L), String.class, String.class, String.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496114809851571L), Object.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496089040047795L), Object.class), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496028910505651L), String.class, String.class, Integer.TYPE), qQNTPluginMethod));
        nameSpace.setMethod(new BshMethod(QQNTPluginMethod.class.getMethod(AbstractC3056.m6668(-3540496003140701875L), String.class, String.class, Boolean.TYPE), qQNTPluginMethod));
    }

    public synchronized void addClassLoader(ClassLoader classLoader) {
        this.pluginInfo.getInterpreter().addClassLoader(classLoader);
    }

    public synchronized void eval(String str) {
        try {
            this.pluginInfo.getInterpreter().eval(str);
        } finally {
        }
    }

    public PluginInfo getJavaPluginInfo() {
        return this.pluginInfo;
    }

    public void loadPlugin() throws IOException {
        String str = this.pluginInfo.getPluginLocalPath() + AbstractC3056.m6668(-3540497639523241651L);
        if (!new File(str).exists()) {
            C5880.m11229(AbstractC3056.m6668(-3540497592278601395L));
            return;
        }
        registerPluginVariables();
        registerPluginInterfaces();
        registerPluginImports();
        loadPluginByPath(str);
        onLoad();
    }

    public synchronized void loadPluginByPath(String str) {
        try {
            this.pluginInfo.getInterpreter().eval(AbstractC0455.m1142(str));
        } finally {
        }
    }

    public void onLoad() {
        PluginManager.invokeToPluginMethod(this, AbstractC3056.m6668(-3540495869996715699L), new Object[0]);
    }

    public void stopPlugin() {
        PluginManager.invokeToPluginMethod(this, AbstractC3056.m6668(-3540495839931944627L), new Object[0]);
        this.pluginInfo.getInterpreter().getNameSpace().clear();
    }

    public String toString() {
        return AbstractC3056.m6668(-3540430985925775027L) + this.pluginInfo + AbstractC3056.m6668(-3540430878551592627L) + this.dialogItemMap + '}';
    }

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public static class FixClassLoader extends ClassLoader {
        private final List<ClassLoader> loaders;

        private FixClassLoader() {
            super(ClassLoader.getSystemClassLoader());
            ArrayList arrayList = new ArrayList();
            this.loaders = arrayList;
            arrayList.add(AbstractC6314.f17409);
            arrayList.add(AbstractC6314.f17410);
            arrayList.add(XposedBridge.class.getClassLoader());
        }

        @Override // java.lang.ClassLoader
        public Class<?> findClass(String str) throws ClassNotFoundException {
            Iterator<ClassLoader> it = this.loaders.iterator();
            while (it.hasNext()) {
                try {
                    return it.next().loadClass(str);
                } catch (Exception unused) {
                }
            }
            throw new ClassNotFoundException(str);
        }

        @Override // java.lang.ClassLoader
        public URL getResource(String str) {
            Iterator<ClassLoader> it = this.loaders.iterator();
            while (it.hasNext()) {
                URL resource = it.next().getResource(str);
                if (resource != null) {
                    return resource;
                }
            }
            return super.getResource(str);
        }

        @Override // java.lang.ClassLoader
        public Enumeration<URL> getResources(String str) throws IOException {
            ArrayList arrayList = new ArrayList();
            Iterator<ClassLoader> it = this.loaders.iterator();
            while (it.hasNext()) {
                Enumeration<URL> resources = it.next().getResources(str);
                while (resources.hasMoreElements()) {
                    arrayList.add(resources.nextElement());
                }
            }
            return Collections.enumeration(arrayList);
        }

        @Override // java.lang.ClassLoader
        public Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
            Iterator<ClassLoader> it = this.loaders.iterator();
            while (it.hasNext()) {
                try {
                    return it.next().loadClass(str);
                } catch (Exception unused) {
                }
            }
            throw new ClassNotFoundException(str);
        }

        public /* synthetic */ FixClassLoader(int i) {
            this();
        }
    }
}
