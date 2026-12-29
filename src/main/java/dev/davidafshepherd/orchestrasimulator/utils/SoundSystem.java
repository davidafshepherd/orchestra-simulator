package dev.davidafshepherd.orchestrasimulator.utils;

import javax.sound.midi.Instrument;
import javax.sound.midi.MidiChannel;
import javax.sound.midi.MidiSystem;
import javax.sound.midi.MidiUnavailableException;
import javax.sound.midi.Soundbank;
import javax.sound.midi.Synthesizer;

/** A sound system that plays up to 16 instruments using the default MIDI synthesizer. */
public class SoundSystem {

  /** The maximum number of instruments. */
  public static int MAX_INSTRUMENTS = 16;

  // The different MIDI channels (16 channels).
  private MidiChannel[] midiChannels;

  // The MIDI ID of the instrument in each channel.
  private int[] instruments = new int[MAX_INSTRUMENTS];

  // The last note played on each of the 16 MIDI channels.
  private int[] lastNotes;

  // If silent mode is True, no sounds will be played.
  private boolean silentMode;

  // If text mode is True, messages will be printed to the console.
  private boolean textMode;

  /**
   * Creates a sound system with the default MIDI synthesizer and its instruments.
   *
   * @throws MidiUnavailableException if no synthesizer is installed or available.
   */
  public SoundSystem() throws MidiUnavailableException {
    Synthesizer synth = MidiSystem.getSynthesizer();

    if (synth != null) {
      synth.open();
      midiChannels = synth.getChannels();
      Soundbank soundbank = synth.getDefaultSoundbank();

      if (soundbank != null) {
        Instrument[] instruments = soundbank.getInstruments();
        for (Instrument instrument : instruments) {
          synth.loadInstrument(instrument);
        }
      }
    }

    silentMode = false;
    textMode = false;

    init();
  }

  /** Initialises the sound system, stopping any notes that are currently playing. */
  public void init() {
    // Stop the last note played on each channel.
    if (lastNotes != null) {
      for (int i = 0; i < MAX_INSTRUMENTS; i++) {
        if (lastNotes[i] != 0) {
          stopNote(i, lastNotes[i]);
        }
      }
    }
    // Clear the last note played on each channel.
    lastNotes = new int[MAX_INSTRUMENTS];
    for (int i = 0; i < MAX_INSTRUMENTS; i++) {
      lastNotes[i] = 0;
    }
  }

  /**
   * Assigns an instrument to the sound system.
   *
   * @param instrumentPosition the position of the instrument, between 0 and 15.
   * @param instrument The MIDI ID of the instrument.
   */
  public void setInstrument(int instrumentPosition, int instrument) {
    midiChannels[instrumentPosition].programChange(instrument - 1);
    instruments[instrumentPosition] = instrument;
  }

  /**
   * Plays a note using the instrument at the given position.
   *
   * <p>In silent mode, no sound is played. In text mode, a message is printed to the console.
   *
   * @param instrumentPosition the position of the instrument, between 0 and 15.
   * @param note the MIDI note, between 0 and 127 (where 0 is a rest).
   * @param loudness the volume of the note.
   */
  public void playNote(int instrumentPosition, int note, int loudness) {
    if (!silentMode) {
      if (lastNotes[instrumentPosition] != 0) {
        stopNote(instrumentPosition, lastNotes[instrumentPosition]);
      }
      if (note != 0) {
        midiChannels[instrumentPosition].noteOn(note, loudness);
      }
      lastNotes[instrumentPosition] = note;
    }

    if (textMode) {
      if (note != 0) {
        System.out.println(
            "Playing note " + note + " on instrument " + instruments[instrumentPosition]);
      } else {
        System.out.println("Silent on instrument " + instruments[instrumentPosition]);
      }
    }
  }

  /**
   * Stops playing the note for the instrument at the given position immediately.
   *
   * @param instrumentPosition the position of the instrument, between 0 and 15.
   * @param note the MIDI note, between 0 and 127 (where 0 is a rest).
   */
  private void stopNote(int instrumentPosition, int note) {
    if (!silentMode) {
      midiChannels[instrumentPosition].noteOff(note, 0);
    }
    if (textMode) {
      System.out.println("Stop note " + note + " on instrument " + instruments[instrumentPosition]);
    }
  }

  /**
   * Sets whether the Sound System plays without making any sound.
   *
   * @param silentMode true to enable silent mode, or false to disable silent mode.
   */
  public void setSilentMode(boolean silentMode) {
    this.silentMode = silentMode;
  }

  /**
   * Sets whether notes are printed to the console as they play and stop.
   *
   * @param textMode true to enable text mode, or false to disable text mode.
   */
  public void setTextMode(boolean textMode) {
    this.textMode = textMode;
  }
}
