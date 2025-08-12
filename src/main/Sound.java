package main;

import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class Sound {

	Clip clip; // used for opening sound files
	URL soundURL[] = new URL[30]; // we will use this array to store sound file path

	public Sound() {
		try {
			soundURL[0] = getClass().getResource("/sound/mainTheme.wav");
			soundURL[1] = getClass().getResource("/sound/coin.wav");
			soundURL[2] = getClass().getResource("/sound/powerup.wav");
			soundURL[3] = getClass().getResource("/sound/unlock.wav");
			soundURL[4] = getClass().getResource("/sound/fanfare.wav");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setFile(int i) {
		try {
			AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
			clip = AudioSystem.getClip();
			clip.open(ais);
		} catch (Exception e) {
			System.err.println("Error setting sound file " + i + ": " + e.getMessage());
			e.printStackTrace();
		}
	}

	public void play() {
		if (clip != null) {
			clip.start();
		} else {
			System.err.println("Clip is not initialized.");
		}
	}
	

	public void loop() {
		if (clip != null) {
			clip.loop(Clip.LOOP_CONTINUOUSLY);
		} else {
			System.err.println("Clip is not initialized.");
		}
	}

	public void stop() {
		if (clip != null) {
			clip.stop();
		} else {
			System.err.println("Clip is not initialized.");
		}
	}
}
