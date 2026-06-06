package p319;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.alibaba.fastjson2.AbstractC2904;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import com.bumptech.glide.C3061;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.davemorrissey.labs.subscaleview.R;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.reflect.jvm.internal.impl.types.C4874;
import lin.xposed.hook.javaplugin.view.ViewOnClickListenerC5543;
import p053.AbstractC6557;
import p175.AbstractC7734;
import p257.C8204;
import p257.C8217;
import p324.C8735;
import top.suzhelan.qstory.ui.views.CustomMaterialCheckBox;

/* JADX INFO: renamed from: 飘花落叶言苏世兰哲子楪.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8696 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final ExecutorService f24526 = Executors.newFixedThreadPool(4);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final Handler f24525 = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static void m14378(Map map) {
        Activity activityM13018;
        AbstractC3056.m6668(-3540561896528957107L);
        if (map.isEmpty() || (activityM13018 = AbstractC7734.m13018()) == null) {
            return;
        }
        AbstractC3065.m6858(activityM13018);
        C8735.f24637.getClass();
        List listM14409 = C8735.m14409();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C4874 c4874 = new C4874(map.size());
        C8204 c8204 = new C8204();
        c8204.f22614 = AbstractC3056.m6668(-3540561870759153331L);
        c8204.mo13703();
        C8217 c8217 = new C8217(6);
        c8204.f22613 = c8217;
        if (c8204.f11579) {
            c8217.mo8079(c8204.f22615);
        }
        c8204.f22616 = new C8695(map, c4874, listM14409, linkedHashSet);
        c8204.mo13703();
        String strM6668 = AbstractC3056.m6668(-3540561771974905523L);
        C8697 c8697 = new C8697(linkedHashSet, 0);
        c8204.f22630 = strM6668;
        c8204.f22621 = c8697;
        c8204.mo13703();
        c8204.mo13701(AbstractC3056.m6668(-3540471070855548595L), new C8704(1, linkedHashSet, c4874, map));
        c8204.m13713();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static void m14379(LinearLayout linearLayout, List list, LinkedHashSet linkedHashSet) {
        Context context = linearLayout.getContext();
        if (list.isEmpty()) {
            TextView textView = new TextView(context);
            textView.setText(AbstractC3056.m6668(-3540562399040130739L));
            textView.setTextSize(14.0f);
            int iM6267 = AbstractC2904.m6267(context, 12.0f);
            textView.setPadding(iM6267, iM6267, iM6267, iM6267);
            textView.setGravity(17);
            linearLayout.addView(textView);
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            View viewInflate = AbstractC6557.m12029(context).inflate(R.layout.item_save_sticker_dir, (ViewGroup) null, false);
            AbstractC3056.m6668(-3540422000854191795L);
            viewInflate.getClass();
            View view = (ViewGroup) viewInflate;
            CustomMaterialCheckBox customMaterialCheckBox = (CustomMaterialCheckBox) view.findViewById(R.id.cb_dir);
            TextView textView2 = (TextView) view.findViewById(R.id.tv_dir_name);
            customMaterialCheckBox.setOnClickListener(null);
            customMaterialCheckBox.setClickable(false);
            customMaterialCheckBox.setFocusable(false);
            textView2.setText(str);
            view.setOnClickListener(new ViewOnClickListenerC5543(customMaterialCheckBox, linkedHashSet, str, 6));
            linearLayout.addView(view);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m14380(ImageView imageView, String str) {
        try {
            ((C3061) ComponentCallbacks2C3057.m6720(imageView.getContext()).m6751(str).m6554()).m6744(imageView);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m14381(ImageView imageView, String str) {
        try {
            ((C3061) ComponentCallbacks2C3057.m6720(imageView.getContext()).m6754(new File(str)).m6554()).m6744(imageView);
        } catch (Exception unused) {
        }
    }
}
