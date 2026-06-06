package lin.xposed.hook.javaplugin;

import android.os.Environment;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XC_MethodHook;
import java.io.File;
import p010.InterfaceC6156;
import p010.InterfaceC6158;
import p026.InterfaceC6290;
import p035.AbstractC6336;

/* JADX INFO: renamed from: lin.xposed.hook.javaplugin.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5553 implements InterfaceC6156, InterfaceC6158, InterfaceC6290 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f15320;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public static /* synthetic */ void m10807(Object obj, Object obj2, Object obj3) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static /* synthetic */ void m10808(Object obj, Object obj2, Object obj3) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static /* synthetic */ void m10809(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static /* synthetic */ void m10810(int i, String str) {
        throw new IllegalArgumentException(str + ((char) i));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static /* synthetic */ void m10811(int i, Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append(i);
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static /* synthetic */ void m10812() {
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static /* synthetic */ void m10813(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static /* synthetic */ void m10814(Object obj, String str) {
        throw new IllegalArgumentException((str + obj).toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public static /* synthetic */ void m10815(Object obj, Object obj2, Object obj3) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public static /* synthetic */ void m10816(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public static /* synthetic */ void m10817(String str, Object obj, Throwable th) {
        throw new IllegalStateException(str + obj, th);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public static /* synthetic */ void m10818(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalArgumentException(sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static /* synthetic */ void m10819(StringBuilder sb, Object obj, int i, Object obj2) {
        sb.append(obj);
        sb.append(i);
        sb.append(obj2);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static /* synthetic */ void m10820(StringBuilder sb, Object obj, int i, int i2) {
        sb.append(obj);
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(" defined");
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static /* synthetic */ void m10821(Object obj, Object obj2) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static /* synthetic */ void m10822(Object obj, Object obj2, Object obj3) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append((Object) " is bound to both ");
        sb.append(obj2);
        sb.append((Object) " and ");
        sb.append(obj3);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static /* synthetic */ void m10823(StringBuilder sb, Object obj, Object obj2) {
        sb.append(obj);
        sb.append(obj2);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static /* synthetic */ void m10824() {
        throw new UnsupportedOperationException();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static /* synthetic */ void m10825(Object obj, String str, Object obj2) {
        throw new IllegalStateException(str + obj + obj2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static /* synthetic */ void m10826(Object obj, String str) {
        throw new AssertionError(str + obj);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static /* synthetic */ void m10827(String str, Object obj, Throwable th) {
        throw new IllegalStateException(str + obj, th);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static /* synthetic */ void m10828(StringBuilder sb, Object obj, int i) {
        sb.append(obj);
        sb.append(i);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static /* synthetic */ void m10829(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalStateException(str + obj + obj2 + obj3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static /* synthetic */ void m10830(String str, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        throw new IllegalStateException(str + obj + obj2 + obj3 + obj4 + obj5);
    }

    @Override // p010.InterfaceC6156
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public void mo8631(XC_MethodHook.MethodHookParam methodHookParam) {
        switch (this.f15320) {
            case 0:
                OnMsgMenuCreateAPI.lambda$loadHook$2(methodHookParam);
                break;
            case 25:
                AbstractC3056.m6668(-3540643140130328243L);
                methodHookParam.getClass();
                Object obj = methodHookParam.args[0];
                AbstractC3056.m6668(-3540664284254326451L);
                obj.getClass();
                String str = (String) obj;
                Object obj2 = methodHookParam.args[1];
                AbstractC3056.m6668(-3540664614966808243L);
                obj2.getClass();
                if (!str.equals(AbstractC3056.m6668(-3540664400218443443L)) && str.equals(AbstractC3056.m6668(-3540462927597555379L))) {
                    AbstractC3056.m6668(-3540643170195099315L);
                    break;
                }
                break;
            case 27:
                methodHookParam.setResult((Object) null);
                break;
            case 28:
                methodHookParam.setResult((Object) null);
                break;
            default:
                Object result = methodHookParam.getResult();
                if (result != null) {
                    String str2 = (String) result;
                    File file = new File(str2);
                    if (!file.exists() || !file.isFile()) {
                        if (str2.startsWith(Environment.getExternalStorageDirectory().getAbsolutePath() + AbstractC3056.m6668(-3540445842217651891L) + AbstractC6336.f17463 + AbstractC3056.m6668(-3540400440118365875L))) {
                            methodHookParam.setResult(new File(Environment.getExternalStorageDirectory().getAbsolutePath() + AbstractC3056.m6668(-3540399963376996019L), file.getName()).getAbsolutePath());
                        }
                    }
                    break;
                }
                break;
        }
    }

    public /* synthetic */ C5553(int i) {
        this.f15320 = i;
    }

    @Override // p010.InterfaceC6158
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public Object mo10831(XC_MethodHook.MethodHookParam methodHookParam) {
        return (String) methodHookParam.args[1];
    }
}
