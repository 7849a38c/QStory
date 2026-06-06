package lin.xposed.hook.util.qq;

import bsh.C2660;
import com.alibaba.fastjson2.util.C2844;
import com.bumptech.glide.AbstractC3056;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import p007.AbstractC6133;
import p032.AbstractC6310;
import p032.AbstractC6314;
import p392.C9122;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class QQMsgService {

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public interface IGetMultiMsgCallback {
        void onResult(int i, String str, ArrayList<Object> arrayList);
    }

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public interface IMsgOperateCallback {
        void onResult(int i, String str, ArrayList arrayList);
    }

    public static void deleteMsg(Object obj, ArrayList<Long> arrayList) {
        if (obj == null || arrayList == null) {
            return;
        }
        XposedHelpers.callMethod(AbstractC6133.m11554(-3540459521688489651L), AbstractC3056.m6668(-3540496089040047795L), new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540513286089100979L)), ArrayList.class, AbstractC6314.m11833(AbstractC3056.m6668(-3540513999053672115L))}, new Object[]{obj, arrayList, Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540513999053672115L))}, new InvocationHandler() { // from class: lin.xposed.hook.util.qq.QQMsgService.1
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj2, Method method, Object[] objArr) {
                return null;
            }
        })});
    }

    public static void getMsgsByMsgId(Object obj, ArrayList<Long> arrayList, IMsgOperateCallback iMsgOperateCallback) {
        try {
            AbstractC6310.m11814(AbstractC6133.m11554(-3540459521688489651L), AbstractC3056.m6668(-3540459616177770163L), Void.TYPE, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540513286089100979L)), ArrayList.class, AbstractC6314.m11833(AbstractC3056.m6668(-3540460084329205427L))}, obj, arrayList, Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540460084329205427L))}, new C2660(iMsgOperateCallback, 1)));
        } catch (Exception e) {
            C5880.m11235(e);
        }
    }

    public static void getMultiMsg(Object obj, int i, int i2, final IGetMultiMsgCallback iGetMultiMsgCallback) {
        Object msgServiceOfKernel = QQServiceTool.getMsgServiceOfKernel();
        C9122 c9122M14679 = C9122.m14679(msgServiceOfKernel);
        c9122M14679.f25499 = AbstractC3056.m6668(-3540459362774699699L);
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540513286089100979L));
        Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540459860990906035L));
        Class cls = Integer.TYPE;
        c9122M14679.m14682(clsM11833, cls, cls, clsM118332);
        c9122M14679.m14681(msgServiceOfKernel, obj, Integer.valueOf(i), Integer.valueOf(i2), Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540459860990906035L))}, new InvocationHandler() { // from class: lin.xposed.hook.util.qq.QQMsgService.3
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj2, Method method, Object[] objArr) {
                iGetMultiMsgCallback.onResult(((Integer) objArr[0]).intValue(), (String) objArr[1], (ArrayList) objArr[2]);
                return null;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object lambda$getMsgsByMsgId$1(IMsgOperateCallback iMsgOperateCallback, Object obj, Method method, Object[] objArr) {
        iMsgOperateCallback.onResult(((Integer) objArr[0]).intValue(), (String) objArr[1], (ArrayList) objArr[2]);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$recallMsg$0(Object obj, Object obj2, Long l) {
        XposedHelpers.callMethod(obj, AbstractC3056.m6668(-3540460376386981555L), new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540513286089100979L)), Long.TYPE, AbstractC6314.m11833(AbstractC3056.m6668(-3540513999053672115L))}, new Object[]{obj2, l, Proxy.newProxyInstance(AbstractC6314.f17409, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540513999053672115L))}, new InvocationHandler() { // from class: lin.xposed.hook.util.qq.QQMsgService.2
            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj3, Method method, Object[] objArr) {
                return null;
            }
        })});
    }

    public static void recallMsg(Object obj, ArrayList<Long> arrayList) {
        if (obj == null || arrayList == null) {
            return;
        }
        arrayList.forEach(new C2844(AbstractC6133.m11554(-3540459521688489651L), 4, obj));
    }

    public static void recallMsg(Object obj, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(j));
        recallMsg(obj, (ArrayList<Long>) arrayList);
    }
}
