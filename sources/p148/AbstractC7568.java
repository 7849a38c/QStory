package p148;

import androidx.activity.compose.C0004;
import androidx.window.area.reflectionguard.ExtensionWindowAreaStatusRequirements;
import androidx.window.area.reflectionguard.WindowAreaComponentApi3Requirements;
import androidx.window.extensions.area.ExtensionWindowAreaPresentation;
import java.lang.reflect.Method;
import p033.AbstractC6321;

/* JADX INFO: renamed from: 飘花落叶言子兰苏哲楪世.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7568 {
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static boolean m12753(int i, Class cls) {
        if (i > 2) {
            Method[] methods = WindowAreaComponentApi3Requirements.class.getMethods();
            methods.getClass();
            for (Method method : methods) {
                if (AbstractC6321.m11835(cls.getName() + '#' + method.getName() + " is not valid", new C0004(cls, 18, method))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static boolean m12754(int i, Class cls) {
        if (i > 2) {
            Method[] methods = ExtensionWindowAreaStatusRequirements.class.getMethods();
            methods.getClass();
            for (Method method : methods) {
                if (AbstractC6321.m11835(cls.getName() + '#' + method.getName() + " is not valid", new C0004(cls, 18, method))) {
                }
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static boolean m12755(int i, Class cls) {
        if (i > 2) {
            Method[] methods = ExtensionWindowAreaPresentation.class.getMethods();
            methods.getClass();
            for (Method method : methods) {
                if (AbstractC6321.m11835(cls.getName() + '#' + method.getName() + " is not valid", new C0004(cls, 18, method))) {
                }
            }
            return true;
        }
        return false;
    }
}
