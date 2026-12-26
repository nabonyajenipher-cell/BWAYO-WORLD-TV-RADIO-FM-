package com.bwayo.worldtv;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.view.View;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Typeface;

public class MainActivity extends Activity {
    private WebView webView;
    private static final String HOME = "https://bwayoemmanuelwordtvandradiofm.netlify.app/";

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(4,12,38));
        getWindow().setNavigationBarColor(Color.rgb(4,12,38));

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.rgb(5,13,39));

        LinearLayout hero = new LinearLayout(this);
        hero.setOrientation(LinearLayout.HORIZONTAL);
        hero.setGravity(Gravity.CENTER_VERTICAL);
        hero.setPadding(dp(16), dp(12), dp(16), dp(12));
        hero.setBackground(new android.graphics.drawable.GradientDrawable(
            android.graphics.drawable.GradientDrawable.Orientation.LEFT_RIGHT,
            new int[]{Color.rgb(4,17,69), Color.rgb(0,75,166), Color.rgb(4,17,69)}));
        hero.addView(new TvArtwork(this), new LinearLayout.LayoutParams(dp(112), dp(100)));

        LinearLayout words = new LinearLayout(this);
        words.setOrientation(LinearLayout.VERTICAL);
        words.setGravity(Gravity.CENTER_VERTICAL);
        TextView brand = new TextView(this);
        brand.setText("BWAYO WORLD");
        brand.setTextColor(Color.rgb(255,211,75));
        brand.setTextSize(21);
        brand.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        TextView channel = new TextView(this);
        channel.setText("TV & RADIO FM");
        channel.setTextColor(Color.WHITE);
        channel.setTextSize(16);
        channel.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        TextView tagline = new TextView(this);
        tagline.setText("WATCH  •  LISTEN  •  CONNECT");
        tagline.setTextColor(Color.rgb(197,222,255));
        tagline.setTextSize(10);
        tagline.setPadding(0, dp(5), 0, 0);
        words.addView(brand);
        words.addView(channel);
        words.addView(tagline);
        hero.addView(words, new LinearLayout.LayoutParams(0, -2, 1));
        root.addView(hero, new LinearLayout.LayoutParams(-1, dp(124)));

        View goldLine = new View(this);
        goldLine.setBackgroundColor(Color.rgb(246,190,48));
        root.addView(goldLine, new LinearLayout.LayoutParams(-1, dp(2)));

        webView = new WebView(this);
        webView.setBackgroundColor(Color.rgb(7,20,38));
        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setMediaPlaybackRequiresUserGesture(true);
        s.setLoadWithOverviewMode(true);
        s.setUseWideViewPort(true);
        s.setSupportZoom(false);
        s.setBuiltInZoomControls(false);
        s.setAllowFileAccess(false);
        s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        webView.setWebChromeClient(new WebChromeClient());
        webView.setWebViewClient(new WebViewClient() {
            @Override public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                Uri uri = request.getUrl();
                String scheme = uri.getScheme() == null ? "" : uri.getScheme();
                if (scheme.equals("http") || scheme.equals("https")) return false;
                try { startActivity(new Intent(Intent.ACTION_VIEW, uri)); } catch (Exception ignored) {}
                return true;
            }
        });
        root.addView(webView, new LinearLayout.LayoutParams(-1, 0, 1));
        setContentView(root);
        if (savedInstanceState == null) webView.loadUrl(HOME); else webView.restoreState(savedInstanceState);
    }

    private int dp(float value) { return (int)(value * getResources().getDisplayMetrics().density + 0.5f); }

    private static class TvArtwork extends View {
        private final Paint p = new Paint(3);
        TvArtwork(Activity activity) { super(activity); }
        @Override protected void onDraw(Canvas c) {
            super.onDraw(c);
            float w=getWidth(), h=getHeight();
            p.setShader(new LinearGradient(0,0,w,h,Color.rgb(12,69,155),Color.rgb(1,10,39),Shader.TileMode.CLAMP));
            c.drawRoundRect(3,10,w-3,h-12,15,15,p);
            p.setShader(null);
            p.setColor(Color.rgb(255,205,63)); p.setStyle(Paint.Style.STROKE); p.setStrokeWidth(3);
            c.drawRoundRect(8,15,w-8,h-24,10,10,p);
            p.setStyle(Paint.Style.FILL);
            p.setShader(new LinearGradient(12,20,w-12,h-30,Color.rgb(31,153,255),Color.rgb(11,23,75),Shader.TileMode.CLAMP));
            c.drawRoundRect(13,20,w-13,h-31,6,6,p); p.setShader(null);
            p.setColor(Color.rgb(255,255,255));
            float cx=w/2, cy=h/2-3;
            PathTriangle.draw(c,p,cx-9,cy-16,cx-9,cy+16,cx+17,cy);
            p.setColor(Color.rgb(255,205,63)); c.drawRect(w*.36f,h-20,w*.64f,h-16,p);
            c.drawRect(w*.43f,h-16,w*.57f,h-12,p);
            p.setColor(Color.WHITE); p.setTextSize(9); p.setTypeface(Typeface.DEFAULT_BOLD);
            c.drawText("LIVE",w-38,30,p);
        }
    }
    private static class PathTriangle {
        static void draw(Canvas c, Paint p, float x1,float y1,float x2,float y2,float x3,float y3) {
            android.graphics.Path path=new android.graphics.Path();
            path.moveTo(x1,y1); path.lineTo(x2,y2); path.lineTo(x3,y3); path.close(); c.drawPath(path,p);
        }
    }

    @Override protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (webView != null) webView.saveState(outState);
    }

    @Override public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }

    @Override protected void onDestroy() {
        if (webView != null) { webView.stopLoading(); webView.destroy(); webView = null; }
        super.onDestroy();
    }
}
