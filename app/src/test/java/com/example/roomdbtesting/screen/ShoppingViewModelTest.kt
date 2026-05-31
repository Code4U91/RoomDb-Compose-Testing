package com.example.roomdbtesting.screen

import com.example.roomdbtesting.other.MAX_NAME_LENGTH
import com.example.roomdbtesting.other.MAX_PRICE_LENGTH
import com.example.roomdbtesting.other.Status
import com.example.roomdbtesting.repositories.FakeShoppingRepository
import com.google.common.truth.Truth.assertThat
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test


//@OptIn(ExperimentalCoroutinesApi::class)
class ShoppingViewModelTest {

// Doesn't have to set the coroutine rules to override main dispatcher thread if using runTest {}
//    @get:Rule
//    var mainCoroutineRule = MainCoroutineRule()


    private lateinit var viewModel: ShoppingViewModel

    @Before
    fun setup(){

        viewModel = ShoppingViewModel(FakeShoppingRepository())
    }

    @Test
    fun `insert shopping item with empty field, returns error`() = runTest {

        viewModel.insertShoppingItem("name", "", "3.0")

        val value = viewModel.insertShoppingItemsStatus.first()

        assertThat(value?.getContentIfNotHandled()?.status).isEqualTo(Status.ERROR)
    }

    @Test
    fun `insert shopping item with too long, returns error`() = runTest {

        val string = buildString {
            for(i in 1..MAX_NAME_LENGTH +1){
                append(1)
            }
        }
        viewModel.insertShoppingItem(string, "5", "3.0")

        val value = viewModel.insertShoppingItemsStatus.first()

        assertThat(value?.getContentIfNotHandled()?.status).isEqualTo(Status.ERROR)
    }

    @Test
    fun `insert shopping item with too price, returns error`() = runTest {

        val string = buildString {
            for(i in 1..MAX_PRICE_LENGTH +1){
                append(1)
            }
        }
        viewModel.insertShoppingItem("name", "5", string)

        val value = viewModel.insertShoppingItemsStatus.first()

        assertThat(value?.getContentIfNotHandled()?.status).isEqualTo(Status.ERROR)
    }

    @Test
    fun `insert shopping item with too high amount, returns error`() = runTest {


        viewModel.insertShoppingItem("name", "999999999999999999999999", "3.0")

        val value = viewModel.insertShoppingItemsStatus.first()

        assertThat(value?.getContentIfNotHandled()?.status).isEqualTo(Status.ERROR)
    }

    @Test
    fun `insert shopping item with valid input, returns success`() = runTest {


        viewModel.insertShoppingItem("name", "5", "3.0")

        val value = viewModel.insertShoppingItemsStatus.first()

        assertThat(value?.getContentIfNotHandled()?.status).isEqualTo(Status.SUCCESS)
    }

    @Test
    fun `valid set image url, returns true`() = runTest{
        val url = "xyz"

        viewModel.setCurImageUrl(url)

        val result = viewModel.currentImageUrl.first()

        assertThat(result).isEqualTo(url)
    }

    @Test
    fun `clear image url returns true`() = runTest {

        val url = "xyz"

        viewModel.setCurImageUrl(url)

        viewModel.insertShoppingItem(
            "name",
            "1",
            "20"
        )

        val result = viewModel.currentImageUrl.first()
        assertThat(result).isEmpty()
    }

}