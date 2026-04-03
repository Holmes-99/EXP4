package com.example.exp4;

// ============================================================
// IMPORT STATEMENTS
// ============================================================
// Imports bring in code written by others (Android framework).
// Without these, Java doesn't know what "AppCompatActivity",
// "TextView", "Button", etc. mean.

import androidx.appcompat.app.AppCompatActivity; // Base class for all modern Activities
import android.os.Bundle;                         // Used to pass data between states
import android.view.View;                         // Needed for button click listener
import android.widget.Button;                     // The Button UI component
import android.widget.TextView;                   // The TextView UI component
import android.widget.Toast;                      // Small popup message

// ============================================================
// CLASS DECLARATION
// ============================================================
// "public class MainActivity" creates a new class named MainActivity.
//
// "extends AppCompatActivity" means MainActivity INHERITS from
// AppCompatActivity. This gives us all the built-in Activity
// behavior (screen management, back button, etc.) for FREE.
// We just override the parts we want to customize.

public class MainActivity extends AppCompatActivity {

    // ========================================================
    // INSTANCE VARIABLES (Fields)
    // ========================================================
    // These are declared at the top of the class so ALL methods
    // inside this class can access them.
    //
    // "private" = only this class can see/use these variables.
    // "TextView" and "Button" are the Java objects that represent
    // the UI widgets you see on screen.

    private TextView tvMessage;   // Will hold a reference to the text box
    private Button btnClick;      // Will hold a reference to the button
    private int clickCount = 0;   // Counter to track how many times button is pressed

    // ========================================================
    // onCreate() METHOD
    // ========================================================
    // This is THE MOST IMPORTANT method in an Android Activity.
    //
    // WHEN is it called?
    //   Android calls onCreate() AUTOMATICALLY when your screen
    //   (Activity) is first created — i.e., when the app starts
    //   or when the user navigates to this screen.
    //
    // WHAT should you do here?
    //   1. Call super.onCreate(savedInstanceState)  — ALWAYS first
    //   2. Call setContentView(...)                 — attach the XML layout
    //   3. Find your UI widgets using findViewById()
    //   4. Set up click listeners, initial data, etc.
    //
    // WHY "@Override"?
    //   AppCompatActivity already HAS an onCreate() method.
    //   @Override tells Java: "I am REPLACING the parent's
    //   version with my own version."
    //
    // WHAT is "Bundle savedInstanceState"?
    //   A Bundle is like a small bag that can carry data.
    //   When Android destroys and recreates your Activity
    //   (e.g., you rotate the phone), it passes back any data
    //   you previously saved in this Bundle.
    //   On first launch it is NULL.

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        // ---- STEP 1: Always call super first ----
        // This runs the parent class's onCreate() so Android can
        // do its internal setup. NEVER skip this line.
        super.onCreate(savedInstanceState);

        // ---- STEP 2: Set the layout (XML → Screen) ----
        // setContentView() reads the XML file "activity_main.xml"
        // and draws all the widgets (TextView, Button, etc.) on screen.
        //
        // R.layout.activity_main is an auto-generated ID:
        //   R       = the auto-generated "R.java" resource class
        //   layout  = the "res/layout/" folder
        //   activity_main = the file "activity_main.xml"
        setContentView(R.layout.activity_main);

        // ---- STEP 3: Find widgets by their XML id ----
        // The XML file has views with android:id="@+id/tvMessage" etc.
        // findViewById() searches the layout and returns the object.
        // We cast it to the correct type with (TextView) and (Button).
        //
        // WHY do we do this? Because after setContentView(), the
        // widgets exist on screen, but Java doesn't know about them yet.
        // This is the bridge between XML and Java.
        tvMessage = (TextView) findViewById(R.id.tvMessage);
        btnClick  = (Button)   findViewById(R.id.btnClick);

        // ---- STEP 4: Set initial text ----
        // .setText() changes what is displayed inside the TextView.
        tvMessage.setText("Hello! Press the button below.");

        // ---- STEP 5: Set a click listener on the button ----
        // A click listener is code that runs WHEN the button is tapped.
        //
        // "new View.OnClickListener()" creates an anonymous class —
        // think of it as a small helper class created on the spot
        // that has one job: react to button clicks.
        //
        // The onClick() method inside it is called automatically
        // every time the button is tapped.
        btnClick.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                // Increment the counter each time button is clicked
                clickCount++;

                // Update the TextView to show updated message
                tvMessage.setText("Button clicked " + clickCount + " time(s)!");

                // Show a Toast — a small popup message at the bottom of the screen.
                // Toast.makeText() needs:
                //   1. Context  : "who is asking" — MainActivity.this refers to our Activity
                //   2. Message  : the text to show
                //   3. Duration : Toast.LENGTH_SHORT or Toast.LENGTH_LONG
                // .show() actually displays it.
                Toast.makeText(MainActivity.this, "You clicked!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // ========================================================
    // OTHER LIFECYCLE METHODS (for understanding)
    // ========================================================
    // Android Activities go through a series of states.
    // Each state has a matching callback method Android calls.
    //
    // The full lifecycle order:
    //   onCreate()  → onStart() → onResume()
    //                              ↓ (app is running here)
    //               onPause() → onStop() → onDestroy()
    //
    // You only need to override the ones you actually use.
    // These are shown here purely for learning purposes.

    @Override
    protected void onStart() {
        // Called after onCreate(). The Activity is now VISIBLE
        // to the user but not yet interactive.
        super.onStart();
    }

    @Override
    protected void onResume() {
        // Called when the Activity is fully in the foreground
        // and the user can interact with it.
        // This is where you resume animations, sensors, etc.
        super.onResume();
    }

    @Override
    protected void onPause() {
        // Called when the Activity is partially hidden
        // (e.g., a dialog appears on top, or user switches apps).
        // Save any unsaved data here.
        super.onPause();
    }

    @Override
    protected void onStop() {
        // Called when the Activity is completely hidden from the user.
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        // Called right before the Activity is destroyed.
        // Clean up resources (close database connections, stop threads).
        super.onDestroy();
    }
}
