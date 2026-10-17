package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Locale;
import javax.imageio.ImageReader;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.stream.ImageInputStream;

public class sprcnca extends ImageReaderSpi {
   private static String[] spr_u203C_;
   private static String[] spr_u201D_;
   private static String[] spr_u2031_;

   public sprcnca() {
      String[] astring = spr_u2031_;
      String[] astring1 = spr_u203C_;
      String[] astring2 = spr_u201D_;
      String s = sprjlfa.class.getName();
      Class[] aclass = new Class[1];
      boolean flag = true;
      aclass[0] = ImageInputStream.class;
      String[] astring3 = new String[1];
      boolean flag1 = true;
      astring3[0] = sprcica.class.getName();
      super("", "1.0", astring, astring1, astring2, s, aclass, astring3, false, null, null, null, null, false, null, null, null, null);
   }

   @Override
   public boolean canDecodeInput(Object object) throws IOException {
      if (!(object instanceof ImageInputStream)) {
         return false;
      }

      ImageInputStream imageinputstream = (ImageInputStream)object;
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] abyte = abyte1;
      imageinputstream.mark();
      imageinputstream.readFully(abyte);
      imageinputstream.reset();
      return abyte[0] == 66 && abyte[1] == 77;
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprspo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Nt\\");
      astring[1] = sprawha.spr_u2156__u201C_/* $VF was: spr⅖“ */("pNb");
      spr_u2031_ = astring;
      astring = new String[1];
      flag = true;
      astring[0] = sprspo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Nt\\");
      spr_u203C_ = astring;
      astring = new String[1];
      flag = true;
      astring[0] = "image/bmp";
      spr_u201D_ = astring;
   }

   @Override
   public ImageReader createReaderInstance(Object object) throws IOException {
      return new sprjlfa(this);
   }

   @Override
   public String getDescription(Locale locale) {
      return sprawha.spr_u2156__u201C_/* $VF was: spr⅖“ */("pBj@f\u0012A\u007fS\u0012J_bUf\u0012QWbVf@");
   }
}
