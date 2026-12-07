package archives.tater.oxiingot.util;

import net.minecraft.world.level.block.WeatheringCopperCollection;
import net.minecraft.world.level.block.WeatheringCopperCollection.ByState;

import org.apache.commons.lang3.function.TriConsumer;

import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;

public class WeatheringCopperCollectionUtil {
    private WeatheringCopperCollectionUtil() {}

    public static <T> WeatheringCopperCollection<T> withBase(WeatheringCopperCollection<T> collection, T value) {
        return new WeatheringCopperCollection<>(withBase(collection.weathering(), value), collection.waxed());
    }

    private static <T> ByState<T> withBase(ByState<T> byState, T value) {
        return new ByState<>(value, byState.exposed(), byState.weathered(), byState.oxidized());
    }

    public static <T> void forEachExceptBase(WeatheringCopperCollection<T> collection, Consumer<T> consumer) {
        forEachExceptBase(collection.weathering(), consumer);
        collection.waxed().forEach(consumer);
    }

    private static <T> void forEachExceptBase(ByState<T> byState, Consumer<T> consumer) {
        consumer.accept(byState.exposed());
        consumer.accept(byState.weathered());
        consumer.accept(byState.oxidized());
    }

    public static <T, U> WeatheringCopperCollection<U> mapExceptBase(WeatheringCopperCollection<T> collection, Function<T, U> mapper, U base) {
        return new WeatheringCopperCollection<>(
                mapExceptBase(collection.weathering(), mapper, base),
                collection.waxed().map(mapper)
        );
    }

    private static <T, U> ByState<U> mapExceptBase(ByState<T> collection, Function<T, U> mapper, U base) {
        return new ByState<>(
                base,
                mapper.apply(collection.exposed()),
                mapper.apply(collection.weathered()),
                mapper.apply(collection.oxidized())
        );
    }

    public static <T, U> void zipApplyExceptBase(WeatheringCopperCollection<T> first, WeatheringCopperCollection<U> second, BiConsumer<T, U> consumer) {
        zipApplyExceptBase(first.weathering(), second.weathering(), consumer);
        WeatheringCopperCollection.zipApply(first.waxed(), second.waxed(), consumer);
    }

    private static <T, U> void zipApplyExceptBase(ByState<T> first, ByState<U> second, BiConsumer<T, U> consumer) {
        consumer.accept(first.exposed(), second.exposed());
        consumer.accept(first.weathered(), second.weathered());
        consumer.accept(first.oxidized(), second.oxidized());
    }

    public static <T, U, V> void zipApplyExceptBase(WeatheringCopperCollection<T> first, WeatheringCopperCollection<U> second, WeatheringCopperCollection<V> third, TriConsumer<T, U, V> consumer) {
        zipApplyExceptBase(first.weathering(), second.weathering(), third.weathering(), consumer);
        zipApply(first.waxed(), second.waxed(), third.waxed(), consumer);
    }

    private static <T, U, V> void zipApply(ByState<T> first, ByState<U> second, ByState<V> third, TriConsumer<T, U, V> consumer) {
        consumer.accept(first.unaffected(), second.unaffected(), third.unaffected());
        zipApplyExceptBase(first, second, third, consumer);
    }

    private static <T, U, V> void zipApplyExceptBase(ByState<T> first, ByState<U> second, ByState<V> third, TriConsumer<T, U, V> consumer) {
        consumer.accept(first.exposed(), second.exposed(), third.exposed());
        consumer.accept(first.weathered(), second.weathered(), third.weathered());
        consumer.accept(first.oxidized(), second.oxidized(), third.oxidized());
    }
}
