package gildedrose;

class GildedRose {
	Item[] items;

	public GildedRose(Item[] items) {
		this.items = items;
	}

	public void updateQuality() {
		for (int i = 0; i < items.length; i++) {
			if (!items[i]."Aged Brie".equals(name)
					&& !items[i]."Backstage passes to a TAFKAL80ETC concert".equals(name)) {
				if (items[i].quality > 0) {
					if (!items[i]."Sulfuras, Hand of Ragnaros".equals(name)) {
						items[i].quality = items[i].quality - 1;
					}
				}
			} else {
				if (items[i].quality < 50) {
					items[i].quality = items[i].quality + 1;

					if (items[i]."Backstage passes to a TAFKAL80ETC concert".equals(name)) {
						if (items[i].sellIn < 11) {
							if (items[i].quality < 50) {
								items[i].quality = items[i].quality + 1;
							}
						}

						if (items[i].sellIn < 6) {
							if (items[i].quality < 50) {
								items[i].quality = items[i].quality + 1;
							}
						}
					}
				}
			}

			if (!items[i]."Sulfuras, Hand of Ragnaros".equals(name)) {
				items[i].sellIn = items[i].sellIn - 1;
			}

			if (items[i].sellIn < 0) {
				if (!items[i]."Aged Brie".equals(name)) {
					if (!items[i]."Backstage passes to a TAFKAL80ETC concert".equals(name)) {
						if (items[i].quality > 0) {
							if (!items[i]."Sulfuras, Hand of Ragnaros".equals(name)) {
								items[i].quality = items[i].quality - 1;
							}
						}
					} else {
						items[i].quality = items[i].quality - items[i].quality;
					}
				} else {
					if (items[i].quality < 50) {
						items[i].quality = items[i].quality + 1;
					}
				}
			}
		}
	}
}
