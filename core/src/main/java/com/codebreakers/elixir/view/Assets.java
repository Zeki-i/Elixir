package com.codebreakers.elixir.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.g2d.freetype.FreeTypeFontGenerator;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.scenes.scene2d.ui.TextTooltip;
import com.badlogic.gdx.scenes.scene2d.ui.Window;
import com.badlogic.gdx.scenes.scene2d.utils.Drawable;
import com.badlogic.gdx.scenes.scene2d.utils.NinePatchDrawable;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.codebreakers.elixir.model.CustomerType;
import com.codebreakers.elixir.model.IngredientType;
import com.codebreakers.elixir.model.PotionType;

import java.util.HashMap;
import java.util.Locale;

public class Assets {
    public static final Color BACKGROUND = Color.valueOf("1b1030");
    public static final Color PANEL = Color.valueOf("2b1d47");
    public static final Color PANEL_LIGHT = Color.valueOf("3d2a63");
    public static final Color PANEL_DARK = Color.valueOf("150b26");
    public static final Color GOLD = Color.valueOf("e8b84a");
    public static final Color GREEN = Color.valueOf("3f9b5a");
    public static final Color RED = Color.valueOf("c4483e");
    public static final Color PURPLE = Color.valueOf("6a48b0");
    public static final Color GREY = Color.valueOf("4a4458");
    public static final Color TEXT = Color.valueOf("f2e9ff");
    public static final Color DIM = Color.valueOf("8f84a8");

    // Dukkan musteri alani renkleri
    public static final Color BROWN = Color.valueOf("3b2b23");
    public static final Color BEIGE = Color.valueOf("c8b892");
    public static final Color CARD = Color.valueOf("d8c8a2");
    public static final Color CREAM = Color.valueOf("f0e4c8");
    public static final Color NAVY = Color.valueOf("231b3f");

    private static final String[] IMAGE_NAMES = {
        "wild_herb", "magic_mushroom", "bat_wing", "phoenix_feather", "golden_flower",
        "growth_potion", "dream_potion", "fire_potion", "love_potion", "beauty_potion",
        "dwarf", "goblin", "dragon", "eros", "ugly_witch",
        "alchemist", "stone", "tower", "crystal_full", "crystal_empty",
        "lock", "chest", "diamond", "animal_attack",
        "lore_aethelgard", "lore_stone", "gameover",
        "menu_bg", "menu_title", "coin", "backpack", "trees",
        "flask", "bottle", "moon", "cauldron", "paw", "info", "gem", "tap", "return", "calendar", "save", "menu", "next_arrow"
    };

    private HashMap<String, Texture> textures = new HashMap<>();
    private Texture roundTexture;
    private Texture whiteTexture;
    private NinePatch roundPatch;
    private Texture pillTexture;
    private NinePatch pillPatch;
    private Texture pillFillTexture;
    private NinePatch pillFillPatch;
    private Texture bubbleTexture;
    private NinePatch bubblePatch;
    private Texture buttonTexture;
    private NinePatch buttonPatch;
    private Texture buttonDarkTexture;
    private NinePatch buttonDarkPatch;
    private Texture circleTexture;
    private Texture chipTexture;
    private NinePatch chipPatch;
    private Texture outlineTexture;
    private NinePatch outlinePatch;
    // Orman ekrani
    private Texture panelGoldTexture;
    private NinePatch panelGoldPatch;
    private Texture cardGoldTexture;
    private NinePatch cardGoldPatch;
    private Texture warnTexture;
    private NinePatch warnPatch;
    private Texture tileTexture;
    private NinePatch tilePatch;
    private Texture glowTexture;
    private Texture diamondLineTexture;
    private Texture brushTexture;
    // Tur sonu penceresi (Animal Attack / Out of Energy)
    private Texture frameOrangeTexture;
    private Texture frameNavyTexture;
    private Texture frameCreamTexture;
    private Texture itemCircleTexture;
    private Texture dashTexture;
    private Skin skin;

    public BitmapFont smallFont;
    public BitmapFont normalFont;
    public BitmapFont boldFont;
    public BitmapFont bigFont;
    public BitmapFont titleFont;
    public BitmapFont menuFont;
    public BitmapFont serifFont;
    public BitmapFont numberFont;
    public BitmapFont headlineFont;
    public BitmapFont antonFont;
    public BitmapFont pauseTitleFont;
    public BitmapFont pauseButtonFont;
    public BitmapFont readingFont;
    public BitmapFont loreFont;
    public BitmapFont loreTitleFont;
    public BitmapFont loreHeaderFont;

    public void load() {
        for (String name : IMAGE_NAMES) {
            Texture texture = new Texture(Gdx.files.internal("images/" + name + ".png"));
            texture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
            textures.put(name, texture);
        }

        roundTexture = new Texture(Gdx.files.internal("ui/round.png"));
        roundTexture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        roundPatch = new NinePatch(roundTexture, 14, 14, 14, 14);

        whiteTexture = new Texture(Gdx.files.internal("ui/white.png"));

        // Ana menudeki hap seklindeki butonlarin zemini (beyaz ic, siyah cerceve).
        pillTexture = new Texture(Gdx.files.internal("ui/pill.png"));
        pillTexture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        pillPatch = new NinePatch(pillTexture, 30, 30, 29, 29);

        // Musteri kartinin icindeki cercevesiz hap ve iksir istegi balonu.
        pillFillTexture = new Texture(Gdx.files.internal("ui/pill_fill.png"));
        pillFillTexture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        pillFillPatch = new NinePatch(pillFillTexture, 30, 30, 29, 29);
        bubbleTexture = new Texture(Gdx.files.internal("ui/bubble.png"));
        bubbleTexture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        bubblePatch = new NinePatch(bubbleTexture, 24, 16, 15, 15);

        // Cerceveli kucuk butonlar (Sell): acik hali ve kapali hali icin iki ayri zemin.
        buttonTexture = new Texture(Gdx.files.internal("ui/button.png"));
        buttonTexture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        buttonPatch = new NinePatch(buttonTexture, 12, 12, 12, 12);
        buttonDarkTexture = new Texture(Gdx.files.internal("ui/button_dark.png"));
        buttonDarkTexture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        buttonDarkPatch = new NinePatch(buttonDarkTexture, 12, 12, 12, 12);

        // Malzeme ikonlarinin arkasindaki daire (beyaz ic, gri cerceve).
        circleTexture = new Texture(Gdx.files.internal("ui/circle.png"));
        circleTexture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);

        // Tarif malzemesi "chip"i (hap) ve ici bos cerceveli buton zemini (Brew, End day).
        chipTexture = new Texture(Gdx.files.internal("ui/chip.png"));
        chipTexture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        chipPatch = new NinePatch(chipTexture, 16, 16, 15, 15);
        outlineTexture = new Texture(Gdx.files.internal("ui/outline.png"));
        outlineTexture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        outlinePatch = new NinePatch(outlineTexture, 12, 12, 12, 12);

        // Orman ekrani: renkleri resmin icinde olan cerceveler (boyanmadan kullanilir)
        panelGoldTexture = loadLinear("ui/panel_gold.png");
        panelGoldPatch = new NinePatch(panelGoldTexture, 17, 17, 17, 17);
        cardGoldTexture = loadLinear("ui/card_gold.png");
        cardGoldPatch = new NinePatch(cardGoldTexture, 12, 12, 12, 12);
        warnTexture = loadLinear("ui/warn.png");
        warnPatch = new NinePatch(warnTexture, 12, 12, 12, 12);
        tileTexture = loadLinear("ui/tile.png");
        tilePatch = new NinePatch(tileTexture, 9, 9, 9, 9);
        glowTexture = loadLinear("ui/glow.png");
        diamondLineTexture = loadLinear("ui/diamond_line.png");
        brushTexture = loadLinear("ui/brush.png");
        frameOrangeTexture = loadLinear("ui/frame_orange.png");
        frameNavyTexture = loadLinear("ui/frame_navy.png");
        frameCreamTexture = loadLinear("ui/frame_cream.png");
        itemCircleTexture = loadLinear("ui/item_circle.png");
        dashTexture = new Texture(Gdx.files.internal("ui/dash_v.png"));

        createFonts();
        createSkin();
    }

    private Texture loadLinear(String path) {
        Texture texture = new Texture(Gdx.files.internal(path));
        texture.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        return texture;
    }

    private void createFonts() {
        // Fonta eklenen ekstra karakterler: eksi, uzun tire, carpi, orta nokta, madde imi
        String extraChars = FreeTypeFontGenerator.DEFAULT_CHARS + "\u2212\u2013\u00d7\u00b7\u2022";

        FreeTypeFontGenerator regular = new FreeTypeFontGenerator(Gdx.files.internal("fonts/DejaVuSans.ttf"));
        FreeTypeFontGenerator.FreeTypeFontParameter param = new FreeTypeFontGenerator.FreeTypeFontParameter();
        param.characters = extraChars;
        param.minFilter = Texture.TextureFilter.Linear;
        param.magFilter = Texture.TextureFilter.Linear;

        param.size = 14;
        smallFont = regular.generateFont(param);
        param.size = 17;
        normalFont = regular.generateFont(param);
        // Tutorial metni icin biraz daha buyuk duz yazi
        param.size = 20;
        readingFont = regular.generateFont(param);
        // Lore: renk isaretli ([#renk]...[]) govde metni ve buyuk sayfa basligi
        param.size = 19;
        loreFont = regular.generateFont(param);
        loreFont.getData().markupEnabled = true;
        param.size = 38;
        loreTitleFont = regular.generateFont(param);
        regular.dispose();

        FreeTypeFontGenerator bold = new FreeTypeFontGenerator(Gdx.files.internal("fonts/DejaVuSans-Bold.ttf"));
        param.size = 17;
        boldFont = bold.generateFont(param);
        param.size = 24;
        bigFont = bold.generateFont(param);
        param.size = 44;
        numberFont = bold.generateFont(param);
        bold.dispose();

        // Ana menu butonlari icin dar ve kalin font.
        FreeTypeFontGenerator menu = new FreeTypeFontGenerator(Gdx.files.internal("fonts/Anton-Regular.ttf"));
        param.size = 26;
        menuFont = menu.generateFont(param);
        // Game Over basligi ve metni
        param.size = 64;
        headlineFont = menu.generateFont(param);
        param.size = 22;
        antonFont = menu.generateFont(param);
        menu.dispose();

        FreeTypeFontGenerator serif = new FreeTypeFontGenerator(Gdx.files.internal("fonts/DejaVuSerif-Bold.ttf"));
        // Orman panellerinin basliklari (ENERGY, TODAY'S FINDINGS)
        param.size = 20;
        serifFont = serif.generateFont(param);
        // Pause menusu: PAUSED basligi ve buton yazilari
        param.size = 40;
        pauseTitleFont = serif.generateFont(param);
        param.size = 26;
        pauseButtonFont = serif.generateFont(param);
        param.size = 56;
        loreHeaderFont = serif.generateFont(param);
        param.size = 60;
        param.borderWidth = 2;
        param.borderColor = Color.valueOf("5a2d0c");
        titleFont = serif.generateFont(param);
        serif.dispose();
    }

    private void createSkin() {
        skin = new Skin();

        skin.add("default", new Label.LabelStyle(normalFont, TEXT));
        skin.add("small", new Label.LabelStyle(smallFont, TEXT));
        skin.add("dim", new Label.LabelStyle(smallFont, DIM));
        skin.add("bold", new Label.LabelStyle(boldFont, TEXT));
        skin.add("gold", new Label.LabelStyle(boldFont, GOLD));
        skin.add("red", new Label.LabelStyle(smallFont, Color.valueOf("ff8a80")));
        skin.add("big", new Label.LabelStyle(bigFont, TEXT));
        skin.add("title", new Label.LabelStyle(titleFont, GOLD));
        skin.add("brownHeader", new Label.LabelStyle(bigFont, BROWN));
        skin.add("brownBig", new Label.LabelStyle(bigFont, BROWN));
        skin.add("brown", new Label.LabelStyle(boldFont, BROWN));
        skin.add("brownSmall", new Label.LabelStyle(smallFont, BROWN));
        skin.add("cream", new Label.LabelStyle(bigFont, CREAM));
        skin.add("creamBold", new Label.LabelStyle(boldFont, CREAM));
        skin.add("creamSmall", new Label.LabelStyle(smallFont, CREAM));
        skin.add("redSmall", new Label.LabelStyle(smallFont, Color.valueOf("f08a70")));
        skin.add("goldSerif", new Label.LabelStyle(serifFont, Color.valueOf("c8a060")));
        skin.add("blueBig", new Label.LabelStyle(numberFont, Color.valueOf("5ab8e8")));
        // Aether Tower penceresi (krem zemin) ve Game Over ekrani
        skin.add("brownSerif", new Label.LabelStyle(serifFont, Color.valueOf("1e1610")));
        skin.add("brownNumber", new Label.LabelStyle(numberFont, Color.valueOf("1e1610")));
        skin.add("brownText", new Label.LabelStyle(normalFont, Color.valueOf("4a3d30")));
        skin.add("brownMuted", new Label.LabelStyle(normalFont, Color.valueOf("6b5d48")));
        skin.add("headline", new Label.LabelStyle(headlineFont, Color.valueOf("f6f1e7")));
        skin.add("antonLarge", new Label.LabelStyle(menuFont, Color.valueOf("f6f1e7")));
        skin.add("pauseTitle", new Label.LabelStyle(pauseTitleFont, Color.valueOf("15110d")));
        skin.add("readingDark", new Label.LabelStyle(readingFont, Color.valueOf("15110d")));
        skin.add("loreHeader", new Label.LabelStyle(loreHeaderFont, Color.valueOf("f2c94c")));
        skin.add("loreBigTitle", new Label.LabelStyle(loreTitleFont, Color.valueOf("4a3a1a")));
        skin.add("loreBody", new Label.LabelStyle(loreFont, Color.valueOf("2a2016")));
        skin.add("loreCaption", new Label.LabelStyle(boldFont, Color.valueOf("5a4520")));
        skin.add("pauseSub", new Label.LabelStyle(pauseButtonFont, Color.valueOf("15110d")));
        skin.add("tripTitle", new Label.LabelStyle(headlineFont, Color.valueOf("ecdcb8")));
        skin.add("antonDark", new Label.LabelStyle(antonFont, Color.valueOf("15110d")));
        skin.add("lostLabel", new Label.LabelStyle(menuFont, Color.valueOf("e03a2a")));
        skin.add("addedLabel", new Label.LabelStyle(menuFont, Color.valueOf("5cbf6a")));
        skin.add("countDark", new Label.LabelStyle(normalFont, Color.valueOf("15110d")));
        skin.add("antonText", new Label.LabelStyle(antonFont, Color.valueOf("f6f1e7")));
        skin.add("creamDim", new Label.LabelStyle(smallFont, Color.valueOf("b8ab92")));

        skin.add("default", makeButtonStyle(PURPLE, normalFont));
        skin.add("green", makeButtonStyle(GREEN, normalFont));
        skin.add("red", makeButtonStyle(RED, normalFont));
        skin.add("gold", makeButtonStyle(Color.valueOf("b5862a"), boldFont));
        skin.add("big", makeButtonStyle(GREEN, bigFont));
        skin.add("menu", makeButtonStyle(PURPLE, bigFont));
        skin.add("menuRed", makeButtonStyle(RED, bigFont));
        skin.add("menuPill", makePillStyle(Color.valueOf("dccdf2")));
        skin.add("menuPillYellow", makePillStyle(Color.valueOf("fbe18a")));
        skin.add("sell", makeSellStyle());
        skin.add("forest", makeForestStyle());
        skin.add("outlineGold", makeOutlineStyle());
        TextButton.TextButtonStyle pausePill = makePillStyle(Color.valueOf("fbe18a"));
        pausePill.font = pauseButtonFont;
        skin.add("pausePill", pausePill);
        skin.add("stoneNo", makeStoneNoStyle());
        skin.add("stoneBuy", makeStoneBuyStyle());

        Window.WindowStyle windowStyle = new Window.WindowStyle(bigFont, GOLD, panel(PANEL_DARK));
        windowStyle.stageBackground = solid(new Color(0f, 0f, 0f, 0.6f));
        skin.add("default", windowStyle);

        TextTooltip.TextTooltipStyle tooltipStyle = new TextTooltip.TextTooltipStyle(
                new Label.LabelStyle(smallFont, TEXT), panel(Color.valueOf("0d0718")));
        skin.add("default", tooltipStyle);
    }

    private TextButton.TextButtonStyle makeButtonStyle(Color color, BitmapFont font) {
        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.up = panel(color);
        style.over = panel(new Color(color).lerp(Color.WHITE, 0.15f));
        style.down = panel(new Color(color).lerp(Color.BLACK, 0.25f));
        style.disabled = panel(GREY);
        style.font = font;
        style.fontColor = TEXT;
        style.disabledFontColor = DIM;
        return style;
    }

    // Ana menu butonu: renkli hap, siyah cerceve, siyah yazi.
    private TextButton.TextButtonStyle makePillStyle(Color color) {
        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.up = pill(color);
        style.over = pill(new Color(color).lerp(Color.WHITE, 0.35f));
        style.down = pill(new Color(color).lerp(Color.BLACK, 0.15f));
        style.disabled = pill(Color.valueOf("8e86a3"));
        style.font = menuFont;
        style.fontColor = Color.BLACK;
        style.disabledFontColor = Color.valueOf("3a3446");
        return style;
    }

    // Musteri kartindaki Sell butonu: yesil zemin, koyu yesil cerceve ve yazi.
    // Stok yoksa koyu lacivert zemin, daha acik cerceve, gri yazi.
    private TextButton.TextButtonStyle makeSellStyle() {
        Color green = Color.valueOf("6fbb72");
        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.up = framed(green);
        style.over = framed(new Color(green).lerp(Color.WHITE, 0.2f));
        style.down = framed(new Color(green).lerp(Color.BLACK, 0.15f));
        style.disabled = framedDark(Color.valueOf("474660"));
        style.font = boldFont;
        style.fontColor = Color.valueOf("2e5b31");
        style.disabledFontColor = Color.valueOf("a6a4b6");
        return style;
    }

    // Go to forest butonu: altin sarisi zemin, kahverengi yazi; gidilemiyorsa kararir.
    private TextButton.TextButtonStyle makeForestStyle() {
        Color gold = Color.valueOf("d8b25a");
        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.up = framed(gold);
        style.over = framed(new Color(gold).lerp(Color.WHITE, 0.2f));
        style.down = framed(new Color(gold).lerp(Color.BLACK, 0.15f));
        style.disabled = framed(new Color(gold).lerp(Color.BLACK, 0.6f));
        style.font = boldFont;
        style.fontColor = BROWN;
        style.disabledFontColor = Color.valueOf("6b5d44");
        return style;
    }

    // Ici bos, altin cerceveli buton (Brew, End day); kapaliyken gri cerceve.
    private TextButton.TextButtonStyle makeOutlineStyle() {
        Color gold = Color.valueOf("d8b25a");
        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.up = outline(gold);
        style.over = outline(new Color(gold).lerp(Color.WHITE, 0.35f));
        style.down = outline(new Color(gold).lerp(Color.BLACK, 0.25f));
        style.disabled = outline(Color.valueOf("4a4560"));
        style.font = boldFont;
        style.fontColor = CREAM;
        style.disabledFontColor = Color.valueOf("6f6a85");
        return style;
    }

    // Aether Tower penceresi: "Not yet" (krem ic, kahverengi-altin cerceve)
    private TextButton.TextButtonStyle makeStoneNoStyle() {
        Color border = Color.valueOf("a88d55");
        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.up = outline(border);
        style.over = outline(new Color(border).lerp(Color.BLACK, 0.2f));
        style.down = outline(new Color(border).lerp(Color.BLACK, 0.4f));
        style.font = boldFont;
        style.fontColor = Color.valueOf("1e1610");
        return style;
    }

    // Aether Tower penceresi: "Buy the stone" (altin zemin, koyu cerceve)
    private TextButton.TextButtonStyle makeStoneBuyStyle() {
        Color gold = Color.valueOf("c9a75a");
        TextButton.TextButtonStyle style = new TextButton.TextButtonStyle();
        style.up = framed(gold);
        style.over = framed(new Color(gold).lerp(Color.WHITE, 0.2f));
        style.down = framed(new Color(gold).lerp(Color.BLACK, 0.15f));
        style.font = boldFont;
        style.fontColor = Color.valueOf("1e1610");
        return style;
    }

    public Drawable chip(Color color) {
        NinePatchDrawable drawable = new NinePatchDrawable(chipPatch);
        drawable.setLeftWidth(3f);
        drawable.setRightWidth(9f);
        drawable.setTopHeight(2f);
        drawable.setBottomHeight(2f);
        return drawable.tint(color);
    }

    public Drawable outline(Color color) {
        NinePatchDrawable drawable = new NinePatchDrawable(outlinePatch);
        drawable.setLeftWidth(10f);
        drawable.setRightWidth(10f);
        drawable.setTopHeight(4f);
        drawable.setBottomHeight(4f);
        return drawable.tint(color);
    }

    public Drawable circle(Color color) {
        return new TextureRegionDrawable(new TextureRegion(circleTexture)).tint(color);
    }

    // Beyaz ic + gri cerceve: renge boyaninca cerceve icten koyu olur.
    public Drawable framed(Color color) {
        NinePatchDrawable drawable = new NinePatchDrawable(buttonPatch);
        drawable.setLeftWidth(8f);
        drawable.setRightWidth(8f);
        drawable.setTopHeight(4f);
        drawable.setBottomHeight(4f);
        return drawable.tint(color);
    }

    // Gri ic + beyaz cerceve: renge boyaninca cerceve icten acik olur.
    public Drawable framedDark(Color color) {
        NinePatchDrawable drawable = new NinePatchDrawable(buttonDarkPatch);
        drawable.setLeftWidth(8f);
        drawable.setRightWidth(8f);
        drawable.setTopHeight(4f);
        drawable.setBottomHeight(4f);
        return drawable.tint(color);
    }

    public Drawable pillFill(Color color) {
        NinePatchDrawable drawable = new NinePatchDrawable(pillFillPatch);
        drawable.setLeftWidth(10f);
        drawable.setRightWidth(18f);
        drawable.setTopHeight(4f);
        drawable.setBottomHeight(4f);
        return drawable.tint(color);
    }

    public Drawable bubble() {
        NinePatchDrawable drawable = new NinePatchDrawable(bubblePatch);
        drawable.setLeftWidth(14f);
        drawable.setRightWidth(8f);
        drawable.setTopHeight(2f);
        drawable.setBottomHeight(2f);
        return drawable;
    }

    public Drawable pill(Color color) {
        NinePatchDrawable drawable = new NinePatchDrawable(pillPatch);
        drawable.setLeftWidth(18f);
        drawable.setRightWidth(18f);
        drawable.setTopHeight(4f);
        drawable.setBottomHeight(4f);
        return drawable.tint(color);
    }

    public Drawable panel(Color color) {
        NinePatchDrawable drawable = new NinePatchDrawable(roundPatch);
        drawable.setLeftWidth(10f);
        drawable.setRightWidth(10f);
        drawable.setTopHeight(6f);
        drawable.setBottomHeight(6f);
        return drawable.tint(color);
    }

    // Altin cerceveli koyu panel (orman ekrani)
    public Drawable goldFrame() {
        NinePatchDrawable drawable = new NinePatchDrawable(panelGoldPatch);
        drawable.setLeftWidth(14f);
        drawable.setRightWidth(14f);
        drawable.setTopHeight(12f);
        drawable.setBottomHeight(12f);
        return drawable;
    }

    // Su anki layer'in karti: kalin altin cerceve
    public Drawable goldCard() {
        NinePatchDrawable drawable = new NinePatchDrawable(cardGoldPatch);
        drawable.setLeftWidth(8f);
        drawable.setRightWidth(8f);
        drawable.setTopHeight(6f);
        drawable.setBottomHeight(6f);
        return drawable;
    }

    // Kirmizi cerceveli uyari kutusu
    public Drawable warnBox() {
        NinePatchDrawable drawable = new NinePatchDrawable(warnPatch);
        drawable.setLeftWidth(10f);
        drawable.setRightWidth(10f);
        drawable.setTopHeight(8f);
        drawable.setBottomHeight(8f);
        return drawable;
    }

    public NinePatch getTilePatch() {
        return tilePatch;
    }

    public Texture getGlowTexture() {
        return glowTexture;
    }

    public Texture getDiamondLine() {
        return diamondLineTexture;
    }

    // Sari cerceveli kart; renk: "orange", "navy" ya da "cream" (renkler resmin icinde)
    public Drawable yellowFrame(String color) {
        Texture texture = frameCreamTexture;
        if ("orange".equals(color)) {
            texture = frameOrangeTexture;
        } else if ("navy".equals(color)) {
            texture = frameNavyTexture;
        }
        NinePatchDrawable drawable = new NinePatchDrawable(new NinePatch(texture, 18, 18, 18, 18));
        drawable.setLeftWidth(16f);
        drawable.setRightWidth(16f);
        drawable.setTopHeight(12f);
        drawable.setBottomHeight(12f);
        return drawable;
    }

    public Texture getDashTexture() {
        return dashTexture;
    }

    public Texture getItemCircle() {
        return itemCircleTexture;
    }

    public Texture getBrushTexture() {
        return brushTexture;
    }

    public Texture getCircleTexture() {
        return circleTexture;
    }

    public Drawable solid(Color color) {
        return new TextureRegionDrawable(new TextureRegion(whiteTexture)).tint(color);
    }

    public Texture getWhiteTexture() {
        return whiteTexture;
    }

    public NinePatch getRoundPatch() {
        return roundPatch;
    }

    public Texture get(String name) {
        return textures.get(name);
    }

    public Texture getIngredientIcon(IngredientType type) {
        return get(type.name().toLowerCase(Locale.ROOT));
    }

    public Texture getPotionIcon(PotionType type) {
        return get(type.name().toLowerCase(Locale.ROOT) + "_potion");
    }

    public Texture getCustomerPortrait(CustomerType type) {
        return get(type.name().toLowerCase(Locale.ROOT));
    }

    public Skin getSkin() {
        return skin;
    }

    public void dispose() {
        for (Texture texture : textures.values()) {
            texture.dispose();
        }
        roundTexture.dispose();
        whiteTexture.dispose();
        pillTexture.dispose();
        pillFillTexture.dispose();
        bubbleTexture.dispose();
        buttonTexture.dispose();
        buttonDarkTexture.dispose();
        circleTexture.dispose();
        chipTexture.dispose();
        outlineTexture.dispose();
        panelGoldTexture.dispose();
        cardGoldTexture.dispose();
        warnTexture.dispose();
        tileTexture.dispose();
        glowTexture.dispose();
        diamondLineTexture.dispose();
        brushTexture.dispose();
        frameOrangeTexture.dispose();
        frameNavyTexture.dispose();
        frameCreamTexture.dispose();
        itemCircleTexture.dispose();
        dashTexture.dispose();
        smallFont.dispose();
        normalFont.dispose();
        boldFont.dispose();
        bigFont.dispose();
        titleFont.dispose();
        menuFont.dispose();
        serifFont.dispose();
        numberFont.dispose();
        headlineFont.dispose();
        antonFont.dispose();
        pauseTitleFont.dispose();
        pauseButtonFont.dispose();
        readingFont.dispose();
        loreFont.dispose();
        loreTitleFont.dispose();
        loreHeaderFont.dispose();
        skin.dispose();
    }
}
