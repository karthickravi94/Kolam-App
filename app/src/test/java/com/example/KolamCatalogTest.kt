package com.example

import com.example.data.KolamCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class KolamCatalogTest {

    @Test
    fun `catalog contains at least 100 unique bilingual kolam designs`() {
        val designs = KolamCatalog.designs
        assertTrue("Expected >= 100 designs, got ${designs.size}", designs.size >= 100)
        assertEquals("All design IDs must be unique", designs.size, designs.map { it.id }.toSet().size)
        assertEquals("All English names must be unique", designs.size, designs.map { it.name.en }.toSet().size)
        assertEquals("All Tamil names must be unique", designs.size, designs.map { it.name.ta }.toSet().size)

        designs.forEach { d ->
            assertTrue("Expected 5 steps for ${d.id}", d.steps.size == 5)
            assertTrue("Expected non-blank Tamil name for ${d.id}", d.name.ta.isNotBlank())
            assertTrue("Expected non-blank English name for ${d.id}", d.name.en.isNotBlank())
        }
    }
}
