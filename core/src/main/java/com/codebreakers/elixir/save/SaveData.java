package com.codebreakers.elixir.save;

import java.util.ArrayList;
import java.util.HashMap;

// Kayit dosyasina yazilan veri. Sadece veri tutar, oyun mantigi yok.
// EnumMap yerine String anahtarli HashMap kullanilir, cunku libGDX Json EnumMap'i okuyamiyor.
public class SaveData {
    public int day;
    public boolean tripTakenToday;
    public int gold;
    public HashMap<String, Integer> ingredientCounts = new HashMap<>();
    public HashMap<String, Integer> potionCounts = new HashMap<>();
    public int unlockedLayerCount;
    public int currentLayerIndex;
    public int[] characterRows;
    public int[] characterCols;
    public ArrayList<String> customerTypes = new ArrayList<>();
}
