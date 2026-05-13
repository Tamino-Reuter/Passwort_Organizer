package de.treuter.passwort.organizer.item_list;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.RequiresApi;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

import de.treuter.passwort.organizer.Main;
import de.treuter.passwort.organizer.R;
import de.treuter.passwort.organizer.group_list.Group_Handler;

public class Item_Handler {

    private Context context;

    public Item_Handler(Context context) {
        this.context = context;
    }



    public void item_list_update(){
        Main main = (Main) context;
        LinearLayout item_list = main.item_list;

        item_list.removeAllViews();
        String item_list_data = lode_item_list();
        if (!item_list_data.equals("")) {
            String[] entries = item_list_data.split(">\n<");

            // Entferne das erste '<' und das letzte '>'
            entries[0] = entries[0].substring(1);
            entries[entries.length - 1] = entries[entries.length - 1].substring(0, entries[entries.length - 1].length() - 1);

            // ArrayList erstellen und die Einträge hinzufügen
            ArrayList<String> list = new ArrayList<>();
            for (String entry : entries) {
                list.add(entry.trim());
            }


            for (int i = 0; i < list.size(); i++) {
                String item = list.get(i);
                String[] item_data = item.split(";");
                int id = Integer.parseInt(item_data[0].split("=")[1].trim());
                String Name = item_data[1].split(":")[1].trim();
                Group_Handler group_handler = new Group_Handler(context);
                ArrayList<Integer> list_id = group_handler.is_group(group_handler.group_now());
                if (!group_handler.group_now().equals("Allgemein")){
                    for (int j = 0; j < list_id.size(); j++) {
                        if (id == list_id.get(j)){
                            add_item(id, Name);
                        }
                    }
                }else{
                    add_item(id, Name);
                }
            }
        }

    }
    public void item_big_update(){
        Main main = (Main) context;
        LinearLayout item_big_picture = main.item_big_picture;
        TextView item_big_user_name = main.item_big_user_name;
        TextView item_big_email = main.item_big_email;
        TextView item_big_password = main.item_big_password;
        TextView item_big_notepad_text = main.item_big_notepad_text;

        int id = main.now_item_id;
        String Name = String.valueOf(main.group_name.getText());

        String pictur_imige_text = Name.substring(0, 1).toUpperCase();
        String pictur_imige_color = "";

        int color = id;
        @SuppressLint({"NewApi", "LocalSuppress"}) ArrayList<String> pictur_imige_color_aray = lode_pictur_imige_color_aray();
        if (color > 20){
            while (color > 20){
                color -= 20;
            }
        }
        if (pictur_imige_color_aray.size() + 1 >= color) {
            pictur_imige_color = pictur_imige_color_aray.get(color - 1);
        }
        Create_Item create_item = new Create_Item(context);
        item_big_picture.addView(create_item.get_big_pictur_layout(pictur_imige_color, pictur_imige_text));

        String item_list = lode_item_list();
        String[] entries = item_list.split(">\n<");

        // Entferne das erste '<' und das letzte '>'
        entries[0] = entries[0].substring(1);
        entries[entries.length - 1] = entries[entries.length - 1].substring(0, entries[entries.length - 1].length() - 1);

        // ArrayList erstellen und die Einträge hinzufügen
        ArrayList<String> list = new ArrayList<>();
        for (String entry : entries) {
            list.add(entry.trim());
        }


        for (int i = 0; i < list.size(); i++) {
            String item = list.get(i);
            String[] item_data = item.split(";");
            int id_now = Integer.parseInt(item_data[0].split("=")[1].trim());
            if (id_now == id){
                String Email = "Email: ";
                String User_Name = "Benutzername: ";
                String Password = "Passwort: ";
                String Notepad_Text = "";
                Email += item_data[3].split(":")[1].trim();
                User_Name += item_data[2].split(":")[1].trim();
                Password += item_data[4].split(":")[1].trim();
                Notepad_Text += item_data[5].split(":")[1].trim();
                item_big_password.setText(Password);
                item_big_email.setText(Email);
                item_big_user_name.setText(User_Name);
                item_big_notepad_text.setText(Notepad_Text);
            }
        }
    }


    public String lode_item_list() {
        StringBuilder stringBuilder = new StringBuilder();
        try (FileInputStream fis = context.openFileInput("txt1.txt");
             InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
             BufferedReader reader = new BufferedReader(isr)) {
            String line;
            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line).append("\n");
            }
        } catch (IOException e) {
            Log.e("Entwickler_infos", "Fehler beim Lesen der Datei: " + "txt1.txt", e);
        }
        return stringBuilder.toString().trim();
    }

    public void save_item_list(String data_new) {
        try (FileOutputStream fos = context.openFileOutput("txt1.txt", Context.MODE_PRIVATE)) {
            fos.write(data_new.getBytes());
            fos.flush();// Schreiben der neuen Daten (Datei wird überschrieben)
            fos.close();
        } catch (IOException e) {
            Log.e("Entwickler_infos", "Fehler beim Speichern der Datei", e);
        }
    }














    @RequiresApi(api = Build.VERSION_CODES.O)
    public ArrayList<String> lode_pictur_imige_color_aray() {
        ArrayList<String> pictur_imige_color_aray = new ArrayList<>();
        pictur_imige_color_aray.add(0, "#BFFF3030");
        pictur_imige_color_aray.add(1, "#BFFF5234");
        pictur_imige_color_aray.add(2, "#BFFF6B30");
        pictur_imige_color_aray.add(3, "#BFFF9130");
        pictur_imige_color_aray.add(4, "#BFFFC430");
        pictur_imige_color_aray.add(5, "#BFF8FF30");
        pictur_imige_color_aray.add(6, "#BF86FF30");
        pictur_imige_color_aray.add(7, "#BF30FF3A");
        pictur_imige_color_aray.add(8, "#BF30FF94");
        pictur_imige_color_aray.add(9, "#BF30FFCF");
        pictur_imige_color_aray.add(10, "#BF30BDFF");
        pictur_imige_color_aray.add(11, "#BF3075FF");
        pictur_imige_color_aray.add(12, "#BF3045FF");
        pictur_imige_color_aray.add(13, "#BF3033FF");
        pictur_imige_color_aray.add(14, "#BF5D30FF");
        pictur_imige_color_aray.add(15, "#BF9130FF");
        pictur_imige_color_aray.add(16, "#BFC830FF");
        pictur_imige_color_aray.add(17, "#BFFF30CB");
        pictur_imige_color_aray.add(18, "#BFFF306B");
        pictur_imige_color_aray.add(19, "#BFFF3030");
        return pictur_imige_color_aray;
    }




    @SuppressLint({"NewApi", "ResourceType"})
    public void add_item(int id, String Name) {
        Main main = (Main) context;
        LinearLayout item_list = main.item_list;
        TextView group_name = main.group_name;
        String pictur_imige_text = Name.substring(0, 1).toUpperCase();
        String pictur_imige_color = "";


        int color = id;
        ArrayList<String> pictur_imige_color_aray = lode_pictur_imige_color_aray();
        if (color > 20){
            while (color > 20){
                color -= 20;
            }
        }
        if (pictur_imige_color_aray.size() + 1 >= color) {
            pictur_imige_color = pictur_imige_color_aray.get(color - 1);
        }




        LinearLayout.LayoutParams item_layout_layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        item_layout_layoutParams.setMargins(16, 16, 16, 16);
        LinearLayout item_layout = new LinearLayout(context);
        item_layout.setOrientation(LinearLayout.HORIZONTAL);
        item_layout.setLayoutParams(item_layout_layoutParams);
        Drawable drawable = context.getResources().getDrawable(R.drawable.border_item, null);
        item_layout.setBackground(drawable);


        Create_Item create_item = new Create_Item(context);


        item_layout.addView(create_item.get_pictur_layout(pictur_imige_color, pictur_imige_text));
        item_layout.addView(create_item.get_item_content(Name, id));
        item_layout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean items_clickable = main.items_clickable;
                if (items_clickable) {
                    main.now_item_id = id;
                    main.switchToItemLayout(Name);
                }
            }
        });

        item_list.addView(item_layout);
    }

    public void delete_item(int id){
        Main main = (Main) context;
        String item_list_data_old = lode_item_list();
        String replace_data = "<\n";
        String item_list_data_new;
        if (!item_list_data_old.equals("")) {
            String[] entries = item_list_data_old.split(">\n<");

            // Entferne das erste '<' und das letzte '>'
            entries[0] = entries[0].substring(1);
            entries[entries.length - 1] = entries[entries.length - 1].substring(0, entries[entries.length - 1].length() - 1);

            // ArrayList erstellen und die Einträge hinzufügen
            ArrayList<String> list = new ArrayList<>();
            for (String entry : entries) {
                list.add(entry.trim());
            }


            for (int i = 0; i < list.size(); i++) {
                String item = list.get(i);
                String[] item_data = item.split(";");
                int id_item = Integer.parseInt(item_data[0].split("=")[1].trim());
                if (id_item == id){
                    replace_data += item + "\n";
                    replace_data += ">";

                    item_list_data_new = item_list_data_old.replace(replace_data, "").trim();
                    item_list_data_new = item_list_data_new.replaceAll("\n\n", "\n");
                    main.switchToHomeLayout();
                    save_item_list(item_list_data_new);
                    item_list_update();
                }
            }
        }
    }









}
