// package com.mycompany.app;

// import android.os.Bundle;
// import android.view.ViewGroup;
// import android.webkit.WebView;
// import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
// import com.getcapacitor.BridgeActivity;

// public class MainActivity extends BridgeActivity {
//     private SwipeRefreshLayout swipeRefreshLayout;

//     @Override
//     protected void onCreate(Bundle savedInstanceState) {
//         super.onCreate(savedInstanceState);

//         // 1. Safely grab Capacitor's running WebView instance
//         final WebView webView = this.bridge.getWebView();

//         if (webView != null) {
//             // 2. Programmatically generate a SwipeRefreshLayout container at runtime
//             swipeRefreshLayout = new SwipeRefreshLayout(this);
//             swipeRefreshLayout.setLayoutParams(new ViewGroup.LayoutParams(
//                     ViewGroup.LayoutParams.MATCH_PARENT,
//                     ViewGroup.LayoutParams.MATCH_PARENT
//             ));

//             // 3. Detach the WebView from its default structural location and nest it inside our refresher
//             ViewGroup parentView = (ViewGroup) webView.getParent();
//             if (parentView != null) {
//                 int index = parentView.indexOfChild(webView);
//                 parentView.removeView(webView);
//                 swipeRefreshLayout.addView(webView);
//                 parentView.addView(swipeRefreshLayout, index);
//             }

//             // 4. Configure the pull-down action to reload your Cloudflare site
//             swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
//                 @Override
//                 public void onRefresh() {
//                     webView.reload();
//                 }
//             });

//             // 5. Turn off the spinner wheel animation smoothly when loading completes
//             webView.setWebViewClient(new android.webkit.WebViewClient() {
//                 @Override
//                 public void onPageFinished(WebView view, String url) {
//                     super.onPageFinished(view, url);
//                     swipeRefreshLayout.setRefreshing(false);
//                 }
//             });
//         }
//     }
// }


// // package com.mycompany.app;

// // import com.getcapacitor.BridgeActivity;

// // public class MainActivity extends BridgeActivity {}









package com.mycompany.app;

import android.os.Bundle;
import android.view.ViewGroup;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {
    private SwipeRefreshLayout swipeRefreshLayout;
    private WebView webView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Safely grab Capacitor's running WebView instance
        webView = this.bridge.getWebView();

        if (webView != null) {
            // 2. Enable JavaScript and DOM Storage for better navigation support
            WebSettings webSettings = webView.getSettings();
            webSettings.setJavaScriptEnabled(true);
            webSettings.setDomStorageEnabled(true);
            webSettings.setLoadWithOverviewMode(true);
            webSettings.setUseWideViewPort(true);

            // 3. Programmatically generate a SwipeRefreshLayout container at runtime
            swipeRefreshLayout = new SwipeRefreshLayout(this);
            swipeRefreshLayout.setLayoutParams(new ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT
            ));

            // 4. Detach the WebView from its default structural location and nest it inside our refresher
            ViewGroup parentView = (ViewGroup) webView.getParent();
            if (parentView != null) {
                int index = parentView.indexOfChild(webView);
                parentView.removeView(webView);
                swipeRefreshLayout.addView(webView);
                parentView.addView(swipeRefreshLayout, index);
            }

            // 5. Configure the pull-down action to reload your Cloudflare site
            swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public void onRefresh() {
                    webView.reload();
                }
            });

            // 6. Turn off the spinner wheel animation smoothly when loading completes
            webView.setWebViewClient(new android.webkit.WebViewClient() {
                @Override
                public void onPageFinished(WebView view, String url) {
                    super.onPageFinished(view, url);
                    swipeRefreshLayout.setRefreshing(false);
                }
            });
        }
    }

    // 7. Handle Back Button to navigate web history instead of exiting app
    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
