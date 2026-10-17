package com.spire.presentation.packages;

import com.sun.imageio.plugins.png.PNGImageWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.imageio.IIOException;
import javax.imageio.IIOImage;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.event.IIOWriteProgressListener;
import javax.imageio.event.IIOWriteWarningListener;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageWriterSpi;

/** Composition adapter for the final PNGImageWriter supplied by current JDKs. */
abstract class sprPngWriterBase extends ImageWriter {
   private final PNGImageWriter delegate;
   private final List<IIOWriteProgressListener> progress = new ArrayList<>();
   private final List<IIOWriteProgressListener> progressDelegates = new ArrayList<>();
   private final List<IIOWriteWarningListener> warnings = new ArrayList<>();
   private final List<IIOWriteWarningListener> warningDelegates = new ArrayList<>();

   protected sprPngWriterBase(ImageWriterSpi provider) {
      super(provider);
      delegate = new PNGImageWriter(provider);
      availableLocales = delegate.getAvailableLocales();
   }
   @Override public ImageWriteParam getDefaultWriteParam() { return delegate.getDefaultWriteParam(); }
   @Override public IIOMetadata getDefaultStreamMetadata(ImageWriteParam param) { return delegate.getDefaultStreamMetadata(param); }
   @Override public IIOMetadata getDefaultImageMetadata(ImageTypeSpecifier type, ImageWriteParam param) { return delegate.getDefaultImageMetadata(type, param); }
   @Override public IIOMetadata convertStreamMetadata(IIOMetadata in, ImageWriteParam param) { return delegate.convertStreamMetadata(in, param); }
   @Override public IIOMetadata convertImageMetadata(IIOMetadata in, ImageTypeSpecifier type, ImageWriteParam param) { return delegate.convertImageMetadata(in, type, param); }
   @Override public void setOutput(Object value) {
      try { delegate.setOutput(value); }
      finally { output = delegate.getOutput(); }
   }
   @Override public void setLocale(Locale value) {
      try { delegate.setLocale(value); }
      finally { locale = delegate.getLocale(); }
   }
   @Override public void addIIOWriteProgressListener(IIOWriteProgressListener listener) {
      if (listener == null) return;
      super.addIIOWriteProgressListener(listener);
      IIOWriteProgressListener forwarding = new IIOWriteProgressListener() {
         public void imageStarted(ImageWriter ignored, int index) { listener.imageStarted(sprPngWriterBase.this,index); }
         public void imageProgress(ImageWriter ignored, float percent) { listener.imageProgress(sprPngWriterBase.this,percent); }
         public void imageComplete(ImageWriter ignored) { listener.imageComplete(sprPngWriterBase.this); }
         public void thumbnailStarted(ImageWriter ignored,int image,int thumbnail) { listener.thumbnailStarted(sprPngWriterBase.this,image,thumbnail); }
         public void thumbnailProgress(ImageWriter ignored,float percent) { listener.thumbnailProgress(sprPngWriterBase.this,percent); }
         public void thumbnailComplete(ImageWriter ignored) { listener.thumbnailComplete(sprPngWriterBase.this); }
         public void writeAborted(ImageWriter ignored) { listener.writeAborted(sprPngWriterBase.this); }
      };
      progress.add(listener); progressDelegates.add(forwarding);
      delegate.addIIOWriteProgressListener(forwarding);
   }
   @Override public void removeIIOWriteProgressListener(IIOWriteProgressListener listener) {
      super.removeIIOWriteProgressListener(listener);
      int index = progress.indexOf(listener);
      if (index >= 0) { progress.remove(index); delegate.removeIIOWriteProgressListener(progressDelegates.remove(index)); }
   }
   @Override public void removeAllIIOWriteProgressListeners() {
      super.removeAllIIOWriteProgressListeners(); delegate.removeAllIIOWriteProgressListeners();
      progress.clear(); progressDelegates.clear();
   }
   @Override public void addIIOWriteWarningListener(IIOWriteWarningListener listener) {
      if (listener == null) return;
      super.addIIOWriteWarningListener(listener);
      IIOWriteWarningListener forwarding = (ignored,index,text) -> listener.warningOccurred(this,index,text);
      warnings.add(listener); warningDelegates.add(forwarding);
      delegate.addIIOWriteWarningListener(forwarding);
   }
   @Override public void removeIIOWriteWarningListener(IIOWriteWarningListener listener) {
      super.removeIIOWriteWarningListener(listener);
      int index = warnings.indexOf(listener);
      if (index >= 0) { warnings.remove(index); delegate.removeIIOWriteWarningListener(warningDelegates.remove(index)); }
   }
   @Override public void removeAllIIOWriteWarningListeners() {
      super.removeAllIIOWriteWarningListeners(); delegate.removeAllIIOWriteWarningListeners();
      warnings.clear(); warningDelegates.clear();
   }
   @Override public synchronized void abort() { super.abort(); delegate.abort(); }
   @Override public void write(IIOMetadata stream, IIOImage image, ImageWriteParam param) throws IIOException {
      clearAbortRequest(); delegate.write(stream,image,param);
   }
   @Override public void reset() { super.reset(); delegate.reset(); }
   @Override public void dispose() { delegate.dispose(); super.dispose(); }
}
