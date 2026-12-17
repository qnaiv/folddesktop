package androidx.compose.ui.platform;

import android.content.Context;
import android.widget.FrameLayout;
import kotlin.jvm.functions.Function2;

public class ComposeView extends FrameLayout {
    public ComposeView(Context context) {
        super(context);
    }

    public void setContent(Function2 content) {
    }
}
