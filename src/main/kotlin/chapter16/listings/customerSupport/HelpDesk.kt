package com.alexander.chapter16.listings.customerSupport

import com.alexander.chapter16.listings.request.SupportRequest

object HelpDesk{
    fun handle(request: SupportRequest) = println("Служба поддержки обрабатывает #${request.id}")
}