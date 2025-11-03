package org.gildedrose.updater;

import org.gildedrose.Item;

public class ItemUpdaterFactory {

    public static ItemUpdater createItemUpdater(Item item) {
        switch (item.name) {
            case "Aged Brie":
                return new AgedBrieUpdater();
            case "Backstage passes to a TAFKAL80ETC concert":
                return new BackstagePassUpdater();
            case "Sulfuras, Hand of Ragnaros":
                return new SulfurasUpdater();
            case "Conjured Mana Cake":
                return new ConjuredItemUpdater();
            default:
                return new DefaultUpdater();
        }

    }


}
