package com.techhivestudio.app.ui.contact;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

public class ContactViewModel extends ViewModel {

    private final MutableLiveData<String> _text;

    public ContactViewModel() {
        _text = new MutableLiveData<>();
        _text.setValue("This is contact fragment");
    }

    public LiveData<String> getText() {
        return _text;
    }
}
