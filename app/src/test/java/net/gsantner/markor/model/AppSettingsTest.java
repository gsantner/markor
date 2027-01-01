/*#######################################################
 *
 *   Maintained 2026 by Gregor Santner <gsantner AT mailbox DOT org>
 *   License of this file: Apache 2.0
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
#########################################################*/
package net.gsantner.markor.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.Test;

public class AppSettingsTest {

    @Test
    public void documentSettingsKeyOfFile() {
        final String path = "/storage/emulated/0/Documents/markor/trip.txt";

        assertThat(AppSettings.isDocumentSettingsKey("PREF_PREFIX_FILE_FORMAT" + path, path)).isTrue();
        assertThat(AppSettings.isDocumentSettingsKey("PREF_PREFIX_PREVIEW_STATE" + path, path)).isTrue();

        assertThat(AppSettings.isDocumentSettingsKey("PREF_PREFIX_FILE_FORMAT" + path + ".bak", path)).isFalse();
        assertThat(AppSettings.isDocumentSettingsKey("PREF_PREFIX_FILE_FORMAT/storage/emulated/0/trip.txt", path)).isFalse();
        assertThat(AppSettings.isDocumentSettingsKey("PREF_PREFIX_FOLDER_SORT_ORDER", path)).isFalse();
        assertThat(AppSettings.isDocumentSettingsKey("pref_key__notebook_directory", path)).isFalse();
        assertThat(AppSettings.isDocumentSettingsKey(path, path)).isFalse();
    }

    @Test
    public void documentSettingsKeyOfFolderIncludesContent() {
        final String path = "/storage/emulated/0/Documents/markor/archive";

        assertThat(AppSettings.isDocumentSettingsKey("PREF_PREFIX_FOLDER_SORT_ORDER" + path, path)).isTrue();
        assertThat(AppSettings.isDocumentSettingsKey("PREF_PREFIX_FILE_FORMAT" + path + "/2026/trip.txt", path)).isTrue();

        assertThat(AppSettings.isDocumentSettingsKey("PREF_PREFIX_FILE_FORMAT" + path + "2/trip.txt", path)).isFalse();
    }
}
