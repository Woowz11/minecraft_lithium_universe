
package woowz.lithiumuniverse.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class ScrapIronIngotItem extends Item {
	public ScrapIronIngotItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}
