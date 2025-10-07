package com.example.mygitapp.Presentation

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.mygitapp.Data.ShopListRepositoryImpl
import com.example.mygitapp.Domain.DeleteShopItemUseCase
import com.example.mygitapp.Domain.EditShopItemUseCase
import com.example.mygitapp.Domain.GetItemListUseCase
import com.example.mygitapp.Domain.ShopItem

class MainViewModel : ViewModel(){

    private val repository = ShopListRepositoryImpl

    private val getItemListUseCase = GetItemListUseCase(repository)
    private val deleteShopItemUseCase = DeleteShopItemUseCase(repository)
    private val editShopItemUseCase = EditShopItemUseCase(repository)

    val shopList = MutableLiveData<List<ShopItem>>()

    fun getShopList(){
        val list = getItemListUseCase.getItemList()
        shopList.value = list
    }

    fun deleteShopItem(shopItem: ShopItem){
        deleteShopItemUseCase.deleteShopItem(shopItem)
        getShopList()
    }

    fun changeEnable(shopItem: ShopItem){
        val newItem = shopItem.copy(available = !shopItem.available)
        editShopItemUseCase.editShopItem(newItem)
        getShopList()
    }

}