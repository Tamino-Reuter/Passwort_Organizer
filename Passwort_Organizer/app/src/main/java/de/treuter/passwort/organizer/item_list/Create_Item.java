package de.treuter.passwort.organizer.item_list;

import static android.graphics.Color.BLACK;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import de.treuter.passwort.organizer.Main;
import de.treuter.passwort.organizer.R;

public class Create_Item {


    private Context context;


    public Create_Item(Context context) {
        this.context = context;
    }

    public LinearLayout get_pictur_layout(String pictur_imige_color, String pictur_imige_text) {
        Main main = (Main) context;
        LinearLayout.LayoutParams pictur_layout_layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        pictur_layout_layoutParams.gravity = Gravity.CENTER_VERTICAL;
        pictur_layout_layoutParams.setMargins(16, 16, 16, 16);
        LinearLayout pictur_layout = new LinearLayout(context);
        pictur_layout.setGravity(Gravity.CENTER_HORIZONTAL);
        pictur_layout.setOrientation(LinearLayout.HORIZONTAL);
        pictur_layout.setMinimumHeight(100);
        pictur_layout.setMinimumWidth(100);
        pictur_layout.setLayoutParams(pictur_layout_layoutParams);
        Drawable secent_drawable = context.getResources().getDrawable(R.drawable.image_layout, null);
        pictur_layout.setBackground(secent_drawable);
        GradientDrawable pictur_backrund = (GradientDrawable) pictur_layout.getBackground();
        pictur_backrund.setColor(Color.parseColor(pictur_imige_color));

        LinearLayout.LayoutParams pictur_text_layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        pictur_text_layoutParams.gravity = Gravity.CENTER;
        TextView pictur_text = new TextView(context);
        pictur_text.setText(pictur_imige_text);
        pictur_text.setGravity(Gravity.CENTER);
        pictur_text.setTextColor(BLACK);
        pictur_text.setTextSize(25);
        pictur_text.setLayoutParams(pictur_text_layoutParams);
        pictur_layout.addView(pictur_text);
        return pictur_layout;
    }

    public LinearLayout get_big_pictur_layout(String pictur_imige_color, String pictur_imige_text) {
        Main main = (Main) context;
        LinearLayout.LayoutParams pictur_layout_layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        pictur_layout_layoutParams.gravity = Gravity.CENTER_VERTICAL;
        pictur_layout_layoutParams.setMargins(16, 32, 16, 16);
        LinearLayout pictur_layout = new LinearLayout(context);
        pictur_layout.setGravity(Gravity.CENTER_HORIZONTAL);
        pictur_layout.setOrientation(LinearLayout.HORIZONTAL);
        pictur_layout.setMinimumHeight(210);
        pictur_layout.setMinimumWidth(210);
        pictur_layout.setLayoutParams(pictur_layout_layoutParams);
        Drawable secent_drawable = context.getResources().getDrawable(R.drawable.big_image_layout, null);
        pictur_layout.setBackground(secent_drawable);
        GradientDrawable pictur_backrund = (GradientDrawable) pictur_layout.getBackground();
        pictur_backrund.setColor(Color.parseColor(pictur_imige_color));

        LinearLayout.LayoutParams pictur_text_layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        pictur_text_layoutParams.gravity = Gravity.CENTER;
        TextView pictur_text = new TextView(context);
        pictur_text.setText(pictur_imige_text);
        pictur_text.setGravity(Gravity.CENTER);
        pictur_text.setTextColor(BLACK);
        pictur_text.setTextSize(45);
        pictur_text.setLayoutParams(pictur_text_layoutParams);
        pictur_layout.addView(pictur_text);
        return pictur_layout;
    }


    public LinearLayout get_item_content(String Name, int id) {

        LinearLayout.LayoutParams item_content_layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        item_content_layoutParams.gravity = Gravity.CENTER_HORIZONTAL;
        LinearLayout item_content = new LinearLayout(context);
        item_content.setPadding(0, 20, 0, 20);
        item_content.setOrientation(LinearLayout.VERTICAL);
        item_content.setLayoutParams(item_content_layoutParams);




        LinearLayout.LayoutParams email_content_layoutParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
        );
        email_content_layoutParams.setMargins(0, 20, 0, 40);
        email_content_layoutParams.gravity = Gravity.CENTER_HORIZONTAL;
        TextView email_content = new TextView(context);
        email_content.setText("Name:\n" + Name);
        email_content.setLayoutParams(email_content_layoutParams);
        email_content.setGravity(Gravity.CENTER_HORIZONTAL);
        email_content.setTextSize(16);





        item_content.addView(email_content , email_content_layoutParams);
        return item_content;
    }

}
