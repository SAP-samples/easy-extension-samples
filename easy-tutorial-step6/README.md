# Easy Tutorial Step 6 - Integrate with Composable storefront

## Overview
In this last step of the tutorial, you will learn how to connect the frontend SAP Commerce Cloud Composable storefront (aka Spartacus) and your custom REST API you have created so far to.

## Adding beans to lists and converters of SAP Commerce
This extension also takes part when an order is placed, and adds the delivery slot to the details of the order. For this it adds its own beans to a list and to a converter of SAP Commerce in `EasyBeans.groovy`:
```groovy
easyCoreBeans {
    homeDeliveryCommercePlaceOrderMethodHook(HomeDeliveryCommercePlaceOrderMethodHook)
    homeDeliveryModeOrderPopulator(HomeDeliveryModeOrderPopulator)

    addToList('commercePlaceOrderMethodHooks', 'homeDeliveryCommercePlaceOrderMethodHook')
    addPopulator('orderConverter', 'homeDeliveryModeOrderPopulator')
}
```
Do not call `add` on such a list yourself: the bean would stay there after the extension is uninstalled. See [Adding a bean to a list, a map or a converter](https://sap.github.io/easy-extension-framework/latest/building-blocks/easy-core/easy-groovy-dsl/#adding-a-bean-to-a-list-a-map-or-a-converter).

## Your mission
You can simply install this extension, test its REST endpoints and then use it as your backend for your next step.

## Next step
You're now ready to take a look at the frontend part of the tutorial. 
For this, clone the main branch of the `https://github.com/SAP-samples/easy-extension-samples-spa.git` repository on your local machine and then follow the instructions of the `README.md` file under `projects/easy/easy-tutorial-step6`
