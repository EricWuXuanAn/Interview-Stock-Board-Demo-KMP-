# InterviewStockBoard

使用 Kotlin Multiplatform 與 Compose Multiplatform 製作的台股資訊展示 App，支援 Android 和 iOS，並共用主要畫面與資料處理邏輯。

## 功能

- 顯示台股每日行情與月均價。
- 依股票代號、收盤價、月均價、漲跌、成交量、成交金額或成交筆數排序。
- 查看個股行情、殖利率、本益比與股價淨值比等資訊。
- 透過台灣證券交易所 OpenAPI 取得資料，使用時需要網路連線。

## 技術

- Kotlin Multiplatform
- Compose Multiplatform、Material 3、Navigation Compose
- Ktor、Ktorfit、kotlinx.serialization
- 資料來源：[TWSE OpenAPI](https://openapi.twse.com.tw/v1/)

## 專案結構

- `androidApp`：Android 應用程式入口。
- `iosApp`：iOS Xcode 專案與應用程式入口。
- `shared`：Android 和 iOS 共用的 UI、資料存取與應用邏輯。

## 執行

### Android

在 Android Studio 開啟專案並執行 `androidApp`，或使用 Gradle 建置 Debug APK：

```bash
./gradlew :androidApp:assembleDebug
```

### iOS

使用 Xcode 開啟 `iosApp/iosApp.xcodeproj`，選擇模擬器或裝置後執行。

## 測試

```bash
./gradlew :shared:testAndroidHostTest
./gradlew :shared:iosSimulatorArm64Test
```
