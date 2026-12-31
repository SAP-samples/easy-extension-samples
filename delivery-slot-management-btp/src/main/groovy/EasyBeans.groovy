import com.sap.cx.boosters.easy.deliverybtp.controller.*
import com.sap.cx.boosters.easy.deliverybtp.placeorderhook.HomeDeliveryCommercePlaceOrderMethodHookBtp
import com.sap.cx.boosters.easy.deliverybtp.populators.HomeDeliveryModeOrderPopulatorBtp
import com.sap.cx.boosters.easy.deliverybtp.service.DeliverySlotCleanupServiceBtp
import de.hybris.platform.core.model.order.CartModel
import de.hybris.platform.servicelayer.internal.dao.DefaultGenericDao

logger.info "[${extension.id}] registering Spring beans ..."

easyCoreBeans {
    defaultCartGenericDao(DefaultGenericDao, CartModel._TYPECODE)

    deliverySlotCleanupServiceBtp(DeliverySlotCleanupServiceBtp)

    homeDeliveryCommercePlaceOrderMethodHookBtp(HomeDeliveryCommercePlaceOrderMethodHookBtp)

    homeDeliveryModeOrderPopulatorBtp(HomeDeliveryModeOrderPopulatorBtp)

    // Removed again when the extension is uninstalled
    addToList('commercePlaceOrderMethodHooks', 'homeDeliveryCommercePlaceOrderMethodHookBtp')
    addPopulator('orderConverter', 'homeDeliveryModeOrderPopulatorBtp')

    logger.info "[${extension.id}] registered Spring core beans."

}

easyWebBeans('/easyrest') {
    logger.info "[${extension.id}] registering [/easyrest] Spring beans ..."
    availableSlotsControllerBtp(AvailableSlotsControllerBtp)

    bookDeliveryControllerBtp(BookDeliveryControllerBtp)

    getBookedDeliveryControllerBtp(GetBookedDeliveryControllerBtp)

    changeDeliveryControllerBtp(ChangeDeliveryControllerBtp)

    confirmDeliveryControllerBtp(ConfirmDeliveryControllerBtp)

    cancelDeliveryControllerBtp(CancelDeliveryControllerBtp)

    logger.info "[${extension.id}] registered Spring core beans ..."
}


logger.info "[${extension.id}] registered [/easyrest] Spring beans."
