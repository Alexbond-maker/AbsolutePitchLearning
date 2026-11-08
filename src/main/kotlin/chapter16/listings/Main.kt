package com.alexander.chapter16.listings

import com.alexander.chapter16.listings.customerService.FrontDesk
import com.alexander.chapter16.listings.factory.Size
import com.alexander.chapter16.listings.request.OrderRequest
import com.alexander.chapter16.listings.request.RefundRequest
import com.alexander.chapter16.listings.request.SupportRequest

fun main(args: Array<String>) {
    val order = OrderRequest(123, Size.CUP)

    FrontDesk.receive(order)

    val refund = RefundRequest(546, Size.BAG, "Было заказано слишком много")

    FrontDesk.receive(refund)

    val request = SupportRequest(789, "Не могу открыть мешок со льдом.")
    FrontDesk.receive(request)
}