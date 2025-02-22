package net.ramixin.arcstrike.items;

import com.mojang.serialization.Codec;
import net.minecraft.item.Item;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.util.StringIdentifiable;

public class DaggerItem extends SwordItem {

    private final DaggerType type;
    private final float materialAttackBonus;

    public DaggerItem(DaggerType type, ToolMaterial material, float attackDamage, float attackSpeed, Item.Settings settings) {
        super(material, attackDamage, attackSpeed, settings.maxCount(1));
        this.type = type;
        this.materialAttackBonus = material.attackDamageBonus();
    }

    public DaggerType getType() {
        return type;
    }

    public float getMaterialAttackBonus() {
        return materialAttackBonus;
    }

    public enum DaggerType implements StringIdentifiable {

        WOODEN("wooden"),
        STONE("stone"),
        IRON("iron"),
        GOLD("golden"),
        DIAMOND("diamond"),
        NETHERITE("netherite"),

        ;

        public static final Codec<DaggerType> CODEC = StringIdentifiable.createCodec(DaggerType::values);
        private final String name;

        public static DaggerType fromString(String name) {
            return switch (name) {
                case "wooden" -> WOODEN;
                case "stone" -> STONE;
                case "iron" -> IRON;
                case "golden" -> GOLD;
                case "diamond" -> DIAMOND;
                case "netherite" -> NETHERITE;
                default -> null;
            };
        }

        DaggerType(final String name) {
            this.name = name;
        }

        public String asString() {
            return this.name;
        }
    }
}
