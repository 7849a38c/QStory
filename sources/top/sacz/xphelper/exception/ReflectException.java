package top.sacz.xphelper.exception;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class ReflectException extends RuntimeException {
    private Exception otherExceptions;

    public ReflectException(String str, Exception exc) {
        super(str);
        this.otherExceptions = exc;
    }

    public Exception getOtherExceptions() {
        return this.otherExceptions;
    }

    public boolean hasOtherExceptions() {
        return this.otherExceptions != null;
    }

    public ReflectException(String str) {
        super(str);
    }

    public ReflectException() {
    }
}
