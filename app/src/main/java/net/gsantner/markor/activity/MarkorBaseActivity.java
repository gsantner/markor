package net.gsantner.markor.activity;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.WindowManager;

import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;

import net.gsantner.markor.R;
import net.gsantner.markor.model.AppSettings;
import net.gsantner.markor.util.MarkorContextUtils;
import net.gsantner.opoc.frontend.base.GsActivityBase;
import net.gsantner.opoc.frontend.base.GsFragmentBase;

public abstract class MarkorBaseActivity extends GsActivityBase<AppSettings, MarkorContextUtils> {

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        _appSettings.applyAppTheme();
        if (!_cu.shouldColorOnTopBeLight(_appSettings.getConfiguredBarBackgroundColor())) {
            getTheme().applyStyle(R.style.LightBarOverlay, true);
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setEnterTransition(null);
            getWindow().setExitTransition(null);
        }
        _cu.setAppLanguage(this, _appSettings.getLanguage());
        applyStatusBarVisibility();
    }

    @Override
    protected void onResume() {
        super.onResume();
        applyStatusBarVisibility();
        applyActivityBarBackgroundColors();
    }

    protected boolean onReceiveKeyPress(GsFragmentBase fragment, int keyCode, KeyEvent event) {
        return fragment.onReceiveKeyPress(keyCode, event);
    }

    @Override
    public Integer getNewNavigationBarColor() {
        return Color.BLACK;
    }

    @Override
    public Integer getNewActivityBackgroundColor() {
        return _appSettings.getUiBackgroundColor();
    }

    protected void applyStatusBarVisibility() {
        final int fullscreen = WindowManager.LayoutParams.FLAG_FULLSCREEN;
        getWindow().setFlags(_appSettings.isHideSystemStatusbar() ? fullscreen : 0, fullscreen);
    }

    public void applyActivityBarBackgroundColors() {
        final int backgroundColor = _appSettings.getConfiguredBarBackgroundColor();

        final Toolbar toolbar = findViewById(R.id.toolbar);
        if (toolbar != null) {
            toolbar.setBackgroundColor(backgroundColor);
            final boolean lightText = _cu.shouldColorOnTopBeLight(backgroundColor);
            final int foreground = _cu.rcolor(this, lightText ? R.color.dark__primary_text : R.color.light__primary_text);
            toolbar.setTitleTextColor(foreground);
            toolbar.setSubtitleTextColor(_cu.rcolor(this, lightText ? R.color.dark__secondary_text : R.color.light__secondary_text));
            if (toolbar.getNavigationIcon() != null) {
                toolbar.setNavigationIcon(_cu.tintDrawable(toolbar.getNavigationIcon(), foreground));
            }
            if (toolbar.getOverflowIcon() != null) {
                toolbar.setOverflowIcon(_cu.tintDrawable(toolbar.getOverflowIcon(), foreground));
            }
        }

        _cu.setStatusbarColor(this, backgroundColor);
    }

    @Override
    protected AppSettings createAppSettingsInstance() {
        return new AppSettings(this);
    }

    @Override
    protected MarkorContextUtils createContextUtilsInstance() {
        return new MarkorContextUtils(this);
    }

    @Override
    public Boolean isFlagSecure() {
        return _appSettings.isDisallowScreenshots();
    }
}
