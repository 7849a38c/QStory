package p075;

import android.content.Context;
import android.os.Handler;
import androidx.appcompat.app.RunnableC0100;
import androidx.fragment.app.AbstractC2313;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson2.JSONObject;
import com.bumptech.glide.AbstractC3056;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutorService;
import kotlin.coroutines.InterfaceC4360;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf$ReturnValueStatus;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4721;
import kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4722;
import lin.xposed.hook.util.qq.QQEnvTool;
import lin.xposed.hook.view.main.itemview.Update;
import p010.AbstractC6154;
import p035.AbstractC6336;
import p089.C7176;
import p218.InterfaceC7968;
import p227.C8003;
import p228.C8022;
import p228.C8032;
import p228.InterfaceC8028;
import p228.InterfaceC8029;
import p230.C8048;
import p230.C8049;
import p232.InterfaceC8052;
import p232.InterfaceC8059;
import p232.InterfaceC8065;
import p232.InterfaceC8068;
import p331.C8795;
import p331.C8796;
import p335.AbstractC8800;
import p342.AbstractC8813;
import p342.C8817;
import p342.RunnableC8816;
import p348.InterfaceC8855;
import p349.C8861;
import retrofit2.C5754;
import retrofit2.InterfaceC5777;
import retrofit2.InterfaceC5794;
import top.suzhelan.qstory.entity.QSResult;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世楪哲苏子兰.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C6957 implements InterfaceC4722, InterfaceC8029, InterfaceC7968, InterfaceC8065, InterfaceC8052, InterfaceC8059, InterfaceC4360, InterfaceC5794 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static volatile C6957 f18645;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f18646;

    public C6957() {
        this.f18646 = 25;
        Update.detectUpdates();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static boolean m12246() {
        String currentUin = QQEnvTool.getCurrentUin();
        C8795 c8795 = new C8795();
        c8795.f24758 = AbstractC3056.m6668(-3540499731172314803L);
        c8795.f24757 = AbstractC3056.m6668(-3540653606965628595L);
        c8795.f24756 = 0;
        c8795.f24755 = AbstractC3056.m6668(-3540653606965628595L);
        C8795 c87952 = (C8795) new C8817().m14462(C8795.class, AbstractC3056.m6668(-3540653632735432371L));
        if (c87952 != null) {
            c8795 = c87952;
        }
        return AbstractC4394.m8917(currentUin, c8795.f24758);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static C8795 m12247() {
        m12248();
        Object obj = C8861.m14503().m14491().execute().f15756;
        obj.getClass();
        C8795 c8795 = (C8795) ((QSResult) obj).getData();
        c8795.getClass();
        AbstractC3056.m6668(-3540653654210268851L);
        new C8817().m14461(c8795, AbstractC3056.m6668(-3540653632735432371L));
        if (m12246()) {
            return c8795;
        }
        C8817 c8817 = new C8817();
        String strM6668 = AbstractC3056.m6668(-3540432321660604083L);
        AbstractC3056.m6668(-3540535808897601203L);
        c8817.f24809.remove(strM6668);
        return m12247();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static void m12248() {
        InterfaceC8855 interfaceC8855M14503 = C8861.m14503();
        Object obj = interfaceC8855M14503.m14490().execute().f15756;
        obj.getClass();
        if (!((Boolean) ((QSResult) obj).getData()).booleanValue()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AbstractC3056.m6668(-3540525234688118451L), QQEnvTool.getCurrentUin());
            Object obj2 = interfaceC8855M14503.m14488(jSONObject).execute().f15756;
            obj2.getClass();
            C8796 c8796 = (C8796) ((QSResult) obj2).getData();
            c8796.getClass();
            AbstractC3056.m6668(-3540432321660604083L);
            new C8817().m14461(c8796, AbstractC3056.m6668(-3540432321660604083L));
        }
        Context context = AbstractC6336.f17458;
        ExecutorService executorService = AbstractC8800.f24774;
        executorService.execute(new RunnableC0100(context, 3));
        Handler handler = AbstractC8813.f24800;
        context.getClass();
        C7176 c7176 = new C7176(22);
        AbstractC3056.m6668(-3540495801277238963L);
        AbstractC3056.m6668(-3540719019317546675L);
        executorService.execute(new RunnableC8816(context, 0, c7176));
    }

    @Override // p218.InterfaceC7968
    public Object create() {
        try {
            return new C8049(MessageDigest.getInstance("SHA-256"));
        } catch (NoSuchAlgorithmException e) {
            C5880.m11235(e);
            return null;
        }
    }

    @Override // retrofit2.InterfaceC5794
    public void onFailure(InterfaceC5777 interfaceC5777, Throwable th) {
        AbstractC3056.m6668(-3540416735224286899L);
        AbstractC3056.m6668(-3540417254915329715L);
        String strM6668 = AbstractC3056.m6668(-3540653366447460019L);
        String str = AbstractC6154.f16778;
        AbstractC6154.m11574(strM6668, th.toString(), th, true);
    }

    @Override // retrofit2.InterfaceC5794
    public void onResponse(InterfaceC5777 interfaceC5777, C5754 c5754) {
        AbstractC3056.m6668(-3540416735224286899L);
        AbstractC3056.m6668(-3540417254915329715L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public boolean mo12250(CharSequence charSequence) {
        return false;
    }

    @Override // p232.InterfaceC8065
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public void mo12251(InterfaceC8068 interfaceC8068) {
        interfaceC8068.mo6730();
    }

    @Override // kotlin.reflect.jvm.internal.impl.protobuf.InterfaceC4722
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public InterfaceC4721 mo9277(int i) {
        return ProtoBuf$ReturnValueStatus.valueOf(i);
    }

    @Override // p228.InterfaceC8029
    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲 */
    public InterfaceC8028 mo316(C8022 c8022) {
        return new C8003(c8022.m13471(C8032.class, InputStream.class), 0);
    }

    public /* synthetic */ C6957(int i) {
        this.f18646 = i;
    }

    public C6957(C8048 c8048, AbstractC2313 abstractC2313) {
        this.f18646 = 16;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    private final void m12249(Object obj) {
    }

    @Override // p232.InterfaceC8052
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public void mo12252(FragmentActivity fragmentActivity) {
    }

    @Override // p232.InterfaceC8065
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public void mo12253(InterfaceC8068 interfaceC8068) {
    }
}
