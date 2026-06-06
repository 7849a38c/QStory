package p036;

import androidx.collection.C0276;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3056;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p004.AbstractC6095;
import p007.AbstractC6133;
import p010.AbstractC6154;
import p013.C6174;
import p015.C6195;
import p015.C6197;
import p015.C6201;
import p015.C6213;
import p015.C6217;

/* JADX INFO: renamed from: 飘花落叶言世哲楪子苏兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6350 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final /* synthetic */ int f17479 = 0;

    static {
        AbstractC3056.m6668(-3540501208641064627L);
        AbstractC3056.m6668(-3540501685382434483L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static String m11900(String str, String str2, HashMap map) {
        try {
            C6197 c6197 = new C6197(new C6213());
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                str3.getClass();
                str4.getClass();
                arrayList.add(AbstractC6095.m11454(str3, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", false, false, false, false, 91));
                arrayList2.add(AbstractC6095.m11454(str4, 0, 0, " !\"#$&'()+,/:;<=>?@[\\]^`{|}~", false, false, false, false, 91));
            }
            C1245 c1245 = new C1245(6);
            c1245.m2141(str);
            c1245.m2156(AbstractC3056.m6668(-3540500031820025523L), str2);
            c1245.m2156(AbstractC3056.m6668(-3540501255885704883L), AbstractC3056.m6668(-3540501685382434483L));
            c1245.m2156(AbstractC3056.m6668(-3540501827116355251L), AbstractC3056.m6668(-3540501779871714995L));
            c1245.m2156(AbstractC3056.m6668(-3540501762691845811L), AbstractC3056.m6668(-3540501715447205555L));
            c1245.m2148("POST", new C6217(arrayList, arrayList2));
            C6201 c6201M11615 = new C6174(c6197, new C6195(c1245)).m11615();
            String strM11648 = c6201M11615.f17008.m11648();
            c6201M11615.close();
            return strM11648;
        } catch (IOException e) {
            String strM6668 = AbstractC3056.m6668(-3540499920150875827L);
            String str5 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
            return AbstractC3056.m6668(-3540498958078201523L);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static String m11901(String str, String str2) throws Throwable {
        BufferedReader bufferedReader;
        StringBuilder sb = new StringBuilder();
        PrintWriter printWriter = null;
        try {
            URLConnection uRLConnectionOpenConnection = new URL(str).openConnection();
            uRLConnectionOpenConnection.setRequestProperty(AbstractC3056.m6668(-3540500852158779059L), AbstractC3056.m6668(-3540501779871714995L));
            uRLConnectionOpenConnection.setRequestProperty(AbstractC3056.m6668(-3540503570873077427L), AbstractC3056.m6668(-3540503540808306355L));
            uRLConnectionOpenConnection.setRequestProperty(AbstractC3056.m6668(-3540501255885704883L), AbstractC3056.m6668(-3540501685382434483L));
            uRLConnectionOpenConnection.setDoOutput(true);
            uRLConnectionOpenConnection.setDoInput(true);
            PrintWriter printWriter2 = new PrintWriter(uRLConnectionOpenConnection.getOutputStream());
            try {
                printWriter2.print(str2);
                printWriter2.flush();
                bufferedReader = new BufferedReader(new InputStreamReader(uRLConnectionOpenConnection.getInputStream()));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                        sb.append(AbstractC3056.m6668(-3540498219343826611L));
                    } catch (Throwable th) {
                        th = th;
                        printWriter = printWriter2;
                        if (printWriter != null) {
                            try {
                                printWriter.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                                throw th;
                            }
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                }
                sb.delete(sb.length() - 1, sb.length());
                try {
                    printWriter2.close();
                    bufferedReader.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
                return sb.toString();
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static String m11902(String str, String str2) {
        try {
            C6197 c6197 = new C6197(new C6213());
            C1245 c1245 = new C1245(6);
            c1245.m2141(str);
            c1245.m2156(AbstractC3056.m6668(-3540500031820025523L), str2);
            c1245.m2156(AbstractC3056.m6668(-3540501255885704883L), AbstractC3056.m6668(-3540501685382434483L));
            c1245.m2156(AbstractC3056.m6668(-3540501827116355251L), AbstractC3056.m6668(-3540501779871714995L));
            c1245.m2156(AbstractC3056.m6668(-3540501762691845811L), AbstractC3056.m6668(-3540501715447205555L));
            c1245.m2148("GET", null);
            C6201 c6201M11615 = new C6174(c6197, new C6195(c1245)).m11615();
            String strM11648 = c6201M11615.f17008.m11648();
            c6201M11615.close();
            return strM11648;
        } catch (IOException e) {
            String strM6668 = AbstractC3056.m6668(-3540499920150875827L);
            String str3 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
            return AbstractC3056.m6668(-3540498958078201523L);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static String m11903(String str) {
        try {
            C6197 c6197 = new C6197(new C6213());
            C1245 c1245 = new C1245(6);
            c1245.m2141(str);
            c1245.m2148("GET", null);
            c1245.m2156(AbstractC3056.m6668(-3540501255885704883L), AbstractC3056.m6668(-3540500800619171507L));
            c1245.m2156(AbstractC3056.m6668(-3540501827116355251L), AbstractC3056.m6668(-3540501779871714995L));
            c1245.m2156(AbstractC3056.m6668(-3540501762691845811L), AbstractC3056.m6668(-3540501715447205555L));
            C6201 c6201M11615 = new C6174(c6197, new C6195(c1245)).m11615();
            String strM11648 = c6201M11615.f17008.m11648();
            c6201M11615.close();
            return strM11648;
        } catch (IOException e) {
            String strM6668 = AbstractC3056.m6668(-3540499920150875827L);
            String str2 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
            return AbstractC3056.m6668(-3540498958078201523L);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m11904(String str, String str2) {
        File file = new File(str2);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
        }
        C6197 c6197 = new C6197(new C6213());
        C1245 c1245 = new C1245(6);
        c1245.m2141(str);
        c1245.m2156(AbstractC3056.m6668(-3540501255885704883L), AbstractC3056.m6668(-3540501208641064627L));
        c1245.m2156(AbstractC3056.m6668(-3540501827116355251L), AbstractC3056.m6668(-3540501779871714995L));
        c1245.m2156(AbstractC3056.m6668(-3540501762691845811L), AbstractC3056.m6668(-3540501715447205555L));
        try {
            C6201 c6201M11615 = new C6174(c6197, new C6195(c1245)).m11615();
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(c6201M11615.f17008.m11647());
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = bufferedInputStream.read(bArr);
                            if (i == -1) {
                                bufferedInputStream.close();
                                bufferedOutputStream.close();
                                c6201M11615.close();
                                return;
                            }
                            bufferedOutputStream.write(bArr, 0, i);
                            bufferedOutputStream.flush();
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            String strM6668 = AbstractC3056.m6668(-3540499920150875827L);
            String str3 = AbstractC6154.f16778;
            AbstractC6154.m11574(strM6668, e.toString(), e, true);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m11905(String str, String str2) {
        File file = new File(str2);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
        }
        C6197 c6197 = new C6197(new C6213());
        C1245 c1245 = new C1245(6);
        c1245.m2141(str);
        c1245.m2156(AbstractC3056.m6668(-3540501255885704883L), AbstractC3056.m6668(-3540501685382434483L));
        c1245.m2156(AbstractC3056.m6668(-3540501827116355251L), AbstractC3056.m6668(-3540501779871714995L));
        c1245.m2156(AbstractC3056.m6668(-3540501762691845811L), AbstractC3056.m6668(-3540501715447205555L));
        try {
            C6201 c6201M11615 = new C6174(c6197, new C6195(c1245)).m11615();
            try {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(c6201M11615.f17008.m11647());
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = bufferedInputStream.read(bArr);
                            if (i == -1) {
                                bufferedInputStream.close();
                                bufferedOutputStream.close();
                                c6201M11615.close();
                                return;
                            }
                            bufferedOutputStream.write(bArr, 0, i);
                            bufferedOutputStream.flush();
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            StringBuilder sb = new StringBuilder();
            AbstractC6133.m11544(-3540500104834469555L, sb, str);
            C0276.m847(AbstractC6133.m11557(-3540500074769698483L, sb, str2), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String m11906(java.lang.String r11, java.lang.String r12, java.util.Map r13) {
        /*
            Method dump skipped, instruction units count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p036.AbstractC6350.m11906(java.lang.String, java.lang.String, java.util.Map):java.lang.String");
    }
}
