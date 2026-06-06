package p271;

import androidx.activity.AbstractC0053;
import com.google.gson.AbstractC3250;
import com.google.gson.JsonIOException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p259.C8240;
import p269.AbstractC8264;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8309 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final /* synthetic */ AbstractC3250 f22929;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final /* synthetic */ Method f22930;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final /* synthetic */ boolean f22931;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f22932;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Field f22933;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f22934;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final /* synthetic */ boolean f22935;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final /* synthetic */ AbstractC3250 f22936;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final /* synthetic */ boolean f22937;

    public C8309(String str, Field field, boolean z, Method method, AbstractC3250 abstractC3250, AbstractC3250 abstractC32502, boolean z2, boolean z3) {
        this.f22931 = z;
        this.f22930 = method;
        this.f22929 = abstractC3250;
        this.f22936 = abstractC32502;
        this.f22935 = z2;
        this.f22937 = z3;
        this.f22934 = str;
        this.f22933 = field;
        this.f22932 = field.getName();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13828(C8240 c8240, Object obj) throws IllegalAccessException {
        Object objInvoke;
        boolean z = this.f22931;
        Field field = this.f22933;
        Method method = this.f22930;
        if (z) {
            if (method == null) {
                C8291.m13820(obj, field);
            } else {
                C8291.m13820(obj, method);
            }
        }
        if (method != null) {
            try {
                objInvoke = method.invoke(obj, null);
            } catch (InvocationTargetException e) {
                throw new JsonIOException(AbstractC0053.m156("Accessor ", AbstractC8264.m13814(method, false), " threw exception"), e.getCause());
            }
        } else {
            objInvoke = field.get(obj);
        }
        if (objInvoke == obj) {
            return;
        }
        c8240.m13764(this.f22934);
        this.f22929.mo7335(c8240, objInvoke);
    }
}
