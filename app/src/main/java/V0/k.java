package V0;

import I1.N;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import p۰۳۱j.n;
import p۰۸۷z.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f۶۵۹۸a = 0;

    static {
        new ThreadLocal();
        new WeakHashMap(0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    public static Typeface a(Context context, int i3, TypedValue typedValue, s sVar) {
        String str;
        Resources resources = context.getResources();
        resources.getValue(i3, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i3) + "\" (" + Integer.toHexString(i3) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i4 = typedValue.assetCookie;
            n nVar = W0.f.f۶۶۳۰b;
            Typeface typeface = (Typeface) nVar.a(W0.f.b(resources, i3, string, i4));
            if (typeface != null) {
                if (sVar != null) {
                    new Handler(Looper.getMainLooper()).post(new N(sVar, 3, typeface));
                }
                typefaceA = typeface;
            } else {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        e eVarD = b.d(resources.getXml(i3), resources);
                        if (eVarD == null) {
                            Log.e("ResourcesCompat", "Failed to find font-family tag");
                            if (sVar != null) {
                                sVar.s(-3);
                            }
                        } else {
                            typefaceA = W0.f.a(context, eVarD, resources, i3, string, typedValue.assetCookie, sVar);
                        }
                    } else {
                        int i5 = typedValue.assetCookie;
                        Typeface typefaceW = W0.f.f۶۶۲۹a.W(context, resources, i3, string);
                        if (typefaceW != null) {
                            nVar.b(W0.f.b(resources, i3, string, i5), typefaceW);
                        }
                        if (sVar != null) {
                            if (typefaceW != null) {
                                new Handler(Looper.getMainLooper()).post(new N(sVar, 3, typefaceW));
                            } else {
                                sVar.s(-3);
                            }
                        }
                        typefaceA = typefaceW;
                    }
                } catch (IOException e3) {
                    e = e3;
                    str = "Failed to read xml resource ";
                    Log.e("ResourcesCompat", str.concat(string), e);
                    if (sVar != null) {
                        sVar.s(-3);
                    }
                } catch (XmlPullParserException e4) {
                    e = e4;
                    str = "Failed to parse xml resource ";
                    Log.e("ResourcesCompat", str.concat(string), e);
                    if (sVar != null) {
                        sVar.s(-3);
                    }
                }
            }
        } else if (sVar != null) {
            sVar.s(-3);
        }
        if (typefaceA != null || sVar != null) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i3) + " could not be retrieved.");
    }
}
