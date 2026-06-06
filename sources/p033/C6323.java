package p033;

import android.text.TextUtils;
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.AbstractC0053;
import androidx.compose.foundation.lazy.layout.C0707;
import androidx.compose.material.ripple.RunnableC1107;
import com.alibaba.fastjson2.AbstractC2904;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.C3060;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.bumptech.glide.ComponentCallbacks2C3063;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.util.C3763;
import com.lxj.xpopup.core.AbstractC3780;
import com.lxj.xpopup.util.AbstractC3787;
import com.lxj.xpopup.widget.VerticalRecyclerView;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import lin.xposed.hook.javaplugin.view.ViewOnLongClickListenerC5544;
import lin.xposed.hook.view.main.itemview.ViewOnClickListenerC5561;
import p035.AbstractC6336;

/* JADX INFO: renamed from: 飘花落叶言世哲楪兰子苏.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6323 extends AbstractC3780 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public static int f17429;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public static String f17430 = AbstractC3056.m6668(-3540498958078201523L);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public HorizontalScrollView f17431;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public VerticalRecyclerView f17432;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public ArrayList f17433;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public C6327 f17434;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final ArrayList f17435;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final HashSet f17436;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final ArrayList f17437;

    public C6323(C3763 c3763) {
        super(c3763);
        this.f17437 = new ArrayList();
        this.f17435 = new ArrayList();
        this.f17436 = new HashSet();
        this.f17433 = new ArrayList();
    }

    @Override // com.lxj.xpopup.core.AbstractC3780, com.lxj.xpopup.core.AbstractC3775
    public int getImplLayoutId() {
        return R.layout.emo_list_panel;
    }

    @Override // com.lxj.xpopup.core.AbstractC3775
    public int getMaxHeight() {
        return (int) (AbstractC3787.m8115(getContext()) * 0.7f);
    }

    @Override // com.lxj.xpopup.core.AbstractC3775
    public int getPopupHeight() {
        return (int) (AbstractC3787.m8115(getContext()) * 0.7f);
    }

    @Override // com.lxj.xpopup.core.AbstractC3775
    public final void onCreate() {
        this.f17431 = (HorizontalScrollView) findViewById(R.id.emo_title);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.PathBar);
        for (String str : AbstractC6324.m11879()) {
            TextView textView = new TextView(getContext());
            textView.setText(str);
            textView.setTextColor(getResources().getColor(R.color.font_plugin, null));
            textView.setTextSize(24.0f);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(AbstractC2904.m6267(getContext(), 10.0f), 0, AbstractC2904.m6267(getContext(), 10.0f), 0);
            linearLayout.addView(textView, layoutParams);
            textView.requestLayout();
            this.f17437.add(textView);
            textView.setOnClickListener(new ViewOnClickListenerC5561(this, 4, str));
            textView.setOnLongClickListener(new ViewOnLongClickListenerC5544(this, 1, str));
        }
        linearLayout.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        this.f17432 = (VerticalRecyclerView) findViewById(R.id.recyclerView);
        C6327 c6327 = new C6327(this, this.f17435);
        this.f17434 = c6327;
        this.f17432.setAdapter(c6327);
        m11878(f17430);
        this.f17432.addOnScrollListener(new C6328());
    }

    @Override // com.lxj.xpopup.core.AbstractC3775
    public final void onDismiss() {
        for (View view : this.f17436) {
            ComponentCallbacks2C3063 componentCallbacks2C3063M6720 = ComponentCallbacks2C3057.m6720(AbstractC6336.f17458);
            componentCallbacks2C3063M6720.getClass();
            componentCallbacks2C3063M6720.m6750(new C3060(view));
        }
        ComponentCallbacks2C3057.m6722(AbstractC6336.f17458).m6723();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m11877(String str) {
        ArrayList arrayList = this.f17435;
        arrayList.clear();
        String str2 = AbstractC6324.f17438;
        File[] fileArrListFiles = new File(AbstractC0053.m146(new StringBuilder(), AbstractC6324.f17438, str)).listFiles();
        ArrayList arrayList2 = new ArrayList();
        if (fileArrListFiles != null) {
            int length = fileArrListFiles.length;
            C6322[] c6322Arr = new C6322[length];
            for (int i = 0; i < fileArrListFiles.length; i++) {
                C6322 c6322 = new C6322();
                c6322Arr[i] = c6322;
                File file = fileArrListFiles[i];
                c6322.f17428 = file;
                c6322.f17427 = file.lastModified();
            }
            Arrays.sort(c6322Arr, new C0707(6));
            for (int i2 = 0; i2 < length; i2++) {
                fileArrListFiles[i2] = c6322Arr[i2].f17428;
            }
            for (File file2 : fileArrListFiles) {
                if (file2.isFile() && !file2.getName().endsWith(AbstractC3056.m6668(-3540471212589469363L))) {
                    C6325 c6325 = new C6325();
                    c6325.f17441 = 1;
                    file2.getName();
                    c6325.f17442 = file2.getAbsolutePath();
                    arrayList2.add(c6325);
                }
            }
        }
        this.f17433 = arrayList2;
        int size = (arrayList2.size() / 4) + 1;
        for (int i3 = 0; i3 < size; i3++) {
            arrayList.add(new ArrayList());
        }
        for (int i4 = 0; i4 < this.f17433.size(); i4++) {
            ((ArrayList) arrayList.get(i4 / 4)).add((C6325) this.f17433.get(i4));
        }
        this.f17434.m4781();
        this.f17432.postDelayed(new RunnableC1107(this, 17), 100L);
        f17430 = str;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m11878(String str) {
        ArrayList arrayListM11879 = AbstractC6324.m11879();
        if (arrayListM11879.isEmpty()) {
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        ArrayList arrayList = this.f17437;
        if (zIsEmpty) {
            m11877((String) arrayListM11879.get(0));
            ((View) arrayList.get(0)).setBackground(getResources().getDrawable(R.drawable.menu_item_base, null));
            return;
        }
        if (!arrayListM11879.contains(str)) {
            m11877((String) arrayListM11879.get(0));
            ((View) arrayList.get(0)).setBackground(getResources().getDrawable(R.drawable.menu_item_base, null));
            return;
        }
        int i = 0;
        while (true) {
            if (i >= arrayListM11879.size()) {
                break;
            }
            if (((String) arrayListM11879.get(i)).equals(str)) {
                this.f17431.post(new RunnableC6330(this, i, 0));
                break;
            }
            i++;
        }
        m11877(str);
    }
}
