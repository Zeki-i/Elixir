package com.codebreakers.elixir.view;

import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.Align;
import com.codebreakers.elixir.model.Customer;
import com.codebreakers.elixir.model.CustomerGenerator;
import com.codebreakers.elixir.model.GameSession;

import java.util.List;

// 8 musteri yuvasi, 4'erli iki satir. Bos yuvalar "Empty Slot" olarak gosterilir.
public class CustomerPanel extends Table {
    private static final float CARD_WIDTH = 292f;
    private static final float CARD_HEIGHT = 96f;

    private Assets assets;
    private GameSession session;
    private AlchemyShopScreen screen;

    public CustomerPanel(Assets assets, GameSession session, AlchemyShopScreen screen) {
        this.assets = assets;
        this.session = session;
        this.screen = screen;
        refresh();
    }

    public void refresh() {
        clearChildren();
        List<Customer> customers = session.getShop().getTodaysCustomers();
        for (int i = 0; i < CustomerGenerator.MAX_CUSTOMERS; i++) {
            if (i < customers.size()) {
                Customer customer = customers.get(i);
                boolean inStock = session.getShop().canServe(customer, session.getPlayer());
                add(new CustomerCard(customer, inStock, assets, this))
                        .size(CARD_WIDTH, CARD_HEIGHT).pad(5f, 8f, 5f, 8f);
            } else {
                Table empty = new Table();
                empty.setBackground(assets.panel(Assets.BROWN));
                Label label = new Label("Empty Slot", assets.getSkin(), "cream");
                label.setAlignment(Align.center);
                empty.add(label);
                add(empty).size(CARD_WIDTH, CARD_HEIGHT).pad(5f, 8f, 5f, 8f);
            }
            if (i == 3) {
                row();
            }
        }
    }

    public void onSell(Customer customer) {
        screen.sellTo(customer);
    }
}
