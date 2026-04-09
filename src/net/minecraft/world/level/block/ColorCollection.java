/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  org.apache.commons.lang3.function.TriFunction
 */
package net.minecraft.world.level.block;

import com.google.common.collect.ImmutableList;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.apache.commons.lang3.function.TriFunction;

public record ColorCollection<T>(T white, T orange, T magenta, T lightBlue, T yellow, T lime, T pink, T gray, T lightGray, T cyan, T purple, T blue, T brown, T green, T red, T black) {
    public static <T> ColorCollection<T> make(Function<DyeColor, T> factory) {
        return new ColorCollection<T>(factory.apply(DyeColor.WHITE), factory.apply(DyeColor.ORANGE), factory.apply(DyeColor.MAGENTA), factory.apply(DyeColor.LIGHT_BLUE), factory.apply(DyeColor.YELLOW), factory.apply(DyeColor.LIME), factory.apply(DyeColor.PINK), factory.apply(DyeColor.GRAY), factory.apply(DyeColor.LIGHT_GRAY), factory.apply(DyeColor.CYAN), factory.apply(DyeColor.PURPLE), factory.apply(DyeColor.BLUE), factory.apply(DyeColor.BROWN), factory.apply(DyeColor.GREEN), factory.apply(DyeColor.RED), factory.apply(DyeColor.BLACK));
    }

    public static <T extends Block> ColorCollection<Block> registerBlocks(String id, TriFunction<String, Function<BlockBehaviour.Properties, Block>, BlockBehaviour.Properties, Block> register, BiFunction<DyeColor, BlockBehaviour.Properties, T> colorBlockFactory, Function<DyeColor, BlockBehaviour.Properties> propertiesSupplier) {
        return ColorCollection.make(color -> (Block)register.apply((Object)(color.getName() + "_" + id), p -> (Block)colorBlockFactory.apply((DyeColor)color, (BlockBehaviour.Properties)p), (Object)((BlockBehaviour.Properties)propertiesSupplier.apply((DyeColor)color))));
    }

    public static ColorCollection<Item> registerItems(ColorCollection<Block> blocks, BiFunction<Block, DyeColor, Item> itemFactory) {
        return ColorCollection.make(color -> (Item)itemFactory.apply((Block)blocks.pick((DyeColor)color), (DyeColor)color));
    }

    public static ColorCollection<Item> registerItems(String id, BiFunction<String, DyeColor, Item> itemFactory) {
        return ColorCollection.make(color -> (Item)itemFactory.apply(color.getName() + "_" + id, (DyeColor)color));
    }

    public ImmutableList<T> asList() {
        return ImmutableList.of(this.white, this.orange, this.magenta, this.lightBlue, this.yellow, this.lime, this.pink, this.gray, this.lightGray, this.cyan, this.purple, this.blue, (Object[])new Object[]{this.brown, this.green, this.red, this.black});
    }

    public void forEach(Consumer<T> consumer) {
        consumer.accept(this.white);
        consumer.accept(this.orange);
        consumer.accept(this.magenta);
        consumer.accept(this.lightBlue);
        consumer.accept(this.yellow);
        consumer.accept(this.lime);
        consumer.accept(this.pink);
        consumer.accept(this.gray);
        consumer.accept(this.lightGray);
        consumer.accept(this.cyan);
        consumer.accept(this.purple);
        consumer.accept(this.blue);
        consumer.accept(this.brown);
        consumer.accept(this.green);
        consumer.accept(this.red);
        consumer.accept(this.black);
    }

    public T pick(DyeColor dyeColor) {
        return switch (dyeColor) {
            default -> throw new MatchException(null, null);
            case DyeColor.WHITE -> this.white;
            case DyeColor.ORANGE -> this.orange;
            case DyeColor.MAGENTA -> this.magenta;
            case DyeColor.LIGHT_BLUE -> this.lightBlue;
            case DyeColor.YELLOW -> this.yellow;
            case DyeColor.LIME -> this.lime;
            case DyeColor.PINK -> this.pink;
            case DyeColor.GRAY -> this.gray;
            case DyeColor.LIGHT_GRAY -> this.lightGray;
            case DyeColor.CYAN -> this.cyan;
            case DyeColor.PURPLE -> this.purple;
            case DyeColor.BLUE -> this.blue;
            case DyeColor.BROWN -> this.brown;
            case DyeColor.GREEN -> this.green;
            case DyeColor.RED -> this.red;
            case DyeColor.BLACK -> this.black;
        };
    }

    public static <T, U> void zipApply(BiConsumer<T, U> consumer, ColorCollection<T> first, ColorCollection<U> second) {
        consumer.accept(first.white(), second.white());
        consumer.accept(first.orange(), second.orange());
        consumer.accept(first.magenta(), second.magenta());
        consumer.accept(first.lightBlue(), second.lightBlue());
        consumer.accept(first.yellow(), second.yellow());
        consumer.accept(first.lime(), second.lime());
        consumer.accept(first.pink(), second.pink());
        consumer.accept(first.gray(), second.gray());
        consumer.accept(first.lightGray(), second.lightGray());
        consumer.accept(first.cyan(), second.cyan());
        consumer.accept(first.purple(), second.purple());
        consumer.accept(first.blue(), second.blue());
        consumer.accept(first.brown(), second.brown());
        consumer.accept(first.green(), second.green());
        consumer.accept(first.red(), second.red());
        consumer.accept(first.black(), second.black());
    }
}

