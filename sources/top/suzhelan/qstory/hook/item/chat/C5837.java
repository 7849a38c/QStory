package top.suzhelan.qstory.hook.item.chat;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.AbstractC3056;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import de.robv.android.xposed.XposedBridge;
import io.ktor.client.plugins.AbstractC3932;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5143;
import lin.xposed.hook.util.qq.QQNTSendMsgUtils;
import lin.xposed.hook.util.qq.QQSessionUtils;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p028.C6297;
import p032.AbstractC6313;
import p035.AbstractC6336;
import p392.AbstractC9121;
import top.suzhelan.qstory.hook.api.C5811;

/* JADX INFO: renamed from: top.suzhelan.qstory.hook.item.chat.飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ltop/suzhelan/qstory/hook/item/chat/飘花落叶言子世苏兰楪哲;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C5837 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final long f15983 = 200;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public long f15984;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public C6297 f15985;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public int f15986;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static Drawable m11188() {
        try {
            Context context = AbstractC6336.f17458;
            int identifier = context.getResources().getIdentifier(AbstractC3056.m6668(-3540592700034404019L), AbstractC3056.m6668(-3540661952087084723L), context.getPackageName());
            if (identifier != 0) {
                return context.getDrawable(identifier);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final Bitmap m11189(C5837 c5837) {
        BitmapDrawable bitmapDrawableM14663;
        try {
            File file = new File(AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540594478150864563L)));
            if (file.exists() && (bitmapDrawableM14663 = AbstractC9121.m14663(AbstractC6336.f17458, file.getAbsolutePath())) != null) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmapDrawableM14663.getIntrinsicWidth(), bitmapDrawableM14663.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
                AbstractC3056.m6668(-3540592794523684531L);
                bitmapCreateBitmap.getClass();
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                bitmapDrawableM14663.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                bitmapDrawableM14663.draw(canvas);
                return bitmapCreateBitmap;
            }
            Drawable drawableM11188 = m11188();
            if (drawableM11188 == null) {
                return null;
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(drawableM11188.getIntrinsicWidth(), drawableM11188.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            AbstractC3056.m6668(-3540592794523684531L);
            bitmapCreateBitmap2.getClass();
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableM11188.setBounds(0, 0, canvas2.getWidth(), canvas2.getHeight());
            drawableM11188.draw(canvas2);
            return bitmapCreateBitmap2;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static final void m11190(C5837 c5837, Object obj) {
        Object objM11826;
        try {
            try {
                objM11826 = obj.getClass().getMethod(AbstractC3056.m6668(-3540515309018697395L), null).invoke(obj, null);
            } catch (Exception unused) {
                objM11826 = AbstractC6313.m11826(Object.class, AbstractC3056.m6668(-3540629615278313139L), obj);
            }
            if (objM11826 == null) {
                return;
            }
            ArrayList arrayList = (ArrayList) AbstractC6313.m11826(ArrayList.class, AbstractC3056.m6668(-3540515236004253363L), objM11826);
            Object currentContact = QQSessionUtils.getCurrentContact();
            if (arrayList == null || currentContact == null) {
                return;
            }
            Iterator it = arrayList.iterator();
            AbstractC3056.m6668(-3540419780356099763L);
            it.getClass();
            boolean z = false;
            boolean z2 = false;
            while (it.hasNext()) {
                Integer num = (Integer) AbstractC6313.m11826(Integer.TYPE, AbstractC3056.m6668(-3540515197349547699L), it.next());
                if (num != null && num.intValue() == 7) {
                    z = true;
                }
                if (num == null || num.intValue() != 2) {
                    if (num == null || num.intValue() != 5) {
                        if (num != null && num.intValue() == 10) {
                        }
                    }
                }
                z2 = true;
            }
            if (z) {
                QQNTSendMsgUtils.sendMsg(currentContact, arrayList);
                return;
            }
            if (!z2) {
                QQNTSendMsgUtils.sendMsg(currentContact, arrayList);
                return;
            }
            Long l = (Long) AbstractC6313.m11826(Long.TYPE, AbstractC3056.m6668(-3540511538037411507L), objM11826);
            long jLongValue = l != null ? l.longValue() : 0L;
            if (jLongValue != 0) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(Long.valueOf(jLongValue));
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(currentContact);
                QQNTSendMsgUtils.forwardMsg(arrayList2, currentContact, arrayList3);
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final ImageView m11191(C5837 c5837, Object obj) {
        try {
            Field[] declaredFields = obj.getClass().getDeclaredFields();
            AbstractC3056.m6668(-3540638097838722739L);
            declaredFields.getClass();
            for (Field field : declaredFields) {
                String name = field.getType().getName();
                if (name.equals(AbstractC3056.m6668(-3540594134553480883L)) || AbstractC5143.m10171(name, AbstractC3056.m6668(-3540594083013873331L), false)) {
                    field.setAccessible(true);
                    Object obj2 = field.get(obj);
                    if (obj2 != null) {
                        Method[] methods = obj2.getClass().getMethods();
                        AbstractC3056.m6668(-3540594061539036851L);
                        methods.getClass();
                        for (Method method : methods) {
                            if (AbstractC4394.m8917(method.getName(), AbstractC3056.m6668(-3540594542575374003L)) && method.getParameterCount() == 0) {
                                method.setAccessible(true);
                                Object objInvoke = method.invoke(obj2, null);
                                if (objInvoke instanceof ImageView) {
                                    return (ImageView) objInvoke;
                                }
                            }
                        }
                    }
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        this.f15985 = new C6297(AbstractC3056.m6668(-3540592858948193971L));
        new Thread(new RunnableC5840()).start();
        Method[] declaredMethods = classLoader.loadClass(AbstractC3056.m6668(-3540593919805116083L)).getDeclaredMethods();
        AbstractC3056.m6668(-3540661110273494707L);
        declaredMethods.getClass();
        for (Method method : declaredMethods) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 3 && AbstractC4394.m8917(parameterTypes[0], Integer.TYPE) && AbstractC4394.m8917(parameterTypes[2], List.class)) {
                XposedBridge.hookMethod(method, new C5811(this, 16));
                return;
            }
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540592519645777587L);
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC3182(this, 7);
    }
}
