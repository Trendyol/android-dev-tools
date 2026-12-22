
[![OpenSSF Scorecard](https://api.scorecard.dev/projects/github.com/Trendyol/android-dev-tools/badge)](https://scorecard.dev/viewer/?uri=github.com/Trendyol/android-dev-tools)
## Android Dev Tools

Android Dev Tools is a library that contains various QA/Debug tools to speed up and streamline the development progress.

[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://opensource.org/licenses/Apache-2.0)
![Maven Central](https://img.shields.io/maven-central/v/com.trendyol.android.devtools/autofill-service?label=Autofill%20Service&color=%2373c248)
![Maven Central](https://img.shields.io/maven-central/v/com.trendyol.android.devtools/analytics-logger?label=Analytics%20Logger&color=%2373c248)
![Maven Central](https://img.shields.io/maven-central/v/com.trendyol.android.devtools/http-inspector?label=Http%20Inspector&color=%2373c248)
![Maven Central](https://img.shields.io/maven-central/v/com.trendyol.android.devtools/environment-manager?label=Environment%20Manager&color=%2373c248)
![Maven Central](https://img.shields.io/maven-central/v/com.trendyol.android.devtools/debug-menu?label=Debug%20Menu&color=%2373c248)
![Maven Central](https://img.shields.io/maven-central/v/com.trendyol.android.devtools/deeplink-launcher?label=Deeplink%20Launcher&color=%2373c248)
![Maven Central](https://img.shields.io/maven-central/v/com.trendyol.android.devtools/sharedpref-manager?label=SharedPref%20Manager&color=%2373c248)

## Tools ##
* [Autofill Service](#autofill-service)
* [Analytics Logger](#analytics-logger)
* [Http Inspector (Alpha)](#http-inspector-alpha)
* [Environment Manager](#environment-manager)
* [Debug Menu](#debug-menu)
* [DeepLink Launcher](#deeplink-launcher)
* [SharedPref Manager](#sharedpref-manager)

## Autofill Service
Autofill Service allows developers and QA to fill form inputs automatically with predefined form data.

### How it Works?
It observes both activity and fragment lifecycle events via application class to detect layout inflations.
After each inflation, it seeks for determined input views in the inflated layout.
If it has all required inputs, then shows the autofill action.
Autofill data that suitable with inflated form inputs are shown in the selection dialog.

### Demo
<table>
 	<tr>
  		<td><img src="/art/autofill_service_1.png" width="200" /></td>
  		<td><img src="/art/autofill_service_2.png" width="200" /></td>
  		<td><img src="/art/autofill_service_3.png" width="200" /></td>
  		<td><img src="/art/autofill_service_4.png" width="200" /></td>
 	</tr>
</table>

### Usage
Autofill will automatically started if added as dependency. It checks `autofill.json` file on assets directory of the
project. If you want to disable Autofill to be initialized, you can modify `AndroidManifest.xml` like below on `main` or
 desired flavor/variant.

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <application>

        <provider
            android:name="androidx.startup.InitializationProvider"
            android:authorities="${applicationId}.androidx-startup"
            tools:node="remove">

            <meta-data
                android:name="com.trendyol.android.devtools.autofillservice.AutofillInitializer"
                android:value="androidx.startup" />
        </provider>
    </application>
</manifest>
```

### Configuration
Configuration Json file can be located in `/[variant/flavor or main]/assets` folder. You can define autofill data by
following this structure. You should also note that the order of the defined form field resource id's and order of
input values must match.

```json
{
  "forms": [
    {
      "fields": ["inputEmail", "inputPassword"],
      "matchAnyField": true,
      "categories": {
        "Temporary Users": [
          { "description": "Temporary test user.", "values": ["test@mail.com", "123456"] },
          { "description": "Temporary tool user.", "values": ["tools@mail.com", "123456"] }
        ],
        "Test Users": [
          { "description": "Test regular user.", "values": ["test@mail.com", "123456"] },
          { "description": "Test tool user.", "values": ["tools@mail.com", "123456"] }
        ]
      }
    }
  ]
}
```

- `forms` object declares the forms that will be cheched on activity/fragment screen.
- `fields` are input view resource names or Compose text field `testTag` values.
- `matchAnyField` is optional flag to enable the feature whether if all `fields` should be exist or not. Default is `false`.
- `categories` declares inputs, you can provide multiple category and multiple input values.

### Compose

Add a `testTag` matching the JSON field name to each text field. Standard `TextField`,
`OutlinedTextField`, and `BasicTextField` components expose the semantics action used to update their state.
View and Compose inputs can share the same form, and the picker works in both `FragmentActivity` and `ComponentActivity`.

```kotlin
var email by remember { mutableStateOf("") }
var password by remember { mutableStateOf("") }

OutlinedTextField(
    value = email,
    onValueChange = { email = it },
    modifier = Modifier.testTag("inputEmail"),
)
OutlinedTextField(
    value = password,
    onValueChange = { password = it },
    modifier = Modifier.testTag("inputPassword"),
    visualTransformation = PasswordVisualTransformation(),
)
```

### Setup
Since Autofill not requires any initialization code, all you need to add the dependency on desired variant/flavor like
below.

```kotlin
dependencies {

    debugImplementation("com.trendyol.android.devtools:autofill-service:$version")
}
```

![Maven Central](https://img.shields.io/maven-central/v/com.trendyol.android.devtools/autofill-service?color=%2373c248)

## Analytics Logger
Analytics Logger allows to log & inspect analytics events sent by client.

### Demo
<table>
 	<tr>
  		<td><img src="/art/analytics_logger_1.png" width="200" /></td>
  		<td><img src="/art/analytics_logger_2.png" width="200" /></td>
  		<td><img src="/art/analytics_logger_3.png" width="200" /></td>
 	</tr>
</table>

### Usage
```kotlin
AnalyticsLogger.init(applicationContext)

AnalyticsLogger.report(
    key = "eventKey",
    value = "{\"category\": \"Cart\", \"data\": \"TestData\" }", // Should be Json string.
    platform = "EventPlatform",
)
// or
AnalyticsLogger.report(
    key = "eventKey",
    value = "{\"category\": \"Cart\", \"data\": \"TestData\" }", // Should be Json string.
    platform = "EventPlatform",
    isSuccess = true, // send your event result
)
```

### Setup
```gradle
"com.trendyol.android.devtools:analytics-logger:$version"
"com.trendyol.android.devtools:analytics-logger-no-op:$version"
```
![Maven Central](https://img.shields.io/maven-central/v/com.trendyol.android.devtools/analytics-logger?color=%2373c248)

## Http Inspector (Alpha)
Http Inspector provides an OkHttp interceptor and web interface to inspect, manipulate in realtime and mock HTTP request and responses.

You can access the web client with `http://deviceip:5001`. If you are running on virtual a device, you need to forward port by `adb forward tcp:5001 tcp:5001`.
<table>
 	<tr>
  		<td><img src="/art/http_inspector_1.png" width="650" /></td>
 	</tr>
</table>

### How it Works
<table>
 	<tr>
  		<td><img src="/art/http_inspector_4.png" width="650" /></td>
    </tr>
</table>
Any request passing through the interceptor is held in the request queue to sync with each other.
Held requests are being sent to the web interface via Ktor local webserver.
After doing any changes in the response data using web interface, it waits for the acceptance, then sends manipulated response back to the request queue.
The actual response data is replaced with the manipulated one and reflected to the application.

### Mocking Requests
<table>
 	<tr>
  		<td><img src="/art/http_inspector_2.png" width="400" /></td>
  		<td><img src="/art/http_inspector_3.png" width="400" /></td>
 	</tr>
</table>
With this feature, we can imitate the API by preparing mock request and response data for the REST API that has not been prepared yet.
It provides a web interface where we can create mock request and response data, and allows us to enable/disable the previously added mock data.
The point to be considered is which requests will be answered with mock data rather than going to the real API is decided by comparing the URL, method and request body data of the request in the real request and mock data. If this data is completely matched, the mock response will be served to the client.

### Usage
```kotlin
val client = OkHttpClient.Builder()
    .addInterceptor(MockInterceptor(context))
    .build()
```

### Setup
```gradle
"com.trendyol.android.devtools:http-inspector:$version"
"com.trendyol.android.devtools:http-inspector-no-op:$version"
```
![Maven Central](https://img.shields.io/maven-central/v/com.trendyol.android.devtools/http-inspector?color=%2373c248)

## Environment Manager
Environment Manager provides environment selection dialog can be opened from the app notifications with predefined environment data.

### Setup
```gradle
"com.trendyol.android.devtools:environment-manager:$version"
```
![Maven Central](https://img.shields.io/maven-central/v/com.trendyol.android.devtools/environment-manager?color=%2373c248)

## Debug Menu
Debug Menu provides a debug page build with predefined custom action and events.

`DebugActionItem.Clickable` and `DebugActionItem.Switchable` accept two optional parameters:

- `type` defaults to `DebugActionItem.Type.LIST_ITEM`, which keeps the standard row. Use `DebugActionItem.Type.BADGE` to show an action in the horizontal badge strip above the list. Tapping a switchable badge toggles it: the ring uses the standard switch's checked color when on and gray when off. Long-pressing it runs `onClickItem()` without toggling.
- `listOrder` sorts items within each type from lowest to highest. Items without an order come last, and items with the same order keep their registration order.

### Setup
```gradle
"com.trendyol.android.devtools:debug-menu:$version"
```
![Maven Central](https://img.shields.io/maven-central/v/com.trendyol.android.devtools/debug-menu?color=%2373c248)

## DeepLink Launcher(Beta)
DeepLink Launcher allows you, trigger deepLinks, and keep triggered deepLinks in history.

When a deepLink launched, it will be recorded to roomDB. And recorded datas will be listed under the History Tab.

And also you can import your deepLinks data to DeepLink Launcher. They will be listed under the *APP'S DEEPLINK* tab.

### Demo
<table>
 	<tr>
  		<td><img src="/art/deeplink_launcher_1.png" width="200" /></td>
  		<td><img src="/art/deeplink_launcher_2.png" width="200" /></td>
  		<td><img src="/art/deeplink_launcher_3.png" width="200" /></td>
  		<td><img src="/art/deeplink_launcher_4.png" width="200" /></td>
 	</tr>
</table>

### Initialize

You need to initialize it first
```kotlin
DeepLinkLauncher.init(this)
```

If you have a deepLink json file which is includes your app deepLinks, you can init them like that.
That's an optional area.
```kotlin
DeepLinkLauncher.importAppDeepLinks(jsonString)
```

For importing external list to DeepLink Launcher, your json format be like that sample:
```json
{
    "deepLinks": [
        "dl://?Page=Home&Tab=Man",
        "dl://?Page=AppLink&Data=1",
        "dl://?Page=AppLink&Data=2"
    ]
}
```

### Usage

And just call this function to open DeepLink Launcher screen.
```kotlin
DeepLinkLauncher.show()
```

### Setup
```gradle
"com.trendyol.android.devtools:deeplink-launcher:$version"
```
![Maven Central](https://img.shields.io/maven-central/v/com.trendyol.android.devtools/deeplink-launcher?color=%2373c248)

## SharedPref Manager
SharedPref Manager allows you manage shared preferences

### Demo
<table>
 	<tr>
  		<td><img src="/art/sharedpref_manager_1.png" width="200" /></td>
  		<td><img src="/art/sharedpref_manager_2.png" width="200" /></td>
  		<td><img src="/art/sharedpref_manager_3.png" width="200" /></td>
  		<td><img src="/art/sharedpref_manager_4.png" width="200" /></td>
 	</tr>
</table>

### Initialize

You need to initialize the library with with your `android.app.Application` instance.
```kotlin
SharedPrefManager.init(this)
```

### Usage

And just call this function to open SharedPref Manager screen.
```kotlin
SharedPrefManager.show("shared_pref_name")
```

### Setup

```gradle
"com.trendyol.android.devtools:sharedpref-manager:$version"
```

![Maven Central](https://img.shields.io/maven-central/v/com.trendyol.android.devtools/sharedpref-manager?color=%2373c248)

License
--------


    Copyright 2022 Trendyol.com

    Licensed under the Apache License, Version 2.0 (the "License");
    you may not use this file except in compliance with the License.
    You may obtain a copy of the License at

       http://www.apache.org/licenses/LICENSE-2.0

    Unless required by applicable law or agreed to in writing, software
    distributed under the License is distributed on an "AS IS" BASIS,
    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
    See the License for the specific language governing permissions and
    limitations under the License.
