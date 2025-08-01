/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.content.Intent
 *  android.graphics.Bitmap
 *  android.os.Bundle
 *  android.view.LayoutInflater
 *  android.view.View
 *  android.view.ViewGroup
 *  android.webkit.WebView
 *  androidx.fragment.app.FragmentActivity
 *  com.mbridge.msdk.foundation.fragment.BaseFragment
 *  java.lang.Object
 *  java.lang.String
 */
package com.mbridge.msdk.foundation.webview;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.foundation.fragment.BaseFragment;
import com.mbridge.msdk.foundation.tools.ae;
import com.mbridge.msdk.foundation.webview.BrowserView;

public class WebViewFragment
extends BaseFragment {
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        BrowserView browserView = new BrowserView((Context)this.getActivity());
        browserView.loadUrl(this.getActivity().getIntent().getExtras().getString("msg"));
        browserView.setListener(new BrowserView.a(){

            @Override
            public final void a() {
                WebViewFragment.this.getActivity().finish();
            }

            @Override
            public final void a(WebView webView, int n2, String string2, String string3) {
            }

            @Override
            public final void a(WebView webView, String string2) {
            }

            @Override
            public final void a(WebView webView, String string2, Bitmap bitmap) {
                if (ae.a.a(string2) && ae.a.a(WebViewFragment.this.getActivity().getApplicationContext(), string2, null)) {
                    WebViewFragment.this.getActivity().finish();
                }
            }

            @Override
            public final boolean b(WebView webView, String string2) {
                return false;
            }

            @Override
            public final void c(WebView webView, String string2) {
            }
        });
        return browserView;
    }

}

