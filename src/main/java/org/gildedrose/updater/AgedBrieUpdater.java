package org.gildedrose.updater;

import org.gildedrose.Item;

public class AgedBrieUpdater implements  ItemUpdater {
    @Override
    public void update(Item item) {
        item.quality++;
        item.sellIn--;
        if (item.sellIn < 0) {
            item.quality++;
        }
    }
}
