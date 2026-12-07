package archives.tater.oxiingot.datagen

import archives.tater.oxiingot.util.WeatheringCopperCollectionUtil
import net.minecraft.world.level.block.WeatheringCopperCollection
import java.util.function.Consumer
import java.util.function.Function as JFunction

fun <T: Any> WeatheringCopperCollection<T>.withBase(base: T) = WeatheringCopperCollectionUtil.withBase(this, base)

fun <T: Any, U: Any> WeatheringCopperCollection<T>.mapExceptBase(base: U, mapper: JFunction<T, U>) = WeatheringCopperCollectionUtil.mapExceptBase(this, mapper, base)

fun <T: Any> WeatheringCopperCollection<T>.forEachExceptBase(consumer: Consumer<T>) {
    WeatheringCopperCollectionUtil.forEachExceptBase(this, consumer)
}

//fun <T: Any, U: Any> zipApplyExceptBase(first: WeatheringCopperCollection<T>, second: WeatheringCopperCollection<U>, consumer: BiConsumer<T, U>) {
//    WeatheringCopperCollectionUtil
//}
