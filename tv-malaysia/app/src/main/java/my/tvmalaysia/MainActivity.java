package my.tvmalaysia;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/** Home screen: a shelf per broadcaster, styled like the MYTV app. */
public final class MainActivity extends Activity {

    private final Handler clockHandler = new Handler(Looper.getMainLooper());
    private final SimpleDateFormat clockFormat =
            new SimpleDateFormat("HH:mm", new Locale("en", "GB"));

    private TextView clock;
    private View firstCard;

    private final Runnable updateClock = new Runnable() {
        @Override
        public void run() {
            clockFormat.setTimeZone(TimeZone.getTimeZone("Asia/Kuala_Lumpur"));
            clock.setText(clockFormat.format(new Date()));
            clockHandler.postDelayed(this, 30000);
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        immersive();

        clock = findViewById(R.id.clock);
        updateClock.run();

        LinearLayout sections = findViewById(R.id.sections);
        sections.setClipChildren(false);
        for (Channels.Section section : Channels.SECTIONS) {
            addSection(sections, section);
        }

        if (firstCard != null) {
            firstCard.post(() -> {
                firstCard.requestFocus();
                centreInRow(firstCard);
            });
        }
    }

    private void addSection(LinearLayout parent, Channels.Section section) {
        LinearLayout header = new LinearLayout(this);
        header.setOrientation(LinearLayout.HORIZONTAL);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.setPadding(0, dp(24), 0, dp(10));

        TextView title = new TextView(this);
        title.setText(section.title);
        title.setTextColor(getColor(R.color.text));
        title.setTextSize(15);
        title.setLetterSpacing(0.1f);
        title.setTypeface(title.getTypeface(), android.graphics.Typeface.BOLD);
        header.addView(title);

        TextView count = new TextView(this);
        count.setText(String.valueOf(section.channels.size()));
        count.setTextColor(getColor(R.color.muted));
        count.setTextSize(11);
        count.setTypeface(count.getTypeface(), android.graphics.Typeface.BOLD);
        count.setBackgroundResource(R.drawable.bg_badge);
        count.setPadding(dp(8), dp(2), dp(8), dp(2));
        LinearLayout.LayoutParams countParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        countParams.setMarginStart(dp(10));
        header.addView(count, countParams);

        View spacer = new View(this);
        header.addView(spacer, new LinearLayout.LayoutParams(0, 1, 1f));

        TextView hint = new TextView(this);
        hint.setText(section.hint);
        hint.setTextColor(getColor(R.color.muted));
        hint.setTextSize(12);
        header.addView(hint);

        parent.addView(header, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        HorizontalScrollView scroller = new HorizontalScrollView(this);
        scroller.setHorizontalScrollBarEnabled(false);
        scroller.setClipToPadding(false);
        scroller.setClipChildren(false);
        scroller.setFocusable(false);
        scroller.setFocusableInTouchMode(false);

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setClipChildren(false);
        row.setPadding(0, dp(4), 0, dp(6));
        scroller.addView(row, new FrameLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        LayoutInflater inflater = LayoutInflater.from(this);
        List<Channel> channels = section.channels;
        for (int i = 0; i < channels.size(); i++) {
            View card = inflater.inflate(R.layout.item_channel, row, false);
            bind(card, channels.get(i));

            LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) card.getLayoutParams();
            if (i == channels.size() - 1) {
                params.setMarginEnd(0);
                card.setLayoutParams(params);
            }

            row.addView(card);
            if (firstCard == null) {
                firstCard = card;
            }
        }

        parent.addView(scroller, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
    }

    private void bind(View card, final Channel channel) {
        FrameLayout art = card.findViewById(R.id.art);
        TextView tag = card.findViewById(R.id.channel_tag);
        TextView badge = card.findViewById(R.id.badge);
        TextView name = card.findViewById(R.id.channel_name);
        TextView source = card.findViewById(R.id.channel_source);
        ImageView play = card.findViewById(R.id.play);

        GradientDrawable background = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{channel.color, darken(channel.color, 0.86f)});
        background.setCornerRadius(dp(10));
        art.setBackground(background);

        tag.setText(channel.tag);
        name.setText(channel.name);
        source.setText(channel.source);
        badge.setText(channel.isWeb() ? "RASMI" : "LIVE");

        card.setOnClickListener(v -> open(channel));

        card.setOnFocusChangeListener((v, hasFocus) -> {
            play.setVisibility(hasFocus ? View.VISIBLE : View.INVISIBLE);
            v.animate()
                    .scaleX(hasFocus ? 1.05f : 1f)
                    .scaleY(hasFocus ? 1.05f : 1f)
                    .setDuration(140)
                    .start();
            if (hasFocus) {
                centreInRow(v);
                v.requestRectangleOnScreen(new Rect(0, 0, v.getWidth(), v.getHeight() + dp(110)), true);
            }
        });
    }

    /** Keep the focused card roughly in the middle of its shelf. */
    private void centreInRow(View card) {
        if (!(card.getParent() instanceof View)) {
            return;
        }
        View row = (View) card.getParent();
        if (!(row.getParent() instanceof HorizontalScrollView)) {
            return;
        }
        HorizontalScrollView scroller = (HorizontalScrollView) row.getParent();
        int target = card.getLeft() - (scroller.getWidth() - card.getWidth()) / 2;
        scroller.smoothScrollTo(Math.max(0, target), 0);
    }

    private void open(Channel channel) {
        if (channel.note != null) {
            Toast.makeText(this, channel.note, Toast.LENGTH_LONG).show();
        }
        Intent intent;
        if (channel.type == Channel.TYPE_HLS) {
            intent = new Intent(this, PlayerActivity.class);
            intent.putExtra(PlayerActivity.EXTRA_REFERER, Channels.refererFor(channel));
            intent.putExtra(PlayerActivity.EXTRA_NAME, channel.name);
            intent.putExtra(PlayerActivity.EXTRA_URL, channel.url);
        } else {
            intent = new Intent(this, WebPlayerActivity.class);
            intent.putExtra(PlayerActivity.EXTRA_NAME, channel.name);
            intent.putExtra(PlayerActivity.EXTRA_URL, channel.url);
        }
        startActivity(intent);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private static int darken(int color, float amount) {
        int r = (int) (Color.red(color) * (1 - amount));
        int g = (int) (Color.green(color) * (1 - amount));
        int b = (int) (Color.blue(color) * (1 - amount));
        return Color.rgb(
                Math.max(r, 10),
                Math.max(g, 14),
                Math.max(b, 24));
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) {
            immersive();
        }
    }

    @Override
    protected void onDestroy() {
        clockHandler.removeCallbacks(updateClock);
        super.onDestroy();
    }

    private void immersive() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            WindowInsetsController controller = getWindow().getInsetsController();
            if (controller != null) {
                controller.hide(WindowInsets.Type.systemBars());
                controller.setSystemBarsBehavior(
                        WindowInsetsController.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
            }
        } else {
            getWindow().getDecorView().setSystemUiVisibility(
                    View.SYSTEM_UI_FLAG_FULLSCREEN
                            | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                            | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                            | View.SYSTEM_UI_FLAG_LAYOUT_STABLE);
        }
    }
}
