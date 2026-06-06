package lin.xposed.hook.javaplugin.util;

import android.content.Context;
import androidx.compose.foundation.draganddrop.AbstractC0455;
import com.bumptech.glide.AbstractC3056;
import com.davemorrissey.labs.subscaleview.R;
import io.ktor.client.plugins.AbstractC3932;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Properties;
import java.util.UUID;
import lin.xposed.hook.javaplugin.controller.PluginManager;
import p028.C6297;
import p035.AbstractC6336;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class PluginDemoBuildUtil {
    private final C6297 config = new C6297(AbstractC3056.m6668(-3540432918661058227L));

    public static String calculateMD5(InputStream inputStream) throws NoSuchAlgorithmException, IOException {
        int i;
        MessageDigest messageDigest = MessageDigest.getInstance(AbstractC3056.m6668(-3540497811321933491L));
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
            try {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i2 = bufferedInputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i2);
                }
                bufferedInputStream.close();
                if (inputStream != null) {
                    inputStream.close();
                }
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb = new StringBuilder();
                for (byte b : bArrDigest) {
                    sb.append(String.format(AbstractC3056.m6668(-3540432854236548787L), Byte.valueOf(b)));
                }
                return sb.toString();
            } finally {
            }
        } catch (Throwable th) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private boolean compareFileMD5() {
        File file = new File(new File(AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540491364576022195L)), AbstractC3056.m6668(-3540432849941581491L)), AbstractC3056.m6668(-3540432828466745011L));
        if (file.exists()) {
            return calculateMD5(AbstractC6336.f17458.getResources().openRawResource(R.raw.main)).equals(calculateMD5(new FileInputStream(file)));
        }
        return false;
    }

    private void initDescFile(Context context, File file) throws IOException {
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.desc);
        AbstractC0455.m1171(file, inputStreamOpenRawResource);
        inputStreamOpenRawResource.close();
    }

    private void initInfoFile(File file) throws IOException {
        Properties properties = new Properties();
        String strReplace = UUID.randomUUID().toString().replace(AbstractC3056.m6668(-3540430762587475635L), AbstractC3056.m6668(-3540498958078201523L));
        properties.setProperty(AbstractC3056.m6668(-3540478612818120371L), AbstractC3056.m6668(-3540432849941581491L));
        properties.setProperty(AbstractC3056.m6668(-3540469077990723251L), strReplace);
        properties.setProperty(AbstractC3056.m6668(-3540430771177410227L), AbstractC3056.m6668(-3540432768337202867L));
        properties.setProperty(AbstractC3056.m6668(-3540431273688583859L), AbstractC3056.m6668(-3540432764042235571L));
        properties.setProperty(AbstractC3056.m6668(-3540431239328845491L), AbstractC3056.m6668(-3540432746862366387L));
        properties.setProperty(AbstractC3056.m6668(-3540433554316218035L), AbstractC3056.m6668(-3540463271194939059L));
        properties.setProperty(AbstractC3056.m6668(-3540431235033878195L), AbstractC3056.m6668(-3540432686732824243L));
        properties.store(new FileWriter(file), (String) null);
    }

    private void initMainJavaFile(Context context, File file) throws IOException {
        InputStream inputStreamOpenRawResource = context.getResources().openRawResource(R.raw.main);
        AbstractC0455.m1171(file, inputStreamOpenRawResource);
        inputStreamOpenRawResource.close();
    }

    public void createDemoPlugin(Context context) {
        if (compareFileMD5()) {
            return;
        }
        PluginManager.stopAllPlugin();
        File file = new File(AbstractC3932.m8313().concat(AbstractC3056.m6668(-3540491364576022195L)), AbstractC3056.m6668(-3540432849941581491L));
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(file, AbstractC3056.m6668(-3540430822717017779L));
        File file3 = new File(file, AbstractC3056.m6668(-3540432828466745011L));
        File file4 = new File(file, AbstractC3056.m6668(-3540431213559041715L));
        initInfoFile(file2);
        initMainJavaFile(context, file3);
        initDescFile(context, file4);
    }
}
