-keep class hev.htproxy.TProxyService { *; }
-keepattributes *Annotation*
-keep class com.nightline.ng.network.vpn.AmneziaWgNative { *; }
-keep class com.nightline.ng.network.vpn.Tun2SocksNative { *; }
# WorkManager instantiates workers by class name.
-keep class com.nightline.ng.SubscriptionUpdateWorker { *; }
-keep class com.alan.ripdpi.core.AlanNativeSocket { *; }

# The embedded mobile bindings use JNI callbacks by name.
-keep class go.** { *; }
-keep class psi.** { *; }
-keep class ca.psiphon.** { *; }
