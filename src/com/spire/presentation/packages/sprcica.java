package com.spire.presentation.packages;

import java.awt.image.SampleModel;
import java.awt.image.SinglePixelPackedSampleModel;
import java.io.IOException;
import java.util.Locale;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriter;
import javax.imageio.spi.ImageWriterSpi;
import javax.imageio.stream.ImageOutputStream;

public class sprcica extends ImageWriterSpi {
   private static String[] spr_u203C_;
   private static String[] spr_u201D_;
   private static String[] spr_u2031_;

   public sprcica() {
      String[] astring = spr_u203C_;
      String[] astring1 = spr_u201D_;
      String[] astring2 = spr_u2031_;
      String s = spronfa.class.getName();
      Class[] aclass = new Class[1];
      boolean flag = true;
      aclass[0] = ImageOutputStream.class;
      String[] astring3 = new String[1];
      boolean flag1 = true;
      astring3[0] = sprcnca.class.getName();
      super("", "1.0", astring, astring1, astring2, s, aclass, astring3, false, null, null, null, null, false, null, null, null, null);
   }

   @Override
   public String getDescription(Locale locale) {
      return sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */(",260:b\u001d\u000f\u000fb\u0016/>%:b\b066:0");
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprfuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("+69");
      astring[1] = sprqzfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0012\u0012");
      spr_u203C_ = astring;
      astring = new String[1];
      flag = true;
      astring[0] = sprfuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("+69");
      spr_u201D_ = astring;
      astring = new String[1];
      flag = true;
      astring[0] = "image/bmp";
      spr_u2031_ = astring;
   }

   @Override
   public boolean canEncodeImage(ImageTypeSpecifier imagetypespecifier) {
      int i;
      if ((i = imagetypespecifier.getSampleModel().getDataType()) >= 0 && i <= 3) {
         SampleModel samplemodel;
         int j;
         if ((j = (samplemodel = imagetypespecifier.getSampleModel()).getNumBands()) != 1 && j != 3) {
            return false;
         } else {
            return j == 1 && i != 0 ? false : i <= 0 || samplemodel instanceof SinglePixelPackedSampleModel;
         }
      } else {
         return false;
      }
   }

   @Override
   public ImageWriter createWriterInstance(Object object) throws IOException {
      return new spronfa(this);
   }
}
