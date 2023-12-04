
package woowz.lithiumuniverse.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class DarkSteelIngotItem extends Item {
	public DarkSteelIngotItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}
