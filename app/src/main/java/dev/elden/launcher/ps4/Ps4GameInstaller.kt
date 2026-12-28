package dev.elden.launcher.ps4

import java.io.File
import java.io.RandomAccessFile

/**
 * PS4 game ingestion pipeline.
 *
 * Flow: pick .pkg -> [PkgParser.verify] -> extract plaintext param.sfo for
 * naming/icons -> hand the PFS image extents + entry table to the Daedalus
 * runtime mount layer.
 */
class Ps4GameInstaller(
    private val pkgParserFactory: (File) -> PkgParser,
) {

    data class InstallStep(val label: String, val done: Boolean)

    /** Verify a .pkg file end-to-end without decrypting (plaintext metadata only). */
    fun verifyPkg(file: File): PkgParser.VerifyReport {
        RandomAccessFile(file, "r").use { raf ->
            val parser = pkgParserFactory(file)
            // Bind the parser to this file handle via the factory contract.
            val header = parser.parseHeader()
            val entries = parser.parseEntries(header)
            return parser.verify(header, entries)
        }
    }

    /** Build the human-readable summary shown on the game detail page. */
    fun summarize(report: PkgParser.VerifyReport): String {
        val h = report.header
        return buildString {
            appendLine("Title: ${h.titleId}")
            appendLine("Content: ${h.contentId}")
            appendLine("Version flags: patch=${h.isGamePatch} remaster=${h.isRemaster}")
            appendLine("PFS image: ${h.pfsImageSize} bytes @ 0x${h.pfsImageOffset.toString(16)}")
            if (report.issues.isNotEmpty()) {
                appendLine("Warnings:")
                report.issues.forEach { appendLine(" - $it") }
            }
        }
    }
}
