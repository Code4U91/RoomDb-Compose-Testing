package com.example.roomdbtesting

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.TestCoroutineScheduler
import kotlinx.coroutines.test.TestDispatcher
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.rules.TestWatcher
import org.junit.runner.Description

// used to override the main thread
@ExperimentalCoroutinesApi
class MainCoroutineRule (
    private val dispatcher: TestDispatcher = StandardTestDispatcher(),
    val scheduler: TestCoroutineScheduler = dispatcher.scheduler
) : TestWatcher() {

    val scope = TestScope(dispatcher)

    // Doesn't have to set the coroutine rules to override main dispatcher thread if using runTest {}

    override fun starting(description: Description?) {
        super.starting(description)
        Dispatchers.setMain(dispatcher)
    }

    override fun finished(description: Description?) {
        super.finished(description)
        Dispatchers.resetMain()
    }
}