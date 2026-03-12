package com.mobile.automation.model;

public enum SettingsMenuOption {
    SYSTEM_SETTINGS("System"),
    USER_MANAGEMENT("Users"),
    LANGUAGE_SETTINGS("Languages"),
    DISPLAY_SETTINGS("Display");

    private final String displayName;
    
    SettingsMenuOption(String displayName) { 
        this.displayName = displayName; 
    }
    
    public String getValue() { 
        return displayName; 
    }
}
