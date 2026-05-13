package de.treuter.passwort.organizer.menu;

import static android.view.Gravity.CENTER;
import static android.view.Gravity.CENTER_VERTICAL;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.webkit.internal.ApiFeature;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

import de.treuter.passwort.organizer.Main;
import de.treuter.passwort.organizer.group_list.Group_Handler;
import de.treuter.passwort.organizer.item_list.Item_Handler;

public class Add_Menu {

    private Context context;

    public Add_Menu(Context context, LinearLayout addmenu) {
        this.context = context;
    }

    public void opan_item_addmenu(int type) {
        Main main = (Main) context;
        LinearLayout addmenu = main.addmenu;
        FloatingActionButton button_add = main.button_add;
        View gray_overlay = main.gray_overlay;
        int screenWidth = main.screenWidth;


        addmenu.removeAllViews();
        button_add.setClickable(false);
        gray_overlay.setClickable(false);
        gray_overlay.setVisibility(View.VISIBLE);
        addmenu.setVisibility(View.VISIBLE);

        LinearLayout.LayoutParams first_layout = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        first_layout.gravity = CENTER;


        /*
        Text (hadline)
        TextView headline = new TextView(context);
        headline.setLayoutParams(first_layout);
        headline.setText("Email und Passwort");
        headline.setTextSize(20);
        headline.setGravity(CENTER);
        headline.setTextColor(Color.BLACK);
        */


        RelativeLayout hadlinde = new RelativeLayout(context);


        TextView hadlinde_text = new TextView(context);
        hadlinde_text.setText("Account Erstellen");
        hadlinde_text.setTextSize(25);
        hadlinde_text.setGravity(CENTER);
        RelativeLayout.LayoutParams hadlinde_textParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        hadlinde_textParams.addRule(RelativeLayout.CENTER_IN_PARENT);
        hadlinde_text.setLayoutParams(hadlinde_textParams);
        hadlinde.addView(hadlinde_text);


        Button back_button = new Button(context);
        back_button.setText("X");
        back_button.setTextSize(20);
        back_button.setTextColor(Color.RED);
        back_button.setBackground(Drawable.createFromPath("@android:color/transparent"));
        RelativeLayout.LayoutParams hadlinde_buttonParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        hadlinde_buttonParams.addRule(RelativeLayout.ALIGN_PARENT_END);
        hadlinde_buttonParams.addRule(RelativeLayout.CENTER_VERTICAL);
        back_button.setLayoutParams(hadlinde_buttonParams);
        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) back_button.getLayoutParams();
        params.width = 90;
        back_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gray_overlay.setClickable(true);
                button_add.setClickable(true);
                gray_overlay.setVisibility(View.INVISIBLE);
                addmenu.setVisibility(View.INVISIBLE);
                addmenu.removeAllViews();
            }
        });
        hadlinde.addView(back_button);





        //Name
        LinearLayout name = new LinearLayout(context);
        name.setOrientation(LinearLayout.HORIZONTAL);
        name.setGravity(CENTER_VERTICAL);

        TextView name_text = new TextView(context);
        name_text.setText("Account:");
        name_text.setTextSize(20);
        name.addView(name_text);

        EditText name_edit = new EditText(context);
        name_edit.setLayoutParams(first_layout);
        name_edit.setMinWidth((int) (screenWidth * 0.81));
        name.addView(name_edit);



        LinearLayout user_name = new LinearLayout(context);
        user_name.setOrientation(LinearLayout.HORIZONTAL);
        user_name.setGravity(CENTER_VERTICAL);

        TextView user_name_text = new TextView(context);
        user_name_text.setText("Benutzername:");
        user_name_text.setTextSize(20);
        user_name.addView(user_name_text);

        EditText user_name_edit = new EditText(context);
        user_name_edit.setLayoutParams(first_layout);
        user_name_edit.setMinWidth((int) (screenWidth * 0.81));
        user_name.addView(user_name_edit);



        //Email
        LinearLayout email = new LinearLayout(context);
        email.setOrientation(LinearLayout.HORIZONTAL);
        email.setGravity(CENTER_VERTICAL);

        TextView email_text = new TextView(context);
        email_text.setText("Email:");
        email_text.setTextSize(20);
        email.addView(email_text);

        EditText email_edit = new EditText(context);
        email_edit.setLayoutParams(first_layout);
        email_edit.setMinWidth((int) (screenWidth * 0.81));
        email_edit.setTextSize(12);
        email.addView(email_edit);



        //Passwort
        LinearLayout password = new LinearLayout(context);
        password.setOrientation(LinearLayout.HORIZONTAL);
        password.setGravity(CENTER_VERTICAL);

        TextView password_text = new TextView(context);
        password_text.setText("Passwort:");
        password_text.setTextSize(18);
        password.addView(password_text);

        EditText password_edit = new EditText(context);
        password_edit.setLayoutParams(first_layout);
        password_edit.setMinWidth((int) (screenWidth * 0.81));
        password_edit.setTextSize(14);
        password.addView(password_edit);




        //Notiz
        LinearLayout note = new LinearLayout(context);
        note.setOrientation(LinearLayout.HORIZONTAL);
        note.setGravity(CENTER_VERTICAL);

        TextView note_text = new TextView(context);
        note_text.setText("Notiz:");
        note_text.setTextSize(18);
        note.addView(note_text);

        EditText note_edit = new EditText(context);
        note_edit.setLayoutParams(first_layout);
        note_edit.setMinWidth((int) (screenWidth * 0.81));
        note_edit.setTextSize(12);
        note.addView(note_edit);




        //Button
        Button submit = new Button(context);
        submit.setLayoutParams(first_layout);
        submit.setText("Enter");
        submit.setTextSize(20);
        submit.setTextColor(Color.BLACK);

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                gray_overlay.setClickable(true);
                button_add.setClickable(true);
                gray_overlay.setVisibility(View.INVISIBLE);
                addmenu.setVisibility(View.INVISIBLE);
                addmenu.removeAllViews();
                item_add_list(name_edit.getText().toString(), user_name_edit.getText().toString(), email_edit.getText().toString(), password_edit.getText().toString(), note_edit.getText().toString());
            }
        });



        int percentageWidth = (int) (screenWidth * 0.81);

        addmenu.setMinimumWidth(percentageWidth);
        addmenu.addView(hadlinde);
        addmenu.addView(name);
        addmenu.addView(user_name);
        addmenu.addView(email);
        addmenu.addView(password);
        addmenu.addView(note);
        addmenu.addView(submit);

    }


    public void item_add_list(String name, String user_name, String email, String password, String note) {
        Group_Handler groupHandler = new Group_Handler(context);
        Item_Handler itemHandler = new Item_Handler(context);
        String data_old = itemHandler.lode_item_list();
        String data_add = "\n<\n";
        String data_new = "";
        ArrayList<String> list = null;
        if (!data_old.equals("")){

        String[] entries = data_old.split(">\n<");

            // Entferne das erste '<' und das letzte '>'
            entries[0] = entries[0].substring(1);
            entries[entries.length - 1] = entries[entries.length - 1].substring(0, entries[entries.length - 1].length() - 1);

            // ArrayList erstellen und die Einträge hinzufügen
            list = new ArrayList<>();
            for (String entry : entries) {
                list.add(entry.trim());
            }
        }

        int id;
        if (data_old.equals("")){
            id = 1;
        }else {
            id = Integer.parseInt(list.get(list.size() - 1).trim().split(";")[0].trim().split("=")[1].trim()) + 1;
        }

        name = name.replaceAll("[<=;>:#+']", "");
        user_name = user_name.replaceAll("[<=;>:#+']", "");
        email = email.replaceAll("[<=;>:#+']", "");
        password = password.replaceAll("[<=;>:#+']", "");
        note = note.replaceAll("[<=;>:#+']", "");
        data_add += "id = " + id + ";\n";
        data_add += "Name: " + name + ";\n";
        data_add += "User_name: " + user_name + ";\n";
        data_add += "Email: " + email + ";\n";
        data_add += "Password: " + password + ";\n";
        data_add += "Note: " + note + ";\n";
        data_add += ">\n";

        if (!name.isEmpty()){
            data_new = (data_old + data_add);
            itemHandler.save_item_list(data_new);
            itemHandler.item_list_update();
            groupHandler.item_add_group(groupHandler.group_now(), id);
        }


        itemHandler.item_list_update();
    }




    public void opan_group_addmenu() {
        Main main = (Main) context;
        LinearLayout addmenu = main.addmenu;
        FloatingActionButton button_add = main.button_add;
        View gray_overlay = main.gray_overlay;
        int screenWidth = main.screenWidth;


        addmenu.removeAllViews();
        button_add.setClickable(false);
        gray_overlay.setClickable(false);
        gray_overlay.setVisibility(View.VISIBLE);
        addmenu.setVisibility(View.VISIBLE);

        LinearLayout.LayoutParams first_layout = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        first_layout.gravity = CENTER;


        /*
        Text (hadline)
        TextView headline = new TextView(context);
        headline.setLayoutParams(first_layout);
        headline.setText("Email und Passwort");
        headline.setTextSize(20);
        headline.setGravity(CENTER);
        headline.setTextColor(Color.BLACK);
        */


        RelativeLayout hadlinde = new RelativeLayout(context);


        TextView hadlinde_text = new TextView(context);
        hadlinde_text.setText("Gruppe Hinzufügen");
        hadlinde_text.setTextSize(25);
        hadlinde_text.setGravity(CENTER);
        RelativeLayout.LayoutParams hadlinde_textParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        hadlinde_textParams.addRule(RelativeLayout.CENTER_IN_PARENT);
        hadlinde_text.setLayoutParams(hadlinde_textParams);
        hadlinde.addView(hadlinde_text);


        Button back_button = new Button(context);
        back_button.setText("X");
        back_button.setTextSize(20);
        back_button.setTextColor(Color.RED);
        back_button.setBackground(Drawable.createFromPath("@android:color/transparent"));
        RelativeLayout.LayoutParams hadlinde_buttonParams = new RelativeLayout.LayoutParams(
                RelativeLayout.LayoutParams.WRAP_CONTENT,
                RelativeLayout.LayoutParams.WRAP_CONTENT
        );
        hadlinde_buttonParams.addRule(RelativeLayout.ALIGN_PARENT_END);
        hadlinde_buttonParams.addRule(RelativeLayout.CENTER_VERTICAL);
        back_button.setLayoutParams(hadlinde_buttonParams);
        RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) back_button.getLayoutParams();
        params.width = 90;
        back_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                gray_overlay.setClickable(true);
                button_add.setClickable(true);
                gray_overlay.setVisibility(View.INVISIBLE);
                addmenu.setVisibility(View.INVISIBLE);
                addmenu.removeAllViews();
            }
        });
        hadlinde.addView(back_button);





        //Name
        LinearLayout name = new LinearLayout(context);
        name.setOrientation(LinearLayout.HORIZONTAL);
        name.setGravity(CENTER_VERTICAL);

        TextView name_text = new TextView(context);
        name_text.setText("Gruppen Name:");
        name_text.setTextSize(20);
        name.addView(name_text);

        EditText name_edit = new EditText(context);
        name_edit.setLayoutParams(first_layout);
        name_edit.setMinWidth((int) (screenWidth * 0.81));
        name.addView(name_edit);












        //Button
        Button submit = new Button(context);
        submit.setLayoutParams(first_layout);
        submit.setText("Enter");
        submit.setTextSize(20);
        submit.setTextColor(Color.BLACK);

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                gray_overlay.setClickable(true);
                button_add.setClickable(true);
                gray_overlay.setVisibility(View.INVISIBLE);
                addmenu.setVisibility(View.INVISIBLE);
                addmenu.removeAllViews();
                group_add_list(name_edit.getText().toString());
            }
        });



        int percentageWidth = (int) (screenWidth * 0.81);

        addmenu.setMinimumWidth(percentageWidth);
        addmenu.addView(hadlinde);
        addmenu.addView(name);
        addmenu.addView(submit);

    }
    public void group_add_list(String name){
        Main main = (Main) context;

        Group_Handler groupHandler = new Group_Handler(context);
        String data_old = groupHandler.lode_group_list();
        String data_new = "<\n";
        ArrayList<String> list = null;

        String[] entries = data_old.split(">\n<");
        // Entferne das erste '<' und das letzte '>'
        entries[0] = entries[0].substring(1);
        entries[entries.length - 1] = entries[entries.length - 1].substring(0, entries[entries.length - 1].length() - 1);
        // ArrayList erstellen und die Einträge hinzufügen
        list = new ArrayList<>();
        for (String entry : entries) {
            list.add(entry.trim());
        }
        data_new += list.get(0);
        data_new += ">\n";
        data_new += "<\n";
        data_new += list.get(1) + "\n" + name + " = 0;\n";
        data_new += ">\n";




        groupHandler.save_group_list(data_new);
        groupHandler.group_list_update();
        Item_Handler itemHandler = new Item_Handler(context);
        itemHandler.item_list_update();
    }
}