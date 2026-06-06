package p033;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bumptech.glide.C3061;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.bumptech.glide.ComponentCallbacks2C3063;
import com.davemorrissey.labs.subscaleview.R;
import com.lxj.xpopup.util.AbstractC3787;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import lin.xposed.hook.javaplugin.view.ViewOnLongClickListenerC5544;
import lin.xposed.hook.view.main.itemview.ViewOnClickListenerC5561;
import p035.AbstractC6336;
import p230.C8044;
import p273.AbstractC8338;
import p273.C8335;
import p273.C8339;

/* JADX INFO: renamed from: 飘花落叶言世哲楪兰子苏.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C6327 extends AbstractC8338 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final /* synthetic */ C6323 f17444;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6327(C6323 c6323, ArrayList arrayList) {
        super(arrayList);
        this.f17444 = c6323;
        arrayList.getClass();
        this.f23004 = R.layout.emo_pic_container;
        C8339 c8339 = new C8339(this);
        C8044 c8044 = this.f23003;
        c8044.getClass();
        SparseArray sparseArray = (SparseArray) c8044.f22219;
        sparseArray.put(sparseArray.size(), c8339);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final void m11880(C8335 c8335, Object obj) {
        LinearLayout linearLayout = (LinearLayout) c8335.f22999;
        linearLayout.removeAllViews();
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        C6323 c6323 = this.f17444;
        Context context = c6323.getContext();
        HashSet hashSet = c6323.f17436;
        int i = 5;
        layoutParams.height = (AbstractC3787.m8122(context) / 5) + 20;
        linearLayout.requestLayout();
        for (C6325 c6325 : (ArrayList) obj) {
            ImageView imageView = new ImageView(c6323.getContext());
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(AbstractC3787.m8122(c6323.getContext()) / 5, AbstractC3787.m8122(c6323.getContext()) / 5);
            layoutParams2.setMargins((AbstractC3787.m8122(c6323.getContext()) / 5) / 5, 10, 0, 10);
            int i2 = c6325.f17441;
            int i3 = 2;
            if (i2 == 1) {
                ((C3061) ComponentCallbacks2C3057.m6720(AbstractC6336.f17458).m6754(new File(c6325.f17442)).m6554()).m6744(imageView);
                hashSet.add(imageView);
                imageView.setOnLongClickListener(new ViewOnLongClickListenerC5544(this, i3, c6325));
            } else if (i2 == 2) {
                try {
                    if (TextUtils.isEmpty(null)) {
                        ComponentCallbacks2C3063 componentCallbacks2C3063M6720 = ComponentCallbacks2C3057.m6720(AbstractC6336.f17458);
                        ((C3061) ((C3061) componentCallbacks2C3063M6720.m6755(Drawable.class).m6741(new URL(c6325.f17439)).m6565(R.drawable.loading)).m6554()).m6744(imageView);
                    } else {
                        ComponentCallbacks2C3063 componentCallbacks2C3063M67202 = ComponentCallbacks2C3057.m6720(AbstractC6336.f17458);
                        ((C3061) ((C3061) componentCallbacks2C3063M67202.m6755(Drawable.class).m6741(new URL(null)).m6565(R.drawable.loading)).m6554()).m6744(imageView);
                    }
                    hashSet.add(imageView);
                    imageView.setOnClickListener(null);
                } catch (MalformedURLException e) {
                    e.printStackTrace();
                }
            }
            linearLayout.addView(imageView, layoutParams2);
            imageView.setOnClickListener(new ViewOnClickListenerC5561(this, i, c6325));
        }
    }
}
