package com.example.pz13;


import android.app.Service;
import android.content.Intent;
import android.media.MediaPlayer;
import android.os.IBinder;

public class MediaService extends Service {
    MediaPlayer ambientMediaPlayer;
    private boolean isPaused = false;

    @Override
    public IBinder onBind(Intent intent) {
        throw new UnsupportedOperationException("Not yet implemented");
    }

    @Override
    public void onCreate(){
        ambientMediaPlayer = MediaPlayer.create(this, R.raw.music);
        ambientMediaPlayer.setLooping(true);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId){
        if (intent != null && intent.getAction() != null) {
            if (intent.getAction().equals("PAUSE")) {
                pauseMusic();
            } else if (intent.getAction().equals("RESUME")) {
                resumeMusic();
            }
        } else {

            if (!ambientMediaPlayer.isPlaying() && !isPaused) {
                ambientMediaPlayer.start();
            }
        }
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        if (ambientMediaPlayer != null) {
            if (ambientMediaPlayer.isPlaying()) {
                ambientMediaPlayer.stop();
            }
            ambientMediaPlayer.release();
            ambientMediaPlayer = null;
        }
    }


    public void pauseMusic() {
        if (ambientMediaPlayer != null && ambientMediaPlayer.isPlaying()) {
            ambientMediaPlayer.pause();
            isPaused = true;
        }
    }


    public void resumeMusic() {
        if (ambientMediaPlayer != null && !ambientMediaPlayer.isPlaying() && isPaused) {
            ambientMediaPlayer.start();
            isPaused = false;
        }
    }
}