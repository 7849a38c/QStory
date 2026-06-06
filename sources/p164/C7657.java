package p164;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import p000.AbstractC6084;
import p153.C7597;
import p161.C7633;
import p161.C7634;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子哲楪苏世兰.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C7657 extends AbstractC4921 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static Method f20792 = null;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static Constructor f20793 = null;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static Method f20794 = null;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static boolean f20795 = false;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static Class f20796;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final Constructor f20797;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final Class f20798;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final Method f20799;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final Method f20800;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final Method f20801;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final Method f20802;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final Method f20803;

    public C7657() throws NoSuchMethodException {
        Method methodMo12889;
        Constructor<?> constructor;
        Method methodM12885;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodM12885 = m12885(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodMo12889 = mo12889(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e.getClass().getName()), e);
            methodMo12889 = null;
            constructor = null;
            methodM12885 = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.f20798 = cls;
        this.f20797 = constructor;
        this.f20800 = methodM12885;
        this.f20799 = method;
        this.f20802 = method2;
        this.f20803 = method3;
        this.f20801 = methodMo12889;
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲楪苏, reason: contains not printable characters */
    public static boolean m12883(Object obj, String str, int i, boolean z) throws NoSuchMethodException {
        m12884();
        try {
            return ((Boolean) f20792.invoke(obj, str, Integer.valueOf(i), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e) {
            C5880.m11235(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲, reason: contains not printable characters */
    public static void m12884() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f20795) {
            return;
        }
        f20795 = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi21Impl", e.getClass().getName(), e);
            method = null;
            cls = null;
            method2 = null;
        }
        f20793 = constructor;
        f20796 = cls;
        f20792 = method2;
        f20794 = method;
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
    public static Method m12885(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
    public Typeface mo12886(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f20798, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f20801.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public final boolean m12887(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f20800.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractC4921
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public final Typeface mo9911(Context context, Resources resources, int i, String str) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        InputStream inputStreamOpenRawResource;
        Method method = this.f20800;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method != null) {
            try {
                objNewInstance = this.f20797.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                objNewInstance = null;
            }
            if (objNewInstance != null) {
                if (!m12887(context, objNewInstance, str, 0, -1, -1, null)) {
                    try {
                        this.f20803.invoke(objNewInstance, null);
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                } else if (m12888(objNewInstance)) {
                    return mo12886(objNewInstance);
                }
            }
        } else {
            File fileM11398 = AbstractC6084.m11398(context);
            try {
                if (fileM11398 != null) {
                    try {
                        inputStreamOpenRawResource = resources.openRawResource(i);
                        try {
                            boolean zM11414 = AbstractC6084.m11414(fileM11398, inputStreamOpenRawResource);
                            if (inputStreamOpenRawResource != null) {
                                try {
                                    inputStreamOpenRawResource.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (!zM11414) {
                                fileM11398.delete();
                                return null;
                            }
                            Typeface typefaceCreateFromFile = Typeface.createFromFile(fileM11398.getPath());
                            fileM11398.delete();
                            return typefaceCreateFromFile;
                        } catch (Throwable th) {
                            th = th;
                            Throwable th2 = th;
                            if (inputStreamOpenRawResource == null) {
                                throw th2;
                            }
                            try {
                                inputStreamOpenRawResource.close();
                                throw th2;
                            } catch (IOException unused4) {
                                throw th2;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        inputStreamOpenRawResource = null;
                    }
                }
            } catch (RuntimeException unused5) {
                fileM11398.delete();
                return null;
            } catch (Throwable th4) {
                fileM11398.delete();
                throw th4;
            }
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractC4921
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final Typeface mo9913(Context context, C7597[] c7597Arr, int i) throws IOException {
        Object objNewInstance;
        Typeface typefaceMo12886;
        boolean zBooleanValue;
        if (c7597Arr.length >= 1) {
            Method method = this.f20800;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            try {
                if (method != null) {
                    HashMap map = new HashMap();
                    for (C7597 c7597 : c7597Arr) {
                        if (c7597.f20616 == 0) {
                            Uri uri = c7597.f20621;
                            if (!map.containsKey(uri)) {
                                map.put(uri, AbstractC6084.m11391(context, uri));
                            }
                        }
                    }
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                    try {
                        objNewInstance = this.f20797.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        int length = c7597Arr.length;
                        int i2 = 0;
                        boolean z = false;
                        while (true) {
                            Method method2 = this.f20803;
                            if (i2 < length) {
                                C7597 c75972 = c7597Arr[i2];
                                ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(c75972.f20621);
                                if (byteBuffer != null) {
                                    try {
                                        zBooleanValue = ((Boolean) this.f20799.invoke(objNewInstance, byteBuffer, Integer.valueOf(c75972.f20620), null, Integer.valueOf(c75972.f20619), Integer.valueOf(c75972.f20618 ? 1 : 0))).booleanValue();
                                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                                        zBooleanValue = false;
                                    }
                                    if (!zBooleanValue) {
                                        method2.invoke(objNewInstance, null);
                                        break;
                                    }
                                    z = true;
                                }
                                i2++;
                                z = z;
                            } else if (!z) {
                                method2.invoke(objNewInstance, null);
                            } else if (m12888(objNewInstance) && (typefaceMo12886 = mo12886(objNewInstance)) != null) {
                                return Typeface.create(typefaceMo12886, i);
                            }
                        }
                    }
                } else {
                    int i3 = (i & 1) == 0 ? 400 : 700;
                    boolean z2 = (i & 2) != 0;
                    int i4 = Integer.MAX_VALUE;
                    C7597 c75973 = null;
                    for (C7597 c75974 : c7597Arr) {
                        int iAbs = (Math.abs(c75974.f20619 - i3) * 2) + (c75974.f20618 == z2 ? 0 : 1);
                        if (c75973 == null || i4 > iAbs) {
                            c75973 = c75974;
                            i4 = iAbs;
                        }
                    }
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(c75973.f20621, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(c75973.f20619).setItalic(c75973.f20618).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } finally {
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.types.AbstractC4921
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final Typeface mo9915(Context context, C7634 c7634, Resources resources, int i) throws IllegalAccessException, NoSuchMethodException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        InputStream inputStreamOpenRawResource;
        C7633[] c7633Arr = c7634.f20735;
        Method method = this.f20800;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        int i2 = 0;
        if (method == null) {
            m12884();
            try {
                Object objNewInstance2 = f20793.newInstance(null);
                for (C7633 c7633 : c7633Arr) {
                    File fileM11398 = AbstractC6084.m11398(context);
                    if (fileM11398 != null) {
                        try {
                            try {
                                inputStreamOpenRawResource = resources.openRawResource(c7633.f20729);
                                try {
                                    boolean zM11414 = AbstractC6084.m11414(fileM11398, inputStreamOpenRawResource);
                                    if (inputStreamOpenRawResource != null) {
                                        try {
                                            inputStreamOpenRawResource.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                    if (!zM11414) {
                                        fileM11398.delete();
                                        return null;
                                    }
                                    if (!m12883(objNewInstance2, fileM11398.getPath(), c7633.f20733, c7633.f20732)) {
                                        fileM11398.delete();
                                        return null;
                                    }
                                    fileM11398.delete();
                                } catch (Throwable th) {
                                    th = th;
                                    Throwable th2 = th;
                                    if (inputStreamOpenRawResource == null) {
                                        throw th2;
                                    }
                                    try {
                                        inputStreamOpenRawResource.close();
                                        throw th2;
                                    } catch (IOException unused2) {
                                        throw th2;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                inputStreamOpenRawResource = null;
                            }
                        } catch (RuntimeException unused3) {
                            fileM11398.delete();
                            return null;
                        } catch (Throwable th4) {
                            fileM11398.delete();
                            throw th4;
                        }
                    }
                }
                m12884();
                try {
                    Object objNewInstance3 = Array.newInstance((Class<?>) f20796, 1);
                    Array.set(objNewInstance3, 0, objNewInstance2);
                    return (Typeface) f20794.invoke(null, objNewInstance3);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    C5880.m11235(e);
                    return null;
                }
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException e2) {
                C5880.m11235(e2);
                return null;
            }
        }
        try {
            objNewInstance = this.f20797.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused4) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            int length = c7633Arr.length;
            while (true) {
                if (i2 < length) {
                    C7633 c76332 = c7633Arr[i2];
                    C7657 c7657 = this;
                    Context context2 = context;
                    if (c7657.m12887(context2, objNewInstance, c76332.f20734, c76332.f20730, c76332.f20733, c76332.f20732 ? 1 : 0, FontVariationAxis.fromFontVariationSettings(c76332.f20731))) {
                        i2++;
                        this = c7657;
                        context = context2;
                    } else {
                        try {
                            c7657.f20803.invoke(objNewInstance, null);
                            break;
                        } catch (IllegalAccessException | InvocationTargetException unused5) {
                        }
                    }
                } else {
                    C7657 c76572 = this;
                    if (c76572.m12888(objNewInstance)) {
                        return c76572.mo12886(objNewInstance);
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪世哲兰, reason: contains not printable characters */
    public final boolean m12888(Object obj) {
        try {
            return ((Boolean) this.f20802.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
    public Method mo12889(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }
}
