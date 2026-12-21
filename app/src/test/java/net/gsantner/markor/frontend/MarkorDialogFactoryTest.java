package net.gsantner.markor.frontend;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.Test;

public class MarkorDialogFactoryTest {

    @Test
    public void parseTableColumnCount_validValues() {
        assertThat(MarkorDialogFactory.parseTableColumnCount("1")).isEqualTo(1);
        assertThat(MarkorDialogFactory.parseTableColumnCount("3")).isEqualTo(3);
        assertThat(MarkorDialogFactory.parseTableColumnCount("100")).isEqualTo(100);
    }

    @Test
    public void parseTableColumnCount_invalidValues() {
        assertThat(MarkorDialogFactory.parseTableColumnCount(null)).isEqualTo(-1);
        assertThat(MarkorDialogFactory.parseTableColumnCount("")).isEqualTo(-1);
        assertThat(MarkorDialogFactory.parseTableColumnCount("0")).isEqualTo(-1);
        assertThat(MarkorDialogFactory.parseTableColumnCount("101")).isEqualTo(-1);
        assertThat(MarkorDialogFactory.parseTableColumnCount("2147483647")).isEqualTo(-1);
    }

    @Test
    public void parseTableColumnCount_numberTooLargeForInt() {
        // Larger than Integer.MAX_VALUE, see issue #2999
        assertThat(MarkorDialogFactory.parseTableColumnCount("99999999999")).isEqualTo(-1);
    }
}
