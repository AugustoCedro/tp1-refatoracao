package org.gildedrose.updater;

import org.gildedrose.Item;

public class ConjuredItemUpdater implements ItemUpdater {
    @Override
    public void update(Item item) {
        item.quality -= 2;
        item.sellIn--;

        if (item.sellIn < 0) {
            item.quality--;
        }
    }
}
