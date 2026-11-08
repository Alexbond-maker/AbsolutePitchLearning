package com.alexander.chapter16.listings.customerService

import com.alexander.chapter16.listings.customerSupport.HelpDesk
import com.alexander.chapter16.listings.factory.IceCubeFactory
import com.alexander.chapter16.listings.request.OrderRequest
import com.alexander.chapter16.listings.request.RefundRequest
import com.alexander.chapter16.listings.request.Request
import com.alexander.chapter16.listings.request.SupportRequest

object FrontDesk {
    fun receive(request: Request){
        println("Обработка заявки #${request.id}")
        when (request) {
            is RefundRequest  -> IceCubeFactory.fulfillRefund(request)
            is OrderRequest   -> IceCubeFactory.fulfillOrder(request)
            is SupportRequest -> HelpDesk.handle(request)
        }
    }
}