package com.spire.presentation.packages;

import java.awt.image.SampleModel;
import java.awt.image.SinglePixelPackedSampleModel;
import java.io.IOException;
import java.util.Locale;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.ImageWriter;
import javax.imageio.spi.ImageWriterSpi;
import javax.imageio.stream.ImageOutputStream;

public class spretca extends ImageWriterSpi {
   private static String[] spr_u203C_;
   private static String[] spr_u201D_;
   private static String[] spr_u2031_;

   @Override
   public String getDescription(Locale locale) {
      return sprvoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("$*>(2z\u001e\u0019\u0018z\u001e76=2z\u0000(>.2(");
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

   public spretca() {
      String[] astring = spr_u201D_;
      String[] astring1 = spr_u203C_;
      String[] astring2 = spr_u2031_;
      String s = spracea.class.getName();
      Class[] aclass = new Class[1];
      boolean flag = true;
      aclass[0] = ImageOutputStream.class;
      String[] astring3 = new String[1];
      boolean flag1 = true;
      astring3[0] = spruica.class.getName();
      super("", "1.0", astring, astring1, astring2, s, aclass, astring3, false, null, null, null, null, false, null, null, null, null);
   }

   @Override
   public ImageWriter createWriterInstance(Object object) throws IOException {
      return new spracea(this);
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprniy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013.\u0015");
      astring[1] = sprvoo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013\u0014\u0015");
      spr_u201D_ = astring;
      astring = new String[1];
      flag = true;
      astring[0] = sprniy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013.\u0015");
      spr_u203C_ = astring;
      astring = new String[2];
      flag = true;
      astring[0] = sprvoo.spr_u2156__u201C_/* $VF was: spr⅖“ */(">76=2u!43t:34(8)8<#t>984");
      astring[1] = sprniy.spr_u2156__u201C_/* $VF was: spr⅖“ */("$\u0017,\u001d(U5W$\u0019\"\u0014");
      spr_u2031_ = astring;
   }
}
