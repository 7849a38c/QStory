package net.bytebuddy.dynamic.loading;

import io.ktor.util.C4210;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import lin.xposed.hook.javaplugin.C5553;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.utility.nullability.MaybeNull;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class InjectionClassLoader extends ClassLoader {
    private final AtomicBoolean sealed;

    static {
        doRegisterAsParallelCapable();
    }

    public InjectionClassLoader(@MaybeNull ClassLoader classLoader, boolean z) {
        super(classLoader);
        this.sealed = new AtomicBoolean(z);
    }

    private static void doRegisterAsParallelCapable() {
        try {
            Method declaredMethod = ClassLoader.class.getDeclaredMethod("registerAsParallelCapable", null);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, null);
        } catch (Throwable unused) {
        }
    }

    public Class<?> defineClass(String str, byte[] bArr) {
        return defineClasses(Collections.singletonMap(str, bArr)).get(str);
    }

    public Map<String, Class<?>> defineClasses(Map<String, byte[]> map) {
        if (!this.sealed.get()) {
            return doDefineClasses(map);
        }
        C5880.m11233("Cannot inject classes into a sealed class loader");
        return null;
    }

    public abstract Map<String, Class<?>> doDefineClasses(Map<String, byte[]> map);

    public boolean isSealed() {
        return this.sealed.get();
    }

    public boolean seal() {
        return !this.sealed.getAndSet(true);
    }

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public enum Strategy implements ClassLoadingStrategy<InjectionClassLoader> {
        INSTANCE;

        public Map<TypeDescription, Class<?>> load(@MaybeNull InjectionClassLoader injectionClassLoader, Map<TypeDescription, byte[]> map) {
            if (injectionClassLoader == null) {
                C4210.m8614(map, "Cannot add types to bootstrap class loader: ");
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            HashMap map2 = new HashMap();
            for (Map.Entry<TypeDescription, byte[]> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey().getName(), entry.getValue());
                map2.put(entry.getKey().getName(), entry.getKey());
            }
            HashMap map3 = new HashMap();
            try {
                for (Map.Entry<String, Class<?>> entry2 : injectionClassLoader.defineClasses(linkedHashMap).entrySet()) {
                    map3.put(map2.get(entry2.getKey()), entry2.getValue());
                }
                return map3;
            } catch (ClassNotFoundException e) {
                C5553.m10817("Cannot load classes: ", map, e);
                return null;
            }
        }

        @Override // net.bytebuddy.dynamic.loading.ClassLoadingStrategy
        public /* bridge */ /* synthetic */ Map load(@MaybeNull ClassLoader classLoader, Map map) {
            return load((InjectionClassLoader) classLoader, (Map<TypeDescription, byte[]>) map);
        }
    }
}
