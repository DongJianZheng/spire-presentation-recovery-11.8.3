package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.stream.ImageInputStream;

public class sprkeea extends ImageReader {
   public List<BufferedImage> spr_u201D_;
   private boolean spr_u2031_ = false;

   @Override
   public int getWidth(int i) throws IOException {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u201D_.get(i).getWidth();
   }

   @Override
   public void setInput(Object object) {
      if (object instanceof ImageInputStream) {
         ((ImageInputStream)object).setByteOrder(ByteOrder.LITTLE_ENDIAN);
         super.setInput(object);
      } else {
         throw new IllegalArgumentException(
            sprjpfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u0012\u001a\u0013\u000b\u000e\u001c\u001f\r\\\u0010\u0012\t\t\r\\\r\u0005\t\u0019X")
         );
      }
   }

   @Override
   public IIOMetadata getStreamMetadata() throws IOException {
      return null;
   }

   @Override
   public int getHeight(int i) throws IOException {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      return this.spr_u201D_.get(i).getHeight();
   }

   @Override
   public Iterator<ImageTypeSpecifier> getImageTypes(int i) throws IOException {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      BufferedImage bufferedimage = this.spr_u201D_.get(i);
      ArrayList arraylist = new ArrayList();
      arraylist.add(new ImageTypeSpecifier(bufferedimage.getColorModel(), bufferedimage.getSampleModel()));
      return arraylist.iterator();
   }

   @Override
   public BufferedImage read(int i, ImageReadParam imagereadparam) throws IOException {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      if (i < 0) {
         throw new IllegalArgumentException(sprabaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("jrgy{<t}p<liw<lz#nbrdy"));
      } else {
         return i >= this.spr_u201D_.size() ? null : this.spr_u201D_.get(i);
      }
   }

   public sprkeea(ImageReaderSpi imagereaderspi) {
      super(imagereaderspi);
      this.spr_u201D_ = new ArrayList<>();
   }

   @Override
   public IIOMetadata getImageMetadata(int i) throws IOException {
      return null;
   }

   @Override
   public int getNumImages(boolean i) throws IOException {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return this.spr_u201D_.size();
   }

   
       private /* synthetic */ void spr_u2523__u2013_() throws IOException {
           if (!this.spr_u2031_) {
               if (this.input == null) {
                   throw new IllegalArgumentException(sprjpfa.spr_u2156__u201C_((String)"\u0010\u0012\t\t\r\\DAY\u0012\f\u0010\u0015"));
               }
               ImageInputStream imageInputStream = (ImageInputStream)this.input;
               sprkeea sprkeea2 = this;
               sprkeea2.spr_u201D_ = sprwiea.spr_u232B__u00AC__uFEFF__u2014_((ImageInputStream)imageInputStream);
               sprkeea2.spr_u2031_ = true;
           }
       }

   
       private /* synthetic */ void spr_u2515__u2521_(int arg0) {
           if (arg0 < 0 || arg0 >= this.spr_u201D_.size()) {
               throw new IllegalArgumentException(sprabaa.spr_u2156__u201C_((String)"jrgy{<t}p<liw<lz#nbrdy"));
           }
       }
}
