package com.example.mygitapp.Domain

class GetShopItemUseCase (private val shopListRepository: ShopListRepository){

    fun getShopItem (shopItemID: Int): ShopItem {
       return shopListRepository.getShopItem(shopItemID)
    }
}