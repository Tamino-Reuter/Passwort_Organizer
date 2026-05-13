package de.treuter.passwort.organizer.bars;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;

import de.treuter.passwort.organizer.Animationen.Button.Group_bar_slide.Slide_left;
import de.treuter.passwort.organizer.Animationen.Button.Group_bar_slide.Slide_right;
import de.treuter.passwort.organizer.Main;

public class Group_Bar {

    private Context context;

    public Group_Bar(Context context) {
        this.context = context;
    }

    public void group_bar_open(){
        Main main = (Main) context;
        LinearLayout group_bar = main.group_bar;
        Button line_3 = main.line_3;
        main.items_clickable = false;
        if (main.settings_bar_open){
            main.settings_bar_open = false;
            Settings_Bar settings_bar = new Settings_Bar(context);
            settings_bar.settings_bar_close();
            main.items_clickable = false;
        }
        main.group_bar_open = true;
        Slide_right slideRight = new Slide_right();
        slideRight.slide(group_bar, line_3);
        group_bar.setVisibility(View.VISIBLE);
    }
    public void group_bar_close(){
        Main main = (Main) context;
        main.items_clickable = true;
        LinearLayout group_bar = main.group_bar;
        Button line_3 = main.line_3;
        main.group_bar_open = false;
        Slide_left slideLeft = new Slide_left();
        slideLeft.slide(group_bar, line_3);
        group_bar.setVisibility(View.VISIBLE);
    }
}
