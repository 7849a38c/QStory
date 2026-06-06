package p010;

import bsh.C2632;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import io.ktor.client.plugins.AbstractC3932;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言世兰子苏哲楪.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6153 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final String f16777 = AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540499374690029235L));

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static void m11564(String str, String str2) throws Throwable {
        File file = new File(str);
        BufferedWriter bufferedWriter = null;
        try {
            try {
                if (!file.exists()) {
                    if (!file.getParentFile().exists()) {
                        file.getParentFile().mkdirs();
                    }
                    file.createNewFile();
                }
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(str, true), StandardCharsets.UTF_8));
                try {
                    bufferedWriter2.write(str2);
                    bufferedWriter2.close();
                } catch (IOException unused) {
                    bufferedWriter = bufferedWriter2;
                    if (bufferedWriter != null) {
                        bufferedWriter.close();
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    if (bufferedWriter != null) {
                        try {
                            bufferedWriter.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static String m11565() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(AbstractC3056.m6668(-3540443540115181235L));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(AbstractC3056.m6668(-3540443488575573683L), Locale.CHINA);
        SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat(AbstractC3056.m6668(-3540443497165508275L));
        Calendar calendar = Calendar.getInstance();
        String strReplace = simpleDateFormat.format(calendar.getTime());
        String strReplace2 = simpleDateFormat2.format(calendar.getTime());
        String str = simpleDateFormat3.format(calendar.getTime());
        if (strReplace.contains(AbstractC3056.m6668(-3540443441330933427L))) {
            strReplace = strReplace.replace(AbstractC3056.m6668(-3540443441330933427L), AbstractC3056.m6668(-3540443445625900723L));
        }
        if (strReplace.contains(AbstractC3056.m6668(-3540443419856096947L))) {
            strReplace = strReplace.replace(AbstractC3056.m6668(-3540443419856096947L), AbstractC3056.m6668(-3540443406971195059L));
        }
        if (strReplace2.contains(AbstractC3056.m6668(-3540443415561129651L))) {
            strReplace2 = strReplace2.replace(AbstractC3056.m6668(-3540443415561129651L), AbstractC3056.m6668(-3540443389791325875L));
        }
        return strReplace + strReplace2 + str;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static void m11566(XC_MethodHook.MethodHookParam methodHookParam, StringBuilder sb) {
        sb.append(AbstractC3056.m6668(-3540445477145431731L));
        sb.append(methodHookParam.getResult());
        sb.append(AbstractC3056.m6668(-3540498219343826611L));
        Member member = methodHookParam.method;
        if (member instanceof Constructor) {
            Class<?>[] parameterTypes = ((Constructor) member).getParameterTypes();
            if (parameterTypes.length != 0) {
                sb.append(AbstractC3056.m6668(-3540445429900791475L));
            }
            for (int i = 0; i < parameterTypes.length; i++) {
                sb.append(parameterTypes[i].getName());
                sb.append(AbstractC3056.m6668(-3540445528685039283L));
                sb.append(methodHookParam.args[i]);
                sb.append(AbstractC3056.m6668(-3540498219343826611L));
            }
            sb.append(AbstractC3056.m6668(-3540498219343826611L));
        }
        if (member instanceof Method) {
            Class<?>[] parameterTypes2 = ((Method) member).getParameterTypes();
            if (parameterTypes2.length != 0) {
                sb.append(AbstractC3056.m6668(-3540445429900791475L));
            }
            for (int i2 = 0; i2 < parameterTypes2.length; i2++) {
                sb.append(parameterTypes2[i2].getName());
                sb.append(AbstractC3056.m6668(-3540445528685039283L));
                sb.append(methodHookParam.args[i2]);
                sb.append(AbstractC3056.m6668(-3540498219343826611L));
            }
            sb.append(AbstractC3056.m6668(-3540498219343826611L));
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static void m11567(StringBuilder sb, Field field) {
        field.setAccessible(true);
        sb.append(AbstractC3056.m6668(-3540445034763800243L));
        sb.append(Modifier.toString(field.getModifiers()));
        sb.append(AbstractC3056.m6668(-3540445567339744947L));
        sb.append(field.getType().getName().startsWith(AbstractC3056.m6668(-3540445575929679539L)) ? field.getType().getSimpleName() : field.getType().getName());
        sb.append(AbstractC3056.m6668(-3540445567339744947L));
        sb.append(field.getName());
        sb.append(AbstractC3056.m6668(-3540445528685039283L));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m11568(XC_MethodHook.MethodHookParam methodHookParam, StackTraceElement[] stackTraceElementArr, StringBuilder sb, Class cls) {
        if (stackTraceElementArr.length != 0) {
            boolean z = false;
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                if (stackTraceElement.getMethodName().equals(methodHookParam.method.getName())) {
                    z = true;
                }
                if (z) {
                    AbstractC6133.m11547(-3540498219343826611L, sb, -3540445034763800243L);
                    if (stackTraceElement.getMethodName().equals(methodHookParam.method.getName())) {
                        sb.append(cls.getName());
                        sb.append(AbstractC3056.m6668(-3540499069747351219L));
                        sb.append(methodHookParam.method.getName());
                        sb.append(AbstractC3056.m6668(-3540526136631250611L));
                        sb.append(stackTraceElement.getLineNumber());
                        AbstractC6133.m11547(-3540524461594005171L, sb, -3540445378361183923L);
                    } else if (stackTraceElement.getClassName().equals(cls.getName())) {
                        sb.append(stackTraceElement);
                        sb.append(AbstractC3056.m6668(-3540445352591380147L));
                    } else {
                        sb.append(stackTraceElement);
                    }
                }
            }
        } else {
            sb.append(AbstractC3056.m6668(-3540447130707840691L));
        }
        sb.append(AbstractC3056.m6668(-3540447053398429363L));
        sb.append(AbstractC3056.m6668(-3540445086303407795L));
        m11564(f16777 + AbstractC3056.m6668(-3540445069123538611L) + cls.getName() + AbstractC3056.m6668(-3540499069747351219L) + methodHookParam.method.getName() + AbstractC3056.m6668(-3540446821470195379L), sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m11569(Object obj) {
        if (obj == null) {
            C2632.m5294(AbstractC3056.m6668(-3540443900892434099L));
            return;
        }
        StringBuilder sb = new StringBuilder(m11565());
        AbstractC6133.m11547(-3540443849352826547L, sb, -3540446318959021747L);
        Class<?> cls = obj.getClass();
        for (Field field : cls.getDeclaredFields()) {
            m11567(sb, field);
            try {
                if (Modifier.toString(field.getModifiers()).contains(AbstractC3056.m6668(-3540446280304316083L))) {
                    Object obj2 = field.get(null);
                    if (obj2 == null || !obj2.getClass().getSimpleName().matches(AbstractC3056.m6668(-3540446250239545011L))) {
                        sb.append(obj2);
                    } else {
                        sb.append(AbstractC3056.m6668(-3540504124923858611L));
                        sb.append(obj2);
                        sb.append(AbstractC3056.m6668(-3540504124923858611L));
                    }
                } else {
                    Object obj3 = field.get(obj);
                    if (obj3 == null || !obj3.getClass().getSimpleName().matches(AbstractC3056.m6668(-3540446250239545011L))) {
                        if (field.getType().isArray()) {
                            sb.append(AbstractC3056.m6668(-3540446164340199091L));
                            sb.append(Array.getLength(obj3));
                        }
                        sb.append(obj3);
                    } else {
                        sb.append(AbstractC3056.m6668(-3540504124923858611L));
                        sb.append(obj3);
                        sb.append(AbstractC3056.m6668(-3540504124923858611L));
                    }
                }
            } catch (Exception e) {
                sb.append(AbstractC3056.m6668(-3540446679736274611L));
                sb.append(e);
            }
            sb.append(AbstractC3056.m6668(-3540475159664414387L));
            sb.append(AbstractC3056.m6668(-3540498219343826611L));
        }
        sb.append(AbstractC3056.m6668(-3540446628196667059L));
        m11564(f16777 + AbstractC3056.m6668(-3540446855829933747L) + cls.getName() + AbstractC3056.m6668(-3540446821470195379L), sb.toString());
    }
}
