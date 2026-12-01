package com.codebreakers.elixir.view;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextTooltip;
import com.badlogic.gdx.scenes.scene2d.utils.ChangeListener;
import com.badlogic.gdx.utils.Scaling;
import com.codebreakers.elixir.model.Customer;

// Musteri karti: koyu kahve cerceve icinde bej hap.
//   [portre] Isim            [Sell]
//            (iksir balonu)  30 (altin)
public class CustomerCard extends Table {

    public CustomerCard(final Customer customer, boolean inStock, Assets assets, final CustomerPanel panel) {
        setBackground(assets.panel(Assets.BROWN));
        pad(7f);

        Table inner = new Table();
        inner.setBackground(assets.pillFill(Assets.CARD));

        // Portre: yuvarlak cerceveli PNG olmali (resmin kendisi yuvarlak)
        Image portrait = new Image(assets.getCustomerPortrait(customer.getType()));
        portrait.setScaling(Scaling.fit);
        inner.add(portrait).size(66f).padRight(8f);

        Table info = new Table();

        // Ust satir: isim ve Sell butonu
        info.add(new Label(customer.getName(), assets.getSkin(), "brownBig")).left().expandX();
        TextButton sellButton = new TextButton("Sell", assets.getSkin(), "sell");
        sellButton.setDisabled(!inStock);
        sellButton.addListener(new ChangeListener() {
            @Override
            public void changed(ChangeEvent event, Actor actor) {
                panel.onSell(customer);
            }
        });
        info.add(sellButton).width(74f).height(36f).padBottom(2f).row();

        // Alt satir: istenen iksir balonu ve odeme
        Table bubble = new Table();
        bubble.setBackground(assets.bubble());
        Image potionIcon = new Image(assets.getPotionIcon(customer.getRequestedPotion()));
        potionIcon.setScaling(Scaling.fit);
        bubble.add(potionIcon).size(18f).padRight(4f);
        String potionName = customer.getRequestedPotion().getDisplayName().replace(" Potion", "");
        bubble.add(new Label(potionName, assets.getSkin(), "brownSmall"));
        info.add(bubble).left().height(32f);

        Table price = new Table();
        price.add(new Label("" + customer.getPayment(), assets.getSkin(), "brownSmall")).padRight(4f);
        Image coin = new Image(assets.get("coin"));
        coin.setScaling(Scaling.fit);
        price.add(coin).size(16f);
        info.add(price);

        inner.add(info).expand().fillX();
        add(inner).expand().fill();

        // Kartin uzerine gelince musterinin konusmasi gorunur.
        addListener(new TextTooltip("\"" + customer.getDialogue() + "\"", assets.getSkin()));
    }
}
