package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.IIOImage;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriteParam;
import javax.imageio.ImageWriter;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageWriterSpi;
import javax.imageio.stream.ImageOutputStream;

public class spracea extends ImageWriter {
   public List<BufferedImage> spr_u201D_;
   private boolean spr_u2031_ = false;

   @Override
   public IIOMetadata convertStreamMetadata(IIOMetadata iiometadata, ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public void write(IIOMetadata iiometadata, IIOImage iioimage, ImageWriteParam imagewriteparam) throws IOException {
      sprhcea.spr_u251B__u00A9__uFEFF__u2014_/* $VF was: spr┛©﻿— */((BufferedImage)iioimage.getRenderedImage(), (ImageOutputStream)this.getOutput());
      ((ImageOutputStream)this.output).flush();
   }

   @Override
   public void writeToSequence(IIOImage iioimage, ImageWriteParam imagewriteparam) throws IOException {
      if (iioimage == null) {
         throw new IllegalArgumentException(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("IbAhE/\u001d2\u0000aUcL."));
      }

      if (!this.spr_u2031_) {
         throw new IllegalStateException(
            spridfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "g\u0005r\u0007v\u0005r e\u001ec\u0012D\u0012f\u0002r\u0019t\u0012?^7\u0000v\u00047\u0019x\u00037\u001ey\u0001x\u001cr\u00136"
            )
         );
      }

      this.spr_u201D_.add((BufferedImage)iioimage.getRenderedImage());
   }

   @Override
   public void setOutput(Object object) {
      if (object instanceof ImageOutputStream) {
         ((ImageOutputStream)object).setByteOrder(ByteOrder.LITTLE_ENDIAN);
         super.setOutput(object);
      } else {
         throw new IllegalArgumentException(sprtar.spr_u2156__u201C_/* $VF was: spr⅖“ */("icLjGnL/OzT\u007fU{\u0000{Y\u007fE."));
      }
   }

   @Override
   public IIOMetadata getDefaultImageMetadata(ImageTypeSpecifier imagetypespecifier, ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public void prepareWriteSequence(IIOMetadata iiometadata) throws IOException {
      if (this.getOutput() == null) {
         throw new IllegalStateException(spridfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("8b\u0003g\u0002cW~\u00047\u0019x\u00037\u0004r\u00039"));
      }

      this.spr_u2031_ = true;
      this.spr_u201D_ = new ArrayList<>();
   }

   @Override
   public IIOMetadata getDefaultStreamMetadata(ImageWriteParam imagewriteparam) {
      return null;
   }

   @Override
   public IIOMetadata convertImageMetadata(IIOMetadata iiometadata, ImageTypeSpecifier imagetypespecifier, ImageWriteParam imagewriteparam) {
      return null;
   }

   public spracea(ImageWriterSpi imagewriterspi) {
      super(imagewriterspi);
   }

   @Override
   public void endWriteSequence() throws IOException {
      sprhcea.spr_u203B__u00A9__uFEFF__u2014_/* $VF was: spr※©﻿— */(this.spr_u201D_, (ImageOutputStream)this.output);
      ((ImageOutputStream)this.output).flush();
      this.spr_u2031_ = false;
      this.spr_u201D_ = null;
   }

   @Override
   public void reset() {
      super.reset();
      this.spr_u2031_ = false;
      this.spr_u201D_ = null;
   }

   @Override
   public boolean canWriteSequence() {
      return true;
   }
}
