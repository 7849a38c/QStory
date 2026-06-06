package p393;

import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import top.sacz.xphelper.exception.ReflectException;

/* JADX INFO: renamed from: 飘花落叶言苏楪哲子世兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC9123 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public String f25508;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public Class f25509;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final HashMap f25504 = new HashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final HashMap f25503 = new HashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final HashMap f25505 = new HashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public List f25507 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public boolean f25506 = false;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Member m14683() {
        m14684();
        if (this.f25507.isEmpty()) {
            throw new ReflectException("can not find ".concat(mo14651()));
        }
        return (Member) this.f25507.get(0);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final AbstractC9123 m14684() {
        Class cls;
        if (!this.f25506) {
            mo14650();
            if (this.f25507.isEmpty() && (cls = this.f25509) != Object.class) {
                Class superclass = cls.getSuperclass();
                this.f25509 = superclass;
                if (this.f25508 == null) {
                    this.f25508 = superclass.getName();
                }
                return m14684();
            }
            this.f25506 = true;
            Iterator it = this.f25507.iterator();
            while (it.hasNext()) {
                XposedHelpers.callMethod((Member) it.next(), "setAccessible", new Object[]{Boolean.TRUE});
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public abstract AbstractC9123 mo14650();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public abstract String mo14651();
}
