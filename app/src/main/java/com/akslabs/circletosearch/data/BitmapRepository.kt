/*
 *
 *  * Copyright (C) 2025 AKS-Labs (original author)
 *  *
 *  * This program is free software: you can redistribute it and/or modify
 *  * it under the terms of the GNU General Public License as published by
 *  * the Free Software Foundation, either version 3 of the License, or
 *  * (at your option) any later version.
 *  *
 *  * This program is distributed in the hope that it will be useful,
 *  * but WITHOUT ANY WARRANTY; without even the implied warranty of
 *  * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 *  * GNU General Public License for more details.
 *  *
 *  * You should have received a copy of the GNU General Public License
 *  * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 *
 */

package com.akslabs.circletosearch.data

import android.graphics.Bitmap

object BitmapRepository {
    private var screenshot: Bitmap? = null

    // DIAG: capture generation, incremented on every non-null setScreenshot.
    // Lets log lines from the service, the activity and the composable be
    // matched to the same capture.
    var generation: Int = 0
        private set

    fun setScreenshot(bitmap: Bitmap?) {
        if (bitmap != null) generation++
        screenshot = bitmap
        android.util.Log.e(
            "CTSDiag",
            "repo.set gen=$generation size=${bitmap?.width}x${bitmap?.height} " +
                "recycled=${bitmap?.isRecycled} thread=${Thread.currentThread().name}"
        )
    }

    fun getScreenshot(): Bitmap? {
        val bmp = screenshot
        android.util.Log.e(
            "CTSDiag",
            "repo.get gen=$generation size=${bmp?.width}x${bmp?.height} " +
                "recycled=${bmp?.isRecycled} thread=${Thread.currentThread().name}"
        )
        return bmp
    }

    fun clear() {
        android.util.Log.e("CTSDiag", "repo.clear gen=$generation thread=${Thread.currentThread().name}")
        screenshot = null
    }
}
