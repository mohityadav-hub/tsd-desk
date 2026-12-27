package com.mohit.officemsgsorter.helpers;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import kotlin.jvm.functions.Function1;

/**
 * Factory for the theme dropdown embedded in the sidebar through Compose's
 * AndroidView interop. Selecting an item persists ThemeMode's enum name in
 * tsd_desk_prefs and recreates the activity so the new palette is applied.
 */
public final class ThemeSpinnerFactory implements Function1 {
    public static final ThemeSpinnerFactory INSTANCE = new ThemeSpinnerFactory();

    private static final String PREFS = "tsd_desk_prefs";
    private static final String KEY_THEME_MODE = "theme_mode";

    private ThemeSpinnerFactory() {
    }

    @Override
    public Object invoke(Object contextObj) {
        return build((Context) contextObj);
    }

    private static View build(final Context context) {
        final int padH = dp(context, 2);

        LinearLayout root = new LinearLayout(context);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setLayoutParams(new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView title = new TextView(context);
        title.setText("THEME");
        title.setTextColor(Color.parseColor("#B8E6DA"));
        title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 11f);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        title.setLetterSpacing(0.08f);
        title.setPadding(dp(context, 2), 0, 0, dp(context, 6));
        root.addView(title, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        LinearLayout box = new LinearLayout(context);
        box.setOrientation(LinearLayout.HORIZONTAL);
        GradientDrawable boxBg = new GradientDrawable();
        boxBg.setColor(Color.parseColor("#2E0B1A16"));
        boxBg.setCornerRadius(dp(context, 12));
        boxBg.setStroke(dp(context, 1), Color.parseColor("#55FFFFFF"));
        box.setBackground(boxBg);
        box.setPadding(dp(context, 4), dp(context, 1), dp(context, 4), dp(context, 1));

        final Spinner spinner = new Spinner(context);
        spinner.setBackgroundColor(Color.TRANSPARENT);
        spinner.setPadding(0, 0, 0, 0);
        spinner.setMinimumHeight(dp(context, 42));
        spinner.setDropDownVerticalOffset(dp(context, 4));
        spinner.setDropDownWidth(ViewGroup.LayoutParams.MATCH_PARENT);
        GradientDrawable popupBg = new GradientDrawable();
        popupBg.setColor(Color.parseColor("#FF10201C"));
        popupBg.setCornerRadius(dp(context, 12));
        popupBg.setStroke(dp(context, 1), Color.parseColor("#55FFFFFF"));
        spinner.setPopupBackgroundDrawable(popupBg);

        final SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        int initial = ThemePaletteBridge.indexOf(prefs.getString(KEY_THEME_MODE, "SYSTEM"));
        final int[] current = new int[] { initial };

        ThemeAdapter adapter = new ThemeAdapter(context);
        spinner.setAdapter(adapter);
        spinner.setSelection(initial, false);

        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == current[0]) {
                    return;
                }
                if (position < 0 || position >= ThemePaletteBridge.NAMES.length) {
                    return;
                }
                current[0] = position;
                prefs.edit().putString(KEY_THEME_MODE, ThemePaletteBridge.NAMES[position]).apply();
                Activity activity = findActivity(context);
                if (activity != null) {
                    activity.recreate();
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        LinearLayout.LayoutParams spinnerLp = new LinearLayout.LayoutParams(0,
                ViewGroup.LayoutParams.WRAP_CONTENT, 1.0f);
        box.addView(spinner, spinnerLp);
        root.addView(box, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        View spacer = new View(context);
        root.addView(spacer, new LinearLayout.LayoutParams(padH, dp(context, 1)));
        return root;
    }

    private static Activity findActivity(Context context) {
        Context c = context;
        while (c instanceof ContextWrapper) {
            if (c instanceof Activity) {
                return (Activity) c;
            }
            c = ((ContextWrapper) c).getBaseContext();
        }
        return null;
    }

    private static int dp(Context context, int value) {
        float density = context.getResources().getDisplayMetrics().density;
        return (int) (value * density + 0.5f);
    }

    private static final class ThemeAdapter extends ArrayAdapter<String> {
        private final Context ctx;

        ThemeAdapter(Context context) {
            super(context, android.R.layout.simple_spinner_item, ThemePaletteBridge.LABELS);
            this.ctx = context;
            setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        }

        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            TextView tv;
            if (convertView instanceof TextView) {
                tv = (TextView) convertView;
            } else {
                tv = new TextView(ctx);
                tv.setSingleLine(true);
                tv.setTextColor(Color.WHITE);
                tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f);
                tv.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
                tv.setGravity(Gravity.CENTER_VERTICAL);
                tv.setPadding(dp(ctx, 8), dp(ctx, 10), dp(ctx, 8), dp(ctx, 10));
                tv.setBackgroundColor(Color.TRANSPARENT);
                tv.setEllipsize(android.text.TextUtils.TruncateAt.END);
            }
            tv.setText(ThemePaletteBridge.LABELS[position] + "    \u25be");
            return tv;
        }

        @Override
        public View getDropDownView(int position, View convertView, ViewGroup parent) {
            TextView tv;
            if (convertView instanceof TextView) {
                tv = (TextView) convertView;
            } else {
                tv = new TextView(ctx);
                tv.setTextColor(Color.WHITE);
                tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, 15f);
                tv.setGravity(Gravity.CENTER_VERTICAL);
                tv.setPadding(dp(ctx, 14), dp(ctx, 12), dp(ctx, 14), dp(ctx, 12));
            }
            tv.setText(ThemePaletteBridge.LABELS[position]);
            tv.setBackgroundColor(Color.parseColor("#FF10201C"));
            return tv;
        }
    }
}
