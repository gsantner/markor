package net.gsantner.markor.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.Test;

import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;

import other.de.stanetz.jpencconverter.JavaPasswordbasedCryption;

public class DocumentEncryptionTests {

    @Test
    public void encryptedContentIsRecognizedWithoutPassword() {
        for (final JavaPasswordbasedCryption.Version version : JavaPasswordbasedCryption.Version.values()) {
            final byte[] encrypted = new JavaPasswordbasedCryption(version, new SecureRandom()).encrypt("text", "password".toCharArray());
            assertThat(Document.isEncryptedContent(new String(encrypted, StandardCharsets.UTF_8))).isTrue();
        }
    }

    @Test
    public void plainTextIsNotEncryptedContent() {
        assertThat(Document.isEncryptedContent("")).isFalse();
        assertThat(Document.isEncryptedContent("V0")).isFalse();
        assertThat(Document.isEncryptedContent("# Title\nV001")).isFalse();
    }
}
