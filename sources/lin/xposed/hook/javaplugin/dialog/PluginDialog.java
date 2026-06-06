package lin.xposed.hook.javaplugin.dialog;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.compose.foundation.lazy.layout.C0707;
import com.alibaba.fastjson2.reader.C2699;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.interfaces.AbstractC3748;
import io.ktor.client.plugins.AbstractC3932;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import lin.xposed.hook.javaplugin.bean.PluginInfo;
import lin.xposed.hook.javaplugin.controller.C5531;
import lin.xposed.hook.javaplugin.controller.PluginManager;
import lin.xposed.hook.javaplugin.util.PluginDemoBuildUtil;
import lin.xposed.hook.javaplugin.view.PluginItemView;
import p010.AbstractC6151;
import p010.AbstractC6154;
import p175.AbstractC7734;
import p257.C8229;
import p257.RunnableC8233;
import p316.C8672;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class PluginDialog {
    private List<PluginInfo> currentPluginList;
    private String currentSortType;
    private final C8229 dialog;
    private ProgressBar loadingView;
    private final String pluginDir;
    private LinearLayout pluginListContainer;
    private View rootView;

    /* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
    public interface PluginLoadCallback {
        void notificationError();

        void notificationLoad(boolean z);
    }

    public PluginDialog(Context context) {
        C8229 c8229M13735 = C8229.m13735();
        this.dialog = c8229M13735;
        this.pluginDir = AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540431372472831667L));
        this.currentPluginList = new ArrayList();
        this.currentSortType = AbstractC3056.m6668(-3540431239328845491L);
        c8229M13735.f22722 = new AbstractC3748(R.layout.dialog_java_plugin_pager) { // from class: lin.xposed.hook.javaplugin.dialog.PluginDialog.1
            @Override // com.kongzue.dialogx.interfaces.AbstractC3748
            public void onBind(C8229 c8229, View view) {
                PluginDialog.this.rootView = view;
                PluginDialog.this.initViews();
                PluginDialog.this.setupPluginList();
                PluginDialog.this.loadPlugins();
            }
        };
        c8229M13735.m13737();
    }

    private void displayPlugins(List<PluginInfo> list) {
        this.pluginListContainer.removeAllViews();
        for (PluginInfo pluginInfo : list) {
            PluginItemView pluginItemView = new PluginItemView(this.rootView.getContext());
            pluginItemView.setPluginDialog(this);
            pluginItemView.bindPluginInfoData(pluginInfo);
            this.pluginListContainer.addView(pluginItemView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void filterPlugins(String str) {
        if (str == null || str.isEmpty()) {
            displayPlugins(this.currentPluginList);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String lowerCase = str.toLowerCase();
        for (PluginInfo pluginInfo : this.currentPluginList) {
            if (pluginInfo.getPluginName().toLowerCase().contains(lowerCase) || pluginInfo.getPluginVersion().toLowerCase().contains(lowerCase) || pluginInfo.getPluginAuthor().toLowerCase().contains(lowerCase)) {
                arrayList.add(pluginInfo);
            }
        }
        displayPlugins(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initViews() {
        TextView textView = (TextView) this.rootView.findViewById(R.id.plugin_path);
        textView.setText(AbstractC3056.m6668(-3540431333818126003L) + this.pluginDir);
        final int i = 0;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: lin.xposed.hook.javaplugin.dialog.飘花落叶言子楪世苏兰哲

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ PluginDialog f15281;

            {
                this.f15281 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i2 = i;
                PluginDialog pluginDialog = this.f15281;
                switch (i2) {
                    case 0:
                        pluginDialog.lambda$initViews$0(view);
                        break;
                    default:
                        pluginDialog.lambda$initViews$3(view);
                        break;
                }
            }
        });
        final int i2 = 1;
        ((Button) this.rootView.findViewById(R.id.create_demo_plugin)).setOnClickListener(new View.OnClickListener(this) { // from class: lin.xposed.hook.javaplugin.dialog.飘花落叶言子楪世苏兰哲

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ PluginDialog f15281;

            {
                this.f15281 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i22 = i2;
                PluginDialog pluginDialog = this.f15281;
                switch (i22) {
                    case 0:
                        pluginDialog.lambda$initViews$0(view);
                        break;
                    default:
                        pluginDialog.lambda$initViews$3(view);
                        break;
                }
            }
        });
        ((Button) this.rootView.findViewById(R.id.scriptDevelopmentDocumentation_btn)).setOnClickListener(new ViewOnClickListenerC5532(i));
        this.loadingView = (ProgressBar) this.rootView.findViewById(R.id.pb_loading);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViews$0(View view) {
        C8672.m14359(this.rootView.getContext(), this.pluginDir);
        AbstractC6151.m11561(AbstractC3056.m6668(-3540430182766890675L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initViews$1(View view) {
        AbstractC6151.m11561(AbstractC3056.m6668(-3540429654485913267L));
        C8229 c8229 = this.dialog;
        c8229.getClass();
        AbstractC3737.m8043(new RunnableC8233(c8229, 1));
        new PluginDialog(view.getContext()).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$initViews$2(View view) {
        int i = 1;
        try {
            new PluginDemoBuildUtil().createDemoPlugin(view.getContext());
            new Handler(Looper.getMainLooper()).post(new RunnableC5534(this, view, i));
        } catch (Exception e) {
            AbstractC6151.m11561(AbstractC3056.m6668(-3540429757565128371L));
            String strM6668 = AbstractC3056.m6668(-3540429736090291891L);
            String str = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViews$3(View view) {
        new Thread(new RunnableC5534(this, view, 0)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$initViews$4(View view) {
        Intent intent = new Intent();
        intent.setAction(AbstractC3056.m6668(-3540523744334466739L));
        intent.setData(Uri.parse(AbstractC3056.m6668(-3540431767609822899L)));
        AbstractC7734.m13018().startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setupPluginList$5(View view) {
        AbstractC6151.m11561(AbstractC3056.m6668(-3540431819149430451L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int lambda$sortPlugins$6(String str, String str2) {
        if (str == null && str2 == null) {
            return 0;
        }
        if (str == null) {
            return 1;
        }
        if (str2 == null) {
            return -1;
        }
        return str2.compareTo(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadPlugins() {
        this.loadingView.setVisibility(0);
        PluginInfo[] pluginInfoArrScanAllJavaPluginInfo = scanAllJavaPluginInfo();
        this.currentPluginList.clear();
        for (PluginInfo pluginInfo : pluginInfoArrScanAllJavaPluginInfo) {
            this.currentPluginList.add(pluginInfo);
        }
        displayPlugins(this.currentPluginList);
        this.loadingView.setVisibility(8);
    }

    private PluginInfo[] scanAllJavaPluginInfo() {
        File[] fileArrScanScriptDirectory = scanScriptDirectory();
        ArrayList arrayList = new ArrayList();
        if (fileArrScanScriptDirectory == null) {
            return (PluginInfo[]) arrayList.toArray(new PluginInfo[0]);
        }
        for (File file : fileArrScanScriptDirectory) {
            PluginInfo pluginInfoNewPluginInfo = PluginManager.newPluginInfo(file);
            if (pluginInfoNewPluginInfo != null) {
                arrayList.add(pluginInfoNewPluginInfo);
            }
        }
        return (PluginInfo[]) arrayList.toArray(new PluginInfo[0]);
    }

    private File[] scanScriptDirectory() {
        return new File(AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540491364576022195L))).listFiles(new C5531(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupPluginList() {
        FrameLayout frameLayout = (FrameLayout) this.rootView.findViewById(R.id.box);
        View viewInflate = LayoutInflater.from(this.rootView.getContext()).inflate(R.layout.item_java_plugin_pager, (ViewGroup) frameLayout, false);
        this.pluginListContainer = (LinearLayout) viewInflate.findViewById(R.id.rv_plugin_list);
        EditText editText = (EditText) viewInflate.findViewById(R.id.et_search);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_sort);
        editText.addTextChangedListener(new TextWatcher() { // from class: lin.xposed.hook.javaplugin.dialog.PluginDialog.2
            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                PluginDialog.this.filterPlugins(charSequence.toString());
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }
        });
        textView.setOnClickListener(new ViewOnClickListenerC5532(1));
        frameLayout.addView(viewInflate);
    }

    private void sortPlugins(String str) {
        ArrayList arrayList = new ArrayList(this.currentPluginList);
        arrayList.sort(Comparator.comparing(new C2699(11), new C0707(5)));
        displayPlugins(arrayList);
    }

    public void removePluginView(PluginItemView pluginItemView) {
        this.pluginListContainer.removeView(pluginItemView);
    }

    public void show() {
        this.dialog.m13736();
    }

    public void switchToLocalScript() {
        loadPlugins();
    }

    public void switchToAnOnlineScript() {
    }
}
