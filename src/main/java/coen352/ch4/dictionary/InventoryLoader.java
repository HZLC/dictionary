package coen352.ch4.dictionary;

import java.util.ArrayList;
import java.util.List;

public class InventoryLoader {

    public static LDictionary<String, InventoryRecord> loadTop10() {

        LDictionary<String, InventoryRecord> dict = new LDictionary<>();

        List<Object[]> rows = new ArrayList<>();
        rows.add(new Object[]{"IN0001","Item 1","Desc 1",51.0,25L,1275.0,29,13,50,""});
        rows.add(new Object[]{"IN0002","Item 2","Desc 2",93.0,132L,12276.0,231,4,50,""});
        rows.add(new Object[]{"IN0003","Item 3","Desc 3",57.0,151L,8607.0,114,11,150,""});
        rows.add(new Object[]{"IN0004","Item 4","Desc 4",19.0,186L,3534.0,158,6,50,""});
        rows.add(new Object[]{"IN0005","Item 5","Desc 5",75.0,62L,4650.0,39,12,50,""});
        rows.add(new Object[]{"IN0006","Item 6","Desc 6",11.0,5L,55.0,9,13,150,""});
        rows.add(new Object[]{"IN0007","Item 7","Desc 7",56.0,58L,3248.0,109,7,100,"yes"});
        rows.add(new Object[]{"IN0008","Item 8","Desc 8",38.0,101L,3838.0,162,3,100,""});
        rows.add(new Object[]{"IN0009","Item 9","Desc 9",59.0,122L,7198.0,82,3,150,""});
        rows.add(new Object[]{"IN0010","Item 10","Desc 10",50.0,175L,8750.0,283,8,150,""});

        for (Object[] r : rows) {
            InventoryRecord rec = new InventoryRecord(
                    (String)r[0], (String)r[1], (String)r[2],
                    (double)r[3], (long)r[4], (double)r[5],
                    (int)r[6], (int)r[7], (int)r[8], (String)r[9]
            );
            dict.insert(rec.getSku(), rec);
        }

        return dict;
    }
}