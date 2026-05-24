package coen352.ch4.dictionary;

public class DictionaryManualTest {

    public static void main(String[] args) {

        DictionaryJUnitTest.setUp();

        DictionaryJUnitTest t =
            new DictionaryJUnitTest();

        t.testClear();
        t.testFind();
        t.testInsert();
        t.testRemove();
        t.testRemoveAny();
        t.testSize();

        System.out.println(
            "All manual tests executed."
        );
    }
}