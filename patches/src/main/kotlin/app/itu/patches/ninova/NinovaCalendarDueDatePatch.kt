package app.itu.patches.ninova

import app.itu.patches.shared.Constants.COMPATIBILITY_ITU_MOBIL
import app.itu.patches.shared.HbcBundleHelper
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.rawResourcePatch

@Suppress("unused")
val ninovaCalendarDueDatePatch = rawResourcePatch(
    name = "Ninova Calendar Due Date Only",
    description = "When adding a Ninova assignment to the calendar, adds only the due date instead of the full start-to-end date range.",
    default = true
) {
    compatibleWith(COMPATIBILITY_ITU_MOBIL)

    execute {
        val bundleFile = get("assets/index.android.bundle")
        if (!bundleFile.exists()) {
            throw PatchException("assets/index.android.bundle not found in APK")
        }

        // Function #18883 (@ 0x004535ee) adds Ninova assignments via AddCalendarEvent({ title, startDate, endDate, notes }).
        // At +0x338: GetById r14, r10, cache=13, 32013 ('OdevTeslimBaslangic') -> 45 0e 0a 0d 0d 7d
        // At +0x36a: GetById r11, r10, cache=15, 32016 ('OdevTeslimBitis')     -> 45 0b 0a 0f 10 7d
        // Changing 32013 -> 32016 makes startDate equal to endDate (due date only).
        val funcOff = 0x004535EE
        val expectedStart = byteArrayOf(0x45, 0x0E, 0x0A, 0x0D, 0x0D, 0x7D)
        val expectedEnd = byteArrayOf(0x45, 0x0B, 0x0A, 0x0F, 0x10, 0x7D)

        HbcBundleHelper.patchBundleInPlace(bundleFile) { bytes ->
            for (i in expectedStart.indices) {
                if (bytes[funcOff + 0x338 + i] != expectedStart[i]) {
                    throw PatchException("Unexpected startDate bytecode at 0x${(funcOff + 0x338 + i).toString(16)}")
                }
            }
            for (i in expectedEnd.indices) {
                if (bytes[funcOff + 0x36A + i] != expectedEnd[i]) {
                    throw PatchException("Unexpected endDate bytecode at 0x${(funcOff + 0x36A + i).toString(16)}")
                }
            }

            bytes[funcOff + 0x338 + 4] = 0x10
            bytes[funcOff + 0x338 + 5] = 0x7D
        }
    }
}
