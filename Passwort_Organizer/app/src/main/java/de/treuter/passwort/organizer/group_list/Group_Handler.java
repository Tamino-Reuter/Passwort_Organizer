package de.treuter.passwort.organizer.group_list;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.webkit.internal.ApiFeature;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

import de.treuter.passwort.organizer.bars.Group_Bar;
import de.treuter.passwort.organizer.Main;
import de.treuter.passwort.organizer.bars.Settings_Bar;
import de.treuter.passwort.organizer.item_list.Item_Handler;

public class Group_Handler {

    private Context context;

    public Group_Handler(Context context) {
        this.context = context;
    }


    public void group_list_update(){
        Main main = (Main) context;
        TextView group_name = main.group_name;
        LinearLayout group_list = main.group_list;


        group_name.setText(group_now());
        group_list.removeAllViews();
        String group_list_data = lode_group_list();
        add_group("Allgemein");
        if (!group_list_data.equals("")) {
            String[] entries = group_list_data.split(">\n<");

            // Entferne das erste '<' und das letzte '>'
            entries[0] = entries[0].substring(1);
            entries[entries.length - 1] = entries[entries.length - 1].substring(0, entries[entries.length - 1].length() - 1);

            // ArrayList erstellen und die Einträge hinzufügen
            ArrayList<String> list = new ArrayList<>();
            for (String entry : entries) {
                list.add(entry.trim());
            }

            String[] groups = list.get(1).split(";");
            for (int i = 0; i < groups.length; i++) {
                String group_name_String = groups[i].trim().split("=")[0].trim();
                if (!group_name.equals("")) {
                    add_group(group_name_String);
                }
            }
        }


    }

    public String lode_group_list(){
        StringBuilder stringBuilder = new StringBuilder();
        try (FileInputStream fis = context.openFileInput("txt2.txt");
             InputStreamReader isr = new InputStreamReader(fis, StandardCharsets.UTF_8);
             BufferedReader reader = new BufferedReader(isr)) {
            String line;
            while ((line = reader.readLine()) != null) {
                stringBuilder.append(line).append("\n");
            }
        } catch (IOException e) {
            Log.e("Entwickler_infos", "Fehler beim Lesen der Datei: " + "txt2.txt", e);
        }
        return stringBuilder.toString().trim();
    }

    public void save_group_list(String data_new){
        try (FileOutputStream fos = context.openFileOutput("txt2.txt", Context.MODE_PRIVATE)) {
            fos.getChannel().truncate(0); // Leert die Datei vollständig
            fos.write(data_new.getBytes());
            fos.flush();// Schreiben der neuen Daten (Datei wird überschrieben)
        } catch (IOException e) {
            Log.e("Entwickler_infos", "Fehler beim Speichern der Datei", e);
        }
    }

    public String group_now(){
        String group_name = "";
        String group_list = lode_group_list();


        String[] entries = group_list.split(">\n<");

        // Entferne das erste '<' und das letzte '>'
        entries[0] = entries[0].substring(1);
        entries[entries.length - 1] = entries[entries.length - 1].substring(0, entries[entries.length - 1].length() - 1);

        // ArrayList erstellen und die Einträge hinzufügen
        ArrayList<String> list = new ArrayList<>();
        for (String entry : entries) {
            list.add(entry.trim());
        }
        if (list.size() > 0) {
            group_name = list.get(0).split("=")[1].trim().split(";")[0].trim();
        }

        return group_name;
    }
    public void set_group_now(String group_name){
        Main main = new Main();
        main.group_bar_open = false;
        String old_data = lode_group_list();
        String new_data = "<\n" +
                "gruppe_aktuell = " + group_name + ";\n" +
                ">\n" +
                "<\n";
        String[] entries = old_data.split(">\n<");

        // Entferne das erste '<' und das letzte '>'
        entries[0] = entries[0].substring(1);
        entries[entries.length - 1] = entries[entries.length - 1].substring(0, entries[entries.length - 1].length() - 1);

        // ArrayList erstellen und die Einträge hinzufügen
        ArrayList<String> list = new ArrayList<>();
        for (String entry : entries) {
            list.add(entry.trim());
        }
        if (list.size() > 1) {
            new_data += list.get(1);
        }
        new_data += "\n";
        new_data += ">\n";

        save_group_list(new_data);
        group_list_update();
        Item_Handler itemHandler = new Item_Handler(context);
        itemHandler.item_list_update();
    }


    public void add_group(String group_name){
        Main main = (Main) context;
        LinearLayout group_list = main.group_list;
        Button group_button = new Button(context);
        group_button.setAllCaps(false);
        group_button.setText(group_name);

        group_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                set_group_now(group_name);
                Group_Bar groupBar = new Group_Bar(context);
                groupBar.group_bar_close();
            }
        });



        if (!group_button.getText().equals("")) {
            group_list.addView(group_button);
        }
    }
    public ArrayList<Integer> is_group(String group_name){
        ArrayList<Integer> is_group_list = new ArrayList<>();

        String group_list = lode_group_list();

        String[] entries = group_list.split(">\n<");

        // Entferne das erste '<' und das letzte '>'
        entries[0] = entries[0].substring(1);
        entries[entries.length - 1] = entries[entries.length - 1].substring(0, entries[entries.length - 1].length() - 1);

        // ArrayList erstellen und die Einträge hinzufügen
        ArrayList<String> list = new ArrayList<>();
        for (String entry : entries) {
            list.add(entry.trim());
        }
        String[] groups = list.get(1).split(";");
        for (int i = 0; i < groups.length; i++) {
            if (groups[i].trim().split("=")[0].trim().equals(group_name)){
                String group = groups[i];
                if (!group.trim().split("=")[1].trim().equals("0")){
                    String[] grupen_ids = group.trim().split("=")[1].trim().split(",");
                    for (int j = 0; j < grupen_ids.length; j++) {
                        is_group_list.add(Integer.parseInt(grupen_ids[j]));
                    }
                }

            }
        }
        return is_group_list;
    }
    public ArrayList<String> is_group_list(String group_name){
        ArrayList<String> is_group_list = new ArrayList<>();

        String group_list = lode_group_list();

        String[] entries = group_list.split(">\n<");

        // Entferne das erste '<' und das letzte '>'
        entries[0] = entries[0].substring(1);
        entries[entries.length - 1] = entries[entries.length - 1].substring(0, entries[entries.length - 1].length() - 1);

        // ArrayList erstellen und die Einträge hinzufügen
        ArrayList<String> list = new ArrayList<>();
        for (String entry : entries) {
            list.add(entry.trim());
        }
        String[] groups = list.get(1).split(";");
        for (int i = 0; i < groups.length; i++) {
            if (groups[i].trim().split("=")[0].trim().equals(group_name)){
                String group = groups[i].trim().split("=")[1].trim();
                is_group_list.add(group);
            }
        }
        if (is_group_list.size() == 0){
            is_group_list.add("0");
        }
        return is_group_list;
    }
    public void item_add_group(String group_name, int id){
        ArrayList<String> is_group_list = is_group_list(group_name);
        String group_data_old = lode_group_list();
        String replace_whit_data = group_name + " = " + is_group_list.get(0) + ";\n";
        String replace_data = group_name + " = " + is_group_list.get(0) + "," + id + ";\n";

        replace_data = replace_data.replace("0,", "");
        String group_data_new = group_data_old.replace(replace_whit_data, replace_data);
        save_group_list(group_data_new);
    }

    public void item_delete_group(int id){

        String group_list = lode_group_list();

        String[] entries = group_list.split(">\n<");

        // Entferne das erste '<' und das letzte '>'
        entries[0] = entries[0].substring(1);
        entries[entries.length - 1] = entries[entries.length - 1].substring(0, entries[entries.length - 1].length() - 1);

        // ArrayList erstellen und die Einträge hinzufügen
        ArrayList<String> list = new ArrayList<>();
        for (String entry : entries) {
            list.add(entry.trim());
        }
        String[] groups = list.get(1).split(";");
        for (int i = 0; i < groups.length; i++) {

            String group_name = groups[i].split("=")[0].trim();
            ArrayList<String> is_group_list = is_group_list(group_name);
            String group_data_old = lode_group_list();
            String group_data_new;
            String replace_whit_data = group_name + " = " + is_group_list.get(0) + ";\n";

            String temp_data_list[] = is_group_list.get(0).split(",");
            String temp_data = "";
            for (int j = 0; j < temp_data_list.length; j++){
                if (!temp_data_list[j].equals(String.valueOf(id))) {
                    temp_data += temp_data_list[j];
                    if (j > 0 && j < temp_data_list.length - 2) {
                        temp_data += ",";
                    }
                }
            }
            if (temp_data.isEmpty()){
                temp_data = "0";
            }

            String replace_data = group_name + " = " + temp_data + ";\n";
            group_data_new = group_data_old.replace(replace_whit_data, replace_data);

            save_group_list(group_data_new);
            group_list_update();
        }
    }

    public void delete_group(String group_name){
        if (!group_name.equals("Allgemein")){
            Item_Handler itemHandler = new Item_Handler(context);
            ArrayList<String> is_group_list = is_group_list(group_name);
            String group_data_old = lode_group_list();
            String replace_whit_data = group_name + " = " + is_group_list.get(0) + ";\n";



            String group_data_new = group_data_old.replace(replace_whit_data, "");
            save_group_list(group_data_new);
            set_group_now("Allgemein");
            Settings_Bar settingsBar = new Settings_Bar(context);
            settingsBar.settings_bar_close();
            group_list_update();
            itemHandler.item_list_update();
        }
    }

}
