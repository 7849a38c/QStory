package lin.xposed.hook.javaplugin.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.AbstractC3054;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.interfaces.RunnableC3741;
import io.ktor.client.plugins.AbstractC3932;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import lin.xposed.hook.javaplugin.bean.PluginInfo;
import lin.xposed.hook.javaplugin.online.OnlinePluginTool;
import lin.xposed.hook.javaplugin.online.bean.PluginVO;
import p010.AbstractC6151;
import p031.DialogC6308;
import p036.C6348;
import p036.C6349;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class DownloadPluginItemView extends PluginItemView {
    private final TextView downloadCountTextView;
    private final ImageView downloadImage;
    private final TextView uploadTimeTextView;

    public DownloadPluginItemView(Context context) {
        super(context);
        this.downloadImage = (ImageView) findViewById(R.id.plugin_download_image);
        this.downloadCountTextView = (TextView) findViewById(R.id.plugin_download_count);
        this.uploadTimeTextView = (TextView) findViewById(R.id.plugin_upload_time);
        hideLocalPluginView();
        showOnlinePluginView();
    }

    private void hideLocalPluginView() {
        this.progressBar.setVisibility(8);
        this.autoLoadCheckbox.setVisibility(8);
        this.pluginSwitch.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setDownloadClick$0(long j) throws Exception {
        OnlinePluginTool onlinePluginTool = new OnlinePluginTool();
        File file = new File(AbstractC3932.m8321(AbstractC3056.m6668(-3540436453419142835L)), AbstractC3056.m6668(-3540436423354371763L) + j + AbstractC3056.m6668(-3540436388994633395L));
        onlinePluginTool.downloadScript(j, file);
        AbstractC3054.m6577(file.getAbsolutePath(), AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540491364576022195L)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$setDownloadClick$1(DialogC6308 dialogC6308) {
        dialogC6308.f17402.setText(AbstractC3056.m6668(-3540438205765799603L));
        String strM6668 = AbstractC3056.m6668(-3540438167111093939L);
        TextView textView = dialogC6308.f17400;
        if (textView.getVisibility() == 8) {
            textView.setVisibility(0);
        }
        textView.setText(strM6668);
        dialogC6308.f17396 = true;
        dialogC6308.f17397.setVisibility(8);
        AbstractC6151.m11561(AbstractC3056.m6668(-3540436462009077427L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$setDownloadClick$2(long j, View view) {
        DialogC6308 dialogC6308 = new DialogC6308(getContext());
        dialogC6308.f17402.setText(AbstractC3056.m6668(-3540438330319851187L));
        String str = AbstractC3056.m6668(-3540438265895341747L) + j;
        TextView textView = dialogC6308.f17400;
        int i = 0;
        if (textView.getVisibility() == 8) {
            textView.setVisibility(0);
        }
        textView.setText(str);
        dialogC6308.show();
        C6348 c6348 = new C6348();
        c6348.f17478 = new RunnableC3741(c6348, 9, new C5541(j));
        c6348.f17477 = new RunnableC5540(dialogC6308, i);
        HashMap map = C6348.f17476;
        ExecutorService executorService = (ExecutorService) map.get(DownloadPluginItemView.class);
        if (executorService == null) {
            C6349 c6349 = new C6349(1, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue());
            map.put(DownloadPluginItemView.class, c6349);
            executorService = c6349;
        }
        executorService.execute(c6348.f17478);
    }

    private void setDownloadCountText(int i) {
        this.downloadCountTextView.setText(AbstractC3056.m6668(-3540438338909785779L) + i);
    }

    private void setUploadTimeText(Date date) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(AbstractC3056.m6668(-3540437918002990771L));
        this.uploadTimeTextView.setText(AbstractC3056.m6668(-3540438381859458739L) + simpleDateFormat.format(date));
    }

    private void showOnlinePluginView() {
        this.downloadImage.setVisibility(0);
        this.downloadCountTextView.setVisibility(0);
        this.uploadTimeTextView.setVisibility(0);
    }

    public void bindPluginData(PluginVO pluginVO) {
        PluginInfo pluginInfo = pluginVO.getPluginInfo();
        this.pluginInfo = pluginInfo;
        setDownloadClick(pluginVO.getCloudId());
        setPluginNameText(pluginInfo.getPluginName());
        setAuthorText(AbstractC3056.m6668(-3540437986722467507L) + pluginInfo.getPluginAuthor());
        setDescText(AbstractC3056.m6668(-3540437969542598323L) + pluginInfo.getPluginDesc());
        setPluginVersionText(AbstractC3056.m6668(-3540437952362729139L) + pluginInfo.getPluginVersion());
        setPluginIdText(AbstractC3056.m6668(-3540437935182859955L) + pluginInfo.getPluginID());
        setDownloadCountText(pluginVO.getDownloadCount());
        setUploadTimeText(pluginVO.getCreateTime());
        setOnClickListener(this);
    }

    public void setDownloadClick(final long j) {
        this.downloadImage.setOnClickListener(new View.OnClickListener() { // from class: lin.xposed.hook.javaplugin.view.飘花落叶言子楪世苏哲兰
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f15297.lambda$setDownloadClick$2(j, view);
            }
        });
    }
}
