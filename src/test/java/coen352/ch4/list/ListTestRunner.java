package coen352.ch4.list;

import org.junit.platform.launcher.Launcher;
import org.junit.platform.launcher.LauncherDiscoveryRequest;

import org.junit.platform.launcher.core
    .LauncherDiscoveryRequestBuilder;

import org.junit.platform.launcher.core
    .LauncherFactory;

import org.junit.platform.engine.discovery
    .DiscoverySelectors;

import org.junit.platform.launcher.listeners
    .SummaryGeneratingListener;

public class ListTestRunner {

    public static void main(
        String[] args
    ) {

        runManualTest();

        // runJUnit5();
    }

    public static void runManualTest() {

        ListJUnitTest<Integer> t =
            new ListJUnitTest<>();

        ListJUnitTest.setUp();

        t.testAppend();
        t.testFind();
        t.testListOfObjects();
        t.testNext();
        t.testRemove();
        t.testMore();
        t.testFreeList();

        System.out.println(
            "Manual tests completed."
        );
    }

    public static void runJUnit5() {

        LauncherDiscoveryRequest request =

            LauncherDiscoveryRequestBuilder
                .request()

                .selectors(
                    DiscoverySelectors
                        .selectClass(
                            ListJUnitTest.class
                        )
                )

                .build();

        SummaryGeneratingListener listener =
            new SummaryGeneratingListener();

        Launcher launcher =
            LauncherFactory.create();

        launcher.registerTestExecutionListeners(
            listener
        );

        launcher.execute(request);

        var summary =
            listener.getSummary();

        System.out.printf(
            "Tests found: %d, Failed: %d%n",

            summary.getTestsFoundCount(),

            summary.getTestsFailedCount()
        );

        summary.getFailures()
               .forEach(failure ->
                    System.out.println(
                        failure.toString()
                    )
               );
    }
}