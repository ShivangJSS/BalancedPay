  ## BalancedPay – Expense Tracker App
-> BalancedPay is a modern Android application that helps users track income, expenses, and overall balance with a clean UI and insightful dashboard.

 ## FEATURES
-> Add Income & Expenses
-> Dashboard with Balance Summary
-> Weekly Spending Chart (MPAndroidChart)
-> Transaction History (RecyclerView)
-> Filter Transactions (All / Income / Expense)
-> Add Transaction Dialog
-> Delete Transaction (Long Press)
-> Clean Material UI Design

   ## Tech Stack
-> Language: Kotlin
-> Architecture: MVVM
-> Database: Room
-> UI: XML + ViewBinding
-> Charts: MPAndroidChart
-> Async: Coroutines



 ## Project Structure


com.example.balancedpay
│
├── data
│   ├── model            # Transaction data class
│   ├── repository       # Data handling logic
│   └── local            # Room database
│
├── ui
│   ├── activities       # MainActivity, DashboardActivity
│   └── transaction      # Adapter & UI logic
│
├── viewmodels           # ViewModel layer
│
└── utils                # Helper classes


  ## SCREENSHOTS

  <img width="720" height="1600" alt="image" src="https://github.com/user-attachments/assets/8594edba-8171-49aa-9871-00c00292ae61" />
  <img width="1080" height="2400" alt="image" src="https://github.com/user-attachments/assets/9158bf6e-6d3a-42df-85b8-49dde6eb0370" />
  <img width="1080" height="2400" alt="image" src="https://github.com/user-attachments/assets/987a9075-ac8c-4cbd-8e70-6bb6a2c8058a" />
  <img width="1080" height="2400" alt="image" src="https://github.com/user-attachments/assets/ee211058-0087-40df-9f9a-ebb838e56c27" />


  ## Setup Instructions
  
-> Clone the repository
-> git clone https://github.com/your-username/BalancedPay.git
-> Open in Android Studio
-> Sync Gradle
-> Run the app 


 ## Common Issues & Fixes
 
1. MPAndroidChart not found

Add JitPack in settings.gradle:

dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven { url 'https://jitpack.io' }
    }
}

2. Activity Not Found Error

Make sure activities are declared in AndroidManifest.xml:

<activity android:name=".ui.activities.DashboardActivity"/>

3. InflateException (layout_width error)

Ensure every view has:

android:layout_width
android:layout_height


  ## Author
  SHIVANG SINGH
  (ANDROID DEVELOPER)
