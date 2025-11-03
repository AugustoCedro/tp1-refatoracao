package org.gildedrose.updater;

import org.gildedrose.Item;

public class BackstagePassUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        item.quality++;

        if (item.sellIn <= 10 && item.sellIn > 5) {
            item.quality++;
        } else if (item.sellIn <= 5 && item.sellIn >= 0) {
            item.quality += 2;
        } else if (item.sellIn < 0) {
            item.quality = 0;
        }

        item.sellIn--;
    }
}
