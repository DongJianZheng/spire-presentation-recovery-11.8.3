package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Locale;
import javax.imageio.ImageReader;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.stream.ImageInputStream;

public class sprajca extends ImageReaderSpi {
   @Override
   public String getDescription(Locale locale) {
      return sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("J\u0016P\u0014\\F~/\u007fFP\u000bX\u0001\\FK\u0003X\u0002\\\u0014");
   }

   @Override
   public ImageReader createReaderInstance(Object object) throws IOException {
      return new sprpjea(this);
   }

   public sprajca() {
      String[] astring1 = new String[2];
      boolean flag = true;
      astring1[0] = spryur.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u001e:");
      astring1[1] = sprolo.spr_u2156__u201C_/* $VF was: spr⅖“ */("!p ");
      String[] astring2 = new String[1];
      boolean flag1 = true;
      astring2[0] = spryur.spr_u2156__u201C_/* $VF was: spr⅖“ */(";\u001e:");
      String[] astring = new String[1];
      boolean flag2 = true;
      astring[0] = "image/gif";
      String s = sprpjea.class.getName();
      Class[] aclass = new Class[2];
      boolean flag3 = true;
      aclass[0] = ImageInputStream.class;
      aclass[1] = spreen.class;
      String[] astring3 = new String[1];
      boolean flag4 = true;
      astring3[0] = sprvqca.class.getName();
      super("", "1.0", astring1, astring2, astring, s, aclass, astring3, false, null, null, null, null, false, null, null, null, null);
   }

   @Override
   public boolean canDecodeInput(Object object) throws IOException {
      if (!(object instanceof ImageInputStream)) {
         return false;
      }

      ImageInputStream imageinputstream = (ImageInputStream)object;
      byte[] abyte1 = new byte[6];
      boolean flag = true;
      byte[] abyte = abyte1;
      imageinputstream.mark();
      imageinputstream.readFully(abyte);
      imageinputstream.reset();
      return abyte[0] == 71 && abyte[1] == 73 && abyte[2] == 70 && abyte[3] == 56 && (abyte[4] == 55 || abyte[4] == 57) && abyte[5] == 97;
   }
}
