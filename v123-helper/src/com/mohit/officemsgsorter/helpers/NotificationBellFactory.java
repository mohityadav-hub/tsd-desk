package com.mohit.officemsgsorter.helpers;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.ScrollView;
import android.widget.TextView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import kotlin.jvm.functions.Function1;

/**
 * Compose AndroidView factory for the top-bar notification bell.  The returned
 * View draws the bell + unread badge in the same 34dp style as HeaderIconButton
 * and opens a themed notification-center popup listing recent messages/alerts.
 */
public final class NotificationBellFactory implements Function1 {
    public static final NotificationBellFactory INSTANCE = new NotificationBellFactory();

    private static final String TAG = "TSDDeskPro";
    private static final String PREFS = "tsd_desk_prefs";
    private static final String KEY_THEME = "theme_mode";

    private NotificationBellFactory() {
    }

    @Override
    public Object invoke(Object contextObj) {
        return new BellView((Context) contextObj);
    }

    private static final class Palette {
        final int accent;
        final int deep;
        final int surface;
        final int text;
        final int textDim;
        final int alert;

        Palette(int accent, int deep, int surface, int text, int textDim, int alert) {
            this.accent = accent;
            this.deep = deep;
            this.surface = surface;
            this.text = text;
            this.textDim = textDim;
            this.alert = alert;
        }
    }

    private static Palette palette(Context ctx) {
        String theme = "SYSTEM";
        try {
            SharedPreferences sp = ctx.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            String saved = sp.getString(KEY_THEME, "SYSTEM");
            if (saved != null) {
                theme = saved;
            }
        } catch (Throwable ignored) {
        }
        int deep = ThemePaletteBridge.getThemeColor(theme, 1);
        int accent = ThemePaletteBridge.getThemeColor(theme, 5);
        if (accent == deep) {
            accent = 0xFF2DD4BF;
        }
        int surface = blend(deep, Color.WHITE, 0.075f);
        int text = 0xFFECF8F4;
        int textDim = blend(surface, text, 0.56f);
        int alert = 0xFFFF5A63;
        return new Palette(accent, deep, surface, text, textDim, alert);
    }

    private static int blend(int base, int over, float overAlpha) {
        float a = Math.max(0f, Math.min(1f, overAlpha));
        int r = (int) (Color.red(base) * (1f - a) + Color.red(over) * a + 0.5f);
        int g = (int) (Color.green(base) * (1f - a) + Color.green(over) * a + 0.5f);
        int b = (int) (Color.blue(base) * (1f - a) + Color.blue(over) * a + 0.5f);
        return Color.rgb(r, g, b);
    }

    private static int dp(Context ctx, float value) {
        float density = ctx.getResources().getDisplayMetrics().density;
        return (int) (value * density + 0.5f);
    }

    private static float dpf(Context ctx, float value) {
        return value * ctx.getResources().getDisplayMetrics().density;
    }

    private static final class BellView extends View {
        private final Context ctx;
        private final Paint circlePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint bellPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint rimPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint badgePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Paint badgeTextPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Path bellPath = new Path();
        private final NotificationCenter.Callback callback;

        private int unread;
        private PopupWindow popup;
        private boolean registered;

        BellView(Context context) {
            super(context);
            this.ctx = context;
            setFocusable(true);
            setClickable(true);
            setContentDescription("Notifications");

            circlePaint.setColor(0x1CFFFFFF);
            circlePaint.setStyle(Paint.Style.FILL);

            bellPaint.setColor(0xFFF2FFFB);
            bellPaint.setStyle(Paint.Style.FILL);

            rimPaint.setColor(0xFFF2FFFB);
            rimPaint.setStyle(Paint.Style.STROKE);
            rimPaint.setStrokeCap(Paint.Cap.ROUND);
            rimPaint.setStrokeWidth(1.9f);

            badgePaint.setColor(0xFFFF4D57);
            badgePaint.setStyle(Paint.Style.FILL);

            badgeTextPaint.setColor(Color.WHITE);
            badgeTextPaint.setTypeface(Typeface.DEFAULT_BOLD);
            badgeTextPaint.setTextAlign(Paint.Align.CENTER);

            bellPath.moveTo(5.2f, 17.4f);
            bellPath.cubicTo(7.1f, 15.8f, 7.7f, 13.9f, 7.7f, 11.0f);
            bellPath.cubicTo(7.7f, 7.7f, 9.3f, 5.6f, 12f, 5.2f);
            bellPath.cubicTo(14.7f, 5.6f, 16.3f, 7.7f, 16.3f, 11.0f);
            bellPath.cubicTo(16.3f, 13.9f, 16.9f, 15.8f, 18.8f, 17.4f);
            bellPath.close();

            callback = new NotificationCenter.Callback() {
                @Override
                public void onBellDataChanged() {
                    refresh();
                }
            };

            setOnClickListener(new OnClickListener() {
                @Override
                public void onClick(View v) {
                    openPopup();
                }
            });
        }

        @Override
        protected void onAttachedToWindow() {
            super.onAttachedToWindow();
            if (!registered) {
                registered = true;
                NotificationCenter.register(callback);
            }
            refresh();
        }

        @Override
        protected void onDetachedFromWindow() {
            if (registered) {
                registered = false;
                NotificationCenter.unregister(callback);
            }
            dismissPopup();
            super.onDetachedFromWindow();
        }

        @Override
        protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
            int w = dp(ctx, 34f);
            int h = dp(ctx, 36f);
            setMeasuredDimension(resolveSize(w, widthMeasureSpec), resolveSize(h, heightMeasureSpec));
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float w = getWidth();
            float h = getHeight();
            if (w <= 0f || h <= 0f) {
                return;
            }
            float baseRadius = dpf(ctx, 16.5f);
            float cx = w * 0.5f;
            float cy = Math.min(h - baseRadius - dpf(ctx, 0.5f), baseRadius + dpf(ctx, 2.2f));
            if (cy < baseRadius) {
                cy = h * 0.5f;
            }
            float radius = Math.min(baseRadius, Math.min(w, h) * 0.47f);
            canvas.drawCircle(cx, cy, radius, circlePaint);

            float iconSize = dpf(ctx, 18.5f) * (radius / Math.max(1f, baseRadius));
            canvas.save();
            canvas.translate(cx - iconSize * 0.5f, cy - iconSize * 0.5f);
            canvas.scale(iconSize / 24f, iconSize / 24f);
            canvas.drawPath(bellPath, bellPaint);
            canvas.drawCircle(12f, 3.2f, 1.5f, bellPaint);
            canvas.drawLine(5.3f, 17.4f, 18.7f, 17.4f, rimPaint);
            canvas.drawCircle(12f, 20.7f, 1.7f, bellPaint);
            canvas.restore();

            if (unread > 0) {
                String label = unread > 99 ? "99+" : String.valueOf(unread);
                float textSize = dpf(ctx, 8.8f);
                badgeTextPaint.setTextSize(textSize);
                float tw = badgeTextPaint.measureText(label);
                float bh = dpf(ctx, 13f);
                float bw = Math.max(bh, tw + dpf(ctx, 6.4f));
                float margin = dpf(ctx, 0.8f);
                float bx = w - margin - bw * 0.5f;
                float by = margin + bh * 0.5f;
                RectF oval = new RectF(bx - bw * 0.5f, by - bh * 0.5f, bx + bw * 0.5f, by + bh * 0.5f);
                canvas.drawRoundRect(oval, bh * 0.5f, bh * 0.5f, badgePaint);
                Paint.FontMetrics fm = badgeTextPaint.getFontMetrics();
                float baseline = by - (fm.ascent + fm.descent) * 0.5f;
                canvas.drawText(label, bx, baseline, badgeTextPaint);
            }
        }

        private void refresh() {
            unread = NotificationCenter.getUnreadCount(ctx);
            invalidate();
            if (popup != null && popup.isShowing()) {
                try {
                    View fresh = buildContent(palette(ctx));
                    popup.setContentView(fresh);
                    popup.update(popup.getWidth(), ViewGroup.LayoutParams.WRAP_CONTENT);
                } catch (Throwable ignored) {
                }
            }
        }

        private void dismissPopup() {
            try {
                if (popup != null) {
                    popup.dismiss();
                }
            } catch (Throwable ignored) {
            }
            popup = null;
        }

        private void openPopup() {
            try {
                NotificationCenter.markAllRead(ctx);
                unread = 0;
                invalidate();
                dismissPopup();

                final PopupWindow pw = createPopup();
                popup = pw;
                pw.setOnDismissListener(new PopupWindow.OnDismissListener() {
                    @Override
                    public void onDismiss() {
                        if (popup == pw) {
                            popup = null;
                        }
                    }
                });

                int[] loc = new int[2];
                getLocationOnScreen(loc);
                DisplayMetrics dm = ctx.getResources().getDisplayMetrics();
                int width = pw.getWidth();
                int gap = dp(ctx, 8);
                int xoff = (loc[0] + getWidth()) - width;
                if (loc[0] + xoff < gap) {
                    xoff = gap - loc[0];
                }
                if (loc[0] + xoff + width > dm.widthPixels - gap) {
                    xoff = dm.widthPixels - gap - width - loc[0];
                }
                pw.showAsDropDown(this, xoff, dp(ctx, 3));
            } catch (Throwable t) {
                Log.w(TAG, "bell popup failed", t);
            }
        }

        private PopupWindow createPopup() {
            Palette p = palette(ctx);
            View content = buildContent(p);
            DisplayMetrics dm = ctx.getResources().getDisplayMetrics();
            int width = Math.min(dp(ctx, 332f), dm.widthPixels - dp(ctx, 24f));
            if (width < dp(ctx, 220f)) {
                width = Math.max(dp(ctx, 160f), dm.widthPixels - dp(ctx, 8f));
            }
            PopupWindow pw = new PopupWindow(content, width, ViewGroup.LayoutParams.WRAP_CONTENT, true);
            pw.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            pw.setOutsideTouchable(true);
            pw.setElevation(dpf(ctx, 12f));
            pw.setInputMethodMode(PopupWindow.INPUT_METHOD_NOT_NEEDED);
            return pw;
        }

        private View buildContent(Palette p) {
            List<NotificationCenter.Item> items = NotificationCenter.getNotifications(ctx);

            LinearLayout root = new LinearLayout(ctx);
            root.setOrientation(LinearLayout.VERTICAL);
            GradientDrawable bg = new GradientDrawable();
            bg.setColor(p.surface);
            bg.setCornerRadius(dpf(ctx, 18f));
            bg.setStroke(Math.max(1, dp(ctx, 1)), 0x40FFFFFF);
            root.setBackground(bg);
            root.setPadding(0, dp(ctx, 2), 0, dp(ctx, 4));

            LinearLayout header = new LinearLayout(ctx);
            header.setOrientation(LinearLayout.HORIZONTAL);
            header.setGravity(Gravity.CENTER_VERTICAL);
            header.setPadding(dp(ctx, 16), dp(ctx, 12), dp(ctx, 8), dp(ctx, 8));

            TextView title = makeText("Notifications", 16f, p.text, true);
            title.setSingleLine(true);
            header.addView(title, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

            if (!items.isEmpty()) {
                TextView clear = makeText("Clear all", 12.5f, p.accent, true);
                clear.setPadding(dp(ctx, 10), dp(ctx, 8), dp(ctx, 10), dp(ctx, 8));
                clear.setOnClickListener(new OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        NotificationCenter.clearAll(ctx);
                    }
                });
                header.addView(clear, new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            }
            root.addView(header, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            addDivider(root, 0, 0x22FFFFFF);

            if (items.isEmpty()) {
                LinearLayout empty = new LinearLayout(ctx);
                empty.setOrientation(LinearLayout.VERTICAL);
                empty.setGravity(Gravity.CENTER_HORIZONTAL);
                empty.setPadding(dp(ctx, 22), dp(ctx, 20), dp(ctx, 22), dp(ctx, 24));

                TextView emptyTitle = makeText("No notifications yet", 14.5f, p.text, true);
                emptyTitle.setGravity(Gravity.CENTER_HORIZONTAL);
                empty.addView(emptyTitle, new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

                TextView emptyHint = makeText(
                        "New linked-chat messages and critical alerts will appear here.",
                        12f, p.textDim, false);
                emptyHint.setGravity(Gravity.CENTER_HORIZONTAL);
                emptyHint.setLineSpacing(dpf(ctx, 2f), 1f);
                LinearLayout.LayoutParams hintLp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                hintLp.topMargin = dp(ctx, 7);
                empty.addView(emptyHint, hintLp);

                root.addView(empty, new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
                return root;
            }

            int max = Math.min(items.size(), 12);
            ScrollView scroll = new ScrollView(ctx);
            scroll.setVerticalScrollBarEnabled(false);
            scroll.setFillViewport(false);

            LinearLayout list = new LinearLayout(ctx);
            list.setOrientation(LinearLayout.VERTICAL);
            for (int i = 0; i < max; i++) {
                list.addView(buildItemRow(items.get(i), p), new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
                if (i < max - 1) {
                    addDivider(list, dp(ctx, 32), 0x16FFFFFF);
                }
            }
            if (items.size() > max) {
                TextView more = makeText("Showing latest " + max + " of " + items.size(), 10.5f, p.textDim, false);
                more.setGravity(Gravity.CENTER);
                more.setPadding(dp(ctx, 12), dp(ctx, 8), dp(ctx, 12), dp(ctx, 10));
                list.addView(more, new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            }
            scroll.addView(list, new ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            int contentHeight = dp(ctx, 68f) * max + dp(ctx, 10);
            if (items.size() > max) {
                contentHeight += dp(ctx, 32);
            }
            int height = Math.max(dp(ctx, 72f), Math.min(dp(ctx, 390f), contentHeight));
            root.addView(scroll, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, height));
            return root;
        }

        private View buildItemRow(final NotificationCenter.Item item, final Palette p) {
            LinearLayout row = new LinearLayout(ctx);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(dp(ctx, 14), dp(ctx, 10), dp(ctx, 14), dp(ctx, 10));
            row.setClickable(true);

            View dot = new View(ctx);
            GradientDrawable dotBg = new GradientDrawable();
            dotBg.setShape(GradientDrawable.OVAL);
            dotBg.setColor("alert".equals(item.kind) ? p.alert : p.accent);
            dot.setBackground(dotBg);
            LinearLayout.LayoutParams dotLp = new LinearLayout.LayoutParams(dp(ctx, 8), dp(ctx, 8));
            dotLp.rightMargin = dp(ctx, 10);
            row.addView(dot, dotLp);

            LinearLayout col = new LinearLayout(ctx);
            col.setOrientation(LinearLayout.VERTICAL);
            LinearLayout.LayoutParams colLp = new LinearLayout.LayoutParams(
                    0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
            row.addView(col, colLp);

            TextView title = makeText(item.title, 13.5f, p.text, true);
            title.setSingleLine(true);
            title.setEllipsize(TextUtils.TruncateAt.END);
            col.addView(title, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

            if (item.body.length() > 0) {
                TextView body = makeText(item.body, 12f, blend(p.surface, p.text, 0.82f), false);
                body.setMaxLines(2);
                body.setEllipsize(TextUtils.TruncateAt.END);
                body.setLineSpacing(dpf(ctx, 1.5f), 1f);
                LinearLayout.LayoutParams bodyLp = new LinearLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                bodyLp.topMargin = dp(ctx, 2);
                col.addView(body, bodyLp);
            }

            TextView time = makeText(formatRelativeTime(item.time), 10.5f, p.textDim, false);
            LinearLayout.LayoutParams timeLp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            timeLp.topMargin = dp(ctx, 3);
            col.addView(time, timeLp);

            row.setOnClickListener(new OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismissPopup();
                    openMainActivity();
                }
            });
            return row;
        }

        private void addDivider(LinearLayout parent, int leftMargin, int color) {
            View divider = new View(ctx);
            divider.setBackgroundColor(color);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, Math.max(1, dp(ctx, 1)));
            lp.leftMargin = leftMargin;
            parent.addView(divider, lp);
        }

        private TextView makeText(String text, float sizeSp, int color, boolean bold) {
            TextView tv = new TextView(ctx);
            tv.setText(text);
            tv.setTextColor(color);
            tv.setTextSize(TypedValue.COMPLEX_UNIT_SP, sizeSp);
            tv.setTypeface(Typeface.DEFAULT, bold ? Typeface.BOLD : Typeface.NORMAL);
            tv.setIncludeFontPadding(false);
            return tv;
        }

        private void openMainActivity() {
            try {
                Intent intent = new Intent();
                intent.setClassName(ctx.getPackageName(), "com.mohit.officemsgsorter.MainActivity");
                intent.setFlags(0x34000000);
                ctx.startActivity(intent);
            } catch (Throwable t) {
                Log.w(TAG, "bell open activity failed", t);
            }
        }
    }

    private static String formatRelativeTime(long time) {
        if (time <= 0L) {
            return "";
        }
        long now = System.currentTimeMillis();
        long diff = now - time;
        if (diff < 60000L) {
            return "Just now";
        }
        if (diff < 3600000L) {
            return (diff / 60000L) + "m ago";
        }
        if (diff < 86400000L) {
            return (diff / 3600000L) + "h ago";
        }
        if (diff < 604800000L) {
            return (diff / 86400000L) + "d ago";
        }
        try {
            return new SimpleDateFormat("dd MMM, HH:mm", Locale.getDefault()).format(new Date(time));
        } catch (Throwable t) {
            return "";
        }
    }
}
