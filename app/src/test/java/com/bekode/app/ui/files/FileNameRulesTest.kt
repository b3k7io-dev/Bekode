package com.bekode.app.ui.files

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class FileNameRulesTest {

    @Test
    fun selectionEndSelectsStemOnlyForFilesWithExtension() {
        assertEquals("MainActivity".length, FileNameRules.selectionEndForRename("MainActivity.kt", isDirectory = false))
        assertEquals("archive.tar".length, FileNameRules.selectionEndForRename("archive.tar.gz", isDirectory = false))
        assertEquals(".env".length, FileNameRules.selectionEndForRename(".env.local", isDirectory = false))
        assertEquals(".env".length, FileNameRules.selectionEndForRename(".env", isDirectory = false))
        assertEquals("README".length, FileNameRules.selectionEndForRename("README", isDirectory = false))
        assertEquals("v1.0.folder".length, FileNameRules.selectionEndForRename("v1.0.folder", isDirectory = true))
    }

    @Test
    fun validateRejectsEmptyReservedIllegalAndDuplicates() {
        val taken = setOf("existing.kt", "docs")

        assertEquals(FileNameRules.Error.EMPTY, FileNameRules.validate("", taken).error)
        assertEquals(FileNameRules.Error.EMPTY, FileNameRules.validate("   \t  ", taken).error)
        assertEquals(FileNameRules.Error.RESERVED, FileNameRules.validate(".", taken).error)
        assertEquals(FileNameRules.Error.RESERVED, FileNameRules.validate("..", taken).error)
        assertEquals(FileNameRules.Error.INVALID_CHARS, FileNameRules.validate("a/b.kt", taken).error)
        assertEquals(FileNameRules.Error.INVALID_CHARS, FileNameRules.validate("a\\b.kt", taken).error)
        assertEquals(FileNameRules.Error.INVALID_CHARS, FileNameRules.validate("bad\u0000.kt", taken).error)
        assertEquals(FileNameRules.Error.DUPLICATE, FileNameRules.validate("existing.kt", taken).error)

        val trimmed = FileNameRules.validate("  valid.kt  ", taken)
        assertTrue(trimmed.isValid)
        assertEquals("valid.kt", trimmed.trimmed)

        val caseChange = FileNameRules.validate("EXISTING.KT", taken, currentName = "existing.kt")
        assertTrue(caseChange.isValid)
        assertFalse(caseChange.extensionChanged)
    }

    @Test
    fun validateDetectsExtensionChangeForFilesOnly() {
        val changed = FileNameRules.validate("Main.txt", emptySet(), currentName = "Main.kt", isDirectory = false)
        assertTrue(changed.isValid)
        assertTrue(changed.extensionChanged)
        assertEquals("kt", changed.oldExtension)
        assertEquals("txt", changed.newExtension)

        val dirRenamed = FileNameRules.validate("v2.0", emptySet(), currentName = "v1.0", isDirectory = true)
        assertTrue(dirRenamed.isValid)
        assertFalse(dirRenamed.extensionChanged)

        val dotfile = FileNameRules.validate(".gitignore", emptySet(), currentName = ".env", isDirectory = false)
        assertTrue(dotfile.isValid)
        assertFalse(dotfile.extensionChanged)
    }
}
