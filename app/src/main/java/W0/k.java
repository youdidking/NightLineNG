package W0;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class k extends p۰۳۶k0.c {
    public static Font C0(FontFamily fontFamily) {
        FontStyle fontStyle = new FontStyle(400, 0);
        Font font = fontFamily.getFont(0);
        int iD0 = D0(fontStyle, font.getStyle());
        for (int i3 = 1; i3 < fontFamily.getSize(); i3++) {
            Font font2 = fontFamily.getFont(i3);
            int iD1 = D0(fontStyle, font2.getStyle());
            if (iD1 < iD0) {
                font = font2;
                iD0 = iD1;
            }
        }
        return font;
    }

    public static int D0(FontStyle fontStyle, FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // p۰۳۶k0.c
    public final Typeface T(Context context, V0.f fVar, Resources resources) {
        try {
            FontFamily.Builder builder = null;
            for (V0.g gVar : fVar.f۶۵۸۴a) {
                try {
                    Font fontBuild = new Font.Builder(resources, gVar.f۶۵۹۰f).setWeight(gVar.f۶۵۸۶b).setSlant(gVar.f۶۵۸۷c ? 1 : 0).setTtcIndex(gVar.f۶۵۸۹e).setFontVariationSettings(gVar.f۶۵۸۸d).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(C0(fontFamilyBuild).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p۰۳۶k0.c
    public final Typeface U(Context context, Z0.g[] gVarArr) {
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (Z0.g gVar : gVarArr) {
                try {
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(gVar.f۶۸۲۴a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        if (parcelFileDescriptorOpenFileDescriptor != null) {
                        }
                    } else {
                        try {
                            Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(gVar.f۶۸۲۶c).setSlant(gVar.f۶۸۲۷d ? 1 : 0).setTtcIndex(gVar.f۶۸۲۵b).build();
                            if (builder == null) {
                                builder = new FontFamily.Builder(fontBuild);
                            } else {
                                builder.addFont(fontBuild);
                            }
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    parcelFileDescriptorOpenFileDescriptor.close();
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(C0(fontFamilyBuild).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p۰۳۶k0.c
    public final Typeface V(Context context, InputStream inputStream) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }

    @Override // p۰۳۶k0.c
    public final Typeface W(Context context, Resources resources, int i3, String str) {
        try {
            Font fontBuild = new Font.Builder(resources, i3).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // p۰۳۶k0.c
    public final Z0.g Z(Z0.g[] gVarArr) {
        throw new RuntimeException("Do not use this function in API 29 or later.");
    }
}
