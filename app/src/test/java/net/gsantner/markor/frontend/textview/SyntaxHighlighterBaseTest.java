package net.gsantner.markor.frontend.textview;

import static org.assertj.core.api.Assertions.assertThat;

import android.text.Spannable;

import net.gsantner.markor.frontend.textview.SyntaxHighlighterBase.SpanGroup;

import org.junit.Before;
import org.junit.Test;

import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SyntaxHighlighterBaseTest {

    private static final int TEXT_LENGTH = 500000;

    private final List<Object> appliedSpans = new ArrayList<>();
    private SyntaxHighlighterBase highlighter;

    @Before
    public void before() {
        final Spannable spannable = (Spannable) Proxy.newProxyInstance(getClass().getClassLoader(), new Class<?>[]{Spannable.class}, (proxy, method, args) -> {
            switch (method.getName()) {
                case "length":
                    return TEXT_LENGTH;
                case "setSpan":
                    appliedSpans.add(args[0]);
                    return null;
                default:
                    throw new UnsupportedOperationException(method.getName());
            }
        });
        highlighter = new SyntaxHighlighterBase(null) {
            @Override
            protected void generateSpans() {
            }
        }.setSpannable(spannable);
    }

    @Test
    public void clearAdditionalRemovesOnlyTheGivenSpans() {
        final SpanGroup first = SyntaxHighlighterBase.createBackgroundHighlight(0, 4, 1);
        final SpanGroup second = SyntaxHighlighterBase.createBackgroundHighlight(0, 4, 1);
        final SpanGroup third = SyntaxHighlighterBase.createBackgroundHighlight(6, 9, 1);
        highlighter.addAdditional(first).addAdditional(second).addAdditional(third);

        highlighter.clearAdditional(Collections.singletonList(second)).applyDynamic();

        assertThat(appliedSpans).hasSize(2);
        assertThat(appliedSpans.get(0)).isSameAs(first.span);
        assertThat(appliedSpans.get(1)).isSameAs(third.span);
    }

    // Searching for a regex like "a|" matches at every position of the document
    @Test(timeout = 5000)
    public void clearAdditionalIsFastForManySpans() {
        final List<SpanGroup> matches = new ArrayList<>();
        for (int i = 0; i < TEXT_LENGTH; i++) {
            matches.add(SyntaxHighlighterBase.createBackgroundHighlight(i, i, 1));
        }
        highlighter.addAdditional(matches);

        highlighter.clearAdditional(matches);

        assertThat(highlighter.hasSpans()).isFalse();
    }
}
