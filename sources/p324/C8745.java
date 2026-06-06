package p324;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.compose.material.ripple.RunnableC1107;
import androidx.compose.runtime.internal.C1245;
import bsh.C2632;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import io.ktor.client.plugins.AbstractC3932;
import java.io.File;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.description.method.MethodDescription;
import p026.AbstractC6289;
import p026.C6291;
import p026.InterfaceC6290;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p032.C6312;
import p035.AbstractC6336;
import p038.C6399;
import p038.ViewOnLongClickListenerC6377;
import p053.AbstractC6557;
import p075.C6957;
import p251.C8173;
import p319.C8700;
import p392.AbstractC9121;
import p394.C9124;

/* JADX INFO: renamed from: 飘花落叶言苏世兰楪子哲.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"L飘花落叶言苏世兰楪子哲/飘花落叶言子楪苏哲兰世;", "L飘花落叶言世哲兰苏楪子/飘花落叶言子楪世兰哲苏;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "飘花落叶言世楪哲苏子兰/飘花落叶言子楪苏兰哲世", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C8745 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static final C6957 f24651;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C8700 f24652 = new C8700();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public BitmapDrawable f24653;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public boolean f24654;

    static {
        AbstractC3056.m6668(-3540557949454012083L);
        AbstractC3056.m6668(-3540557919389241011L);
        f24651 = new C6957(23);
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        final int i;
        Method method;
        Method methodM11822;
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        new Thread(new RunnableC1107(this, 29)).start();
        if (AbstractC6557.m12012()) {
            Method[] declaredMethods = AbstractC6314.m11833(AbstractC3056.m6668(-3540517941833649843L)).getDeclaredMethods();
            AbstractC3056.m6668(-3540661110273494707L);
            declaredMethods.getClass();
            int length = declaredMethods.length;
            final int i2 = 0;
            int i3 = 0;
            while (true) {
                i = 1;
                if (i3 >= length) {
                    method = null;
                    break;
                }
                method = declaredMethods[i3];
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 3 && AbstractC4394.m8917(parameterTypes[0], Integer.TYPE) && AbstractC4394.m8917(parameterTypes[1], String.class)) {
                    break;
                } else {
                    i3++;
                }
            }
            if (method == null) {
                C2632.m5294(AbstractC3056.m6668(-3540557859259698867L));
                return;
            }
            m11797(method, new InterfaceC6290(this) { // from class: 飘花落叶言苏世兰楪子哲.飘花落叶言子楪苏世兰哲

                /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                public final /* synthetic */ C8745 f24641;

                {
                    this.f24641 = this;
                }

                @Override // p026.InterfaceC6290
                /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
                public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                    int i4 = i2;
                    C8745 c8745 = this.f24641;
                    switch (i4) {
                        case 0:
                            C6957 c6957 = C8745.f24651;
                            Object obj = methodHookParam.thisObject;
                            AbstractC3056.m6668(-3540587919735803571L);
                            obj.getClass();
                            LinearLayout linearLayout = (LinearLayout) obj;
                            Context context = linearLayout.getContext();
                            ViewGroup.LayoutParams layoutParams = linearLayout.getChildAt(0).getLayoutParams();
                            AbstractC3056.m6668(-3540558048238259891L);
                            layoutParams.getClass();
                            context.getClass();
                            c8745.m14413();
                            ImageView imageView = new ImageView(context);
                            imageView.setContentDescription(AbstractC3056.m6668(-3540558082597998259L));
                            imageView.setOnClickListener(new ViewOnClickListenerC3182(c8745, 24));
                            imageView.setImageDrawable(c8745.f24653);
                            linearLayout.addView(imageView, linearLayout.getChildCount() - 2, (LinearLayout.LayoutParams) layoutParams);
                            break;
                        default:
                            C6957 c69572 = C8745.f24651;
                            ImageButton imageButton = (ImageButton) AbstractC6313.m11826(ImageButton.class, AbstractC3056.m6668(-3540518169466916531L), methodHookParam.thisObject);
                            if (imageButton != null) {
                                imageButton.setOnLongClickListener(new ViewOnLongClickListenerC6377(c8745));
                            }
                            break;
                    }
                }
            });
            C9124 c9124 = new C9124();
            c9124.m14686(AbstractC3056.m6668(-3540521601145786035L));
            c9124.m14685(AbstractC3056.m6668(-3540521979102908083L));
            c9124.f25511 = Void.TYPE;
            Member memberM14690 = c9124.m14690();
            AbstractC3056.m6668(-3540558172792311475L);
            memberM14690.getClass();
            m11797(memberM14690, new InterfaceC6290(this) { // from class: 飘花落叶言苏世兰楪子哲.飘花落叶言子楪苏世兰哲

                /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                public final /* synthetic */ C8745 f24641;

                {
                    this.f24641 = this;
                }

                @Override // p026.InterfaceC6290
                /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
                public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                    int i4 = i;
                    C8745 c8745 = this.f24641;
                    switch (i4) {
                        case 0:
                            C6957 c6957 = C8745.f24651;
                            Object obj = methodHookParam.thisObject;
                            AbstractC3056.m6668(-3540587919735803571L);
                            obj.getClass();
                            LinearLayout linearLayout = (LinearLayout) obj;
                            Context context = linearLayout.getContext();
                            ViewGroup.LayoutParams layoutParams = linearLayout.getChildAt(0).getLayoutParams();
                            AbstractC3056.m6668(-3540558048238259891L);
                            layoutParams.getClass();
                            context.getClass();
                            c8745.m14413();
                            ImageView imageView = new ImageView(context);
                            imageView.setContentDescription(AbstractC3056.m6668(-3540558082597998259L));
                            imageView.setOnClickListener(new ViewOnClickListenerC3182(c8745, 24));
                            imageView.setImageDrawable(c8745.f24653);
                            linearLayout.addView(imageView, linearLayout.getChildCount() - 2, (LinearLayout.LayoutParams) layoutParams);
                            break;
                        default:
                            C6957 c69572 = C8745.f24651;
                            ImageButton imageButton = (ImageButton) AbstractC6313.m11826(ImageButton.class, AbstractC3056.m6668(-3540518169466916531L), methodHookParam.thisObject);
                            if (imageButton != null) {
                                imageButton.setOnLongClickListener(new ViewOnLongClickListenerC6377(c8745));
                            }
                            break;
                    }
                }
            });
            int i4 = AbstractC6336.f17459;
            if (i4 >= 6458) {
                if (i4 > 5028) {
                    C6312 c6312M11820 = C6312.m11820(AbstractC3056.m6668(-3540511314699112115L));
                    String strM6668 = AbstractC3056.m6668(-3540511632526692019L);
                    C1245 c1245 = c6312M11820.f17407;
                    c1245.f3617 = strM6668;
                    c1245.f3618 = new Class[]{Object.class, View.class};
                    methodM11822 = c6312M11820.m11822();
                    methodM11822.getClass();
                } else {
                    C6312 c6312M118202 = C6312.m11820(AbstractC3056.m6668(-3540511598166953651L));
                    String strM66682 = AbstractC3056.m6668(-3540511632526692019L);
                    C1245 c12452 = c6312M118202.f17407;
                    c12452.f3617 = strM66682;
                    c12452.f3618 = new Class[]{Object.class};
                    methodM11822 = c6312M118202.m11822();
                    methodM11822.getClass();
                }
                XposedBridge.hookMethod(methodM11822, new C6291(this, 10, new C8173(19)));
                return;
            }
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540511898814664371L));
            String[] strArr = {AbstractC3056.m6668(-3540515712745623219L), AbstractC3056.m6668(-3540516498724638387L)};
            Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540514686248439475L));
            C6312 c6312M11821 = C6312.m11821(clsM118332);
            c6312M11821.f17407.f3616 = clsM11833;
            Method methodM118222 = c6312M11821.m11822();
            C6312 c6312M118212 = C6312.m11821(clsM118332);
            c6312M118212.f17407.f3616 = List.class;
            Method methodM118223 = c6312M118212.m11822();
            while (i2 < 2) {
                C6312 c6312M118203 = C6312.m11820(strArr[i2]);
                String name = methodM118223.getName();
                C1245 c12453 = c6312M118203.f17407;
                c12453.f3617 = name;
                c12453.f3616 = List.class;
                XposedBridge.hookMethod(c6312M118203.m11822(), new C6291(this, new C6399(clsM11833, methodM118222, i)));
                i2++;
            }
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        String strM6668 = AbstractC3056.m6668(-3540557459827740339L);
        C8735.f24637.getClass();
        return strM6668.concat(C8735.m14403());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m14413() {
        Context context = AbstractC6336.f17458;
        AbstractC3056.m6668(-3540586833109077683L);
        context.getClass();
        f24651.getClass();
        AbstractC3056.m6668(-3540495801277238963L);
        boolean z = (context.getResources().getConfiguration().uiMode & 48) == 32;
        if (this.f24653 == null || this.f24654 != z) {
            File file = new File(AbstractC3932.m8313(), AbstractC3056.m6668(-3540557949454012083L));
            if (!file.exists()) {
                AbstractC9121.m14675(AbstractC6336.f17458.getDrawable(R.drawable.emo_icon), file.getAbsolutePath(), Bitmap.CompressFormat.PNG);
            }
            File file2 = new File(AbstractC3932.m8313(), AbstractC3056.m6668(-3540557919389241011L));
            if (!file2.exists()) {
                AbstractC9121.m14675(AbstractC6336.f17458.getDrawable(R.drawable.night_emo_icon), file2.getAbsolutePath(), Bitmap.CompressFormat.WEBP);
            }
            this.f24654 = z;
            this.f24653 = z ? AbstractC9121.m14663(AbstractC6336.f17458, file2.getAbsolutePath()) : AbstractC9121.m14663(AbstractC6336.f17458, file.getAbsolutePath());
        }
    }
}
