package com.example.mygitapp.Domain

class GetItemListUseCase (private val shopListRepository: ShopListRepository){

    fun getItemList(): List<ShopItem>{
        return shopListRepository.getItemList()
    }
}