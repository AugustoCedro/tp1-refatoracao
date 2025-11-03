package org.gildedrose;

import org.gildedrose.updater.ItemUpdater;
import org.gildedrose.updater.ItemUpdaterFactory;

class GildedRose {
    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
           ItemUpdater updater = ItemUpdaterFactory.createItemUpdater(item);
           updater.update(item);
           limitQuality(item);
        }
    }

    private void limitQuality(Item item) {
        if (item.quality < 0) {
            item.quality = 0;
        } else if (item.quality > 50) {
            item.quality = 50;
        }
    }
}
