package de.treuter.passwort.organizer.Animationen.Button.Group_bar_slide;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;

public class Slide_left {
    public static void slide(LinearLayout action1, Button line_3){
        LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) action1.getLayoutParams();
        params.leftMargin = 0; // Zurück zur ursprünglichen Position
        action1.setLayoutParams(params);

        // Layout aktualisieren und Animation entfernen
        action1.clearAnimation(); // Entfernt die visuelle Animation
        action1.requestLayout();

        Animation slideAnimation = new TranslateAnimation(Animation.RELATIVE_TO_SELF, 1.19f,
                                                          Animation.RELATIVE_TO_SELF, 0.0f,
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
                line_3.setEnabled(true);
            }

            @Override
            public void onAnimationRepeat(Animation animation) {
            }
        });
        action1.startAnimation(slideAnimation);

    }
}
