# TelegramGroupSender V2 — Native Android + TDLib

VoltBuilder/Cordova/Capacitor kullanılmaz.

TDLib Android bağımlılığı Maven Central'dan:
io.github.tdlibx:td-android:1.8.56-RC5

TDLib'in resmi akışında setTdlibParameters ile api_id/api_hash verilir; ardından authorizationStateWaitPhoneNumber, authorizationStateWaitCode ve gerekiyorsa authorizationStateWaitPassword durumları işlenir. authorizationStateReady sonrasında normal Telegram istekleri yapılabilir.

Not: Bu kaynakta TDLib AAR bağımlılığı projeye eklenmiştir. UI tarafında auth alanları vardır; gerçek ClientManager/Client callback bridge henüz bu dosyada bağlanmış değildir. Bu nedenle APK'nın Telegram'a bağlandığı iddia edilmemelidir.
API ID/Hash, telefon, kod veya 2FA'yı GitHub'a commit etmeyin.
