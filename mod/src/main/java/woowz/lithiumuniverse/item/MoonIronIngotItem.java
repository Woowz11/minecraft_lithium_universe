
package woowz.lithiumuniverse.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class MoonIronIngotItem extends Item {
	public MoonIronIngotItem() {
		super(new Item.Properties().stacksTo(64).rarity(Rarity.COMMON));
	}
}
