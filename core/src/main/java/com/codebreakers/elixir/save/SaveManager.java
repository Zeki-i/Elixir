package com.codebreakers.elixir.save;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.utils.Json;
import com.badlogic.gdx.utils.JsonWriter;
import com.codebreakers.elixir.model.Customer;
import com.codebreakers.elixir.model.CustomerGenerator;
import com.codebreakers.elixir.model.CustomerType;
import com.codebreakers.elixir.model.Forest;
import com.codebreakers.elixir.model.GameSession;
import com.codebreakers.elixir.model.IngredientType;
import com.codebreakers.elixir.model.Inventory;
import com.codebreakers.elixir.model.PotionType;

import java.util.ArrayList;
import java.util.List;

// Tek kayit yuvasi: her kayit ayni JSON dosyasinin ustune yazilir.
public class SaveManager {
    public static final String SAVE_FILE = "elixir_save.json";

    private Json json;

    public SaveManager() {
        json = new Json();
        json.setOutputType(JsonWriter.OutputType.json);
        json.setUsePrototypes(false);
        json.setIgnoreUnknownFields(true);
        // Map ve listelerin icindeki degerlerin tipini Json'a bildir.
        json.setElementType(SaveData.class, "ingredientCounts", Integer.class);
        json.setElementType(SaveData.class, "potionCounts", Integer.class);
        json.setElementType(SaveData.class, "customerTypes", String.class);
    }

    private FileHandle getFile() {
        return Gdx.files.local(SAVE_FILE);
    }

    public boolean save(GameSession session) {
        try {
            SaveData data = toSaveData(session);
            getFile().writeString(json.prettyPrint(data), false);
            return true;
        } catch (Exception e) {
            Gdx.app.error("SaveManager", "Could not save the game", e);
            return false;
        }
    }

    public GameSession load() {
        if (!hasSave()) {
            return null;
        }
        try {
            SaveData data = json.fromJson(SaveData.class, getFile());
            if (data == null) {
                return null;
            }
            return fromSaveData(data);
        } catch (Exception e) {
            Gdx.app.error("SaveManager", "Could not load the game", e);
            return null;
        }
    }

    public boolean hasSave() {
        return getFile().exists();
    }

    public SaveData toSaveData(GameSession session) {
        SaveData data = new SaveData();
        data.day = session.getDayCycle().getCurrentDay();
        data.tripTakenToday = session.getDayCycle().isTripTakenToday();
        data.gold = session.getPlayer().getGold();

        Inventory inventory = session.getPlayer().getInventory();
        for (IngredientType type : IngredientType.values()) {
            data.ingredientCounts.put(type.name(), inventory.getIngredientCount(type));
        }
        for (PotionType type : PotionType.values()) {
            data.potionCounts.put(type.name(), inventory.getPotionCount(type));
        }

        Forest forest = session.getForest();
        data.unlockedLayerCount = forest.getUnlockedLayerCount();
        data.currentLayerIndex = forest.getCurrentLayerIndex();
        data.characterRows = new int[Forest.LAYER_COUNT];
        data.characterCols = new int[Forest.LAYER_COUNT];
        for (int i = 0; i < Forest.LAYER_COUNT; i++) {
            data.characterRows[i] = forest.getLayer(i).getCharacterRow();
            data.characterCols[i] = forest.getLayer(i).getCharacterCol();
        }

        for (Customer customer : session.getShop().getTodaysCustomers()) {
            data.customerTypes.add(customer.getType().name());
        }
        return data;
    }

    public GameSession fromSaveData(SaveData data) {
        GameSession session = new GameSession();
        session.getDayCycle().restore(data.day, data.tripTakenToday);
        session.getPlayer().setGold(data.gold);

        Inventory inventory = session.getPlayer().getInventory();
        if (data.ingredientCounts != null) {
            for (IngredientType type : IngredientType.values()) {
                Integer count = data.ingredientCounts.get(type.name());
                if (count != null && count > 0) {
                    inventory.addIngredient(type, count);
                }
            }
        }
        if (data.potionCounts != null) {
            for (PotionType type : PotionType.values()) {
                Integer count = data.potionCounts.get(type.name());
                if (count != null && count > 0) {
                    inventory.addPotions(type, count);
                }
            }
        }

        Forest forest = session.getForest();
        forest.restoreLayers(data.unlockedLayerCount, data.characterRows, data.characterCols);
        forest.switchToLayer(data.currentLayerIndex);

        // Musteriler kaydedilen tiplerinden yeniden olusturulur; bilinmeyen tip atlanir.
        List<Customer> customers = new ArrayList<>();
        if (data.customerTypes != null) {
            for (String typeName : data.customerTypes) {
                try {
                    customers.add(CustomerGenerator.createCustomer(CustomerType.valueOf(typeName)));
                } catch (IllegalArgumentException e) {
                    // bilinmeyen musteri tipi: atla
                }
            }
        }
        session.getShop().restoreCustomers(customers);
        return session;
    }
}
