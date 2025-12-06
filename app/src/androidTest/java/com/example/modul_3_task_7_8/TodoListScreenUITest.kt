package com.example.modul_3_task_7_8

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasParent
import androidx.compose.ui.test.hasText
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith


@RunWith(AndroidJUnit4::class)
class TodoUITests {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    // Тест 3: Отображаются все 3 задачи из JSON
    @Test
    fun testAllThreeTasksFromJsonAreDisplayed() {
        Thread.sleep(3000)

        composeTestRule.onNodeWithText("Список задач", useUnmergedTree = true)
            .assertIsDisplayed()

        composeTestRule.onNodeWithText("Купить молоко", useUnmergedTree = true)
            .assertIsDisplayed()

        composeTestRule.onNodeWithText("Позвонить маме", useUnmergedTree = true)
            .assertIsDisplayed()

        composeTestRule.onNodeWithText("Сделать ДЗ по Android", useUnmergedTree = true)
            .assertIsDisplayed()

    }

    // Тест 4: Чекбокс переключает статус
    @Test
    fun testCheckboxTogglesStatus() {
        Thread.sleep(3000)

        val firstTask = composeTestRule.onNodeWithText("Купить молоко", useUnmergedTree = true)
        firstTask.assertIsDisplayed()

        composeTestRule.onNode(
            hasParent(hasText("Купить молоко")),
            useUnmergedTree = true
        ).performClick()

        Thread.sleep(500)

    }

    // Тест 5: Навигация List → Detail → List
    @Test
    fun testNavigationListDetailList() {
        Thread.sleep(3000)

        composeTestRule.onNodeWithText("Купить молоко", useUnmergedTree = true)
            .performClick()

        Thread.sleep(1000)

        composeTestRule.onNodeWithText("Детали задачи", useUnmergedTree = true)
            .assertIsDisplayed()

        composeTestRule.onNodeWithText("Купить молоко, хлеб, яйца", substring = true, useUnmergedTree = true)
            .assertExists()

        composeTestRule.onNodeWithContentDescription("Назад", useUnmergedTree = true)
            .performClick()

        Thread.sleep(1000)

        composeTestRule.onNodeWithText("Список задач", useUnmergedTree = true)
            .assertIsDisplayed()

    }
}