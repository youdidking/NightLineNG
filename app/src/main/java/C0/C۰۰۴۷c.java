package C0;

import android.graphics.RectF;
import android.text.Layout;
import android.text.SegmentFinder;

/* JADX INFO: renamed from: C0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۰۴۷c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C۰۰۴۷c f۶۹۰a = new C۰۰۴۷c();

    /* JADX WARN: Type inference failed for: r0v2, types: [C0.b] */
    public final int[] a(G g3, RectF rectF, int i3, final p۰۴۱l2.e eVar) {
        SegmentFinder segmentFinderF;
        if (i3 == 1) {
            segmentFinderF = D0.b.f۸۲۵a.a(new p۰۸۷z.s(g3.f۶۷۵f.getText(), 2, g3.j()));
        } else {
            AbstractC۰۰۴۵a.m();
            segmentFinderF = AbstractC۰۰۴۵a.f(AbstractC۰۰۴۵a.e(g3.f۶۷۵f.getText(), g3.f۶۷۰a));
        }
        return g3.f۶۷۵f.getRangeForRect(rectF, segmentFinderF, new Layout.TextInclusionStrategy() { // from class: C0.b
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return ((Boolean) eVar.invoke(rectF2, rectF3)).booleanValue();
            }
        });
    }
}
