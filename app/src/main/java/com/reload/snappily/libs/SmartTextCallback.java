package com.reload.snappily.libs;

public interface SmartTextCallback {

    void hashTagClick(String hashTag);
    void mentionClick(String mention);
    void emailClick(String email);
    void phoneNumberClick(String phoneNumber);
    void webUrlClick(String webUrl);
}
