package de.treuter.passwort.organizer;

import android.Manifest;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.MobileAds;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

import javax.security.auth.login.LoginException;

import de.treuter.passwort.organizer.bars.Group_Bar;
import de.treuter.passwort.organizer.bars.Settings_Bar;
import de.treuter.passwort.organizer.group_list.Group_Handler;
import de.treuter.passwort.organizer.item_list.Item_Handler;
import de.treuter.passwort.organizer.menu.Add_Menu;

public class Main extends AppCompatActivity {
    public LinearLayout group_bar;
    public LinearLayout item_list;
    public LinearLayout group_list;
    public LinearLayout settings_list;
    public LinearLayout addmenu;
    public LinearLayout item_big_picture;
    public TextView group_name;
    public TextView item_big_password;
    public TextView item_big_email;
    public TextView item_big_user_name;
    public TextView item_big_notepad_text;
    public Button seting_button;
    public Button seting_button_1;
    public Button seting_button_2;
    public Button line_3;
    public Button button_add_group;
    public ScrollView scrollView;
    public View gray_overlay;
    public FloatingActionButton button_add;
    public static boolean group_bar_open = false;
    public static boolean settings_bar_open = false;
    public static boolean items_clickable = true;
    public int screenWidth;
    public int now_item_id;
    private static final String TAG = "Ads";
    private int adLoadProgress = 0;
    public static boolean developer_mode = false;
    private Group_Handler groupHandler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        if (developer_mode) {
            Log.i("Entwickler_infos", "App Startet");
        }
        super.onCreate(savedInstanceState);
        setContentView(R.layout.home);
        setRequestedOrientation(ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);


        DisplayMetrics displayMetrics = new DisplayMetrics();
        getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        screenWidth = displayMetrics.widthPixels;






        if (ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.WRITE_EXTERNAL_STORAGE}, 112);
        }
        if (developer_mode) {
            StringBuilder stringBuilder1 = new StringBuilder();
            try (FileInputStream fis = this.openFileInput("txt1.txt");
                 InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
                 BufferedReader reader = new BufferedReader(isr)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    stringBuilder1.append(line).append("\n");
                }
                fis.close();
                isr.close();
                reader.close();
            } catch (IOException e) {
                Log.e("Entwickler_infos", "Fehler beim Lesen der Datei: " + "txt1.txt", e);
            }
            Log.i("Entwickler_infos_Data", "Data2: \n" + stringBuilder1.toString().trim());



            StringBuilder stringBuilder2 = new StringBuilder();
            try (FileInputStream fis = this.openFileInput("txt2.txt");
                 InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
                 BufferedReader reader = new BufferedReader(isr)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    stringBuilder2.append(line).append("\n");
                }
                fis.close();
                isr.close();
                reader.close();
            } catch (IOException e) {
                Log.e("Entwickler_infos", "Fehler beim Lesen der Datei: " + "txt2.txt", e);
            }

            Log.i("Entwickler_infos_Data", "Data2: \n" + stringBuilder2.toString().trim());
        }



        switchToHomeLayout();
    }
    public void lode_ads(){
        try {
            MobileAds.initialize(this);
            adbanner();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }




    private void adsLoadedProgress() {
        adLoadProgress++;

        if (adLoadProgress == 3) {
            Toast.makeText(this, "All ads are loaded", Toast.LENGTH_SHORT).show();
        }
    }



    public void adbanner(){
        AdView bannerad = findViewById(R.id.adView);
        AdRequest adRequest = new AdRequest.Builder().build();
        bannerad.loadAd(adRequest);

        bannerad.setAdListener(new AdListener() {
            @Override
            public void onAdLoaded() {
                // Code to be executed when an ad finishes loading.
                //Log.d(TAG, "Ad loaded");
                adsLoadedProgress();
            }

            @Override
            public void onAdOpened() {
                // Code to be executed when an ad opens an overlay that
                // covers the screen.
                //Log.d(TAG, "Ad opened");
            }

            @Override
            public void onAdClicked() {
                // Code to be executed when the user clicks on an ad.
                //Log.d(TAG, "Ad clicked");
            }

            @Override
            public void onAdClosed() {
                // Code to be executed when the user is about to return
                // to the app after tapping on an ad.
                //Log.d(TAG, "Ad closed");
            }
        });

    }





    public void switchToHomeLayout() {
        setContentView(R.layout.home);
        define_variables();



        groupHandler = new Group_Handler(this);
        Item_Handler itemHandler = new Item_Handler(this);


        File file_item = getFileStreamPath("txt1.txt");
        if (!file_item.exists()) {
            itemHandler.save_item_list("");
            Log.i("Entwickler_infos", "txt1.txt wurde erstellt");
        }
        File file_group = getFileStreamPath("txt2.txt");
        if (!file_group.exists()) {
            String group_data = "<\n" +
                    "gruppe_aktuell = Allgemein;\n" +
                    ">\n" +
                    "<\n" +
                    ">\n";
            groupHandler.save_group_list(group_data);
            Log.i("Entwickler_infos", "txt2.txt wurde erstellt");
        }
        groupHandler.group_list_update();
        seting_button_1.setText("Gruppe Löschen");


        itemHandler.item_list_update();


        Group_Bar groupBar = new Group_Bar(this);
        line_3.setOnClickListener( new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                View gray_overlay = findViewById(R.id.grey_overlay);

                if (!group_bar_open){
                    items_clickable = false;
                    line_3.setEnabled(false);
                    groupBar.group_bar_open();
                }else {
                    items_clickable = true;
                    line_3.setEnabled(false);
                    groupBar.group_bar_close();
                }
            }
        });


        Settings_Bar settingsBar = new Settings_Bar(this);
        seting_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!settings_bar_open){
                    items_clickable = false;
                    seting_button.setEnabled(false);
                    settingsBar.settings_bar_open();
                }else {
                    items_clickable = true;
                    seting_button.setEnabled(false);
                    settingsBar.settings_bar_close();
                }
            }
        });

        Add_Menu add_menu = new Add_Menu(this, addmenu);
        button_add_group.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                add_menu.opan_group_addmenu();
            }
        });
        button_add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Handler handler = new Handler();
                Runnable runnable = new Runnable() {
                    @Override
                    public void run() {
                        add_menu.opan_item_addmenu( 1);
                    }
                };
                handler.postDelayed(runnable, 520);
            }
        });
        gray_overlay.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gray_overlay.setVisibility(View.INVISIBLE);
            }
        });
        seting_button_1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.i("Entwickler_infos", "button1");
                settingsBar.settings_bar_close();
                groupHandler.delete_group(groupHandler.group_now());
                Log.i("Entwickler_infos", itemHandler.lode_item_list());
            }
        });
        seting_button_2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.i("Entwickler_infos", "button2");
                settingsBar.settings_bar_close();
            }
        });

        groupHandler.group_list_update();
        itemHandler.item_list_update();

        lode_ads();
    }


    public void switchToItemLayout(String Name) {
        setContentView(R.layout.item);
        define_variables();

        group_name.setText(Name);
        line_3.setBackground(getResources().getDrawable(R.drawable.arow, null));
        line_3.setMinWidth(line_3.getHeight() + 110);
        line_3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switchToHomeLayout();
                settings_bar_open = false;
                items_clickable = true;
            }
        });
        seting_button_1.setText("Item Löschen");
        Settings_Bar settingsBar = new Settings_Bar(this);
        Item_Handler itemHandler = new Item_Handler(this);
        seting_button_1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.i("Entwickler_infos", "button1");
                itemHandler.delete_item(now_item_id);
                groupHandler.item_delete_group(now_item_id);
                settingsBar.settings_bar_close();
            }
        });
        seting_button_2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.i("Entwickler_infos", "button2");
                settingsBar.settings_bar_close();
            }
        });


        seting_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!settings_bar_open){
                    items_clickable = false;
                    seting_button.setEnabled(false);
                    settingsBar.settings_bar_open();
                }else {
                    items_clickable = true;
                    seting_button.setEnabled(false);
                    settingsBar.settings_bar_close();
                }
            }
        });
        itemHandler.item_big_update();
        lode_ads();
    }
    public void define_variables(){
        group_bar = findViewById(R.id.groupbar);
        item_list = findViewById(R.id.item_list);
        group_list = findViewById(R.id.group_list);
        settings_list = findViewById(R.id.settings_list);
        addmenu = findViewById(R.id.addmenu);
        group_name = findViewById(R.id.group_name);
        item_big_email = findViewById(R.id.item_big_email);
        item_big_user_name = findViewById(R.id.item_big_user_name);
        item_big_password = findViewById(R.id.item_big_password);
        item_big_notepad_text = findViewById(R.id.item_big_notepad_text);
        seting_button = findViewById(R.id.drei_pukte);
        seting_button_1 = findViewById(R.id.setting_1);
        seting_button_2 = findViewById(R.id.setting_2);
        line_3 = findViewById(R.id.line3);
        button_add_group = findViewById(R.id.button_add_group);
        scrollView = findViewById(R.id.scrollview_group_list);
        gray_overlay = findViewById(R.id.grey_overlay);
        button_add = findViewById(R.id.button_add);
        item_big_picture = findViewById(R.id.item_big_picture);
    }
}
