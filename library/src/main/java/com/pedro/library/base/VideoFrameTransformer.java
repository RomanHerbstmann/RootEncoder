package com.pedro.library.base;

import android.media.MediaCodec;

import androidx.annotation.NonNull;

import java.nio.ByteBuffer;

/**
 * Optionaler Hook auf dem Video-Pfad zum Stream.
 *
 * Wird pro codierten Video-Puffer aufgerufen, bevor er an {@link Camera2Base#getVideoDataImp} geht.
 * Die Aufnahme (Recording) sieht den Puffer nicht verändert.
 *
 * Rückgabe: der Puffer, der gesendet werden soll. Gibt die Implementierung denselben Puffer zurück,
 * bleibt alles unverändert. Ein neuer Puffer muss bei Position 0 beginnen; die Länge ist
 * {@code remaining()}. {@link MediaCodec.BufferInfo} des Originals wird nicht verändert.
 *
 * Fehler in der Implementierung fängt der Aufrufer ab und reicht dann den Originalpuffer durch.
 */
public interface VideoFrameTransformer {
    @NonNull
    ByteBuffer transform(@NonNull ByteBuffer videoBuffer, @NonNull MediaCodec.BufferInfo info);
}
