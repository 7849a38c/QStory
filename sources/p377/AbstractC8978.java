package p377;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.math.BigInteger;
import java.nio.file.FileVisitResult;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Objects;
import java.util.function.UnaryOperator;
import org.apache.commons.io.filefilter.SymbolicLinkFileFilter;
import org.apache.commons.io.filefilter.TrueFileFilter;
import p355.C8890;
import p361.AbstractC8927;
import p361.C8929;
import p361.C8930;
import p361.C8931;

/* JADX INFO: renamed from: 飘花落叶言苏子楪兰哲世.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8978 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final File[] f25227;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(1024L);
        bigIntegerValueOf.multiply(bigIntegerValueOf.multiply(bigIntegerValueOf.multiply(bigIntegerValueOf.multiply(bigIntegerValueOf.multiply(bigIntegerValueOf)))));
        bigIntegerValueOf.multiply(BigInteger.valueOf(1024L).multiply(BigInteger.valueOf(1152921504606846976L)));
        f25227 = new File[0];
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static long m14568(File file) {
        try {
            m14569(file);
            try {
                Path path = file.toPath();
                OpenOption[] openOptionArr = AbstractC8927.f25127;
                int i = C8929.f25128;
                C8930 c8930 = new C8930();
                c8930.f25136 = new C8931();
                c8930.f25137 = new SymbolicLinkFileFilter(FileVisitResult.TERMINATE, FileVisitResult.CONTINUE);
                c8930.f25135 = TrueFileFilter.INSTANCE;
                c8930.f25134 = UnaryOperator.identity();
                c8930.f25136 = new C8931();
                C8929 c8929 = new C8929(c8930);
                Files.walkFileTree(path, c8929);
                return c8929.f25131.f25140.f25141;
            } catch (IOException e) {
                throw new UncheckedIOException(e);
            }
        } catch (FileNotFoundException e2) {
            throw new UncheckedIOException(e2);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m14569(File file) throws FileNotFoundException {
        if (file.isDirectory()) {
            return;
        }
        if (file.exists()) {
            C8890.m14524(file, "Parameter 'directory' is not a directory: '", "'");
            return;
        }
        throw new FileNotFoundException("Directory '" + file + "' does not exist.");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static long m14570(File file) {
        try {
            Objects.requireNonNull(file, "file");
            return Files.getLastModifiedTime(file.toPath(), new LinkOption[0]).toMillis();
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
