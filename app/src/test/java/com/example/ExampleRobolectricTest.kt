package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("GameVault", appName)
  }

  @Test
  fun `catalog has 12 steam accounts and at least 10 ad slots`() {
    assertEquals(12, com.example.data.VaultCatalog.steamAccounts.size)
    assertEquals(48, com.example.data.REQUIRED_WATCH_COUNT)
    assertEquals(12, com.example.data.VaultCatalog.adSlots.size)
  }
}
