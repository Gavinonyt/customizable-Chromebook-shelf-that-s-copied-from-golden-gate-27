package com.golden27.app;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class MainActivity extends Activity {
    private static final String PREFS = "golden27";
    private static final String KEY_APPS = "shelf_apps";
    private static final String KEY_SIZE = "icon_size";
    private static final String KEY_ALPHA = "shelf_alpha";
    private static final String KEY_POSITION = "shelf_position";
    private static final String KEY_ACCENT = "accent";
    private SharedPreferences prefs;
    private LinearLayout root, shelf, shelfItems, header;
    private TextView clock, date, shelfHint;
    private int iconSize = 58, shelfAlpha = 224, accent = Color.rgb(190, 207, 232);
    private boolean shelfAtTop = false;
    private final List<String> selected = new ArrayList<>();
    private final int[] accents = {
        Color.rgb(190,207,232), Color.rgb(144,190,255), Color.rgb(194,164,255),
        Color.rgb(143,218,194), Color.rgb(255,190,157), Color.rgb(255,214,125)
    };

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        prefs = getSharedPreferences(PREFS, MODE_PRIVATE);
        iconSize = prefs.getInt(KEY_SIZE, 58);
        shelfAlpha = prefs.getInt(KEY_ALPHA, 224);
        shelfAtTop = prefs.getBoolean(KEY_POSITION, false);
        accent = prefs.getInt(KEY_ACCENT, accents[0]);
        Set<String> saved = prefs.getStringSet(KEY_APPS, new HashSet<String>());
        selected.addAll(saved);
        getWindow().setStatusBarColor(Color.rgb(10,16,29));
        getWindow().setNavigationBarColor(Color.rgb(10,16,29));
        getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE
            | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
            | View.SYSTEM_UI_FLAG_FULLSCREEN | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
            | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        buildScreen();
    }

    private int dp(float value) { return (int)(value * getResources().getDisplayMetrics().density + 0.5f); }
    private GradientDrawable shape(int color, int radius, int stroke) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color); d.setCornerRadius(dp(radius));
        if (stroke != 0) d.setStroke(dp(1), stroke);
        return d;
    }
    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this); t.setText(value); t.setTextSize(size);
        t.setTextColor(color); t.setGravity(Gravity.CENTER);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }
    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this); l.setOrientation(LinearLayout.VERTICAL); return l;
    }
    private LinearLayout row() {
        LinearLayout l = new LinearLayout(this); l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL); return l;
    }
    private void buildScreen() {
        root = column();
        root.setPadding(dp(20), dp(30), dp(20), dp(20));
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
            new int[]{Color.rgb(12,21,39), Color.rgb(19,31,54), Color.rgb(8,13,25)}));
        setContentView(root);
        header = row();
        TextView brand = text("◒  GOLDEN 27", 15, Color.WHITE, true);
        brand.setGravity(Gravity.CENTER_VERTICAL | Gravity.LEFT);
        header.addView(brand, new LinearLayout.LayoutParams(0, dp(44), 1));
        Button settings = smallButton("⚙", "Settings");
        header.addView(settings);
        root.addView(header);

        LinearLayout center = column();
        center.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams centerParams = new LinearLayout.LayoutParams(-1, 0, 1);
        root.addView(center, centerParams);

        clock = text(new SimpleDateFormat("h:mm", Locale.getDefault()).format(new Date()), 58, Color.WHITE, false);
        clock.setLetterSpacing(-0.04f);
        center.addView(clock);
        date = text(new SimpleDateFormat("EEEE, MMMM d", Locale.getDefault()).format(new Date()), 15,
            Color.rgb(174,190,214), false);
        LinearLayout.LayoutParams dateParams = new LinearLayout.LayoutParams(-1, dp(32));
        dateParams.bottomMargin = dp(28);
        center.addView(date, dateParams);

        LinearLayout card = column();
        card.setPadding(dp(20), dp(18), dp(20), dp(18));
        card.setBackground(shape(0x442A3C58, 24, 0x447D91B1));
        TextView greeting = text("YOUR SPACE", 12, accent, true);
        greeting.setGravity(Gravity.LEFT);
        card.addView(greeting);
        TextView message = text("A clean space for your apps.", 19, Color.WHITE, true);
        message.setGravity(Gravity.LEFT);
        LinearLayout.LayoutParams mp = new LinearLayout.LayoutParams(-1, dp(38));
        card.addView(message, mp);
        TextView sub = text("Add your favorites to the shelf below.", 13, 0xFFB8C4D7, false);
        sub.setGravity(Gravity.LEFT);
        card.addView(sub);
        center.addView(card, new LinearLayout.LayoutParams(-1, -2));

        shelf = column();
        shelf.setGravity(Gravity.CENTER);
        shelf.setPadding(dp(12), dp(10), dp(12), dp(10));
        shelf.setBackground(shape((shelfAlpha << 24) | 0x00202D43, 25, 0x557F91AA));
        shelfItems = row();
        shelfItems.setGravity(Gravity.CENTER);
        shelf.addView(shelfItems);
        shelfHint = text("Your shelf is empty", 12, 0xFFB5C2D5, false);
        LinearLayout.LayoutParams hp = new LinearLayout.LayoutParams(-1, dp(25));
        shelf.addView(shelfHint, hp);
        LinearLayout.LayoutParams sp = new LinearLayout.LayoutParams(-1, -2);
        sp.topMargin = dp(12);
        sp.bottomMargin = dp(4);
        if (shelfAtTop) {
            root.addView(shelf, 1, sp);
        } else {
            root.addView(shelf, sp);
        }
        refreshShelf();
        updateClock();
        shelf.setOnClickListener(v -> showAddApps());
    }

    private void updateClock() {
        if (clock != null) clock.setText(new SimpleDateFormat("h:mm", Locale.getDefault()).format(new Date()));
        if (date != null) date.setText(new SimpleDateFormat("EEEE, MMMM d", Locale.getDefault()).format(new Date()));
        clock.postDelayed(() -> updateClock(), 30000);
    }

    private Button smallButton(String label, String description) {
        Button b = new Button(this); b.setText(label); b.setTextColor(Color.WHITE); b.setTextSize(16);
        b.setAllCaps(false); b.setBackground(shape(0x553C506D, 18, 0x667F91AA));
        b.setOnClickListener(v -> showSettings());
        b.setContentDescription(description);
        return b;
    }

    private void refreshShelf() {
        if (shelfItems == null) return;
        shelfItems.removeAllViews();
        shelfHint.setVisibility(selected.isEmpty() ? View.VISIBLE : View.GONE);
        for (String pkg : new ArrayList<>(selected)) {
            try {
                PackageManager pm = getPackageManager();
                ApplicationInfo info = pm.getApplicationInfo(pkg, 0);
                LinearLayout item = column();
                item.setGravity(Gravity.CENTER);
                item.setPadding(dp(5), dp(3), dp(5), dp(3));
                android.widget.ImageView icon = new android.widget.ImageView(this);
                icon.setImageDrawable(pm.getApplicationIcon(info));
                icon.setScaleType(android.widget.ImageView.ScaleType.FIT_CENTER);
                int size = dp(iconSize);
                item.addView(icon, new LinearLayout.LayoutParams(size, size));
                TextView name = text(pm.getApplicationLabel(info).toString(), 10, Color.WHITE, false);
                name.setMaxLines(1); name.setEllipsize(android.text.TextUtils.TruncateAt.END);
                item.addView(name, new LinearLayout.LayoutParams(dp(iconSize + 12), dp(20)));
                item.setOnClickListener(v -> {
                    Intent launch = pm.getLaunchIntentForPackage(pkg);
                    if (launch != null) startActivity(launch);
                    else Toast.makeText(this, "This app cannot be opened from its launcher shortcut.", Toast.LENGTH_SHORT).show();
                });
                item.setOnLongClickListener(v -> {
                    selected.remove(pkg); saveApps(); refreshShelf();
                    Toast.makeText(this, "Removed from shelf", Toast.LENGTH_SHORT).show(); return true;
                });
                shelfItems.addView(item);
            } catch (PackageManager.NameNotFoundException ignored) { selected.remove(pkg); saveApps(); }
        }
        TextView add = text("+", 28, Color.WHITE, true);
        add.setBackground(shape(0x55495D7A, 18, 0x668A9DB8));
        LinearLayout.LayoutParams ap = new LinearLayout.LayoutParams(dp(48), dp(48));
        ap.leftMargin = dp(8);
        shelfItems.addView(add, ap);
        add.setOnClickListener(v -> showAddApps());
        shelf.setBackground(shape((shelfAlpha << 24) | 0x00202D43, 25, 0x557F91AA));
    }

    private void saveApps() {
        prefs.edit().putStringSet(KEY_APPS, new HashSet<>(selected)).apply();
    }

    private void showAddApps() {
        PackageManager pm = getPackageManager();
        Intent query = new Intent(Intent.ACTION_MAIN, null);
        query.addCategory(Intent.CATEGORY_LAUNCHER);
        List<android.content.pm.ResolveInfo> apps = pm.queryIntentActivities(query, 0);
        Collections.sort(apps, (a,b) -> String.CASE_INSENSITIVE_ORDER.compare(
            a.loadLabel(pm).toString(), b.loadLabel(pm).toString()));
        List<android.content.pm.ResolveInfo> available = new ArrayList<>();
        for (android.content.pm.ResolveInfo app : apps) {
            String pkg = app.activityInfo.packageName;
            if (!selected.contains(pkg) && !pkg.equals(getPackageName())) available.add(app);
        }
        if (available.isEmpty()) {
            new AlertDialog.Builder(this).setTitle("Add apps").setMessage("No more launchable apps were found.")
                .setPositiveButton("OK", null).show(); return;
        }
        String[] names = new String[available.size()];
        for (int i=0;i<available.size();i++) names[i] = available.get(i).loadLabel(pm).toString();
        new AlertDialog.Builder(this).setTitle("Add to shelf").setItems(names, (d, which) -> {
            selected.add(available.get(which).activityInfo.packageName);
            saveApps(); refreshShelf();
        }).setNegativeButton("Close", null).show();
    }

    private void showSettings() {
        LinearLayout panel = column();
        panel.setPadding(dp(18), dp(8), dp(18), dp(4));
        TextView sizeLabel = text("Icon size: " + iconSize + " dp", 14, Color.WHITE, false);
        sizeLabel.setGravity(Gravity.LEFT);
        SeekBar size = new SeekBar(this); size.setMax(54); size.setProgress(iconSize - 34);
        size.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int p, boolean u) { sizeLabel.setText("Icon size: " + (p+34) + " dp"); }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) { iconSize=s.getProgress()+34; prefs.edit().putInt(KEY_SIZE,iconSize).apply(); refreshShelf(); }
        });
        panel.addView(sizeLabel); panel.addView(size);
        TextView alphaLabel = text("Shelf transparency", 14, Color.WHITE, false);
        alphaLabel.setGravity(Gravity.LEFT);
        SeekBar alpha = new SeekBar(this); alpha.setMax(255); alpha.setProgress(shelfAlpha);
        alpha.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int p, boolean u) {}
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) { shelfAlpha=s.getProgress(); prefs.edit().putInt(KEY_ALPHA,shelfAlpha).apply(); refreshShelf(); }
        });
        panel.addView(alphaLabel); panel.addView(alpha);
        Button accentButton = new Button(this);
        accentButton.setText("Change accent color");
        accentButton.setAllCaps(false);
        accentButton.setOnClickListener(v -> {
            String[] colors = {"Silver blue", "Sky blue", "Violet", "Mint", "Peach", "Gold"};
            new AlertDialog.Builder(this).setTitle("Accent color").setItems(colors, (d,w) -> {
                accent=accents[w]; prefs.edit().putInt(KEY_ACCENT,accent).apply(); buildScreen();
            }).setNegativeButton("Cancel", null).show();
        });
        panel.addView(accentButton);
        new AlertDialog.Builder(this).setTitle("Golden 27 settings").setView(panel)
            .setNeutralButton("Shelf position", (d,w) -> {
                shelfAtTop=!shelfAtTop; prefs.edit().putBoolean(KEY_POSITION,shelfAtTop).apply(); buildScreen();
            })
            .setNegativeButton("Clear shelf", (d,w) -> {
                selected.clear(); saveApps(); refreshShelf();
            })
            .setPositiveButton("Done", null).show();
    }
}