package p015;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import p005.InterfaceC6116;
import p017.AbstractC6235;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6200 extends Reader {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public InputStreamReader f16992;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Charset f16993;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public boolean f16994;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC6116 f16995;

    public C6200(InterfaceC6116 interfaceC6116, Charset charset) {
        interfaceC6116.getClass();
        charset.getClass();
        this.f16995 = interfaceC6116;
        this.f16993 = charset;
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f16994 = true;
        InputStreamReader inputStreamReader = this.f16992;
        if (inputStreamReader != null) {
            inputStreamReader.close();
        } else {
            this.f16995.close();
        }
    }

    @Override // java.io.Reader
    public final int read(char[] cArr, int i, int i2) throws IOException {
        cArr.getClass();
        if (this.f16994) {
            C5880.m11229("Stream closed");
            return 0;
        }
        InputStreamReader inputStreamReader = this.f16992;
        if (inputStreamReader == null) {
            InterfaceC6116 interfaceC6116 = this.f16995;
            inputStreamReader = new InputStreamReader(interfaceC6116.mo11497(), AbstractC6235.m11701(interfaceC6116, this.f16993));
            this.f16992 = inputStreamReader;
        }
        return inputStreamReader.read(cArr, i, i2);
    }
}
