package com.drgrass.costumes;

import java.util.List;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAssets;

import static com.drgrass.costumes.CostumeCatalogue.Tab.MINECRAFT;
import static com.drgrass.costumes.CostumeCatalogue.Tab.MOVIE;
import static com.drgrass.costumes.CostumeCatalogue.Tab.OTHER;
import static net.minecraft.world.item.equipment.ArmorType.BOOTS;
import static net.minecraft.world.item.equipment.ArmorType.CHESTPLATE;
import static net.minecraft.world.item.equipment.ArmorType.HELMET;
import static net.minecraft.world.item.equipment.ArmorType.LEGGINGS;

public final class CostumeCatalogue {
    private static final Map<ArmorType, Integer> DEFENSE = Map.of(
        BOOTS, 2, LEGGINGS, 5, CHESTPLATE, 6, HELMET, 2
    );
    private static final TagKey<Item> REPAIR_ITEMS = TagKey.create(Registries.ITEM, id("repairs_costumes"));

    public static final List<Piece> PIECES = List.of(
        new Piece("zookeeperhelmet", "zookeeper", HELMET, OTHER),
        new Piece("zookeeperbody", "zookeeper", CHESTPLATE, OTHER),
        new Piece("zookeeperlegs", "zookeeper", LEGGINGS, OTHER),
        new Piece("zookeeperboots", "zookeeper", BOOTS, OTHER),

        new Piece("beasthelmet", "beast", HELMET, MOVIE),
        new Piece("beastbody", "beast", CHESTPLATE, MOVIE),
        new Piece("beastlegs", "beast", LEGGINGS, MOVIE),
        new Piece("beastboots", "beast", BOOTS, MOVIE),

        new Piece("dabpolicebody", "dab_police", CHESTPLATE, MINECRAFT),

        new Piece("bearhelmet", "bear", HELMET, OTHER),
        new Piece("bearbody", "bear", CHESTPLATE, OTHER),
        new Piece("bearlegs", "bear", LEGGINGS, OTHER),
        new Piece("bearboots", "bear", BOOTS, OTHER),

        new Piece("bobhelmet", "bob", HELMET, MOVIE),
        new Piece("bobbody", "bob", CHESTPLATE, MOVIE),
        new Piece("boblegs", "bob", LEGGINGS, MOVIE),
        new Piece("bobboots", "bob", BOOTS, MOVIE),

        new Piece("deadpoolhelmet", "deapool", HELMET, MOVIE),
        new Piece("deadpoolbody", "deapool", CHESTPLATE, MOVIE),
        new Piece("deadpoollegs", "deapool", LEGGINGS, MOVIE),
        new Piece("deadpoolboots", "deapool", BOOTS, MOVIE),

        new Piece("doctorgrassarmorhelmet", "doctorgrass", HELMET, MINECRAFT),
        new Piece("doctorgrassarmorbody", "doctorgrass", CHESTPLATE, MINECRAFT),
        new Piece("doctorgrasslegs", "doctorgrass", LEGGINGS, MINECRAFT),
        new Piece("doctorgrassboots", "doctorgrass", BOOTS, MINECRAFT),

        new Piece("gingerbreadhelmet", "ginger", HELMET, MOVIE),
        new Piece("gingerbreadbody", "ginger", CHESTPLATE, MOVIE),
        new Piece("gingerbreadlegs", "ginger", LEGGINGS, MOVIE),
        new Piece("gingerbreadboots", "ginger", BOOTS, MOVIE),

        new Piece("hackerhelmet", "hacker", HELMET, MINECRAFT),

        new Piece("huskhelmet", "husk", HELMET, MINECRAFT),
        new Piece("huskbody", "husk", CHESTPLATE, MINECRAFT),
        new Piece("husklegs", "husk", LEGGINGS, MINECRAFT),

        new Piece("jebhelmet", "jeb", HELMET, MINECRAFT),
        new Piece("jebbody", "jeb", CHESTPLATE, MINECRAFT),
        new Piece("jeblegs", "jeb", LEGGINGS, MINECRAFT),
        new Piece("jebboots", "jeb", BOOTS, MINECRAFT),

        new Piece("jessehelmet", "jesse", HELMET, MINECRAFT),
        new Piece("jessebody", "jesse", CHESTPLATE, MINECRAFT),
        new Piece("jesselegs", "jesse", LEGGINGS, MINECRAFT),
        new Piece("jesseboots", "jesse", BOOTS, MINECRAFT),

        new Piece("jokerhelmet", "joker", HELMET, MOVIE),
        new Piece("jokerbody", "joker", CHESTPLATE, MOVIE),
        new Piece("jokerlegs", "joker", LEGGINGS, MOVIE),
        new Piece("jokerboots", "joker", BOOTS, MOVIE),

        new Piece("magmamusenhelmet", "magma_musen", HELMET, MINECRAFT),

        new Piece("mariohelmet", "mario", HELMET, MOVIE),
        new Piece("mariobody", "mario", CHESTPLATE, MOVIE),
        new Piece("mariolegs", "mario", LEGGINGS, MOVIE),
        new Piece("marioboots", "mario", BOOTS, MOVIE),

        new Piece("messibody", "messi", CHESTPLATE, OTHER),
        new Piece("messilegs", "messi", LEGGINGS, OTHER),
        new Piece("messiboots", "messi", BOOTS, OTHER),

        new Piece("mickeymousehelmet", "mouse", HELMET, MOVIE),
        new Piece("mickeymousebody", "mouse", CHESTPLATE, MOVIE),
        new Piece("mickeymouselegs", "mouse", LEGGINGS, MOVIE),
        new Piece("mickeymouseboots", "mouse", BOOTS, MOVIE),

        new Piece("mumbohelmet", "mumbo", HELMET, MINECRAFT),

        new Piece("ninjahelmet", "ninja", HELMET, OTHER),
        new Piece("ninjabody", "ninja", CHESTPLATE, OTHER),
        new Piece("ninjalegs", "ninja", LEGGINGS, OTHER),
        new Piece("ninjaboots", "ninja", BOOTS, OTHER),

        new Piece("notchbody", "notch", CHESTPLATE, MINECRAFT),
        new Piece("notchlegs", "notch", LEGGINGS, MINECRAFT),
        new Piece("notchboots", "notch", BOOTS, MINECRAFT),

        new Piece("pinksheephelmet", "pink_sheep_", HELMET, MINECRAFT),
        new Piece("pinksheepbody", "pink_sheep_", CHESTPLATE, MINECRAFT),
        new Piece("pinksheeplegs", "pink_sheep_", LEGGINGS, MINECRAFT),

        new Piece("ralphbody", "ralph", CHESTPLATE, MOVIE),
        new Piece("ralphlegs", "ralph", LEGGINGS, MOVIE),

        new Piece("spidermanhelmet", "spiderman", HELMET, MOVIE),
        new Piece("spidermanbody", "spiderman", CHESTPLATE, MOVIE),
        new Piece("spidermanlegs", "spiderman", LEGGINGS, MOVIE),
        new Piece("spidermanboots", "spiderman", BOOTS, MOVIE),

        new Piece("strayhelmet", "stray", HELMET, MINECRAFT),
        new Piece("straybody", "stray", CHESTPLATE, MINECRAFT),
        new Piece("straylegs", "stray", LEGGINGS, MINECRAFT),

        new Piece("sullyhelmet", "sully", HELMET, MOVIE),
        new Piece("sullybody", "sully", CHESTPLATE, MOVIE),
        new Piece("sullylegs", "sully", LEGGINGS, MOVIE),
        new Piece("sullyboots", "sully", BOOTS, MOVIE),

        new Piece("sunglasseshelmet", "sunglasses", HELMET, MINECRAFT),

        new Piece("supermanbody", "superman", CHESTPLATE, MOVIE),
        new Piece("supermanlegs", "superman", LEGGINGS, MOVIE),
        new Piece("supermanboots", "superman", BOOTS, MOVIE),

        new Piece("tdmhelmet", "tdm", HELMET, MINECRAFT),
        new Piece("tdmbody", "tdm", CHESTPLATE, MINECRAFT),
        new Piece("tdmlegs", "tdm", LEGGINGS, MINECRAFT),
        new Piece("tdmboots", "tdm", BOOTS, MINECRAFT),

        new Piece("trollhelmet", "troll", HELMET, MINECRAFT),
        new Piece("trollbody", "troll", CHESTPLATE, MINECRAFT),
        new Piece("trolllegs", "troll", LEGGINGS, MINECRAFT),
        new Piece("trollboots", "troll", BOOTS, MINECRAFT)
    );

    private CostumeCatalogue() {
    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(Costumes.MOD_ID, path);
    }

    private static ResourceKey<Item> itemKey(String path) {
        return ResourceKey.create(Registries.ITEM, id(path));
    }

    private static Item item(String path) {
        return BuiltInRegistries.ITEM.getValueOrThrow(itemKey(path));
    }

    public record Piece(String path, String equipmentAsset, ArmorType armorType, Tab tab) {
        public ResourceKey<Item> key() {
            return itemKey(path);
        }

        public Item createItem() {
            ArmorMaterial material = new ArmorMaterial(
                400, DEFENSE, 40, SoundEvents.ARMOR_EQUIP_GENERIC, 0, 0,
                REPAIR_ITEMS, ResourceKey.create(EquipmentAssets.ROOT_ID, id(equipmentAsset))
            );
            return new Item(new Item.Properties().setId(key()).humanoidArmor(material, armorType));
        }
    }

    public enum Tab {
        MINECRAFT("minecraftcostumes", "dabpolicebody"),
        MOVIE("moviecostumes", "bearbody"),
        OTHER("othercostumes", "zookeeperhelmet");

        private final String path;
        private final String icon;

        Tab(String path, String icon) {
            this.path = path;
            this.icon = icon;
        }

        public ResourceKey<CreativeModeTab> key() {
            return ResourceKey.create(Registries.CREATIVE_MODE_TAB, id(path));
        }

        public CreativeModeTab.Builder configure(CreativeModeTab.Builder builder) {
            return builder
                .title(Component.translatable("itemGroup." + path))
                .icon(() -> item(icon).getDefaultInstance());
        }

        public List<Item> items() {
            return PIECES.stream()
                .filter(piece -> piece.tab() == this)
                .map(piece -> item(piece.path()))
                .toList();
        }
    }
}
