package p۰۴۵m2;

/* JADX INFO: loaded from: classes.dex */
public final class w {
    public static String a(g gVar) {
        String string = gVar.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
