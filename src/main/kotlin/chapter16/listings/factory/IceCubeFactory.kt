package com.alexander.chapter16.listings.factory

import com.alexander.chapter16.listings.request.OrderRequest
import com.alexander.chapter16.listings.request.RefundRequest

object IceCubeFactory {
    fun fulfillOrder(order: OrderRequest) = println("Выполнение заказа #${order.id}")
    fun fulfillRefund(refund: RefundRequest) = println("Выполнение возврата #${refund.id}")
}