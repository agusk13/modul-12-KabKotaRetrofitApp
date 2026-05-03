package com.inspektorat.agusk.kabkotaretrofitapp.response

import com.google.gson.annotations.SerializedName
import com.inspektorat.agusk.kabkotaretrofitapp.model.KabKotaItem

data class KabKotaResponse(

	@field:SerializedName("data")
	val data: List<KabKotaItem>,

	@field:SerializedName("message")
	val message: String
)

