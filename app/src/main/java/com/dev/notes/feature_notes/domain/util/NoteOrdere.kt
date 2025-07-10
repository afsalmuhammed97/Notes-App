package com.dev.notes.feature_notes.domain.util

sealed class NoteOrder(val orderType: OrderType){

    class  Tittle(orderType: OrderType):NoteOrder(orderType)
    class  Dates(orderType: OrderType):NoteOrder(orderType)
    class  Color(orderType: OrderType):NoteOrder(orderType)


}
