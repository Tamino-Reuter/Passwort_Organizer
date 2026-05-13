package de.treuter.passwort.organizer.Animationen.Button.Settings_bar_slide;

import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.LinearLayout;

public class Slide_right {
    public static void slide(LinearLayout action1, Button line_3){
        Animation slideAnimation = new TranslateAnimation(Animation.RELATIVE_TO_SELF, 0.0f,
                Animation.RELATIVE_TO_SELF, -0.29f,
                Animation.RELATIVE_TO_SELF, 0.0f,
                Animation.RELATIVE_TO_SELF, 0.0f);
        slideAnimation.setDuration(500);
        slideAnimation.setFillAfter(true);
        slideAnimation.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {
            }

            @Override
            public void onAnimationEnd(Animation animation) {
                // Nach der Animation die tatsächliche Position ändern
                LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) action1.getLayoutParams();
                params.rightMargin = (int) ((action1.getWidth()) * 0.29); // Berechne die neue Position
                action1.setLayoutParams(params);

                // Layout neu berechnen
                action1.clearAnimation(); // Entferne die Animation
                action1.requestLayout();

                line_3.setEnabled(true);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        });
        action1.startAnimation(slideAnimation);

    }
}
