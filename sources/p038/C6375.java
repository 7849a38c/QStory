package p038;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.fastjson2.AbstractC2904;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import com.davemorrissey.labs.subscaleview.R;
import de.robv.android.xposed.XC_MethodHook;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import lin.xposed.hook.javaplugin.dialog.ViewOnClickListenerC5532;
import p007.AbstractC6133;
import p010.AbstractC6154;
import p026.AbstractC6289;
import p026.InterfaceC6290;
import p032.AbstractC6310;
import p032.AbstractC6313;
import p032.AbstractC6314;
import p053.AbstractC6557;
import p175.AbstractC7734;

/* JADX INFO: renamed from: 飘花落叶言世哲楪苏子兰.飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C6375 extends AbstractC6289 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public Bundle f17515;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public String f17516 = AbstractC3056.m6668(-3540498958078201523L);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static boolean m11916(String str) {
        int length;
        if (!TextUtils.isEmpty(str) && (length = str.length()) >= 5 && length <= 10 && !str.startsWith(AbstractC3056.m6668(-3540499731172314803L))) {
            for (int i = 0; i < length; i++) {
                char cCharAt = str.charAt(i);
                if (cCharAt >= '0' && cCharAt <= '9') {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        boolean zM12012 = AbstractC6557.m12012();
        final int i = 0;
        Class cls = Void.TYPE;
        if (zM12012) {
            Class clsM11833 = AbstractC6314.m11833(AbstractC3056.m6668(-3540525840278507187L));
            m11797(AbstractC6310.m11810(clsM11833, cls, AbstractC3056.m6668(-3540504794938756787L), new Class[]{Bundle.class}), new InterfaceC6290(this) { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏哲兰楪

                /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                public final /* synthetic */ C6375 f17536;

                {
                    this.f17536 = this;
                }

                @Override // p026.InterfaceC6290
                /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
                public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                    int i2;
                    RelativeLayout relativeLayout;
                    long j;
                    int i3 = i;
                    String string = null;
                    final int i4 = 0;
                    final int i5 = 1;
                    C6375 c6375 = this.f17536;
                    switch (i3) {
                        case 0:
                            c6375.f17515 = ((Activity) methodHookParam.thisObject).getIntent().getExtras();
                            break;
                        case 1:
                            Context context = (Context) methodHookParam.thisObject;
                            AbstractC3065.m6858(context);
                            Bundle bundle = c6375.f17515;
                            if (bundle != null && (i2 = bundle.getInt(AbstractC3056.m6668(-3540524878205832883L))) != 0) {
                                Iterator it = AbstractC7734.m13039(((Activity) methodHookParam.thisObject).getWindow().getDecorView()).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        View view = (View) it.next();
                                        if (view instanceof RelativeLayout) {
                                            relativeLayout = (RelativeLayout) view;
                                        }
                                    } else {
                                        relativeLayout = null;
                                    }
                                }
                                ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                                layoutParams.height = AbstractC2904.m6267(context, 80.0f) + layoutParams.height;
                                AbstractC3065.m6858(context);
                                final View viewInflate = LayoutInflater.from(context).inflate(R.layout.pic_top_layout, (ViewGroup) null, false);
                                TextView textView = (TextView) viewInflate.findViewById(R.id.pic_send_uin);
                                TextView textView2 = (TextView) viewInflate.findViewById(R.id.type);
                                textView2.setOnClickListener(new ViewOnClickListenerC5532(14));
                                TextView textView3 = (TextView) viewInflate.findViewById(R.id.pic_group_uin);
                                if (i2 == 1) {
                                    c6375.f17515.getString(AbstractC3056.m6668(-3540524775126617779L));
                                    String string2 = c6375.f17515.getString(AbstractC3056.m6668(-3540526390034321075L));
                                    j = -3540525234688118451L;
                                    String string3 = c6375.f17515.getString(AbstractC3056.m6668(-3540526248300400307L));
                                    textView2.setText(AbstractC3056.m6668(-3540526179580923571L));
                                    StringBuilder sb = new StringBuilder();
                                    AbstractC6133.m11544(-3540526170990988979L, sb, string2);
                                    AbstractC6133.m11544(-3540526136631250611L, sb, string3);
                                    sb.append(AbstractC3056.m6668(-3540524461594005171L));
                                    textView3.setText(sb.toString());
                                    textView3.setOnClickListener(new ViewOnClickListenerC6385(context, string3, 0));
                                } else {
                                    j = -3540525234688118451L;
                                    if (i2 == 0) {
                                        String string4 = c6375.f17515.getString(AbstractC3056.m6668(-3540525234688118451L));
                                        StringBuilder sb2 = new StringBuilder();
                                        AbstractC6133.m11544(-3540524470183939763L, sb2, string4);
                                        sb2.append(AbstractC3056.m6668(-3540524422939299507L));
                                        textView3.setText(sb2.toString());
                                        textView3.setOnClickListener(new ViewOnClickListenerC6385(string4, context, 1));
                                    }
                                }
                                String string5 = c6375.f17515.getString(i2 == 1 ? AbstractC3056.m6668(-3540524775126617779L) : AbstractC3056.m6668(j));
                                textView.setText(AbstractC3056.m6668(-3540524289795313331L) + string5);
                                textView.setOnClickListener(new ViewOnClickListenerC6385(string5, context, 2));
                                viewInflate.setOnClickListener(new View.OnClickListener() { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏兰哲楪
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view2) {
                                        int i6 = i4;
                                        View view3 = viewInflate;
                                        switch (i6) {
                                            case 0:
                                                if (view3.getAlpha() < 50.0f) {
                                                    view3.setAlpha(1.0f);
                                                } else {
                                                    view3.setAlpha(0.0f);
                                                }
                                                break;
                                            default:
                                                if (view3.getAlpha() < 50.0f) {
                                                    view3.setAlpha(1.0f);
                                                } else {
                                                    view3.setAlpha(0.0f);
                                                }
                                                break;
                                        }
                                    }
                                });
                                relativeLayout.addView(viewInflate.getRootView(), new RelativeLayout.LayoutParams(-1, -2));
                            }
                            break;
                        case 2:
                            c6375.f17515 = ((Intent) AbstractC6310.m11813(Intent.class, AbstractC3056.m6668(-3540524903975636659L), methodHookParam.thisObject)).getExtras();
                            break;
                        default:
                            if (c6375.f17515 == null) {
                                String strM6668 = AbstractC3056.m6668(-3540525904703016627L);
                                String str = AbstractC6154.f16778;
                                AbstractC6154.m11573(strM6668, AbstractC3056.m6668(-3540443608834657971L));
                            } else {
                                ArrayList arrayListM13039 = AbstractC7734.m13039(((Activity) methodHookParam.thisObject).getWindow().getDecorView());
                                Context context2 = (Context) methodHookParam.thisObject;
                                AbstractC3065.m6858(context2);
                                int i6 = 0;
                                RelativeLayout relativeLayout2 = null;
                                while (true) {
                                    if (i6 < arrayListM13039.size()) {
                                        View view2 = (View) arrayListM13039.get(i6);
                                        if (relativeLayout2 == null && (view2 instanceof RelativeLayout) && i6 >= 3) {
                                            relativeLayout2 = (RelativeLayout) view2;
                                        }
                                        if (view2.getClass().equals(View.class)) {
                                            int color = context2.getColor(R.color.____res_0x24060484);
                                            GradientDrawable gradientDrawable = new GradientDrawable();
                                            gradientDrawable.setShape(0);
                                            gradientDrawable.setColor(color);
                                            if (Build.VERSION.SDK_INT >= 29) {
                                                gradientDrawable.setCornerRadius(0.0f);
                                            }
                                            view2.setBackground(gradientDrawable);
                                        } else {
                                            i6++;
                                        }
                                    }
                                }
                                final View viewInflate2 = LayoutInflater.from(context2).inflate(R.layout.pic_top_layout, (ViewGroup) null, false);
                                TextView textView4 = (TextView) viewInflate2.findViewById(R.id.pic_send_uin);
                                TextView textView5 = (TextView) viewInflate2.findViewById(R.id.type);
                                textView5.setOnClickListener(new ViewOnClickListenerC5532(13));
                                TextView textView6 = (TextView) viewInflate2.findViewById(R.id.pic_group_uin);
                                String string6 = c6375.f17515.getString(AbstractC3056.m6668(-3540526390034321075L));
                                int i7 = c6375.f17515.getInt(AbstractC3056.m6668(-3540526282660138675L));
                                if (i7 == 1) {
                                    string = c6375.f17515.getString(AbstractC3056.m6668(-3540526248300400307L));
                                    textView5.setText(AbstractC3056.m6668(-3540526179580923571L));
                                    StringBuilder sb3 = new StringBuilder();
                                    AbstractC6133.m11544(-3540526170990988979L, sb3, string6);
                                    AbstractC6133.m11544(-3540526136631250611L, sb3, string);
                                    sb3.append(AbstractC3056.m6668(-3540524461594005171L));
                                    textView6.setText(sb3.toString());
                                    textView6.setOnClickListener(new ViewOnClickListenerC6385(context2, string, 3));
                                } else if (i7 == 0) {
                                    StringBuilder sb4 = new StringBuilder();
                                    AbstractC6133.m11544(-3540524470183939763L, sb4, string6);
                                    sb4.append(AbstractC3056.m6668(-3540524422939299507L));
                                    textView6.setText(sb4.toString());
                                    textView6.setOnClickListener(new ViewOnClickListenerC6385(string6, context2, 4));
                                }
                                Parcelable parcelable = c6375.f17515.getParcelable(AbstractC3056.m6668(-3540524418644332211L));
                                for (Field field : parcelable.getClass().getDeclaredFields()) {
                                    field.setAccessible(true);
                                    if (field.getType().equals(String.class)) {
                                        String str2 = (String) field.get(parcelable);
                                        if (string != null) {
                                            if (C6375.m11916(str2) && !str2.equals(string)) {
                                                c6375.f17516 = field.getName();
                                            }
                                        } else if (C6375.m11916(str2) && !str2.equals(string6)) {
                                            c6375.f17516 = field.getName();
                                        }
                                    }
                                }
                                try {
                                    String str3 = (String) AbstractC6313.m11826(String.class, c6375.f17516, parcelable);
                                    textView4.setText(AbstractC3056.m6668(-3540524289795313331L) + str3);
                                    textView4.setOnClickListener(new ViewOnClickListenerC6385(str3, context2, 5));
                                    int identifier = context2.getResources().getIdentifier(AbstractC3056.m6668(-3540502587325566643L), AbstractC3056.m6668(-3540502664634977971L), AbstractC3056.m6668(-3540502621685305011L));
                                    int dimensionPixelSize = identifier > 0 ? context2.getResources().getDimensionPixelSize(identifier) : -1;
                                    viewInflate2.setOnClickListener(new View.OnClickListener() { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏兰哲楪
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view22) {
                                            int i62 = i5;
                                            View view3 = viewInflate2;
                                            switch (i62) {
                                                case 0:
                                                    if (view3.getAlpha() < 50.0f) {
                                                        view3.setAlpha(1.0f);
                                                    } else {
                                                        view3.setAlpha(0.0f);
                                                    }
                                                    break;
                                                default:
                                                    if (view3.getAlpha() < 50.0f) {
                                                        view3.setAlpha(1.0f);
                                                    } else {
                                                        view3.setAlpha(0.0f);
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    viewInflate2.setPadding(0, dimensionPixelSize, 0, AbstractC2904.m6267(context2, 10.0f));
                                    relativeLayout2.addView(viewInflate2.getRootView(), new RelativeLayout.LayoutParams(-1, -2));
                                } catch (Exception unused) {
                                    return;
                                }
                            }
                            break;
                    }
                }
            });
            final int i2 = 1;
            m11797(AbstractC6310.m11810(clsM11833, cls, AbstractC3056.m6668(-3540505830025875123L), new Class[0]), new InterfaceC6290(this) { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏哲兰楪

                /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
                public final /* synthetic */ C6375 f17536;

                {
                    this.f17536 = this;
                }

                @Override // p026.InterfaceC6290
                /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
                public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                    int i22;
                    RelativeLayout relativeLayout;
                    long j;
                    int i3 = i2;
                    String string = null;
                    final int i4 = 0;
                    final int i5 = 1;
                    C6375 c6375 = this.f17536;
                    switch (i3) {
                        case 0:
                            c6375.f17515 = ((Activity) methodHookParam.thisObject).getIntent().getExtras();
                            break;
                        case 1:
                            Context context = (Context) methodHookParam.thisObject;
                            AbstractC3065.m6858(context);
                            Bundle bundle = c6375.f17515;
                            if (bundle != null && (i22 = bundle.getInt(AbstractC3056.m6668(-3540524878205832883L))) != 0) {
                                Iterator it = AbstractC7734.m13039(((Activity) methodHookParam.thisObject).getWindow().getDecorView()).iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        View view = (View) it.next();
                                        if (view instanceof RelativeLayout) {
                                            relativeLayout = (RelativeLayout) view;
                                        }
                                    } else {
                                        relativeLayout = null;
                                    }
                                }
                                ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                                layoutParams.height = AbstractC2904.m6267(context, 80.0f) + layoutParams.height;
                                AbstractC3065.m6858(context);
                                final View viewInflate = LayoutInflater.from(context).inflate(R.layout.pic_top_layout, (ViewGroup) null, false);
                                TextView textView = (TextView) viewInflate.findViewById(R.id.pic_send_uin);
                                TextView textView2 = (TextView) viewInflate.findViewById(R.id.type);
                                textView2.setOnClickListener(new ViewOnClickListenerC5532(14));
                                TextView textView3 = (TextView) viewInflate.findViewById(R.id.pic_group_uin);
                                if (i22 == 1) {
                                    c6375.f17515.getString(AbstractC3056.m6668(-3540524775126617779L));
                                    String string2 = c6375.f17515.getString(AbstractC3056.m6668(-3540526390034321075L));
                                    j = -3540525234688118451L;
                                    String string3 = c6375.f17515.getString(AbstractC3056.m6668(-3540526248300400307L));
                                    textView2.setText(AbstractC3056.m6668(-3540526179580923571L));
                                    StringBuilder sb = new StringBuilder();
                                    AbstractC6133.m11544(-3540526170990988979L, sb, string2);
                                    AbstractC6133.m11544(-3540526136631250611L, sb, string3);
                                    sb.append(AbstractC3056.m6668(-3540524461594005171L));
                                    textView3.setText(sb.toString());
                                    textView3.setOnClickListener(new ViewOnClickListenerC6385(context, string3, 0));
                                } else {
                                    j = -3540525234688118451L;
                                    if (i22 == 0) {
                                        String string4 = c6375.f17515.getString(AbstractC3056.m6668(-3540525234688118451L));
                                        StringBuilder sb2 = new StringBuilder();
                                        AbstractC6133.m11544(-3540524470183939763L, sb2, string4);
                                        sb2.append(AbstractC3056.m6668(-3540524422939299507L));
                                        textView3.setText(sb2.toString());
                                        textView3.setOnClickListener(new ViewOnClickListenerC6385(string4, context, 1));
                                    }
                                }
                                String string5 = c6375.f17515.getString(i22 == 1 ? AbstractC3056.m6668(-3540524775126617779L) : AbstractC3056.m6668(j));
                                textView.setText(AbstractC3056.m6668(-3540524289795313331L) + string5);
                                textView.setOnClickListener(new ViewOnClickListenerC6385(string5, context, 2));
                                viewInflate.setOnClickListener(new View.OnClickListener() { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏兰哲楪
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view22) {
                                        int i62 = i4;
                                        View view3 = viewInflate;
                                        switch (i62) {
                                            case 0:
                                                if (view3.getAlpha() < 50.0f) {
                                                    view3.setAlpha(1.0f);
                                                } else {
                                                    view3.setAlpha(0.0f);
                                                }
                                                break;
                                            default:
                                                if (view3.getAlpha() < 50.0f) {
                                                    view3.setAlpha(1.0f);
                                                } else {
                                                    view3.setAlpha(0.0f);
                                                }
                                                break;
                                        }
                                    }
                                });
                                relativeLayout.addView(viewInflate.getRootView(), new RelativeLayout.LayoutParams(-1, -2));
                            }
                            break;
                        case 2:
                            c6375.f17515 = ((Intent) AbstractC6310.m11813(Intent.class, AbstractC3056.m6668(-3540524903975636659L), methodHookParam.thisObject)).getExtras();
                            break;
                        default:
                            if (c6375.f17515 == null) {
                                String strM6668 = AbstractC3056.m6668(-3540525904703016627L);
                                String str = AbstractC6154.f16778;
                                AbstractC6154.m11573(strM6668, AbstractC3056.m6668(-3540443608834657971L));
                            } else {
                                ArrayList arrayListM13039 = AbstractC7734.m13039(((Activity) methodHookParam.thisObject).getWindow().getDecorView());
                                Context context2 = (Context) methodHookParam.thisObject;
                                AbstractC3065.m6858(context2);
                                int i6 = 0;
                                RelativeLayout relativeLayout2 = null;
                                while (true) {
                                    if (i6 < arrayListM13039.size()) {
                                        View view2 = (View) arrayListM13039.get(i6);
                                        if (relativeLayout2 == null && (view2 instanceof RelativeLayout) && i6 >= 3) {
                                            relativeLayout2 = (RelativeLayout) view2;
                                        }
                                        if (view2.getClass().equals(View.class)) {
                                            int color = context2.getColor(R.color.____res_0x24060484);
                                            GradientDrawable gradientDrawable = new GradientDrawable();
                                            gradientDrawable.setShape(0);
                                            gradientDrawable.setColor(color);
                                            if (Build.VERSION.SDK_INT >= 29) {
                                                gradientDrawable.setCornerRadius(0.0f);
                                            }
                                            view2.setBackground(gradientDrawable);
                                        } else {
                                            i6++;
                                        }
                                    }
                                }
                                final View viewInflate2 = LayoutInflater.from(context2).inflate(R.layout.pic_top_layout, (ViewGroup) null, false);
                                TextView textView4 = (TextView) viewInflate2.findViewById(R.id.pic_send_uin);
                                TextView textView5 = (TextView) viewInflate2.findViewById(R.id.type);
                                textView5.setOnClickListener(new ViewOnClickListenerC5532(13));
                                TextView textView6 = (TextView) viewInflate2.findViewById(R.id.pic_group_uin);
                                String string6 = c6375.f17515.getString(AbstractC3056.m6668(-3540526390034321075L));
                                int i7 = c6375.f17515.getInt(AbstractC3056.m6668(-3540526282660138675L));
                                if (i7 == 1) {
                                    string = c6375.f17515.getString(AbstractC3056.m6668(-3540526248300400307L));
                                    textView5.setText(AbstractC3056.m6668(-3540526179580923571L));
                                    StringBuilder sb3 = new StringBuilder();
                                    AbstractC6133.m11544(-3540526170990988979L, sb3, string6);
                                    AbstractC6133.m11544(-3540526136631250611L, sb3, string);
                                    sb3.append(AbstractC3056.m6668(-3540524461594005171L));
                                    textView6.setText(sb3.toString());
                                    textView6.setOnClickListener(new ViewOnClickListenerC6385(context2, string, 3));
                                } else if (i7 == 0) {
                                    StringBuilder sb4 = new StringBuilder();
                                    AbstractC6133.m11544(-3540524470183939763L, sb4, string6);
                                    sb4.append(AbstractC3056.m6668(-3540524422939299507L));
                                    textView6.setText(sb4.toString());
                                    textView6.setOnClickListener(new ViewOnClickListenerC6385(string6, context2, 4));
                                }
                                Parcelable parcelable = c6375.f17515.getParcelable(AbstractC3056.m6668(-3540524418644332211L));
                                for (Field field : parcelable.getClass().getDeclaredFields()) {
                                    field.setAccessible(true);
                                    if (field.getType().equals(String.class)) {
                                        String str2 = (String) field.get(parcelable);
                                        if (string != null) {
                                            if (C6375.m11916(str2) && !str2.equals(string)) {
                                                c6375.f17516 = field.getName();
                                            }
                                        } else if (C6375.m11916(str2) && !str2.equals(string6)) {
                                            c6375.f17516 = field.getName();
                                        }
                                    }
                                }
                                try {
                                    String str3 = (String) AbstractC6313.m11826(String.class, c6375.f17516, parcelable);
                                    textView4.setText(AbstractC3056.m6668(-3540524289795313331L) + str3);
                                    textView4.setOnClickListener(new ViewOnClickListenerC6385(str3, context2, 5));
                                    int identifier = context2.getResources().getIdentifier(AbstractC3056.m6668(-3540502587325566643L), AbstractC3056.m6668(-3540502664634977971L), AbstractC3056.m6668(-3540502621685305011L));
                                    int dimensionPixelSize = identifier > 0 ? context2.getResources().getDimensionPixelSize(identifier) : -1;
                                    viewInflate2.setOnClickListener(new View.OnClickListener() { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏兰哲楪
                                        @Override // android.view.View.OnClickListener
                                        public final void onClick(View view22) {
                                            int i62 = i5;
                                            View view3 = viewInflate2;
                                            switch (i62) {
                                                case 0:
                                                    if (view3.getAlpha() < 50.0f) {
                                                        view3.setAlpha(1.0f);
                                                    } else {
                                                        view3.setAlpha(0.0f);
                                                    }
                                                    break;
                                                default:
                                                    if (view3.getAlpha() < 50.0f) {
                                                        view3.setAlpha(1.0f);
                                                    } else {
                                                        view3.setAlpha(0.0f);
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    viewInflate2.setPadding(0, dimensionPixelSize, 0, AbstractC2904.m6267(context2, 10.0f));
                                    relativeLayout2.addView(viewInflate2.getRootView(), new RelativeLayout.LayoutParams(-1, -2));
                                } catch (Exception unused) {
                                    return;
                                }
                            }
                            break;
                    }
                }
            });
            return;
        }
        Class clsM118332 = AbstractC6314.m11833(AbstractC3056.m6668(-3540525616940207795L));
        final int i3 = 2;
        m11797(AbstractC6310.m11810(clsM118332, cls, AbstractC3056.m6668(-3540504794938756787L), new Class[]{Bundle.class}), new InterfaceC6290(this) { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏哲兰楪

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C6375 f17536;

            {
                this.f17536 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i22;
                RelativeLayout relativeLayout;
                long j;
                int i32 = i3;
                String string = null;
                final int i4 = 0;
                final int i5 = 1;
                C6375 c6375 = this.f17536;
                switch (i32) {
                    case 0:
                        c6375.f17515 = ((Activity) methodHookParam.thisObject).getIntent().getExtras();
                        break;
                    case 1:
                        Context context = (Context) methodHookParam.thisObject;
                        AbstractC3065.m6858(context);
                        Bundle bundle = c6375.f17515;
                        if (bundle != null && (i22 = bundle.getInt(AbstractC3056.m6668(-3540524878205832883L))) != 0) {
                            Iterator it = AbstractC7734.m13039(((Activity) methodHookParam.thisObject).getWindow().getDecorView()).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    View view = (View) it.next();
                                    if (view instanceof RelativeLayout) {
                                        relativeLayout = (RelativeLayout) view;
                                    }
                                } else {
                                    relativeLayout = null;
                                }
                            }
                            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                            layoutParams.height = AbstractC2904.m6267(context, 80.0f) + layoutParams.height;
                            AbstractC3065.m6858(context);
                            final View viewInflate = LayoutInflater.from(context).inflate(R.layout.pic_top_layout, (ViewGroup) null, false);
                            TextView textView = (TextView) viewInflate.findViewById(R.id.pic_send_uin);
                            TextView textView2 = (TextView) viewInflate.findViewById(R.id.type);
                            textView2.setOnClickListener(new ViewOnClickListenerC5532(14));
                            TextView textView3 = (TextView) viewInflate.findViewById(R.id.pic_group_uin);
                            if (i22 == 1) {
                                c6375.f17515.getString(AbstractC3056.m6668(-3540524775126617779L));
                                String string2 = c6375.f17515.getString(AbstractC3056.m6668(-3540526390034321075L));
                                j = -3540525234688118451L;
                                String string3 = c6375.f17515.getString(AbstractC3056.m6668(-3540526248300400307L));
                                textView2.setText(AbstractC3056.m6668(-3540526179580923571L));
                                StringBuilder sb = new StringBuilder();
                                AbstractC6133.m11544(-3540526170990988979L, sb, string2);
                                AbstractC6133.m11544(-3540526136631250611L, sb, string3);
                                sb.append(AbstractC3056.m6668(-3540524461594005171L));
                                textView3.setText(sb.toString());
                                textView3.setOnClickListener(new ViewOnClickListenerC6385(context, string3, 0));
                            } else {
                                j = -3540525234688118451L;
                                if (i22 == 0) {
                                    String string4 = c6375.f17515.getString(AbstractC3056.m6668(-3540525234688118451L));
                                    StringBuilder sb2 = new StringBuilder();
                                    AbstractC6133.m11544(-3540524470183939763L, sb2, string4);
                                    sb2.append(AbstractC3056.m6668(-3540524422939299507L));
                                    textView3.setText(sb2.toString());
                                    textView3.setOnClickListener(new ViewOnClickListenerC6385(string4, context, 1));
                                }
                            }
                            String string5 = c6375.f17515.getString(i22 == 1 ? AbstractC3056.m6668(-3540524775126617779L) : AbstractC3056.m6668(j));
                            textView.setText(AbstractC3056.m6668(-3540524289795313331L) + string5);
                            textView.setOnClickListener(new ViewOnClickListenerC6385(string5, context, 2));
                            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏兰哲楪
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view22) {
                                    int i62 = i4;
                                    View view3 = viewInflate;
                                    switch (i62) {
                                        case 0:
                                            if (view3.getAlpha() < 50.0f) {
                                                view3.setAlpha(1.0f);
                                            } else {
                                                view3.setAlpha(0.0f);
                                            }
                                            break;
                                        default:
                                            if (view3.getAlpha() < 50.0f) {
                                                view3.setAlpha(1.0f);
                                            } else {
                                                view3.setAlpha(0.0f);
                                            }
                                            break;
                                    }
                                }
                            });
                            relativeLayout.addView(viewInflate.getRootView(), new RelativeLayout.LayoutParams(-1, -2));
                        }
                        break;
                    case 2:
                        c6375.f17515 = ((Intent) AbstractC6310.m11813(Intent.class, AbstractC3056.m6668(-3540524903975636659L), methodHookParam.thisObject)).getExtras();
                        break;
                    default:
                        if (c6375.f17515 == null) {
                            String strM6668 = AbstractC3056.m6668(-3540525904703016627L);
                            String str = AbstractC6154.f16778;
                            AbstractC6154.m11573(strM6668, AbstractC3056.m6668(-3540443608834657971L));
                        } else {
                            ArrayList arrayListM13039 = AbstractC7734.m13039(((Activity) methodHookParam.thisObject).getWindow().getDecorView());
                            Context context2 = (Context) methodHookParam.thisObject;
                            AbstractC3065.m6858(context2);
                            int i6 = 0;
                            RelativeLayout relativeLayout2 = null;
                            while (true) {
                                if (i6 < arrayListM13039.size()) {
                                    View view2 = (View) arrayListM13039.get(i6);
                                    if (relativeLayout2 == null && (view2 instanceof RelativeLayout) && i6 >= 3) {
                                        relativeLayout2 = (RelativeLayout) view2;
                                    }
                                    if (view2.getClass().equals(View.class)) {
                                        int color = context2.getColor(R.color.____res_0x24060484);
                                        GradientDrawable gradientDrawable = new GradientDrawable();
                                        gradientDrawable.setShape(0);
                                        gradientDrawable.setColor(color);
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            gradientDrawable.setCornerRadius(0.0f);
                                        }
                                        view2.setBackground(gradientDrawable);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            final View viewInflate2 = LayoutInflater.from(context2).inflate(R.layout.pic_top_layout, (ViewGroup) null, false);
                            TextView textView4 = (TextView) viewInflate2.findViewById(R.id.pic_send_uin);
                            TextView textView5 = (TextView) viewInflate2.findViewById(R.id.type);
                            textView5.setOnClickListener(new ViewOnClickListenerC5532(13));
                            TextView textView6 = (TextView) viewInflate2.findViewById(R.id.pic_group_uin);
                            String string6 = c6375.f17515.getString(AbstractC3056.m6668(-3540526390034321075L));
                            int i7 = c6375.f17515.getInt(AbstractC3056.m6668(-3540526282660138675L));
                            if (i7 == 1) {
                                string = c6375.f17515.getString(AbstractC3056.m6668(-3540526248300400307L));
                                textView5.setText(AbstractC3056.m6668(-3540526179580923571L));
                                StringBuilder sb3 = new StringBuilder();
                                AbstractC6133.m11544(-3540526170990988979L, sb3, string6);
                                AbstractC6133.m11544(-3540526136631250611L, sb3, string);
                                sb3.append(AbstractC3056.m6668(-3540524461594005171L));
                                textView6.setText(sb3.toString());
                                textView6.setOnClickListener(new ViewOnClickListenerC6385(context2, string, 3));
                            } else if (i7 == 0) {
                                StringBuilder sb4 = new StringBuilder();
                                AbstractC6133.m11544(-3540524470183939763L, sb4, string6);
                                sb4.append(AbstractC3056.m6668(-3540524422939299507L));
                                textView6.setText(sb4.toString());
                                textView6.setOnClickListener(new ViewOnClickListenerC6385(string6, context2, 4));
                            }
                            Parcelable parcelable = c6375.f17515.getParcelable(AbstractC3056.m6668(-3540524418644332211L));
                            for (Field field : parcelable.getClass().getDeclaredFields()) {
                                field.setAccessible(true);
                                if (field.getType().equals(String.class)) {
                                    String str2 = (String) field.get(parcelable);
                                    if (string != null) {
                                        if (C6375.m11916(str2) && !str2.equals(string)) {
                                            c6375.f17516 = field.getName();
                                        }
                                    } else if (C6375.m11916(str2) && !str2.equals(string6)) {
                                        c6375.f17516 = field.getName();
                                    }
                                }
                            }
                            try {
                                String str3 = (String) AbstractC6313.m11826(String.class, c6375.f17516, parcelable);
                                textView4.setText(AbstractC3056.m6668(-3540524289795313331L) + str3);
                                textView4.setOnClickListener(new ViewOnClickListenerC6385(str3, context2, 5));
                                int identifier = context2.getResources().getIdentifier(AbstractC3056.m6668(-3540502587325566643L), AbstractC3056.m6668(-3540502664634977971L), AbstractC3056.m6668(-3540502621685305011L));
                                int dimensionPixelSize = identifier > 0 ? context2.getResources().getDimensionPixelSize(identifier) : -1;
                                viewInflate2.setOnClickListener(new View.OnClickListener() { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏兰哲楪
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view22) {
                                        int i62 = i5;
                                        View view3 = viewInflate2;
                                        switch (i62) {
                                            case 0:
                                                if (view3.getAlpha() < 50.0f) {
                                                    view3.setAlpha(1.0f);
                                                } else {
                                                    view3.setAlpha(0.0f);
                                                }
                                                break;
                                            default:
                                                if (view3.getAlpha() < 50.0f) {
                                                    view3.setAlpha(1.0f);
                                                } else {
                                                    view3.setAlpha(0.0f);
                                                }
                                                break;
                                        }
                                    }
                                });
                                viewInflate2.setPadding(0, dimensionPixelSize, 0, AbstractC2904.m6267(context2, 10.0f));
                                relativeLayout2.addView(viewInflate2.getRootView(), new RelativeLayout.LayoutParams(-1, -2));
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        break;
                }
            }
        });
        final int i4 = 3;
        m11797(AbstractC6310.m11810(clsM118332, cls, AbstractC3056.m6668(-3540505830025875123L), new Class[0]), new InterfaceC6290(this) { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏哲兰楪

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C6375 f17536;

            {
                this.f17536 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i22;
                RelativeLayout relativeLayout;
                long j;
                int i32 = i4;
                String string = null;
                final int i42 = 0;
                final int i5 = 1;
                C6375 c6375 = this.f17536;
                switch (i32) {
                    case 0:
                        c6375.f17515 = ((Activity) methodHookParam.thisObject).getIntent().getExtras();
                        break;
                    case 1:
                        Context context = (Context) methodHookParam.thisObject;
                        AbstractC3065.m6858(context);
                        Bundle bundle = c6375.f17515;
                        if (bundle != null && (i22 = bundle.getInt(AbstractC3056.m6668(-3540524878205832883L))) != 0) {
                            Iterator it = AbstractC7734.m13039(((Activity) methodHookParam.thisObject).getWindow().getDecorView()).iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    View view = (View) it.next();
                                    if (view instanceof RelativeLayout) {
                                        relativeLayout = (RelativeLayout) view;
                                    }
                                } else {
                                    relativeLayout = null;
                                }
                            }
                            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
                            layoutParams.height = AbstractC2904.m6267(context, 80.0f) + layoutParams.height;
                            AbstractC3065.m6858(context);
                            final View viewInflate = LayoutInflater.from(context).inflate(R.layout.pic_top_layout, (ViewGroup) null, false);
                            TextView textView = (TextView) viewInflate.findViewById(R.id.pic_send_uin);
                            TextView textView2 = (TextView) viewInflate.findViewById(R.id.type);
                            textView2.setOnClickListener(new ViewOnClickListenerC5532(14));
                            TextView textView3 = (TextView) viewInflate.findViewById(R.id.pic_group_uin);
                            if (i22 == 1) {
                                c6375.f17515.getString(AbstractC3056.m6668(-3540524775126617779L));
                                String string2 = c6375.f17515.getString(AbstractC3056.m6668(-3540526390034321075L));
                                j = -3540525234688118451L;
                                String string3 = c6375.f17515.getString(AbstractC3056.m6668(-3540526248300400307L));
                                textView2.setText(AbstractC3056.m6668(-3540526179580923571L));
                                StringBuilder sb = new StringBuilder();
                                AbstractC6133.m11544(-3540526170990988979L, sb, string2);
                                AbstractC6133.m11544(-3540526136631250611L, sb, string3);
                                sb.append(AbstractC3056.m6668(-3540524461594005171L));
                                textView3.setText(sb.toString());
                                textView3.setOnClickListener(new ViewOnClickListenerC6385(context, string3, 0));
                            } else {
                                j = -3540525234688118451L;
                                if (i22 == 0) {
                                    String string4 = c6375.f17515.getString(AbstractC3056.m6668(-3540525234688118451L));
                                    StringBuilder sb2 = new StringBuilder();
                                    AbstractC6133.m11544(-3540524470183939763L, sb2, string4);
                                    sb2.append(AbstractC3056.m6668(-3540524422939299507L));
                                    textView3.setText(sb2.toString());
                                    textView3.setOnClickListener(new ViewOnClickListenerC6385(string4, context, 1));
                                }
                            }
                            String string5 = c6375.f17515.getString(i22 == 1 ? AbstractC3056.m6668(-3540524775126617779L) : AbstractC3056.m6668(j));
                            textView.setText(AbstractC3056.m6668(-3540524289795313331L) + string5);
                            textView.setOnClickListener(new ViewOnClickListenerC6385(string5, context, 2));
                            viewInflate.setOnClickListener(new View.OnClickListener() { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏兰哲楪
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view22) {
                                    int i62 = i42;
                                    View view3 = viewInflate;
                                    switch (i62) {
                                        case 0:
                                            if (view3.getAlpha() < 50.0f) {
                                                view3.setAlpha(1.0f);
                                            } else {
                                                view3.setAlpha(0.0f);
                                            }
                                            break;
                                        default:
                                            if (view3.getAlpha() < 50.0f) {
                                                view3.setAlpha(1.0f);
                                            } else {
                                                view3.setAlpha(0.0f);
                                            }
                                            break;
                                    }
                                }
                            });
                            relativeLayout.addView(viewInflate.getRootView(), new RelativeLayout.LayoutParams(-1, -2));
                        }
                        break;
                    case 2:
                        c6375.f17515 = ((Intent) AbstractC6310.m11813(Intent.class, AbstractC3056.m6668(-3540524903975636659L), methodHookParam.thisObject)).getExtras();
                        break;
                    default:
                        if (c6375.f17515 == null) {
                            String strM6668 = AbstractC3056.m6668(-3540525904703016627L);
                            String str = AbstractC6154.f16778;
                            AbstractC6154.m11573(strM6668, AbstractC3056.m6668(-3540443608834657971L));
                        } else {
                            ArrayList arrayListM13039 = AbstractC7734.m13039(((Activity) methodHookParam.thisObject).getWindow().getDecorView());
                            Context context2 = (Context) methodHookParam.thisObject;
                            AbstractC3065.m6858(context2);
                            int i6 = 0;
                            RelativeLayout relativeLayout2 = null;
                            while (true) {
                                if (i6 < arrayListM13039.size()) {
                                    View view2 = (View) arrayListM13039.get(i6);
                                    if (relativeLayout2 == null && (view2 instanceof RelativeLayout) && i6 >= 3) {
                                        relativeLayout2 = (RelativeLayout) view2;
                                    }
                                    if (view2.getClass().equals(View.class)) {
                                        int color = context2.getColor(R.color.____res_0x24060484);
                                        GradientDrawable gradientDrawable = new GradientDrawable();
                                        gradientDrawable.setShape(0);
                                        gradientDrawable.setColor(color);
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            gradientDrawable.setCornerRadius(0.0f);
                                        }
                                        view2.setBackground(gradientDrawable);
                                    } else {
                                        i6++;
                                    }
                                }
                            }
                            final View viewInflate2 = LayoutInflater.from(context2).inflate(R.layout.pic_top_layout, (ViewGroup) null, false);
                            TextView textView4 = (TextView) viewInflate2.findViewById(R.id.pic_send_uin);
                            TextView textView5 = (TextView) viewInflate2.findViewById(R.id.type);
                            textView5.setOnClickListener(new ViewOnClickListenerC5532(13));
                            TextView textView6 = (TextView) viewInflate2.findViewById(R.id.pic_group_uin);
                            String string6 = c6375.f17515.getString(AbstractC3056.m6668(-3540526390034321075L));
                            int i7 = c6375.f17515.getInt(AbstractC3056.m6668(-3540526282660138675L));
                            if (i7 == 1) {
                                string = c6375.f17515.getString(AbstractC3056.m6668(-3540526248300400307L));
                                textView5.setText(AbstractC3056.m6668(-3540526179580923571L));
                                StringBuilder sb3 = new StringBuilder();
                                AbstractC6133.m11544(-3540526170990988979L, sb3, string6);
                                AbstractC6133.m11544(-3540526136631250611L, sb3, string);
                                sb3.append(AbstractC3056.m6668(-3540524461594005171L));
                                textView6.setText(sb3.toString());
                                textView6.setOnClickListener(new ViewOnClickListenerC6385(context2, string, 3));
                            } else if (i7 == 0) {
                                StringBuilder sb4 = new StringBuilder();
                                AbstractC6133.m11544(-3540524470183939763L, sb4, string6);
                                sb4.append(AbstractC3056.m6668(-3540524422939299507L));
                                textView6.setText(sb4.toString());
                                textView6.setOnClickListener(new ViewOnClickListenerC6385(string6, context2, 4));
                            }
                            Parcelable parcelable = c6375.f17515.getParcelable(AbstractC3056.m6668(-3540524418644332211L));
                            for (Field field : parcelable.getClass().getDeclaredFields()) {
                                field.setAccessible(true);
                                if (field.getType().equals(String.class)) {
                                    String str2 = (String) field.get(parcelable);
                                    if (string != null) {
                                        if (C6375.m11916(str2) && !str2.equals(string)) {
                                            c6375.f17516 = field.getName();
                                        }
                                    } else if (C6375.m11916(str2) && !str2.equals(string6)) {
                                        c6375.f17516 = field.getName();
                                    }
                                }
                            }
                            try {
                                String str3 = (String) AbstractC6313.m11826(String.class, c6375.f17516, parcelable);
                                textView4.setText(AbstractC3056.m6668(-3540524289795313331L) + str3);
                                textView4.setOnClickListener(new ViewOnClickListenerC6385(str3, context2, 5));
                                int identifier = context2.getResources().getIdentifier(AbstractC3056.m6668(-3540502587325566643L), AbstractC3056.m6668(-3540502664634977971L), AbstractC3056.m6668(-3540502621685305011L));
                                int dimensionPixelSize = identifier > 0 ? context2.getResources().getDimensionPixelSize(identifier) : -1;
                                viewInflate2.setOnClickListener(new View.OnClickListener() { // from class: 飘花落叶言世哲楪苏子兰.飘花落叶言子世苏兰哲楪
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view22) {
                                        int i62 = i5;
                                        View view3 = viewInflate2;
                                        switch (i62) {
                                            case 0:
                                                if (view3.getAlpha() < 50.0f) {
                                                    view3.setAlpha(1.0f);
                                                } else {
                                                    view3.setAlpha(0.0f);
                                                }
                                                break;
                                            default:
                                                if (view3.getAlpha() < 50.0f) {
                                                    view3.setAlpha(1.0f);
                                                } else {
                                                    view3.setAlpha(0.0f);
                                                }
                                                break;
                                        }
                                    }
                                });
                                viewInflate2.setPadding(0, dimensionPixelSize, 0, AbstractC2904.m6267(context2, 10.0f));
                                relativeLayout2.addView(viewInflate2.getRootView(), new RelativeLayout.LayoutParams(-1, -2));
                            } catch (Exception unused) {
                                return;
                            }
                        }
                        break;
                }
            }
        });
    }
}
