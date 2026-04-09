/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableBiMap
 *  com.google.common.collect.ImmutableList
 *  com.google.common.collect.ImmutableList$Builder
 *  org.apache.commons.lang3.function.TriConsumer
 *  org.apache.commons.lang3.function.TriFunction
 */
package net.minecraft.world.level.block;

import com.google.common.collect.ImmutableBiMap;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.state.BlockBehaviour;
import org.apache.commons.lang3.function.TriConsumer;
import org.apache.commons.lang3.function.TriFunction;

public record WeatheringCopperCollection<T>(T unaffected, T exposed, T weathered, T oxidized, T waxed, T waxedExposed, T waxedWeathered, T waxedOxidized) {
    public static <WaxedBlock extends Block, WeatheringBlock extends Block> WeatheringCopperCollection<Block> registerBlocks(String id, TriFunction<String, Function<BlockBehaviour.Properties, Block>, BlockBehaviour.Properties, Block> register, BiFunction<WeatheringCopper.WeatherState, BlockBehaviour.Properties, WaxedBlock> waxedBlockFactory, BiFunction<WeatheringCopper.WeatherState, BlockBehaviour.Properties, WeatheringBlock> weatheringFactory, Function<WeatheringCopper.WeatherState, BlockBehaviour.Properties> propertiesSupplier) {
        return WeatheringCopperCollection.registerBlocks((WeatheringCopper.WeatherState weatherState, Boolean bl) -> id, register, waxedBlockFactory, weatheringFactory, propertiesSupplier);
    }

    public static <WaxedBlock extends Block, WeatheringBlock extends Block> WeatheringCopperCollection<Block> registerBlocks(BiFunction<WeatheringCopper.WeatherState, Boolean, String> name, TriFunction<String, Function<BlockBehaviour.Properties, Block>, BlockBehaviour.Properties, Block> register, BiFunction<WeatheringCopper.WeatherState, BlockBehaviour.Properties, WaxedBlock> waxedBlockFactory, BiFunction<WeatheringCopper.WeatherState, BlockBehaviour.Properties, WeatheringBlock> weatheringFactory, Function<WeatheringCopper.WeatherState, BlockBehaviour.Properties> propertiesSupplier) {
        return new WeatheringCopperCollection<Block>(WeatheringCopperCollection.registerWeatheringBlock(WeatheringCopper.WeatherState.UNAFFECTED, false, name, register, waxedBlockFactory, weatheringFactory, propertiesSupplier), WeatheringCopperCollection.registerWeatheringBlock(WeatheringCopper.WeatherState.EXPOSED, false, name, register, waxedBlockFactory, weatheringFactory, propertiesSupplier), WeatheringCopperCollection.registerWeatheringBlock(WeatheringCopper.WeatherState.WEATHERED, false, name, register, waxedBlockFactory, weatheringFactory, propertiesSupplier), WeatheringCopperCollection.registerWeatheringBlock(WeatheringCopper.WeatherState.OXIDIZED, false, name, register, waxedBlockFactory, weatheringFactory, propertiesSupplier), WeatheringCopperCollection.registerWeatheringBlock(WeatheringCopper.WeatherState.UNAFFECTED, true, name, register, waxedBlockFactory, weatheringFactory, propertiesSupplier), WeatheringCopperCollection.registerWeatheringBlock(WeatheringCopper.WeatherState.EXPOSED, true, name, register, waxedBlockFactory, weatheringFactory, propertiesSupplier), WeatheringCopperCollection.registerWeatheringBlock(WeatheringCopper.WeatherState.WEATHERED, true, name, register, waxedBlockFactory, weatheringFactory, propertiesSupplier), WeatheringCopperCollection.registerWeatheringBlock(WeatheringCopper.WeatherState.OXIDIZED, true, name, register, waxedBlockFactory, weatheringFactory, propertiesSupplier));
    }

    private static <WaxedBlock extends Block, WeatheringBlock extends Block> Block registerWeatheringBlock(WeatheringCopper.WeatherState state, Boolean isWaxed, BiFunction<WeatheringCopper.WeatherState, Boolean, String> name, TriFunction<String, Function<BlockBehaviour.Properties, Block>, BlockBehaviour.Properties, Block> register, BiFunction<WeatheringCopper.WeatherState, BlockBehaviour.Properties, WaxedBlock> waxedBlockFactory, BiFunction<WeatheringCopper.WeatherState, BlockBehaviour.Properties, WeatheringBlock> weatheringFactory, Function<WeatheringCopper.WeatherState, BlockBehaviour.Properties> propertiesSupplier) {
        String id = name.apply(state, isWaxed);
        return (Block)register.apply((Object)(WeatheringCopperCollection.prefixByState(state, isWaxed) + id), p -> (Block)(isWaxed != false ? waxedBlockFactory : weatheringFactory).apply(state, p), (Object)propertiesSupplier.apply(state));
    }

    private static String prefixByState(WeatheringCopper.WeatherState state, boolean isWaxed) {
        return switch (state) {
            default -> throw new MatchException(null, null);
            case WeatheringCopper.WeatherState.UNAFFECTED -> {
                if (isWaxed) {
                    yield "waxed_";
                }
                yield "";
            }
            case WeatheringCopper.WeatherState.EXPOSED -> {
                if (isWaxed) {
                    yield "waxed_exposed_";
                }
                yield "exposed_";
            }
            case WeatheringCopper.WeatherState.WEATHERED -> {
                if (isWaxed) {
                    yield "waxed_weathered_";
                }
                yield "weathered_";
            }
            case WeatheringCopper.WeatherState.OXIDIZED -> isWaxed ? "waxed_oxidized_" : "oxidized_";
        };
    }

    public static WeatheringCopperCollection<Item> registerItems(WeatheringCopperCollection<Block> blocks, Function<Block, Item> itemFactory) {
        return new WeatheringCopperCollection<Item>(itemFactory.apply(blocks.unaffected()), itemFactory.apply(blocks.exposed()), itemFactory.apply(blocks.weathered()), itemFactory.apply(blocks.oxidized()), itemFactory.apply(blocks.waxed()), itemFactory.apply(blocks.waxedExposed()), itemFactory.apply(blocks.waxedWeathered()), itemFactory.apply(blocks.waxedOxidized()));
    }

    public static WeatheringCopperCollection<BlockFamily> createFamily(BiFunction<String, WeatheringCopper.WeatherState, BlockFamily> waxedProvider, BiFunction<String, WeatheringCopper.WeatherState, BlockFamily> weatheringProvider) {
        return new WeatheringCopperCollection<BlockFamily>(weatheringProvider.apply(WeatheringCopperCollection.prefixByState(WeatheringCopper.WeatherState.UNAFFECTED, false), WeatheringCopper.WeatherState.UNAFFECTED), weatheringProvider.apply(WeatheringCopperCollection.prefixByState(WeatheringCopper.WeatherState.EXPOSED, false), WeatheringCopper.WeatherState.EXPOSED), weatheringProvider.apply(WeatheringCopperCollection.prefixByState(WeatheringCopper.WeatherState.WEATHERED, false), WeatheringCopper.WeatherState.WEATHERED), weatheringProvider.apply(WeatheringCopperCollection.prefixByState(WeatheringCopper.WeatherState.OXIDIZED, false), WeatheringCopper.WeatherState.OXIDIZED), waxedProvider.apply(WeatheringCopperCollection.prefixByState(WeatheringCopper.WeatherState.UNAFFECTED, true), WeatheringCopper.WeatherState.UNAFFECTED), waxedProvider.apply(WeatheringCopperCollection.prefixByState(WeatheringCopper.WeatherState.EXPOSED, true), WeatheringCopper.WeatherState.EXPOSED), waxedProvider.apply(WeatheringCopperCollection.prefixByState(WeatheringCopper.WeatherState.WEATHERED, true), WeatheringCopper.WeatherState.WEATHERED), waxedProvider.apply(WeatheringCopperCollection.prefixByState(WeatheringCopper.WeatherState.OXIDIZED, true), WeatheringCopper.WeatherState.OXIDIZED));
    }

    public ImmutableBiMap<T, T> weatheringMapping() {
        return ImmutableBiMap.of(this.unaffected, this.exposed, this.exposed, this.weathered, this.weathered, this.oxidized);
    }

    public ImmutableBiMap<T, T> waxedMapping() {
        return ImmutableBiMap.of(this.unaffected, this.waxed, this.exposed, this.waxedExposed, this.weathered, this.waxedWeathered, this.oxidized, this.waxedOxidized);
    }

    public ImmutableList<T> asList() {
        return ImmutableList.of(this.unaffected, this.waxed, this.exposed, this.waxedExposed, this.weathered, this.waxedWeathered, this.oxidized, this.waxedOxidized);
    }

    public void forEach(Consumer<T> consumer) {
        consumer.accept(this.unaffected);
        consumer.accept(this.exposed);
        consumer.accept(this.weathered);
        consumer.accept(this.oxidized);
        consumer.accept(this.waxed);
        consumer.accept(this.waxedExposed);
        consumer.accept(this.waxedWeathered);
        consumer.accept(this.waxedOxidized);
    }

    public T pick(WeatheringCopper.WeatherState state, boolean isWaxed) {
        return switch (state) {
            default -> throw new MatchException(null, null);
            case WeatheringCopper.WeatherState.UNAFFECTED -> {
                if (isWaxed) {
                    yield this.waxed;
                }
                yield this.unaffected;
            }
            case WeatheringCopper.WeatherState.EXPOSED -> {
                if (isWaxed) {
                    yield this.waxedExposed;
                }
                yield this.exposed;
            }
            case WeatheringCopper.WeatherState.WEATHERED -> {
                if (isWaxed) {
                    yield this.waxedWeathered;
                }
                yield this.weathered;
            }
            case WeatheringCopper.WeatherState.OXIDIZED -> isWaxed ? this.waxedOxidized : this.oxidized;
        };
    }

    public Collection<T> select(BiPredicate<WeatheringCopper.WeatherState, Boolean> selector) {
        ImmutableList.Builder builder = ImmutableList.builder();
        if (selector.test(WeatheringCopper.WeatherState.UNAFFECTED, false)) {
            builder.add(this.unaffected);
        }
        if (selector.test(WeatheringCopper.WeatherState.EXPOSED, false)) {
            builder.add(this.exposed);
        }
        if (selector.test(WeatheringCopper.WeatherState.WEATHERED, false)) {
            builder.add(this.weathered);
        }
        if (selector.test(WeatheringCopper.WeatherState.OXIDIZED, false)) {
            builder.add(this.oxidized);
        }
        if (selector.test(WeatheringCopper.WeatherState.UNAFFECTED, true)) {
            builder.add(this.waxed);
        }
        if (selector.test(WeatheringCopper.WeatherState.EXPOSED, true)) {
            builder.add(this.waxedExposed);
        }
        if (selector.test(WeatheringCopper.WeatherState.WEATHERED, true)) {
            builder.add(this.waxedWeathered);
        }
        if (selector.test(WeatheringCopper.WeatherState.OXIDIZED, true)) {
            builder.add(this.waxedOxidized);
        }
        return builder.build();
    }

    public static <T> void zipApply(BiConsumer<T, T> consumer, WeatheringCopperCollection<T> first, WeatheringCopperCollection<T> second) {
        consumer.accept(first.unaffected, second.unaffected());
        consumer.accept(first.exposed, second.exposed());
        consumer.accept(first.weathered, second.weathered());
        consumer.accept(first.oxidized, second.oxidized());
        consumer.accept(first.waxed, second.waxed());
        consumer.accept(first.waxedExposed, second.waxedExposed());
        consumer.accept(first.waxedWeathered, second.waxedWeathered());
        consumer.accept(first.waxedOxidized, second.waxedOxidized());
    }

    public static <T> void zipApply(TriConsumer<T, T, T> consumer, WeatheringCopperCollection<T> first, WeatheringCopperCollection<T> second, WeatheringCopperCollection<T> third) {
        consumer.accept(first.unaffected, second.unaffected(), third.unaffected());
        consumer.accept(first.exposed, second.exposed(), third.exposed());
        consumer.accept(first.weathered, second.weathered(), third.weathered());
        consumer.accept(first.oxidized, second.oxidized(), third.oxidized());
        consumer.accept(first.waxed, second.waxed(), third.waxed());
        consumer.accept(first.waxedExposed, second.waxedExposed(), third.waxedExposed());
        consumer.accept(first.waxedWeathered, second.waxedWeathered(), third.waxedWeathered());
        consumer.accept(first.waxedOxidized, second.waxedOxidized(), third.waxedOxidized());
    }

    public static <T> void zipApply(QuadConsumer<T, T, T, T> consumer, WeatheringCopperCollection<T> first, WeatheringCopperCollection<T> second, WeatheringCopperCollection<T> third, WeatheringCopperCollection<T> fourth) {
        consumer.accept(first.unaffected, second.unaffected(), third.unaffected(), fourth.unaffected());
        consumer.accept(first.exposed, second.exposed(), third.exposed(), fourth.exposed());
        consumer.accept(first.weathered, second.weathered(), third.weathered(), fourth.weathered());
        consumer.accept(first.oxidized, second.oxidized(), third.oxidized(), fourth.oxidized());
        consumer.accept(first.waxed, second.waxed(), third.waxed(), fourth.waxed());
        consumer.accept(first.waxedExposed, second.waxedExposed(), third.waxedExposed(), fourth.waxedExposed());
        consumer.accept(first.waxedWeathered, second.waxedWeathered(), third.waxedWeathered(), fourth.waxedWeathered());
        consumer.accept(first.waxedOxidized, second.waxedOxidized(), third.waxedOxidized(), fourth.waxedOxidized());
    }

    @FunctionalInterface
    public static interface QuadConsumer<T, U, V, W> {
        public void accept(T var1, U var2, V var3, W var4);

        default public QuadConsumer<T, U, V, W> andThen(QuadConsumer<? super T, ? super U, ? super V, ? super W> after) {
            Objects.requireNonNull(after);
            return (t, u, v, w) -> {
                this.accept(t, u, v, w);
                after.accept(t, u, v, w);
            };
        }
    }
}

