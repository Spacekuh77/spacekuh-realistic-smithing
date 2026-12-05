package modernmods.modernfoundry.common.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import net.neoforged.neoforge.common.loot.IGlobalLootModifier;
import net.neoforged.neoforge.common.loot.LootModifier;

/** Removes Mending books and non-gold ingots from non-smithing chest loot. */
public class LootPolicyModifier extends LootModifier {
  public static final MapCodec<LootPolicyModifier> CODEC = RecordCodecBuilder.mapCodec(inst -> codecStart(inst).apply(inst, LootPolicyModifier::new));
  private static final TagKey<Item> INGOTS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ingots"));
  private static final TagKey<Item> GOLD_INGOTS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "ingots/gold"));

  public LootPolicyModifier(LootItemCondition[] conditions) {
    super(conditions);
  }

  @Override
  protected ObjectArrayList<ItemStack> doApply(ObjectArrayList<ItemStack> generatedLoot, LootContext context) {
    ResourceLocation table = context.getQueriedLootTableId();
    boolean filterIngots = table.getPath().startsWith("chests/") && !isSmithingTable(table.getPath());
    var mending = context.getLevel().registryAccess().holderOrThrow(Enchantments.MENDING);
    generatedLoot.removeIf(stack -> isMendingBook(stack, mending) || filterIngots && isNonGoldIngot(stack));
    return generatedLoot;
  }

  private static boolean isMendingBook(ItemStack stack, Holder<Enchantment> mending) {
    return stack.is(Items.ENCHANTED_BOOK)
      && stack.getOrDefault(DataComponents.STORED_ENCHANTMENTS, ItemEnchantments.EMPTY).getLevel(mending) > 0;
  }

  private static boolean isNonGoldIngot(ItemStack stack) {
    if (!stack.is(INGOTS) || stack.is(Items.NETHERITE_SCRAP) || stack.is(Items.GOLD_INGOT) || stack.is(GOLD_INGOTS)) {
      return false;
    }
    return !BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath().endsWith("gold_ingot");
  }

  private static boolean isSmithingTable(String path) {
    return path.contains("smith") || path.contains("forge") || path.endsWith("village_armorer");
  }

  @Override
  public MapCodec<? extends IGlobalLootModifier> codec() {
    return CODEC;
  }
}
