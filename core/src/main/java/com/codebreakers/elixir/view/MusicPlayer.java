package com.codebreakers.elixir.view;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Music;

public class MusicPlayer {
    public static final String MENU = "music/music_menu.ogg";
    public static final String SHOP = "music/music_shop.ogg";
    public static final String FOREST = "music/music_musicbox.ogg";

    private static final float VOLUME = 0.45f;

    private Music music;
    private String currentFile;
    private boolean enabled;

    public MusicPlayer() {
        enabled = true;
    }

    public void play(String file) {
        if (file.equals(currentFile)) {
            return;
        }
        stopCurrent();
        currentFile = file;
        try {
            music = Gdx.audio.newMusic(Gdx.files.internal(file));
            music.setLooping(true);
            music.setVolume(VOLUME);
            if (enabled) {
                music.play();
            }
        } catch (Exception e) {
            Gdx.app.error("MusicPlayer", "Could not play " + file, e);
            music = null;
        }
    }

    public void toggle() {
        enabled = !enabled;
        if (music == null) {
            return;
        }
        if (enabled) {
            music.play();
        } else {
            music.pause();
        }
    }

    public boolean isEnabled() {
        return enabled;
    }

    private void stopCurrent() {
        if (music != null) {
            music.stop();
            music.dispose();
            music = null;
        }
    }

    public void dispose() {
        stopCurrent();
        currentFile = null;
    }
}
