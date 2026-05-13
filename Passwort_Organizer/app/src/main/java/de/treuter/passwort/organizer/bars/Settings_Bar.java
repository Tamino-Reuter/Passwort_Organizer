package de.treuter.passwort.organizer.bars;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import de.treuter.passwort.organizer.Animationen.Button.Settings_bar_slide.Slide_left;
import de.treuter.passwort.organizer.Animationen.Button.Settings_bar_slide.Slide_right;
import de.treuter.passwort.organizer.Main;

public class Settings_Bar {

    private Context context;

    public Settings_Bar(Context context) {
        this.context = context;
    }

    public void settings_bar_open(){
        Main main = (Main) context;
        LinearLayout settings_list = main.settings_list;
        Button settings_button = main.seting_button;
        main.items_clickable = false;
        main.settings_bar_open = true;
        if (main.group_bar_open){
            main.group_bar_open = false;
            Group_Bar group_bar = new Group_Bar(context);
            group_bar.group_bar_close();
            main.items_clickable = false;
        }



        Slide_right slideRight = new Slide_right();
        slideRight.slide(settings_list, settings_button);
        settings_list.setVisibility(View.VISIBLE);
    }
    public void settings_bar_close(){
        Main main = (Main) context;
        main.items_clickable = true;
        LinearLayout settings_list = main.settings_list;
        Button settings_button = main.seting_button;
        main.settings_bar_open = false;
        Slide_left slideLeft = new Slide_left();
        slideLeft.slide(settings_list, settings_button);
        settings_list.setVisibility(View.VISIBLE);
    }
}
