package p038;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.material.ripple.RunnableC1107;
import androidx.compose.runtime.internal.C1245;
import androidx.fragment.app.C2358;
import bsh.C2632;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3069;
import com.davemorrissey.labs.subscaleview.R;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import io.ktor.client.plugins.AbstractC3932;
import java.io.File;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.List;
import lin.xposed.hook.javaplugin.dialog.ViewOnClickListenerC5532;
import p009.InterfaceC6149;
import p010.AbstractC6151;
import p026.AbstractC6289;
import p032.AbstractC6310;
import p032.AbstractC6314;
import p032.C6312;
import p033.AbstractC6329;
import p035.AbstractC6336;
import p035.C6335;
import p053.AbstractC6557;
import p392.AbstractC9121;
import p394.C9124;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6381 extends AbstractC6289 implements InterfaceC6149 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public BitmapDrawable f17524;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final String f17525 = AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540518440049856179L));

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final String f17526 = AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540521154469187251L));

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public boolean f17523 = false;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static Method m11918() {
        C9124 c9124 = new C9124();
        c9124.m14686(AbstractC3056.m6668(-3540521601145786035L));
        c9124.m14685(AbstractC3056.m6668(-3540521979102908083L));
        c9124.f25511 = Void.TYPE;
        return c9124.m14690();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static ImageView m11919(C6381 c6381, Context context) {
        c6381.m11920();
        ImageView imageView = new ImageView(context);
        imageView.setContentDescription(AbstractC3056.m6668(-3540521648390426291L));
        imageView.setOnClickListener(new ViewOnClickListenerC3182(context, 15));
        imageView.setImageDrawable(c6381.f17524);
        return imageView;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        Member memberM11822;
        new Thread(new RunnableC1107(this, 19)).start();
        Member member = null;
        if (!AbstractC6557.m12012()) {
            C6398 c6398 = new C6398(this);
            Method methodM11817 = AbstractC6310.m11817(AbstractC3056.m6668(-3540517860229271219L), null, Void.TYPE, new Class[]{AbstractC6314.m11833(AbstractC3056.m6668(-3540517611121168051L))});
            methodM11817.setAccessible(true);
            m11797(methodM11817, new C2358(c6398, 14));
            return;
        }
        C6398 c63982 = new C6398(this);
        Method[] declaredMethods = AbstractC6314.m11833(AbstractC3056.m6668(-3540517941833649843L)).getDeclaredMethods();
        int length = declaredMethods.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                break;
            }
            Method method = declaredMethods[i2];
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 3 && parameterTypes[0] == Integer.TYPE && parameterTypes[1] == String.class) {
                member = method;
                break;
            }
            i2++;
        }
        if (member == null) {
            C2632.m5294(AbstractC3056.m6668(-3540518238186393267L));
            return;
        }
        m11797(member, new C2358(c63982, 15));
        m11797(m11918(), new C6335(8));
        int i3 = AbstractC6336.f17459;
        if (i3 >= 6458) {
            if (i3 > 5028) {
                C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540511314699112115L));
                String strM6668 = AbstractC3056.m6668(-3540511632526692019L);
                C1245 c1245 = c6312M11820.f17407;
                c1245.f3617 = strM6668;
                c1245.f3618 = new Class[]{Object.class, View.class};
                memberM11822 = c6312M11820.m11822();
            } else {
                C6312 c6312M118202 = C6312.m11820(AbstractC3056.m6668(-3540511598166953651L));
                String strM66682 = AbstractC3056.m6668(-3540511632526692019L);
                C1245 c12452 = c6312M118202.f17407;
                c12452.f3617 = strM66682;
                c12452.f3618 = new Class[]{Object.class};
                memberM11822 = c6312M118202.m11822();
            }
            m11798(memberM11822, new C6335(9));
            return;
        }
        Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540511898814664371L));
        String[] strArr = {AbstractC3056.m6668(-3540515712745623219L), AbstractC3056.m6668(-3540516498724638387L)};
        Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540514686248439475L));
        C6312 c6312M11821 = C6312.m11821(clsM118332);
        c6312M11821.f17407.f3616 = clsM11833;
        Method methodM11822 = c6312M11821.m11822();
        C6312 c6312M118212 = C6312.m11821(clsM118332);
        c6312M118212.f17407.f3616 = List.class;
        Method methodM118222 = c6312M118212.m11822();
        for (int i4 = 0; i4 < 2; i4++) {
            C6312 c6312M118203 = C6312.m11820(strArr[i4]);
            String name = methodM118222.getName();
            C1245 c12453 = c6312M118203.f17407;
            c12453.f3617 = name;
            c12453.f3616 = List.class;
            m11797(c6312M118203.m11822(), new C6399(clsM11833, methodM11822, i));
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540521094339645107L) + AbstractC3932.m8313() + AbstractC3056.m6668(-3540521270433304243L);
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo11179(C3069 c3069) {
        m11918();
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC5532(12);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m11920() {
        boolean zM11881 = AbstractC6329.m11881(AbstractC6336.f17458);
        if (this.f17524 == null || this.f17523 != zM11881) {
            String str = this.f17525;
            if (!new File(str).exists()) {
                AbstractC9121.m14675(AbstractC6336.f17458.getDrawable(R.drawable.emo_icon), str, Bitmap.CompressFormat.PNG);
                AbstractC6151.m11561(AbstractC3056.m6668(-3540521218893696691L));
            }
            String str2 = this.f17526;
            if (!new File(str2).exists()) {
                AbstractC9121.m14675(AbstractC6336.f17458.getDrawable(R.drawable.night_emo_icon), str2, Bitmap.CompressFormat.WEBP);
                AbstractC6151.m11561(AbstractC3056.m6668(-3540521717109903027L));
            }
            this.f17523 = zM11881;
            if (zM11881) {
                this.f17524 = AbstractC9121.m14663(AbstractC6336.f17458, str2);
            } else {
                this.f17524 = AbstractC9121.m14663(AbstractC6336.f17458, str);
            }
        }
    }

    @Override // p009.InterfaceC6149
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11178(C3069 c3069) {
    }
}
