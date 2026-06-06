package p400;

import io.ktor.client.plugins.api.C3885;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.event.C5745;
import org.slf4j.helpers.AbstractC5749;
import org.slf4j.helpers.C5747;
import org.slf4j.helpers.C5748;
import org.slf4j.helpers.C5750;
import org.slf4j.helpers.NOPLogger;
import p355.C8890;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言苏楪子哲兰世.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9151 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final String[] f25551;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static volatile C5750 f25552;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static volatile int f25555;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C5750 f25554 = new C5750(1);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C5750 f25553 = new C5750(0);

    static {
        String property;
        try {
            property = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property != null) {
            property.equalsIgnoreCase("true");
        }
        f25551 = new String[]{"2.0"};
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static void m14705(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.isEmpty()) {
            return;
        }
        AbstractC5749.m11080("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            AbstractC5749.m11080("Ignoring binding found at [" + ((URL) it.next()) + "]");
        }
        AbstractC5749.m11080("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static void m14706(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            C5880.m11233("No providers were found which is impossible after successful initialization.");
            return;
        }
        if (arrayList.size() > 1) {
            AbstractC5749.m11081("Actual provider is of type [" + arrayList.get(0) + "]");
            return;
        }
        AbstractC5749.m11085("Connected with provider of type [" + ((C5750) arrayList.get(0)).getClass().getName() + "]");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static void m14707() {
        C5750 c5750 = f25554;
        synchronized (c5750) {
            try {
                ((C5747) c5750.f15752).f15742 = true;
                C5747 c5747 = (C5747) c5750.f15752;
                c5747.getClass();
                for (C5748 c5748 : new ArrayList(c5747.f15740.values())) {
                    c5748.f15747 = m14709(c5748.f15749);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = ((C5747) f25554.f15752).f15741;
        int size = linkedBlockingQueue.size();
        ArrayList<C5745> arrayList = new ArrayList(128);
        int i = 0;
        while (linkedBlockingQueue.drainTo(arrayList, 128) != 0) {
            for (C5745 c5745 : arrayList) {
                if (c5745 != null) {
                    C5748 c57482 = c5745.f15738;
                    String str = c57482.f15749;
                    if (c57482.f15747 == null) {
                        C5880.m11233("Delegate logger cannot be null at this state.");
                        return;
                    } else if (!(c57482.f15747 instanceof NOPLogger)) {
                        if (!c57482.m11078()) {
                            AbstractC5749.m11080(str);
                        } else if (c57482.isEnabledForLevel(c5745.f15739) && c57482.m11078()) {
                            try {
                                c57482.f15744.invoke(c57482.f15747, c5745);
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                            }
                        }
                    }
                }
                int i2 = i + 1;
                if (i == 0) {
                    if (c5745.f15738.m11078()) {
                        AbstractC5749.m11080("A number (" + size + ") of logging calls during the initialization phase have been intercepted and are");
                        AbstractC5749.m11080("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        AbstractC5749.m11080("See also https://www.slf4j.org/codes.html#replay");
                    } else if (!(c5745.f15738.f15747 instanceof NOPLogger)) {
                        AbstractC5749.m11080("The following set of substitute loggers may have been accessed");
                        AbstractC5749.m11080("during the initialization phase. Logging calls during this");
                        AbstractC5749.m11080("phase were not honored. However, subsequent logging calls to these");
                        AbstractC5749.m11080("loggers will work as normally expected.");
                        AbstractC5749.m11080("See also https://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                i = i2;
            }
            arrayList.clear();
        }
        C5747 c57472 = (C5747) f25554.f15752;
        c57472.f15740.clear();
        c57472.f15741.clear();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final void m14708() {
        try {
            ArrayList arrayListM14710 = m14710();
            m14711(arrayListM14710);
            if (arrayListM14710.isEmpty()) {
                f25555 = 4;
                AbstractC5749.m11080("No SLF4J providers were found.");
                AbstractC5749.m11080("Defaulting to no-operation (NOP) logger implementation");
                AbstractC5749.m11080("See https://www.slf4j.org/codes.html#noProviders for further details.");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    ClassLoader classLoader = AbstractC9151.class.getClassLoader();
                    Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
                    while (systemResources.hasMoreElements()) {
                        linkedHashSet.add(systemResources.nextElement());
                    }
                } catch (IOException e) {
                    AbstractC5749.m11083("Error getting resources from path", e);
                }
                m14705(linkedHashSet);
            } else {
                f25552 = (C5750) arrayListM14710.get(0);
                f25552.getClass();
                f25555 = 3;
                m14706(arrayListM14710);
            }
            m14707();
            if (f25555 == 3) {
                try {
                    switch (f25552.f15753) {
                        case 0:
                            boolean z = false;
                            for (String str : f25551) {
                                if ("2.0.99".startsWith(str)) {
                                    z = true;
                                }
                            }
                            if (z) {
                                return;
                            }
                            AbstractC5749.m11080("The requested version 2.0.99 by your slf4j provider is not compatible with " + Arrays.asList(f25551).toString());
                            AbstractC5749.m11080("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
                            return;
                        default:
                            throw new UnsupportedOperationException();
                    }
                } catch (Throwable th) {
                    AbstractC5749.m11083("Unexpected problem occurred during version sanity check", th);
                }
            }
        } catch (Exception e2) {
            f25555 = 2;
            AbstractC5749.m11083("Failed to instantiate SLF4J LoggerFactory", e2);
            C8890.m14523("Unexpected initialization failure", e2);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static InterfaceC9153 m14709(String str) {
        C5750 c5750;
        InterfaceC9154 interfaceC9154;
        if (f25555 == 0) {
            synchronized (AbstractC9151.class) {
                try {
                    if (f25555 == 0) {
                        f25555 = 1;
                        m14708();
                    }
                } finally {
                }
            }
        }
        int i = f25555;
        if (i != 1) {
            c5750 = null;
            if (i == 2) {
                C5880.m11233("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
            } else if (i == 3) {
                c5750 = f25552;
            } else if (i == 4) {
                c5750 = f25553;
            } else {
                C5880.m11233("Unreachable code");
            }
        } else {
            c5750 = f25554;
        }
        switch (c5750.f15753) {
            case 0:
                interfaceC9154 = (C3885) c5750.f15752;
                break;
            default:
                interfaceC9154 = (C5747) c5750.f15752;
                break;
        }
        return interfaceC9154.mo8286(str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static ArrayList m14710() {
        ArrayList arrayList = new ArrayList();
        final ClassLoader classLoader = AbstractC9151.class.getClassLoader();
        String property = System.getProperty("slf4j.provider");
        C5750 c5750 = null;
        if (property != null && !property.isEmpty()) {
            try {
                AbstractC5749.m11081("Attempting to load provider \"" + property + "\" specified via \"slf4j.provider\" system property");
                c5750 = (C5750) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (ClassCastException e) {
                AbstractC5749.m11083("Specified SLF4JServiceProvider (" + property + ") does not implement SLF4JServiceProvider interface", e);
            } catch (ClassNotFoundException e2) {
                e = e2;
                AbstractC5749.m11083("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (IllegalAccessException e3) {
                e = e3;
                AbstractC5749.m11083("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InstantiationException e4) {
                e = e4;
                AbstractC5749.m11083("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (NoSuchMethodException e5) {
                e = e5;
                AbstractC5749.m11083("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            } catch (InvocationTargetException e6) {
                e = e6;
                AbstractC5749.m11083("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e);
            }
        }
        if (c5750 != null) {
            arrayList.add(c5750);
            return arrayList;
        }
        Iterator it = (System.getSecurityManager() == null ? ServiceLoader.load(C5750.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: 飘花落叶言苏楪子哲兰世.飘花落叶言子楪世哲苏兰
            @Override // java.security.PrivilegedAction
            public final Object run() {
                return ServiceLoader.load(C5750.class, classLoader);
            }
        })).iterator();
        while (it.hasNext()) {
            try {
                arrayList.add((C5750) it.next());
            } catch (ServiceConfigurationError e7) {
                AbstractC5749.m11084("A service provider failed to instantiate:\n" + e7.getMessage());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static void m14711(ArrayList arrayList) {
        if (arrayList.size() > 1) {
            AbstractC5749.m11080("Class path contains multiple SLF4J providers.");
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                AbstractC5749.m11080("Found provider [" + ((C5750) it.next()) + "]");
            }
            AbstractC5749.m11080("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }
}
