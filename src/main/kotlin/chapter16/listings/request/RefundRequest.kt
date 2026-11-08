package com.alexander.chapter16.listings.request

import com.alexander.chapter16.listings.factory.Size

class RefundRequest(override val id: Int, val size: Size, val reason: String) : Request {}