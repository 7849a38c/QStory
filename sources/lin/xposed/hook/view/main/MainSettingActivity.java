package lin.xposed.hook.view.main;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.animation.core.C0325;
import androidx.compose.ui.platform.RunnableC1898;
import androidx.fragment.app.AbstractC2313;
import androidx.fragment.app.AbstractComponentCallbacksC2338;
import androidx.fragment.app.C2332;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bsh.C2632;
import com.bumptech.glide.AbstractC3055;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import com.google.gson.C3251;
import com.google.gson.C3252;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.AbstractC4394;
import lin.xposed.hook.javaplugin.dialog.ViewOnClickListenerC5532;
import lin.xposed.hook.javaplugin.view.C5548;
import lin.xposed.hook.view.main.itemview.info.ItemUiInfoManager;
import net.bytebuddy.description.method.MethodDescription;
import p007.C6129;
import p007.C6130;
import p007.C6146;
import p007.ViewOnClickListenerC6136;
import p008.C6147;
import p011.ViewOnClickListenerC6159;
import p035.AbstractC6336;
import p257.C8204;
import p331.C8795;
import p335.AbstractC8800;
import p342.C8817;
import p348.InterfaceC8857;
import p349.C8861;
import p352.RunnableC8868;
import p398.C9149;
import top.sacz.xphelper.activity.BaseActivity;
import top.suzhelan.qstory.hook.item.chat.ViewOnClickListenerC5839;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0017\u0010\u0003R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b-\u0010(¨\u00060"}, d2 = {"Llin/xposed/hook/view/main/MainSettingActivity;", "Ltop/sacz/xphelper/activity/BaseActivity;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "Lkotlin/飘花落叶言子楪兰苏哲世;", "initView", "setTitleBarAttribute", "", "text", "setTitleCenterText", "(Ljava/lang/String;)V", "Landroid/content/Context;", "newBase", "attachBaseContext", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onResume", "Landroid/view/View;", "titleLayout", "Landroid/view/View;", "getTitleLayout", "()Landroid/view/View;", "setTitleLayout", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "centerText", "Landroid/widget/TextView;", "getCenterText", "()Landroid/widget/TextView;", "setCenterText", "(Landroid/widget/TextView;)V", "Landroid/widget/ImageView;", "leftIcon", "Landroid/widget/ImageView;", "getLeftIcon", "()Landroid/widget/ImageView;", "setLeftIcon", "(Landroid/widget/ImageView;)V", "searchIcon", "Companion", "飘花落叶言世兰子哲楪苏/飘花落叶言子楪苏哲兰世", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class MainSettingActivity extends BaseActivity {
    public static final int $stable = 8;
    public static final C6146 Companion = new C6146();
    private static boolean isSponsorDialog = true;
    public static ImageView setting_bar_right;
    public TextView centerText;
    public ImageView leftIcon;
    private ImageView searchIcon;
    public View titleLayout;

    public static final ImageView getSetting_bar_right() {
        Companion.getClass();
        ImageView imageView = setting_bar_right;
        if (imageView != null) {
            return imageView;
        }
        AbstractC4394.m8918(AbstractC3056.m6668(-3540421786105826995L));
        throw null;
    }

    private final void initView() {
        String strM6668 = AbstractC3056.m6668(-3540424186992545459L);
        ItemUiInfoManager.init();
        View viewFindViewById = findViewById(R.id.setting_title_bar);
        AbstractC3056.m6668(-3540422292911967923L);
        viewFindViewById.getClass();
        setTitleLayout(viewFindViewById);
        C6146 c6146 = Companion;
        View viewFindViewById2 = findViewById(R.id.setting_title_bar_user_avatar);
        AbstractC3056.m6668(-3540422292911967923L);
        viewFindViewById2.getClass();
        c6146.getClass();
        AbstractC3056.m6668(-3540421691616546483L);
        setting_bar_right = (ImageView) viewFindViewById2;
        View viewFindViewById3 = getTitleLayout().findViewById(R.id.ic_top_left);
        AbstractC3056.m6668(-3540422292911967923L);
        viewFindViewById3.getClass();
        setLeftIcon((ImageView) viewFindViewById3);
        View viewFindViewById4 = getTitleLayout().findViewById(R.id.title_center_text);
        AbstractC3056.m6668(-3540422292911967923L);
        viewFindViewById4.getClass();
        setCenterText((TextView) viewFindViewById4);
        ((TextView) findViewById(R.id.tv_version)).setText(AbstractC3056.m6668(-3540396222460481203L) + AbstractC6336.f17460 + AbstractC3056.m6668(-3540424668028882611L));
        View viewFindViewById5 = getTitleLayout().findViewById(R.id.ic_top_search);
        AbstractC3056.m6668(-3540422292911967923L);
        viewFindViewById5.getClass();
        this.searchIcon = (ImageView) viewFindViewById5;
        setTitleBarAttribute();
        String string = getString(R.string.app_name);
        AbstractC3056.m6668(-3540424590719471283L);
        string.getClass();
        setTitleCenterText(string);
        AbstractC2313 supportFragmentManager = getSupportFragmentManager();
        AbstractC3056.m6668(-3540424526294961843L);
        supportFragmentManager.getClass();
        C2332 c2332 = new C2332(supportFragmentManager);
        AbstractC3056.m6668(-3540424960086658739L);
        AbstractComponentCallbacksC2338 abstractComponentCallbacksC2338M4365 = supportFragmentManager.m4365(strM6668);
        if (abstractComponentCallbacksC2338M4365 == null) {
            abstractComponentCallbacksC2338M4365 = new C6147();
        }
        c2332.m4421(R.id.itemList_container, abstractComponentCallbacksC2338M4365, AbstractC3056.m6668(-3540424848417509043L));
        c2332.m4418(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onResume$lambda$0() {
        C8795 c8795 = new C8795();
        c8795.f24758 = AbstractC3056.m6668(-3540499731172314803L);
        c8795.f24757 = AbstractC3056.m6668(-3540653606965628595L);
        int i = 0;
        c8795.f24756 = 0;
        c8795.f24755 = AbstractC3056.m6668(-3540653606965628595L);
        C8795 c87952 = (C8795) new C8817().m14462(C8795.class, AbstractC3056.m6668(-3540653632735432371L));
        if (c87952 != null) {
            c8795 = c87952;
        }
        Integer num = c8795.f24756;
        if (num != null && num.intValue() == 0 && isSponsorDialog) {
            C8861 c8861 = C8861.f24973;
            C3251 c3251 = new C3251();
            c3251.m7347();
            C3252 c3252M7348 = c3251.m7348();
            C0325 c0325 = new C0325(19);
            c0325.m971(AbstractC3056.m6668(-3540785410922008243L));
            C8861.f24973.getClass();
            c0325.f1095 = C8861.m14507(false);
            ((ArrayList) c0325.f1094).add(new C9149(c3252M7348));
            Object objM547 = c0325.m970().m547(InterfaceC8857.class);
            AbstractC3056.m6668(-3540785840418737843L);
            objM547.getClass();
            C8204 c8204 = new C8204();
            c8204.f22614 = AbstractC3056.m6668(-3540766126518849203L);
            c8204.mo13703();
            c8204.mo13702(false);
            c8204.mo13704(AbstractC3056.m6668(-3540766113633947315L));
            c8204.mo13701(AbstractC3056.m6668(-3540766899612962483L), new C5548(4));
            c8204.m13713();
            AbstractC8800.f24774.execute(new RunnableC8868(c8204, i));
            isSponsorDialog = false;
        }
    }

    public static final void setSetting_bar_right(ImageView imageView) {
        Companion.getClass();
        AbstractC3056.m6668(-3540421691616546483L);
        imageView.getClass();
        setting_bar_right = imageView;
    }

    private final void setTitleBarAttribute() {
        Companion.getClass();
        ImageView imageView = setting_bar_right;
        if (imageView == null) {
            AbstractC4394.m8918(AbstractC3056.m6668(-3540421786105826995L));
            throw null;
        }
        int i = 10;
        imageView.setOnClickListener(new ViewOnClickListenerC5532(i));
        ImageView imageView2 = this.searchIcon;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new ViewOnClickListenerC3182(this, i));
        } else {
            AbstractC4394.m8918(AbstractC3056.m6668(-3540424814057770675L));
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTitleBarAttribute$lambda$0(View view) {
        Context context = view.getContext();
        AbstractC3056.m6668(-3540424766813130419L);
        context.getClass();
        AbstractC3056.m6668(-3540495801277238963L);
        ViewOnClickListenerC6159 viewOnClickListenerC6159 = new ViewOnClickListenerC6159(context);
        View viewInflate = LayoutInflater.from(viewOnClickListenerC6159.getContext()).inflate(R.layout.user_info_templates, (ViewGroup) null, false);
        AbstractC3056.m6668(-3540422000854191795L);
        viewInflate.getClass();
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        View viewFindViewById = viewGroup.findViewById(R.id.user_uin);
        AbstractC3056.m6668(-3540422292911967923L);
        viewFindViewById.getClass();
        View viewFindViewById2 = viewGroup.findViewById(R.id.user_name);
        AbstractC3056.m6668(-3540422292911967923L);
        viewFindViewById2.getClass();
        viewOnClickListenerC6159.f16788 = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewGroup.findViewById(R.id.user_identityName);
        AbstractC3056.m6668(-3540422292911967923L);
        viewFindViewById3.getClass();
        viewOnClickListenerC6159.f16786 = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewGroup.findViewById(R.id.user_label);
        AbstractC3056.m6668(-3540422292911967923L);
        viewFindViewById4.getClass();
        viewOnClickListenerC6159.f16787 = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewGroup.findViewById(R.id.user_avatar);
        AbstractC3056.m6668(-3540422292911967923L);
        viewFindViewById5.getClass();
        viewOnClickListenerC6159.f16784 = (ImageView) viewFindViewById5;
        View viewFindViewById6 = viewGroup.findViewById(R.id.enter_sponsorship);
        AbstractC3056.m6668(-3540422292911967923L);
        viewFindViewById6.getClass();
        viewOnClickListenerC6159.f16782 = (Button) viewFindViewById6;
        View viewFindViewById7 = viewGroup.findViewById(R.id.refreshUserInformation);
        AbstractC3056.m6668(-3540422292911967923L);
        viewFindViewById7.getClass();
        viewOnClickListenerC6159.f16785 = (Button) viewFindViewById7;
        View viewFindViewById8 = viewGroup.findViewById(R.id.tv_sponsor_end_date);
        AbstractC3056.m6668(-3540422292911967923L);
        viewFindViewById8.getClass();
        viewOnClickListenerC6159.f16783 = (TextView) viewFindViewById8;
        viewOnClickListenerC6159.m11584();
        viewOnClickListenerC6159.setContentView(viewGroup);
        viewOnClickListenerC6159.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTitleBarAttribute$lambda$1(MainSettingActivity mainSettingActivity, View view) {
        C6129.f16714.getClass();
        AbstractC3056.m6668(-3540499941625712307L);
        mainSettingActivity.getClass();
        Dialog dialog = new Dialog(mainSettingActivity, 605225662);
        View viewInflate = LayoutInflater.from(mainSettingActivity).inflate(R.layout.dialog_search, (ViewGroup) null);
        dialog.setContentView(viewInflate);
        Window window = dialog.getWindow();
        if (window != null) {
            window.setLayout((int) (((double) mainSettingActivity.getResources().getDisplayMetrics().widthPixels) * 0.9d), -2);
        }
        Window window2 = dialog.getWindow();
        if (window2 != null) {
            window2.setGravity(17);
        }
        Window window3 = dialog.getWindow();
        if (window3 != null) {
            window3.setBackgroundDrawableResource(android.R.color.transparent);
        }
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        EditText editText = (EditText) viewInflate.findViewById(R.id.et_search);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_clear);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.layout_history);
        FlexboxLayout flexboxLayout = (FlexboxLayout) viewInflate.findViewById(R.id.flow_history);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_clear_history);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(R.id.rv_results);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_results_title);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.tv_no_results);
        flexboxLayout.getClass();
        linearLayout.getClass();
        textView.getClass();
        editText.getClass();
        C6129.m11524(flexboxLayout, linearLayout, textView, editText);
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        editText.addTextChangedListener(new C6130(imageView, linearLayout, recyclerView, textView2, textView3, mainSettingActivity, dialog));
        imageView.setOnClickListener(new ViewOnClickListenerC6136(editText, 0));
        textView.setOnClickListener(new ViewOnClickListenerC5839(flexboxLayout, linearLayout, textView, editText, dialog));
        dialog.show();
        editText.requestFocus();
        Window window4 = dialog.getWindow();
        if (window4 != null) {
            window4.setSoftInputMode(5);
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        AbstractC3056.m6668(-3540424247122087603L);
        newBase.getClass();
        super.attachBaseContext(newBase);
    }

    public final TextView getCenterText() {
        TextView textView = this.centerText;
        if (textView != null) {
            return textView;
        }
        AbstractC4394.m8918(AbstractC3056.m6668(-3540424354496270003L));
        throw null;
    }

    public final ImageView getLeftIcon() {
        ImageView imageView = this.leftIcon;
        if (imageView != null) {
            return imageView;
        }
        AbstractC4394.m8918(AbstractC3056.m6668(-3540424324431498931L));
        throw null;
    }

    public final View getTitleLayout() {
        View view = this.titleLayout;
        if (view != null) {
            return view;
        }
        AbstractC4394.m8918(AbstractC3056.m6668(-3540424406035877555L));
        throw null;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        AbstractC3056.m6668(-3540424212762349235L);
        newConfig.getClass();
        super.onConfigurationChanged(newConfig);
    }

    @Override // top.sacz.xphelper.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.root_layout);
        requestTranslucentStatusBar();
        C8795 c8795 = new C8795();
        c8795.f24758 = AbstractC3056.m6668(-3540499731172314803L);
        c8795.f24757 = AbstractC3056.m6668(-3540653606965628595L);
        c8795.f24756 = 0;
        c8795.f24755 = AbstractC3056.m6668(-3540653606965628595L);
        C8795 c87952 = (C8795) new C8817().m14462(C8795.class, AbstractC3056.m6668(-3540653632735432371L));
        if (c87952 != null) {
            c8795 = c87952;
        }
        if (c8795.f24756.intValue() < 0) {
            System.exit(0);
            C2632.m5294(AbstractC3056.m6668(-3540419273549958835L));
            return;
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.setting_title_bar);
        Context context = viewGroup.getContext();
        AbstractC3055.m6621((Activity) context);
        int identifier = context.getResources().getIdentifier(AbstractC3056.m6668(-3540502587325566643L), AbstractC3056.m6668(-3540502664634977971L), AbstractC3056.m6668(-3540502621685305011L));
        int dimensionPixelSize = identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0;
        viewGroup.getLayoutParams().height += dimensionPixelSize;
        viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop() + dimensionPixelSize, viewGroup.getPaddingRight(), viewGroup.getPaddingBottom());
        initView();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC1898(6), 500L);
    }

    public final void setCenterText(TextView textView) {
        AbstractC3056.m6668(-3540421691616546483L);
        textView.getClass();
        this.centerText = textView;
    }

    public final void setLeftIcon(ImageView imageView) {
        AbstractC3056.m6668(-3540421691616546483L);
        imageView.getClass();
        this.leftIcon = imageView;
    }

    public final void setTitleCenterText(String text) {
        AbstractC3056.m6668(-3540424268596924083L);
        text.getClass();
        getCenterText().setText(text);
    }

    public final void setTitleLayout(View view) {
        AbstractC3056.m6668(-3540421691616546483L);
        view.getClass();
        this.titleLayout = view;
    }
}
