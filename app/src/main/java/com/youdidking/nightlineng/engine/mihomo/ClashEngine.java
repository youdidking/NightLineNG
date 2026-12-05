package com.youdidking.nightlineng.engine.mihomo;

import E1.o;
import H1.m;
import I1.AbstractC۰۳۲۴z0;
import I1.C۰۲۷۷i0;
import I1.L;
import X.k;
import Y0.d;
import Y1.n;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.URL;
import java.net.URLConnection;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;
import p۰۱۵e2.c;
import p۰۱۵e2.e;
import p۰۱۵e2.i;
import p۰۴۵m2.j;
import p۰۷۱u2.g;
import p۰۷۸w2.AbstractC۰۸۸۳z;
import p۰۷۸w2.C۰۸۷۲n;
import p۰۷۸w2.F;
import p۰۷۸w2.InterfaceC۰۸۷۱m;
import p۰۷۸w2.InterfaceC۰۸۸۲y;
import p۰۷۸w2.X;
import p۰۷۸w2.g0;

/* JADX INFO: loaded from: classes.dex */
public final class ClashEngine {
    public static final String BUNDLED_VERSION = "1.19.34";
    private static final long SETUP_TIMEOUT_MS = 60000;
    public static final String SOURCE_COMMITS = "FlClash 6631f476312c6b5da0418178f3d4c3f47ba2d52b, Mihomo deef0cffd2fdc136c30e5ed887b4f77fae6fa6c9";
    private static final String TEST_URL = "https://www.gstatic.com/generate_204";
    private static final String TUN_ADDRESS_V4 = "172.19.0.1/30";
    private static final String TUN_ADDRESS_V6 = "fdfe:dcba:9876::1/126";
    private static final String TUN_DNS_V4 = "172.19.0.2";
    private static final String TUN_DNS_V6 = "fdfe:dcba:9876::2";
    private static volatile Context appContext;
    private static boolean cleanupPending;
    private static volatile int controllerPort;
    private static volatile boolean eventListenerInstalled;
    private static volatile File homeDir;
    private static volatile boolean libraryLoaded;
    private static volatile boolean reloading;
    private static volatile String reportedVersion;
    public static final ClashEngine INSTANCE = new ClashEngine();
    private static final Object lifecycleLock = new Object();
    private static State lifecycleState = State.IDLE;
    private static final InterfaceC۰۸۸۲y scope = AbstractC۰۸۸۳z.a(k.I(AbstractC۰۸۸۳z.b(), F.f۱۱۶۷۷b));
    private static volatile String lastRuntimeYaml = "";
    private static volatile String controllerSecret = "";
    private static final ConcurrentHashMap<Integer, String> packageNameCache = new ConcurrentHashMap<>();
    public static final int $stable = 8;

    public enum CleanupRequest {
        CLAIMED,
        PENDING_SETUP,
        ALREADY_STOPPING,
        ALREADY_IDLE;

        private static final /* synthetic */ p۰۱۹f2.a $ENTRIES = d.v(values());

        public static p۰۱۹f2.a getEntries() {
            return $ENTRIES;
        }
    }

    public enum SetupCompletion {
        ACTIVE,
        CLEANUP_CLAIMED,
        IGNORED;

        private static final /* synthetic */ p۰۱۹f2.a $ENTRIES = d.v(values());

        public static p۰۱۹f2.a getEntries() {
            return $ENTRIES;
        }
    }

    public enum State {
        IDLE,
        SETTING_UP,
        ACTIVE,
        STOPPING;

        private static final /* synthetic */ p۰۱۹f2.a $ENTRIES = d.v(values());

        public static p۰۱۹f2.a getEntries() {
            return $ENTRIES;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.SETTING_UP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.ACTIVE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.STOPPING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CleanupRequest.values().length];
            try {
                iArr2[CleanupRequest.CLAIMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CleanupRequest.PENDING_SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CleanupRequest.ALREADY_STOPPING.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CleanupRequest.ALREADY_IDLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.youdidking.nightlineng.engine.mihomo.ClashEngine$fetchReportedVersion$1, reason: invalid class name */
    @e(c = "com.youdidking.nightlineng.engine.mihomo.ClashEngine$fetchReportedVersion$1", f = "ClashEngine.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends i implements p۰۴۱l2.e {
        final /* synthetic */ int $port;
        final /* synthetic */ String $secret;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i3, String str, c2.d dVar) {
            super(2, dVar);
            this.$port = i3;
            this.$secret = str;
        }

        @Override // p۰۱۵e2.a
        public final c2.d create(Object obj, c2.d dVar) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$port, this.$secret, dVar);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // p۰۱۵e2.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            d.T(obj);
            int i3 = this.$port;
            String str = this.$secret;
            try {
                URLConnection uRLConnectionOpenConnection = new URL("http://127.0.0.1:" + i3 + "/version").openConnection();
                j.d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                try {
                    httpURLConnection.setConnectTimeout(3000);
                    httpURLConnection.setReadTimeout(3000);
                    httpURLConnection.setRequestProperty("Authorization", "Bearer " + str);
                    int responseCode = httpURLConnection.getResponseCode();
                    if (200 <= responseCode && responseCode < 300) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        j.e(inputStream, "getInputStream(...)");
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, p۰۷۱u2.a.f۱۱۶۰۰a), 8192);
                        try {
                            String strK = d.K(bufferedReader);
                            X.d.q(bufferedReader, null);
                            String strOptString = new JSONObject(strK).optString("version");
                            j.c(strOptString);
                            if (!g.H(strOptString)) {
                                ClashEngine clashEngine = ClashEngine.INSTANCE;
                                ClashEngine.reportedVersion = g.N(strOptString, "v");
                                L.f۳۵۲۶a.b("MIHOMO", "Core version: ".concat(strOptString));
                                Context context = ClashEngine.appContext;
                                if (context != null) {
                                    String str2 = ClashEngine.reportedVersion;
                                    j.c(str2);
                                    try {
                                        File file = new File(context.getFilesDir(), "core-versions");
                                        file.mkdirs();
                                        p۰۳۴j2.k.U(new File(file, "mihomo-version.txt"), g.d0(str2).toString());
                                    } catch (Throwable th) {
                                        d.s(th);
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                X.d.q(bufferedReader, th2);
                                throw th3;
                            }
                        }
                    }
                    httpURLConnection.disconnect();
                } catch (Throwable th4) {
                    httpURLConnection.disconnect();
                    throw th4;
                }
            } catch (Throwable th5) {
                d.s(th5);
            }
            return n.f۶۷۷۲a;
        }

        @Override // p۰۴۱l2.e
        public final Object invoke(InterfaceC۰۸۸۲y r3, c2.d dVar) {
            return ((AnonymousClass1) create(r3, dVar)).invokeSuspend(n.f۶۷۷۲a);
        }
    }

    /* JADX INFO: renamed from: com.youdidking.nightlineng.engine.mihomo.ClashEngine$reload$1, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.youdidking.nightlineng.engine.mihomo.ClashEngine", f = "ClashEngine.kt", l = {401}, m = "reload")
    public static final class C۰۵۴۸1 extends c {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C۰۵۴۸1(c2.d dVar) {
            super(dVar);
        }

        @Override // p۰۱۵e2.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ClashEngine.this.reload(null, this);
        }
    }

    /* JADX INFO: renamed from: com.youdidking.nightlineng.engine.mihomo.ClashEngine$runQuickSetup$1, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.youdidking.nightlineng.engine.mihomo.ClashEngine", f = "ClashEngine.kt", l = {322}, m = "runQuickSetup")
    public static final class C۰۵۴۹1 extends c {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C۰۵۴۹1(c2.d dVar) {
            super(dVar);
        }

        @Override // p۰۱۵e2.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ClashEngine.this.runQuickSetup(null, this);
        }
    }

    /* JADX INFO: renamed from: com.youdidking.nightlineng.engine.mihomo.ClashEngine$start$1, reason: invalid class name and case insensitive filesystem */
    @e(c = "com.youdidking.nightlineng.engine.mihomo.ClashEngine", f = "ClashEngine.kt", l = {237}, m = "start")
    public static final class C۰۵۵۰1 extends c {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C۰۵۵۰1(c2.d dVar) {
            super(dVar);
        }

        @Override // p۰۱۵e2.a
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ClashEngine.this.start(null, null, false, this);
        }
    }

    private ClashEngine() {
    }

    private final int allocateLoopbackPort() throws IllegalAccessException, IOException, InvocationTargetException {
        ServerSocket serverSocket = new ServerSocket(0, 1, InetAddress.getByName("127.0.0.1"));
        try {
            int localPort = serverSocket.getLocalPort();
            X.d.q(serverSocket, null);
            return localPort;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                X.d.q(serverSocket, th);
                throw th2;
            }
        }
    }

    private final boolean beginReload() {
        synchronized (lifecycleLock) {
            if (!reloading && lifecycleState == State.ACTIVE) {
                reloading = true;
                return true;
            }
            return false;
        }
    }

    private final boolean beginSetup() {
        synchronized (lifecycleLock) {
            if (lifecycleState != State.IDLE) {
                return false;
            }
            lifecycleState = State.SETTING_UP;
            cleanupPending = false;
            return true;
        }
    }

    private final void endReload() {
        synchronized (lifecycleLock) {
            reloading = false;
        }
    }

    private final void fetchReportedVersion() {
        int i3 = controllerPort;
        String str = controllerSecret;
        if (i3 <= 0 || g.H(str)) {
            return;
        }
        AbstractC۰۸۸۳z.r(scope, null, 0, new AnonymousClass1(i3, str, null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishCleanup() {
        synchronized (lifecycleLock) {
            if (lifecycleState == State.STOPPING) {
                lifecycleState = State.IDLE;
                cleanupPending = false;
            }
        }
    }

    private final SetupCompletion finishSetup() {
        SetupCompletion setupCompletion;
        synchronized (lifecycleLock) {
            if (lifecycleState != State.SETTING_UP) {
                return SetupCompletion.IGNORED;
            }
            if (cleanupPending) {
                cleanupPending = false;
                lifecycleState = State.STOPPING;
                setupCompletion = SetupCompletion.CLEANUP_CLAIMED;
            } else {
                lifecycleState = State.ACTIVE;
                setupCompletion = SetupCompletion.ACTIVE;
            }
            return setupCompletion;
        }
    }

    private final void installEventListener() {
        Object objS;
        if (eventListenerInstalled) {
            return;
        }
        eventListenerInstalled = true;
        try {
            ClashCore.INSTANCE.callSetEventListener(new o(6, this));
            objS = n.f۶۷۷۲a;
        } catch (Throwable th) {
            objS = d.s(th);
        }
        Throwable thA = Y1.j.a(objS);
        if (thA != null) {
            A.k.q("Event listener unavailable: ", thA.getMessage(), L.f۳۵۲۶a, "MIHOMO");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final n installEventListener$lambda$21$lambda$20(ClashEngine clashEngine, String str) {
        if (str != null) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data");
                if (jSONObjectOptJSONObject != null && j.a(jSONObjectOptJSONObject.optString("type"), "log")) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("data");
                    String strOptString = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("payload") : null;
                    if (strOptString != null && !g.H(strOptString)) {
                        L.f۳۵۲۶a.b("MIHOMO", strOptString);
                    }
                }
            } catch (Throwable th) {
                d.s(th);
            }
        }
        return n.f۶۷۷۲a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void nativeStop() {
        Object objS;
        try {
            ClashCore.INSTANCE.stopTun();
            objS = n.f۶۷۷۲a;
        } catch (Throwable th) {
            objS = d.s(th);
        }
        Throwable thA = Y1.j.a(objS);
        if (thA != null) {
            A.k.q("stopTun failed: ", thA.getMessage(), L.f۳۵۲۶a, "MIHOMO");
        }
        try {
            ClashCore.INSTANCE.forceGC();
        } catch (Throwable th2) {
            d.s(th2);
        }
        reportedVersion = null;
        L.f۳۵۲۶a.b("MIHOMO", "Core stopped");
    }

    public static /* synthetic */ Object reload$default(ClashEngine clashEngine, String str, c2.d dVar, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = null;
        }
        return clashEngine.reload(str, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n reload$lambda$11(InterfaceC۰۸۷۱m r3, String str) throws IllegalAccessException, InvocationTargetException {
        if (!((g0) r3).S()) {
            ((C۰۸۷۲n) r3).U(str);
        }
        return n.f۶۷۷۲a;
    }

    private final CleanupRequest requestCleanup() {
        CleanupRequest cleanupRequest;
        synchronized (lifecycleLock) {
            try {
                int i3 = WhenMappings.$EnumSwitchMapping$0[lifecycleState.ordinal()];
                if (i3 == 1) {
                    cleanupRequest = CleanupRequest.ALREADY_IDLE;
                } else if (i3 == 2) {
                    cleanupPending = true;
                    cleanupRequest = CleanupRequest.PENDING_SETUP;
                } else if (i3 == 3) {
                    lifecycleState = State.STOPPING;
                    cleanupRequest = CleanupRequest.CLAIMED;
                } else {
                    if (i3 != 4) {
                        throw new B1.c();
                    }
                    cleanupRequest = CleanupRequest.ALREADY_STOPPING;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cleanupRequest;
    }

    private final String resolveProcess(Context context, int i3, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, int i4) {
        Object objS;
        Object objS2;
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
                objS = Integer.valueOf(connectivityManager != null ? connectivityManager.getConnectionOwnerUid(i3, inetSocketAddress, inetSocketAddress2) : -1);
            } catch (Throwable th) {
                objS = d.s(th);
            }
            if (objS instanceof Y1.i) {
                objS = -1;
            }
            i4 = ((Number) objS).intValue();
        }
        if (i4 == -1) {
            return "";
        }
        ConcurrentHashMap<Integer, String> concurrentHashMap = packageNameCache;
        Integer numValueOf = Integer.valueOf(i4);
        String str = concurrentHashMap.get(numValueOf);
        if (str == null) {
            try {
                Object[] packagesForUid = context.getPackageManager().getPackagesForUid(i4);
                objS2 = null;
                if (packagesForUid != null && packagesForUid.length != 0) {
                    objS2 = packagesForUid[0];
                }
                if (objS2 == null) {
                    objS2 = "";
                }
            } catch (Throwable th2) {
                objS2 = d.s(th2);
            }
            String str2 = (String) (objS2 instanceof Y1.i ? "" : objS2);
            String strPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, str2);
            str = strPutIfAbsent == null ? str2 : strPutIfAbsent;
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object runQuickSetup(File file, c2.d dVar) throws Throwable {
        C۰۵۴۹1 r3;
        ClashEngine clashEngine;
        X x3;
        if (dVar instanceof C۰۵۴۹1) {
            r3 = (C۰۵۴۹1) dVar;
            int i3 = r3.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.label = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۵۴۹1(dVar);
            }
        } else {
            r3 = new C۰۵۴۹1(dVar);
        }
        Object obj = r3.result;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.label;
        if (i4 == 0) {
            d.T(obj);
            String string = new JSONObject().put("home-dir", file.getAbsolutePath()).put("version", Build.VERSION.SDK_INT).toString();
            j.e(string, "toString(...)");
            String string2 = new JSONObject().put("selected-map", new JSONObject()).put("test-url", TEST_URL).toString();
            j.e(string2, "toString(...)");
            C۰۸۷۲n r11 = new C۰۸۷۲n(true);
            r11.R(null);
            ClashCore.INSTANCE.quickSetup(string, string2, new a(r11, 1));
            ClashEngine$runQuickSetup$result$1 clashEngine$runQuickSetup$result$1 = new ClashEngine$runQuickSetup$result$1(r11, null);
            r3.L$0 = this;
            r3.L$1 = r11;
            r3.label = 1;
            Object objA = AbstractC۰۸۸۳z.A(SETUP_TIMEOUT_MS, clashEngine$runQuickSetup$result$1, r3);
            if (objA == aVar) {
                return aVar;
            }
            clashEngine = this;
            obj = objA;
            x3 = r11;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x3 = (InterfaceC۰۸۷۱m) r3.L$1;
            clashEngine = (ClashEngine) r3.L$0;
            d.T(obj);
        }
        String str = (String) obj;
        if (str == null && !((g0) x3).S()) {
            clashEngine.requestCleanup();
            throw new IllegalStateException("Mihomo setup timed out");
        }
        if (clashEngine.getState() != State.ACTIVE) {
            throw new IllegalStateException("Mihomo setup was stopped");
        }
        String string3 = str != null ? g.d0(str).toString() : null;
        if (string3 == null) {
            string3 = "";
        }
        if (string3.length() <= 0 || p۰۷۱u2.n.o(string3, "is empty", false)) {
            return n.f۶۷۷۲a;
        }
        if (clashEngine.requestCleanup() == CleanupRequest.CLAIMED) {
            clashEngine.nativeStop();
            clashEngine.finishCleanup();
        }
        throw new IllegalStateException("Mihomo rejected the config: ".concat(string3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final n runQuickSetup$lambda$10(InterfaceC۰۸۷۱m r3, String str) throws IllegalAccessException, InvocationTargetException {
        SetupCompletion setupCompletionFinishSetup = INSTANCE.finishSetup();
        if (!((g0) r3).S()) {
            ((C۰۸۷۲n) r3).U(str);
        }
        if (setupCompletionFinishSetup == SetupCompletion.CLEANUP_CLAIMED) {
            AbstractC۰۸۸۳z.r(scope, null, 0, new ClashEngine$runQuickSetup$2$1(null), 3);
        }
        return n.f۶۷۷۲a;
    }

    public static /* synthetic */ Object start$default(ClashEngine clashEngine, AbstractC۰۳۲۴z0 r3, String str, boolean z3, c2.d dVar, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            z3 = false;
        }
        return clashEngine.start(r3, str, z3, dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String start$lambda$9(AbstractC۰۳۲۴z0 r7, int i3, InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, int i4) {
        j.f(inetSocketAddress, "source");
        j.f(inetSocketAddress2, "target");
        return INSTANCE.resolveProcess(r7, i3, inetSocketAddress, inetSocketAddress2, i4);
    }

    public final State getState() {
        State state;
        synchronized (lifecycleLock) {
            state = lifecycleState;
        }
        return state;
    }

    public final String installedVersion() {
        return reportedVersion;
    }

    public final boolean isLibraryLoaded() {
        return libraryLoaded;
    }

    public final boolean loadLibrary() {
        Object objS;
        if (libraryLoaded) {
            return true;
        }
        try {
            System.loadLibrary("clash");
            ClashCore.INSTANCE.forceGC();
            libraryLoaded = true;
            L.f۳۵۲۶a.b("MIHOMO", "libclash.so loaded (bundled v1.19.34)");
            installEventListener();
            objS = Boolean.TRUE;
        } catch (Throwable th) {
            objS = d.s(th);
        }
        Throwable thA = Y1.j.a(objS);
        if (thA != null) {
            A.k.q("libclash.so failed to load: ", thA.getMessage(), L.f۳۵۲۶a, "MIHOMO");
            objS = Boolean.FALSE;
        }
        return ((Boolean) objS).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0117 A[Catch: all -> 0x003d, TRY_ENTER, TryCatch #1 {all -> 0x003d, blocks: (B:12:0x0038, B:39:0x00fa, B:42:0x0100, B:44:0x0108, B:48:0x0117, B:51:0x0123, B:53:0x0129, B:55:0x0132, B:59:0x0143, B:60:0x0145), top: B:67:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0121  */
    /* JADX WARN: Code duplicated, block: B:59:0x0143 A[Catch: all -> 0x003d, TRY_ENTER, TryCatch #1 {all -> 0x003d, blocks: (B:12:0x0038, B:39:0x00fa, B:42:0x0100, B:44:0x0108, B:48:0x0117, B:51:0x0123, B:53:0x0129, B:55:0x0132, B:59:0x0143, B:60:0x0145), top: B:67:0x0038 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object reload(String str, c2.d dVar) throws Throwable {
        C۰۵۴۸1 r3;
        ClashEngine clashEngine;
        String str2;
        String str3;
        X x3;
        String str4;
        String string;
        if (dVar instanceof C۰۵۴۸1) {
            r3 = (C۰۵۴۸1) dVar;
            int i3 = r3.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                r3.label = i3 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۵۴۸1(dVar);
            }
        } else {
            r3 = new C۰۵۴۸1(dVar);
        }
        Object objA = r3.result;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i4 = r3.label;
        if (i4 != 0) {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x3 = (InterfaceC۰۸۷۱m) r3.L$3;
            str3 = (String) r3.L$2;
            str2 = (String) r3.L$1;
            clashEngine = (ClashEngine) r3.L$0;
            try {
                d.T(objA);
                str4 = (String) objA;
                if (str4 != null && !((g0) x3).S()) {
                    L.f۳۵۲۶a.b("MIHOMO", "Reload timed out; keeping the previous config");
                    Boolean bool = Boolean.FALSE;
                    clashEngine.endReload();
                    return bool;
                }
                string = str4 != null ? g.d0(str4).toString() : null;
                if (string == null) {
                    string = "";
                }
                if (string.length() <= 0 && !p۰۷۱u2.n.o(string, "is empty", false)) {
                    L.f۳۵۲۶a.b("MIHOMO", "Reload rejected by core: ".concat(string));
                    Boolean bool2 = Boolean.FALSE;
                    clashEngine.endReload();
                    return bool2;
                }
                if (str2 != null) {
                    lastRuntimeYaml = str3;
                }
                L.f۳۵۲۶a.b("MIHOMO", "Core reloaded after network change");
                Boolean bool3 = Boolean.TRUE;
                clashEngine.endReload();
                return bool3;
            } catch (Throwable th) {
                th = th;
                clashEngine.endReload();
                throw th;
            }
        }
        d.T(objA);
        if (getState() != State.ACTIVE) {
            return Boolean.FALSE;
        }
        File file = homeDir;
        if (file == null) {
            return Boolean.FALSE;
        }
        if (!beginReload()) {
            return Boolean.FALSE;
        }
        try {
            String strT = str != null ? p۰۷۱u2.n.t(p۰۷۱u2.n.t(str, "__NL_CONTROLLER_PORT__", String.valueOf(controllerPort)), "__NL_CONTROLLER_SECRET__", controllerSecret) : lastRuntimeYaml;
            p۰۳۴j2.k.U(new File(file, "config.yaml"), strT);
            C۰۸۷۲n r7 = new C۰۸۷۲n(true);
            r7.R(null);
            String string2 = new JSONObject().put("home-dir", file.getAbsolutePath()).put("version", Build.VERSION.SDK_INT).toString();
            j.e(string2, "toString(...)");
            String string3 = new JSONObject().put("selected-map", new JSONObject()).put("test-url", TEST_URL).toString();
            j.e(string3, "toString(...)");
            ClashCore.INSTANCE.quickSetup(string2, string3, new a(r7, 0));
            ClashEngine$reload$result$1 clashEngine$reload$result$1 = new ClashEngine$reload$result$1(r7, null);
            r3.L$0 = this;
            r3.L$1 = str;
            r3.L$2 = strT;
            r3.L$3 = r7;
            r3.label = 1;
            objA = AbstractC۰۸۸۳z.A(SETUP_TIMEOUT_MS, clashEngine$reload$result$1, r3);
            if (objA == aVar) {
                return aVar;
            }
            clashEngine = this;
            str2 = str;
            str3 = strT;
            x3 = r7;
            str4 = (String) objA;
            if (str4 != null) {
            }
            if (str4 != null) {
            }
            if (string == null) {
                string = "";
            }
            if (string.length() <= 0) {
            }
            if (str2 != null) {
                lastRuntimeYaml = str3;
            }
            L.f۳۵۲۶a.b("MIHOMO", "Core reloaded after network change");
            Boolean bool4 = Boolean.TRUE;
            clashEngine.endReload();
            return bool4;
        } catch (Throwable th2) {
            th = th2;
            clashEngine = this;
            clashEngine.endReload();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b7 A[Catch: Exception -> 0x003a, TRY_ENTER, TryCatch #0 {Exception -> 0x003a, blocks: (B:12:0x0035, B:28:0x00b7, B:30:0x00c2, B:38:0x00db, B:47:0x00ef), top: B:70:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00c2 A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:12:0x0035, B:28:0x00b7, B:30:0x00c2, B:38:0x00db, B:47:0x00ef), top: B:70:0x0035 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:40:0x00df  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:62:0x0146  */
    /* JADX WARN: Code duplicated, block: B:64:0x014e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0154  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object start(AbstractC۰۳۲۴z0 r17, String str, boolean z3, c2.d dVar) throws Exception {
        C۰۵۵۰1 r3;
        ClashEngine clashEngine;
        final AbstractC۰۳۲۴z0 r5;
        boolean z4;
        String message;
        n nVar;
        int i3;
        String str2;
        boolean z5;
        String str3;
        String str4;
        if (dVar instanceof C۰۵۵۰1) {
            r3 = (C۰۵۵۰1) dVar;
            int i4 = r3.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                r3.label = i4 - Integer.MIN_VALUE;
            } else {
                r3 = new C۰۵۵۰1(dVar);
            }
        } else {
            r3 = new C۰۵۵۰1(dVar);
        }
        Object obj = r3.result;
        p۰۱۱d2.a aVar = p۰۱۱d2.a.f۸۰۵۰h;
        int i5 = r3.label;
        if (i5 != 0) {
            if (i5 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z4 = r3.Z$0;
            r5 = (AbstractC۰۳۲۴z0) r3.L$1;
            clashEngine = (ClashEngine) r3.L$0;
            try {
                d.T(obj);
                nVar = n.f۶۷۷۲a;
                if (z4) {
                    L.f۳۵۲۶a.b("MIHOMO", "Core started in proxy-only mode (no TUN)");
                    clashEngine.fetchReportedVersion();
                    return nVar;
                }
                int iM = r5.m();
                H1.o oVarA = m.a();
                i3 = oVarA.f۳۲۰۹W;
                if (i3 != 1) {
                    str2 = "system";
                } else if (i3 != 2) {
                    str2 = "mixed";
                } else {
                    str2 = "gvisor";
                }
                String str5 = str2;
                z5 = oVarA.f۳۲۲۴f0;
                if (z5) {
                    str3 = "172.19.0.1/30,fdfe:dcba:9876::1/126";
                } else {
                    str3 = TUN_ADDRESS_V4;
                }
                String str6 = str3;
                if (z5) {
                    str4 = "172.19.0.2,fdfe:dcba:9876::2";
                } else {
                    str4 = TUN_DNS_V4;
                }
                ClashCore.INSTANCE.startTun(iM, new C۰۲۷۷i0(r5, 3), new p۰۴۱l2.g() { // from class: com.youdidking.nightlineng.engine.mihomo.b
                    @Override // p۰۴۱l2.g
                    public final Object e(Object obj2, Object obj3, Object obj4, Object obj5) {
                        int iIntValue = ((Integer) obj5).intValue();
                        return ClashEngine.start$lambda$9(r5, ((Integer) obj2).intValue(), (InetSocketAddress) obj3, (InetSocketAddress) obj4, iIntValue);
                    }
                }, str5, str6, str4);
                L.f۳۵۲۶a.b("MIHOMO", "Core started (controller 127.0.0.1:" + controllerPort + ")");
                clashEngine.fetchReportedVersion();
                return nVar;
            } catch (Exception e3) {
                e = e3;
                if ((clashEngine.getState() != State.ACTIVE || clashEngine.getState() == State.SETTING_UP) && clashEngine.requestCleanup() == CleanupRequest.CLAIMED) {
                    clashEngine.nativeStop();
                    clashEngine.finishCleanup();
                }
                if (!(e instanceof IllegalStateException)) {
                    throw e;
                }
                message = e.getMessage();
                if (message == null) {
                    message = "Mihomo start failed";
                }
                throw new IllegalStateException(message, e);
            }
        }
        d.T(obj);
        if (!beginSetup()) {
            throw new IllegalStateException("Mihomo engine busy (state=" + getState() + ")");
        }
        try {
            if (!loadLibrary()) {
                throw new IllegalStateException("libclash.so could not be loaded");
            }
            File file = new File(r17.getFilesDir(), "mihomo");
            file.mkdirs();
            homeDir = file;
            appContext = r17.getApplicationContext();
            controllerPort = allocateLoopbackPort();
            controllerSecret = UUID.randomUUID().toString();
            String strT = p۰۷۱u2.n.t(p۰۷۱u2.n.t(str, "__NL_CONTROLLER_PORT__", String.valueOf(controllerPort)), "__NL_CONTROLLER_SECRET__", controllerSecret);
            lastRuntimeYaml = strT;
            p۰۳۴j2.k.U(new File(file, "config.yaml"), strT);
            r3.L$0 = this;
            r5 = r17;
            r3.L$1 = r5;
            r3.Z$0 = z3;
            r3.label = 1;
            if (runQuickSetup(file, r3) == aVar) {
                return aVar;
            }
            clashEngine = this;
            z4 = z3;
            nVar = n.f۶۷۷۲a;
            if (z4) {
                L.f۳۵۲۶a.b("MIHOMO", "Core started in proxy-only mode (no TUN)");
                clashEngine.fetchReportedVersion();
                return nVar;
            }
            int iM2 = r5.m();
            H1.o oVarA2 = m.a();
            i3 = oVarA2.f۳۲۰۹W;
            if (i3 != 1) {
                str2 = "system";
            } else if (i3 != 2) {
                str2 = "mixed";
            } else {
                str2 = "gvisor";
            }
            String str7 = str2;
            z5 = oVarA2.f۳۲۲۴f0;
            if (z5) {
                str3 = "172.19.0.1/30,fdfe:dcba:9876::1/126";
            } else {
                str3 = TUN_ADDRESS_V4;
            }
            String str8 = str3;
            if (z5) {
                str4 = "172.19.0.2,fdfe:dcba:9876::2";
            } else {
                str4 = TUN_DNS_V4;
            }
            ClashCore.INSTANCE.startTun(iM2, new C۰۲۷۷i0(r5, 3), new p۰۴۱l2.g() { // from class: com.youdidking.nightlineng.engine.mihomo.b
                @Override // p۰۴۱l2.g
                public final Object e(Object obj2, Object obj3, Object obj4, Object obj5) {
                    int iIntValue = ((Integer) obj5).intValue();
                    return ClashEngine.start$lambda$9(r5, ((Integer) obj2).intValue(), (InetSocketAddress) obj3, (InetSocketAddress) obj4, iIntValue);
                }
            }, str7, str8, str4);
            L.f۳۵۲۶a.b("MIHOMO", "Core started (controller 127.0.0.1:" + controllerPort + ")");
            clashEngine.fetchReportedVersion();
            return nVar;
        } catch (Exception e4) {
            e = e4;
            clashEngine = this;
            if (clashEngine.getState() != State.ACTIVE) {
                clashEngine.nativeStop();
                clashEngine.finishCleanup();
            } else {
                clashEngine.nativeStop();
                clashEngine.finishCleanup();
            }
            if (!(e instanceof IllegalStateException)) {
                throw e;
            }
            message = e.getMessage();
            if (message == null) {
                message = "Mihomo start failed";
            }
            throw new IllegalStateException(message, e);
        }
    }

    public final void stop() {
        int i3 = WhenMappings.$EnumSwitchMapping$1[requestCleanup().ordinal()];
        if (i3 == 1) {
            nativeStop();
            finishCleanup();
        } else if (i3 == 2) {
            L.f۳۵۲۶a.b("MIHOMO", "Stop requested during setup; deferred to setup completion");
        } else if (i3 != 3 && i3 != 4) {
            throw new B1.c();
        }
    }

    public final Y1.g trafficTotals() {
        Object objS;
        if (getState() != State.ACTIVE || !libraryLoaded) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(ClashCore.INSTANCE.getTotalTraffic(false));
            objS = new Y1.g(Long.valueOf(jSONObject.optLong("up")), Long.valueOf(jSONObject.optLong("down")));
        } catch (Throwable th) {
            objS = d.s(th);
        }
        return (Y1.g) (objS instanceof Y1.i ? null : objS);
    }
}
