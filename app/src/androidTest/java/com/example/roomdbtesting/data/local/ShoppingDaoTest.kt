package com.example.roomdbtesting.data.local


import androidx.test.filters.SmallTest
import com.google.common.truth.Truth.assertThat
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import javax.inject.Inject
import javax.inject.Named


@SmallTest
@HiltAndroidTest
class ShoppingDaoTest {

    @get:Rule
    var hiltRule = HiltAndroidRule(this)

    @Inject
    @Named("test_db")
     lateinit var database: ShoppingDatabase
     lateinit var shoppingDao: ShoppingDao

    @Before
    fun setUp() {

       hiltRule.inject()

        shoppingDao = database.getShoppingDao()
    }

    @After
    fun tearDown() {

        database.close()
    }


    @Test
    fun insertShoppingItem() = runTest{

        val shoppingItem = ShoppingItem(1, 1, 20f, "apple", "")
        shoppingDao.insertShoppingItem(shoppingItem)

        val allShoppingItems = shoppingDao.observeShoppingItem().first()

        assertThat(allShoppingItems).contains(shoppingItem)
    }


    @Test
    fun deleteShoppingItem() = runTest {

        val shoppingItem = ShoppingItem(1, 1, 20f, "apple", "")

        shoppingDao.insertShoppingItem(shoppingItem)
        shoppingDao.deleteShoppingItem(shoppingItem)

        val allShoppingItems = shoppingDao.observeShoppingItem().first()

        assertThat(allShoppingItems).doesNotContain(shoppingItem)
    }

    @Test
    fun getTotalAmount() = runTest {

        val shoppingItem1 = ShoppingItem(1, 10, 10f, "apple", "")
        val shoppingItem2 = ShoppingItem(2, 1, 200f, "mango", "")
        val shoppingItem3 = ShoppingItem(3, 0, 2000f, "banana", "")

        shoppingDao.insertShoppingItem(shoppingItem1)
        shoppingDao.insertShoppingItem(shoppingItem2)
        shoppingDao.insertShoppingItem(shoppingItem3)

        val totalPrice = shoppingDao.getTotalAmount().first()

        assertThat(totalPrice).isEqualTo(10 * 10 + 1 * 200f)


    }
}