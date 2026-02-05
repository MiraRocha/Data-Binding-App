package com.example.databindingapp

import androidx.databinding.BaseObservable
import androidx.databinding.Bindable
import com.example.databindingapp.BR

class Vehicle: BaseObservable(){
// BaseObservable() é uma classe fornecida pela biblioteca Android Data Binding
// Faz parte dos componentes da arquitetura do Android e serve como base a implementação do padrão de observador
// No contexto da vinculação de dados
// O objetivo principal da BaseObservable() é facilitar a notificação dos observadores, como os componentes da interface do utilizador
// Quando os dados subjacentes mudam, facilitando as atualizações visuais correspondentes
    var modelYear : String = ""

    @get:Bindable
    var name : String = ""

        set(value) {
            field = value
            notifyPropertyChanged(BR.name)
        }
}