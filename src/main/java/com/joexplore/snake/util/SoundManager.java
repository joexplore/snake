package com.joexplore.snake.util;

import javafx.scene.media.AudioClip;

import java.net.URL;

/**
 * Optional sound helper. Missing files are ignored safely.
 */
public final class SoundManager {

    private static final AudioClip EAT = load("eat.wav");
    private static final AudioClip COLLISION = load("collision.wav");
    private static final AudioClip CLICK = load("click.wav");

    private SoundManager() {
    }

    public static void playEat() {
        play(EAT);
    }

    public static void playCollision() {
        play(COLLISION);
    }

    public static void playClick() {
        play(CLICK);
    }

    private static AudioClip load(String fileName) {
        URL url = SoundManager.class.getResource("/com/joexplore/snake/sounds/" + fileName);
        if (url == null) {
            return null;
        }
        try {
            return new AudioClip(url.toExternalForm());
        } catch (Exception ignored) {
            return null;
        }
    }

    private static void play(AudioClip clip) {
        if (clip != null) {
            clip.play();
        }
    }
}

