package top.suzhelan.qstory.hook.item;

import android.graphics.Bitmap;
import android.view.ViewParent;
import android.widget.LinearLayout;
import androidx.compose.ui.platform.RunnableC1898;
import bsh.C2632;
import com.alibaba.fastjson2.InterfaceC2915;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import de.robv.android.xposed.XC_MethodHook;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC4346;
import kotlin.reflect.jvm.internal.AbstractC5061;
import kotlin.text.AbstractC5138;
import lin.xposed.hook.util.qq.QQEnvTool;
import lin.xposed.hook.view.main.itemview.info.DirectoryUiInfo;
import lin.xposed.hook.view.main.itemview.info.ItemUiInfo;
import lin.xposed.hook.view.main.itemview.info.ItemUiInfoGroupWrapper;
import p007.AbstractC6133;
import p010.AbstractC6153;
import p010.InterfaceC6156;
import p026.InterfaceC6290;
import p032.AbstractC6310;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p217.InterfaceC7962;
import p392.AbstractC9118;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5880 implements InterfaceC6290, InterfaceC7962, InterfaceC6156 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16052;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static /* synthetic */ void m11223(Object obj, String str) throws IOException {
        throw new IOException(str + obj);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static /* synthetic */ void m11224(Object obj) {
        throw new AssertionError(obj);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static /* synthetic */ void m11225(int i, String str) {
        throw new IllegalStateException(str + i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static /* synthetic */ void m11226() {
        throw new IllegalArgumentException();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static /* synthetic */ void m11227(String str) {
        throw new UnsupportedOperationException(str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static /* synthetic */ void m11228(Object obj) {
        throw new IllegalStateException(obj.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static /* synthetic */ void m11229(String str) throws IOException {
        throw new IOException(str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static /* synthetic */ void m11230(String str) {
        throw new IllegalArgumentException(str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static /* synthetic */ void m11231(Object obj, String str, Object obj2) {
        throw new IllegalStateException((str + obj + obj2).toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static /* synthetic */ void m11232(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static /* synthetic */ void m11233(String str) {
        throw new IllegalStateException(str);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static /* synthetic */ void m11234(StringBuilder sb, int i) {
        sb.append(i);
        throw new IllegalArgumentException(sb.toString().toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static /* synthetic */ void m11235(Throwable th) {
        throw new RuntimeException(th);
    }

    @Override // p217.InterfaceC7962
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int mo11236(int i, List list) {
        AbstractC3056.m6668(-3540421790400794291L);
        list.getClass();
        Object obj = list.get(i);
        if (obj instanceof ItemUiInfoGroupWrapper) {
            return 3;
        }
        if (obj instanceof DirectoryUiInfo) {
            return 2;
        }
        return obj instanceof ItemUiInfo ? 1 : 4;
    }

    @Override // p026.InterfaceC6290
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public void mo1469(XC_MethodHook.MethodHookParam methodHookParam) throws IOException {
        long j;
        String string;
        int i = 9;
        int i2 = 0;
        switch (this.f16052) {
            case 0:
                String str = AbstractC6153.f16777;
                if (Modifier.toString(methodHookParam.method.getModifiers()).contains(AbstractC3056.m6668(-3540446280304316083L))) {
                    StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                    StringBuilder sb = new StringBuilder(AbstractC6153.m11565());
                    AbstractC6133.m11547(-3540443849352826547L, sb, -3540446318959021747L);
                    Class<?> declaringClass = methodHookParam.method.getDeclaringClass();
                    Field[] declaredFields = declaringClass.getDeclaredFields();
                    int length = declaredFields.length;
                    while (i2 < length) {
                        Field field = declaredFields[i2];
                        AbstractC6153.m11567(sb, field);
                        try {
                            j = -3540498219343826611L;
                            try {
                                if (Modifier.toString(field.getModifiers()).contains(AbstractC3056.m6668(-3540446280304316083L))) {
                                    Object obj = field.get(null);
                                    if (obj == null || !obj.getClass().getSimpleName().matches(AbstractC3056.m6668(-3540446250239545011L))) {
                                        sb.append(obj);
                                    } else {
                                        sb.append(AbstractC3056.m6668(-3540504124923858611L));
                                        sb.append(obj);
                                        sb.append(AbstractC3056.m6668(-3540504124923858611L));
                                    }
                                } else if (field.getType().getSimpleName().matches(AbstractC3056.m6668(-3540446250239545011L))) {
                                    sb.append(AbstractC3056.m6668(-3540504124923858611L));
                                    sb.append(AbstractC3056.m6668(-3540446812880260787L));
                                    sb.append(AbstractC3056.m6668(-3540504124923858611L));
                                } else {
                                    sb.append(AbstractC3056.m6668(-3540446739865816755L));
                                }
                            } catch (Exception e) {
                                e = e;
                                sb.append(AbstractC3056.m6668(-3540446709801045683L));
                                sb.append(e);
                            }
                        } catch (Exception e2) {
                            e = e2;
                            j = -3540498219343826611L;
                        }
                        sb.append(AbstractC3056.m6668(-3540475159664414387L));
                        sb.append(AbstractC3056.m6668(j));
                        i2++;
                    }
                    AbstractC6153.m11566(methodHookParam, sb);
                    sb.append(AbstractC3056.m6668(-3540447199427317427L));
                    AbstractC6153.m11568(methodHookParam, stackTrace, sb, declaringClass);
                } else {
                    StackTraceElement[] stackTrace2 = new Throwable().getStackTrace();
                    StringBuilder sb2 = new StringBuilder(AbstractC6153.m11565());
                    AbstractC6133.m11547(-3540443849352826547L, sb2, -3540446318959021747L);
                    Class<?> cls = methodHookParam.thisObject.getClass();
                    Field[] declaredFields2 = cls.getDeclaredFields();
                    int length2 = declaredFields2.length;
                    while (i2 < length2) {
                        Field field2 = declaredFields2[i2];
                        AbstractC6153.m11567(sb2, field2);
                        try {
                            if (Modifier.toString(field2.getModifiers()).contains(AbstractC3056.m6668(-3540446280304316083L))) {
                                Object obj2 = field2.get(null);
                                if (obj2 == null || !obj2.getClass().getSimpleName().matches(AbstractC3056.m6668(-3540446250239545011L))) {
                                    sb2.append(obj2);
                                } else {
                                    sb2.append(AbstractC3056.m6668(-3540504124923858611L));
                                    sb2.append(obj2);
                                    sb2.append(AbstractC3056.m6668(-3540504124923858611L));
                                }
                            } else {
                                Object obj3 = field2.get(methodHookParam.thisObject);
                                if (obj3 == null || !obj3.getClass().getSimpleName().matches(AbstractC3056.m6668(-3540446250239545011L))) {
                                    sb2.append(obj3);
                                } else {
                                    sb2.append(AbstractC3056.m6668(-3540504124923858611L));
                                    sb2.append(obj3);
                                    sb2.append(AbstractC3056.m6668(-3540504124923858611L));
                                }
                            }
                        } catch (Exception e3) {
                            sb2.append(AbstractC3056.m6668(-3540446679736274611L));
                            sb2.append(e3);
                        }
                        sb2.append(AbstractC3056.m6668(-3540475159664414387L));
                        sb2.append(AbstractC3056.m6668(-3540498219343826611L));
                        i2++;
                    }
                    AbstractC6153.m11566(methodHookParam, sb2);
                    sb2.append(AbstractC3056.m6668(-3540445511505170099L));
                    AbstractC6153.m11568(methodHookParam, stackTrace2, sb2, cls);
                }
                Object obj4 = methodHookParam.thisObject;
                AbstractC3056.m6668(-3540625620958727859L);
                obj4.getClass();
                Class clsM14655 = AbstractC9118.m14655(AbstractC3056.m6668(-3540625573714087603L));
                clsM14655.getClass();
                AbstractC6153.m11569(AbstractC5061.m10024(clsM14655, null, obj4));
                return;
            case 1:
                Object obj5 = methodHookParam.args[0];
                String str2 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540492081835560627L), obj5);
                String str3 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540629271680929459L), obj5);
                if (str2 == null || str3 == null || !C5882.m11237(str2, str3)) {
                    return;
                }
                AbstractC6313.m11830(obj5, AbstractC3056.m6668(-3540492081835560627L), String.class, C5882.m11238(str3));
                return;
            case 2:
                Object obj6 = methodHookParam.args[1];
                String str4 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540629220141321907L), obj6);
                String str5 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540629748422299315L), obj6);
                if (str4 == null || str5 == null || !C5882.m11237(str4, str5)) {
                    return;
                }
                AbstractC6313.m11830(obj6, AbstractC3056.m6668(-3540629220141321907L), String.class, C5882.m11238(str5));
                return;
            case 3:
                Object obj7 = methodHookParam.args[0];
                String str6 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540492081835560627L), obj7);
                if (str6 == null || !str6.endsWith(AbstractC3056.m6668(-3540628928083545779L))) {
                    return;
                }
                AbstractC6313.m11830(obj7, AbstractC3056.m6668(-3540492081835560627L), String.class, AbstractC5138.m10128(str6, AbstractC3056.m6668(-3540628928083545779L), AbstractC3056.m6668(-3540629688292757171L)));
                return;
            case 4:
                Object obj8 = methodHookParam.args[1];
                String str7 = (String) AbstractC6313.m11826(String.class, AbstractC3056.m6668(-3540629220141321907L), obj8);
                if (str7 == null || !str7.endsWith(AbstractC3056.m6668(-3540628928083545779L))) {
                    return;
                }
                AbstractC6313.m11830(obj8, AbstractC3056.m6668(-3540629220141321907L), String.class, AbstractC5138.m10128(str7, AbstractC3056.m6668(-3540628928083545779L), AbstractC3056.m6668(-3540629688292757171L)));
                return;
            case 5:
                Object result = methodHookParam.getResult();
                HashMap map = result instanceof HashMap ? (HashMap) result : null;
                if (map == null) {
                    return;
                }
                HashMap map2 = new HashMap();
                for (Map.Entry entry : map.entrySet()) {
                    String str8 = (String) entry.getKey();
                    map2.put(str8, ((String) entry.getValue()) + '(' + QQEnvTool.getUinFromUid(str8) + ')');
                }
                methodHookParam.setResult(map2);
                return;
            case 6:
                JSONObject jSONObjectM6316 = InterfaceC2915.m6316(methodHookParam.args[1].toString());
                JSONArray jSONArray = jSONObjectM6316.getJSONArray(AbstractC3056.m6668(-3540451052012981939L));
                if (jSONArray == null) {
                    return;
                }
                int size = jSONArray.size();
                while (i2 < size) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    if (jSONObject == null || (string = jSONObject.getString(AbstractC3056.m6668(-3540433554316218035L))) == null) {
                        return;
                    }
                    if (string.equals(AbstractC3056.m6668(-3540633158626332339L))) {
                        String string2 = jSONObject.getString(AbstractC3056.m6668(-3540525234688118451L));
                        if (string2 == null || string2.length() == 0) {
                            string2 = QQEnvTool.getUinFromUid(jSONObject.getString(AbstractC3056.m6668(-3540442814265708211L)));
                        }
                        String string3 = jSONObject.getString(AbstractC3056.m6668(-3540633162921299635L));
                        jSONObject.remove(AbstractC3056.m6668(-3540633162921299635L));
                        jSONObject.put(AbstractC3056.m6668(-3540633162921299635L), string3 + '(' + string2 + ')');
                    }
                    i2++;
                }
                methodHookParam.args[1] = jSONObjectM6316.toString();
                return;
            case 7:
                Object objM11825 = AbstractC6313.m11825(AbstractC6314.m11833(AbstractC3056.m6668(-3540635181555928755L)), methodHookParam.thisObject);
                if (objM11825 == null) {
                    return;
                }
                Object objM11813 = AbstractC6310.m11813(ViewParent.class, AbstractC3056.m6668(-3540637642572189363L), objM11825);
                LinearLayout linearLayout = objM11813 instanceof LinearLayout ? (LinearLayout) objM11813 : null;
                if (linearLayout == null) {
                    C2632.m5294(AbstractC3056.m6668(-3540637616802385587L));
                    return;
                }
                int childCount = linearLayout.getChildCount();
                while (i2 < childCount) {
                    if (linearLayout.getChildAt(i2).getVisibility() != 8) {
                        linearLayout.getChildAt(i2).setVisibility(8);
                    }
                    i2++;
                }
                if (linearLayout.getVisibility() != 8) {
                    linearLayout.setVisibility(8);
                    return;
                }
                return;
            case 8:
                Object obj9 = methodHookParam.args[0];
                Boolean bool = obj9 instanceof Boolean ? (Boolean) obj9 : null;
                if (bool == null || !bool.booleanValue()) {
                    return;
                }
                methodHookParam.args[0] = Boolean.FALSE;
                return;
            case 9:
                Object obj10 = methodHookParam.args[1];
                AbstractC3056.m6668(-3540632557330910899L);
                obj10.getClass();
                long jLongValue = ((Long) obj10).longValue();
                if ((jLongValue & 512) == 0) {
                    methodHookParam.args[1] = Long.valueOf(jLongValue | 512);
                    return;
                }
                return;
            case 10:
                methodHookParam.setResult((Object) null);
                return;
            case 11:
                Object obj11 = methodHookParam.args[0];
                AbstractC3056.m6668(-3540621987416395443L);
                obj11.getClass();
                int iIntValue = ((Integer) obj11).intValue();
                Object obj12 = methodHookParam.args[1];
                Object obj13 = methodHookParam.thisObject;
                AbstractC3056.m6668(-3540625620958727859L);
                obj13.getClass();
                String str9 = (String) AbstractC5061.m10024(null, AbstractC3056.m6668(-3540525217508249267L), obj13);
                if (iIntValue == 9) {
                    Object obj14 = methodHookParam.thisObject;
                    AbstractC3056.m6668(-3540625620958727859L);
                    obj14.getClass();
                    String strM6668 = AbstractC3056.m6668(-3540525217508249267L);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(AbstractC3056.m6668(-3540577135072923315L));
                    sb3.append(obj12);
                    AbstractC5061.m10018(obj14, strM6668, AbstractC6133.m11557(-3540577126482988723L, sb3, str9));
                    return;
                }
                return;
            case 12:
                Object[] objArr = methodHookParam.args;
                AbstractC3056.m6668(-3540608187686473395L);
                objArr.getClass();
                Object objM8848 = AbstractC4346.m8848(objArr);
                String str10 = objM8848 instanceof String ? (String) objM8848 : null;
                if (str10 == null) {
                    return;
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(64, 64, Bitmap.Config.ARGB_8888);
                bitmapCreateBitmap.eraseColor(0);
                AbstractC3056.m6668(-3540581305486167731L);
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(new File(str10));
                    try {
                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                        return;
                    } finally {
                    }
                } finally {
                    bitmapCreateBitmap.recycle();
                }
            case 13:
                Object[] objArr2 = methodHookParam.args;
                AbstractC3056.m6668(-3540608187686473395L);
                objArr2.getClass();
                Object objM8845 = AbstractC4346.m8845(0, objArr2);
                String str11 = objM8845 instanceof String ? (String) objM8845 : null;
                if (str11 == null) {
                    return;
                }
                Object[] objArr3 = methodHookParam.args;
                AbstractC3056.m6668(-3540608187686473395L);
                objArr3.getClass();
                Object objM88452 = AbstractC4346.m8845(1, objArr3);
                Bitmap bitmap = objM88452 instanceof Bitmap ? (Bitmap) objM88452 : null;
                if (bitmap == null) {
                    return;
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(str11);
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream2);
                    fileOutputStream2.close();
                    methodHookParam.setResult(Boolean.TRUE);
                    return;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC3065.m6841(fileOutputStream2, th);
                        throw th2;
                    }
                }
        }
        while (QQEnvTool.getCurrentUin() == null) {
            try {
                Thread.sleep(50L);
            } catch (InterruptedException unused) {
            }
        }
        new Thread(new RunnableC1898(i)).start();
    }
}
