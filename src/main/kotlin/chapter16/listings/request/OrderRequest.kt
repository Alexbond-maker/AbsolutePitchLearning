package com.alexander.chapter16.listings.request

import com.alexander.chapter16.listings.factory.Size

class OrderRequest(override val id: Int, val size: Size): Request