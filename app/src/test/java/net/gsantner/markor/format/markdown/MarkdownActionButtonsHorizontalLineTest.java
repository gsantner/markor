/*#######################################################
 *
 *   License of this file: Apache 2.0
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 #########################################################*/
package net.gsantner.markor.format.markdown;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.Test;

public class MarkdownActionButtonsHorizontalLineTest {

    @Test
    public void insertsWithoutLeadingNewlineIntoEmptyDocument() {
        assertThat(MarkdownActionButtons.getHorizontalLineInsertion("", 0))
                .isEqualTo("----\n");
    }

    @Test
    public void insertsWithoutExtraNewlineAtLineStart() {
        final String text = "first\nsecond";
        final int lineStart = "first\n".length();

        assertThat(MarkdownActionButtons.getHorizontalLineInsertion(text, lineStart))
                .isEqualTo("----\n");
    }

    @Test
    public void addsLeadingNewlineAtEndOfExistingLine() {
        final String text = "### sample text";
        final int cursor = text.length();
        final String insertion = MarkdownActionButtons.getHorizontalLineInsertion(text, cursor);
        final String result = text.substring(0, cursor) + insertion + text.substring(cursor);

        assertThat(insertion).isEqualTo("\n----\n");
        assertThat(result).isEqualTo("### sample text\n----\n");
    }

    @Test
    public void addsLeadingNewlineWhenCursorIsInsideExistingLine() {
        final String text = "sample text";
        final int cursor = "sample".length();
        final String insertion = MarkdownActionButtons.getHorizontalLineInsertion(text, cursor);
        final String result = text.substring(0, cursor) + insertion + text.substring(cursor);

        assertThat(result).isEqualTo("sample\n----\n text");
    }
}
