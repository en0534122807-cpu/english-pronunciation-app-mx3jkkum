package com.generated.app;

import android.content.Context;
import android.content.SharedPreferences;
import android.speech.tts.TextToSpeech;
import java.util.Locale;

public class TtsManager {
    private static TtsManager instance;
    private TextToSpeech tts;
    private boolean isInitialized = false;

    private TtsManager(Context context) {
        tts = new TextToSpeech(context.getApplicationContext(), status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(Locale.US);
                isInitialized = true;
                applySettings(context);
            }
        });
    }

    public static synchronized TtsManager getInstance(Context context) {
        if (instance == null) {
            instance = new TtsManager(context);
        }
        return instance;
    }

    public void speak(String text) {
        if (isInitialized && text != null && !text.isEmpty()) {
            tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, null);
        }
    }

    public void applySettings(Context context) {
        if (!isInitialized) return;
        SharedPreferences prefs = context.getSharedPreferences("app_prefs", Context.MODE_PRIVATE);
        float rate = prefs.getFloat("speech_rate", 1.0f);
        float pitch = prefs.getFloat("speech_pitch", 1.0f);
        tts.setSpeechRate(rate);
        tts.setPitch(pitch);
    }

    public void shutdown() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
            tts = null;
            isInitialized = false;
            instance = null;
        }
    }
}
