package com.example.mygitapp.Domain

interface ShopListRepository {

    fun addShopItem (shopItem: ShopItem)

    fun deleteShopItem(shopItem: ShopItem)

    fun editShopItem(shopItem: ShopItem)

    fun getItemList(): List<ShopItem>

    fun getShopItem (shopItemID: Int): ShopItem
}