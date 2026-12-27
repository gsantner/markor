/*#######################################################
 *
 * SPDX-FileCopyrightText: 2026 Harshad Vedartham
 * SPDX-License-Identifier: Apache-2.0
 *
#########################################################*/
package net.gsantner.markor.model;

import static org.assertj.core.api.Assertions.assertThat;

import net.gsantner.markor.format.FormatRegistry;

import org.junit.Test;

import java.io.File;

public class DocumentConstructionTests {

    @Test
    public void knownFormatConstructorSetsFormatForAmbiguousFilename() {
        final Document document = new Document(new File("archive.txt"), FormatRegistry.FORMAT_TODOTXT);

        assertThat(document.getFormat()).isEqualTo(FormatRegistry.FORMAT_TODOTXT);
    }

    @Test
    public void pdfIsRecognizedAsSupportedBinaryNotExternal() {
        final File pdf = new File("document.pdf");
        assertThat(FormatRegistry.isFileSupported(pdf)).isTrue();
        assertThat(FormatRegistry.isExternalFile(pdf)).isFalse();
        assertThat(FormatRegistry.CONVERTER_EMBEDBINARY.isFileOutOfThisFormat(pdf)).isTrue();
    }
}
