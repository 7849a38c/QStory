package p327;

import android.os.Environment;
import android.view.View;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import com.google.android.material.textfield.ViewOnClickListenerC3182;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import net.bytebuddy.description.method.MethodDescription;
import p007.AbstractC6133;
import p010.AbstractC6154;
import p331.C8795;
import p336.AbstractC8801;
import p391.C9111;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言苏世哲子兰楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"L飘花落叶言苏世哲子兰楪/飘花落叶言子楪世苏兰哲;", "L飘花落叶言苏世楪兰哲子/飘花落叶言子楪世苏兰哲;", MethodDescription.CONSTRUCTOR_INTERNAL_NAME, "()V", "app_publishRelease"}, k = 1, mv = {2, 3, 0}, xi = 50)
public final class C8770 extends AbstractC8801 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public static final String f24708;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public static final String f24709;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public boolean f24713;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C9111 f24712 = new C9111(AbstractC3056.m6668(-3540600315011419827L), 0);

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final SimpleDateFormat f24711 = new SimpleDateFormat(AbstractC3056.m6668(-3540413393739730611L), Locale.getDefault());

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final SimpleDateFormat f24710 = new SimpleDateFormat(AbstractC3056.m6668(-3540600267766779571L), Locale.getDefault());

    static {
        AbstractC3056.m6668(-3540600370845994675L);
        AbstractC3056.m6668(-3540600315011419827L);
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        f24708 = externalStorageDirectory + AbstractC3056.m6668(-3540599112420576947L);
        f24709 = externalStorageDirectory + AbstractC3056.m6668(-3540599464607895219L);
    }

    public C8770() {
        new SimpleDateFormat(AbstractC3056.m6668(-3540415137496452787L), Locale.getDefault());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static void m14435() {
        String str = f24709;
        File file = new File(str);
        if (!file.exists()) {
            if (file.mkdirs()) {
                m14439(file);
                return;
            } else {
                C5880.m11229(AbstractC6133.m11557(-3540600065903316659L, new StringBuilder(), str));
                return;
            }
        }
        if (!file.isDirectory()) {
            C5880.m11229(AbstractC6133.m11557(-3540600568414490291L, new StringBuilder(), str));
        } else {
            if (new File(file, AbstractC3056.m6668(-3540506366896787123L)).exists()) {
                return;
            }
            m14439(file);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static void m14436() {
        File[] fileArrListFiles;
        try {
            m14435();
        } catch (IOException e) {
            AbstractC6154.m11574(AbstractC3056.m6668(-3540600370845994675L), AbstractC3056.m6668(-3540600830407495347L), e, true);
        }
        File file = new File(f24709);
        if (file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    String name = file2.getName();
                    AbstractC3056.m6668(-3540617894312562355L);
                    name.getClass();
                    Locale locale = Locale.getDefault();
                    AbstractC3056.m6668(-3540422168357916339L);
                    locale.getClass();
                    String lowerCase = name.toLowerCase(locale);
                    AbstractC3056.m6668(-3540423362358824627L);
                    lowerCase.getClass();
                    if (lowerCase.endsWith(AbstractC3056.m6668(-3540436388994633395L))) {
                        file2.delete();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static void m14437(File file, String str, ZipOutputStream zipOutputStream) throws IOException {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                m14437(file2, str + '/' + file2.getName(), zipOutputStream);
            } else {
                FileInputStream fileInputStream = new FileInputStream(file2);
                try {
                    zipOutputStream.putNextEntry(new ZipEntry(str + '/' + file2.getName()));
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i = fileInputStream.read(bArr);
                        if (i <= 0) {
                            break;
                        } else {
                            zipOutputStream.write(bArr, 0, i);
                        }
                    }
                    zipOutputStream.closeEntry();
                    fileInputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC3065.m6841(fileInputStream, th);
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static String m14438(long j) {
        if (j < 1024) {
            return j + AbstractC3056.m6668(-3540600765982985907L);
        }
        if (j < 1048576) {
            String str = String.format(AbstractC3056.m6668(-3540600735918214835L), Arrays.copyOf(new Object[]{Double.valueOf(j / 1024.0d)}, 1));
            AbstractC3056.m6668(-3540421077436223155L);
            return str;
        }
        String str2 = String.format(AbstractC3056.m6668(-3540600701558476467L), Arrays.copyOf(new Object[]{Double.valueOf(j / 1048576.0d)}, 1));
        AbstractC3056.m6668(-3540421077436223155L);
        return str2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static void m14439(File file) throws IOException {
        FileWriter fileWriter = new FileWriter(new File(file, AbstractC3056.m6668(-3540506366896787123L)));
        try {
            fileWriter.write(AbstractC3056.m6668(-3540498958078201523L));
            fileWriter.close();
        } finally {
        }
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        AbstractC3056.m6668(-3540420089593745075L);
        classLoader.getClass();
        new Thread(new RunnableC8771(this, 0)).start();
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540600199047302835L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final File m14440() {
        String str = f24708;
        File file = new File(str);
        if (!file.exists()) {
            C5880.m11229(AbstractC6133.m11557(-3540600538349719219L, new StringBuilder(), str));
            return null;
        }
        if (!file.isDirectory()) {
            C5880.m11229(AbstractC6133.m11557(-3540600486810111667L, new StringBuilder(), str));
            return null;
        }
        m14435();
        String str2 = this.f24710.format(new Date());
        StringBuilder sb = new StringBuilder();
        AbstractC6133.m11544(-3540600413795667635L, sb, str2);
        sb.append(AbstractC3056.m6668(-3540436388994633395L));
        File file2 = new File(f24709, sb.toString());
        FileOutputStream fileOutputStream = new FileOutputStream(file2);
        try {
            ZipOutputStream zipOutputStream = new ZipOutputStream(fileOutputStream);
            try {
                String name = file.getName();
                AbstractC3056.m6668(-3540617894312562355L);
                name.getClass();
                m14437(file, name, zipOutputStream);
                zipOutputStream.close();
                fileOutputStream.close();
                return file2;
            } finally {
            }
        } finally {
        }
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final View.OnClickListener mo11192() {
        return new ViewOnClickListenerC3182(this, 25);
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final boolean mo11255(C8795 c8795) {
        AbstractC3056.m6668(-3540653654210268851L);
        return true;
    }

    @Override // p336.AbstractC8801
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final boolean mo11257(C8795 c8795) {
        AbstractC3056.m6668(-3540653654210268851L);
        return true;
    }
}
