import com.sap.cx.boosters.easy.deliveryslotmanagement.controller.AvailableSlotsController
import com.sap.cx.boosters.easy.deliveryslotmanagement.controller.BookDeliveryController
import com.sap.cx.boosters.easy.deliveryslotmanagement.controller.CancelDeliveryController
import com.sap.cx.boosters.easy.deliveryslotmanagement.controller.ChangeDeliveryController
import com.sap.cx.boosters.easy.deliveryslotmanagement.controller.ConfirmDeliveryController
import com.sap.cx.boosters.easy.deliveryslotmanagement.controller.GetBookedDeliveryController
import com.sap.cx.boosters.easy.deliveryslotmanagement.handler.DeliverySlotManagementAttributeHandler
import com.sap.cx.boosters.easy.deliveryslotmanagement.models.VehicleModel
import com.sap.cx.boosters.easy.deliveryslotmanagement.placeorderhook.HomeDeliveryCommercePlaceOrderMethodHook
import com.sap.cx.boosters.easy.deliveryslotmanagement.populators.HomeDeliveryModeOrderPopulator
import com.sap.cx.boosters.easy.deliveryslotmanagement.service.impl.DefaultDeliverySlotCleanupService
import com.sap.cx.boosters.easy.deliveryslotmanagement.service.impl.DefaultDeliverySlotService
import com.sap.cx.boosters.easy.deliveryslotmanagement.service.impl.DefaultVehicleService
import com.sap.cx.boosters.easy.deliveryslotmanagement.slotgenerator.impl.DefaultDeliverySlotGenerator
import de.hybris.platform.core.model.order.CartModel
import de.hybris.platform.servicelayer.internal.dao.DefaultGenericDao

logger.info "[${extension.id}] registering Spring beans ..."

easyCoreBeans {
    logger.info "[${extension.id}] registering Spring core beans ..."

    vehicleGenericDao(DefaultGenericDao, VehicleModel._TYPECODE)

    vehicleService(DefaultVehicleService)

    deliverySlotGenerator(DefaultDeliverySlotGenerator)

    deliverySlotService(DefaultDeliverySlotService)

    deliverySlotCleanupService(DefaultDeliverySlotCleanupService)

    defaultCartGenericDao(DefaultGenericDao, CartModel._TYPECODE)

    homeDeliveryCommercePlaceOrderMethodHook(HomeDeliveryCommercePlaceOrderMethodHook)

    deliverySlotManagementAttributeHandler(DeliverySlotManagementAttributeHandler)

    homeDeliveryModeOrderPopulator(HomeDeliveryModeOrderPopulator)

    // Removed again when the extension is uninstalled
    addToList('commercePlaceOrderMethodHooks', 'homeDeliveryCommercePlaceOrderMethodHook')
    addPopulator('orderConverter', 'homeDeliveryModeOrderPopulator')

    logger.info "[${extension.id}] registered Spring core beans."

}

easyWebBeans('/easyrest') {
    logger.info "[${extension.id}] registering [/easyrest] Spring beans ..."

    availableSlotsController(AvailableSlotsController)

    bookDeliveryController(BookDeliveryController)

    cancelDeliveryController(CancelDeliveryController)

    confirmDeliveryController(ConfirmDeliveryController)

    getBookedDeliveryController(GetBookedDeliveryController)

    changeDeliveryController(ChangeDeliveryController)

    logger.info "[${extension.id}] registered Spring core beans ..."
}


logger.info "[${extension.id}] registered [/easyrest] Spring beans."
