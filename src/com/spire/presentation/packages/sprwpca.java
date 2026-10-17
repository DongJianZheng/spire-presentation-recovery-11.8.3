package com.spire.presentation.packages;


import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprgui;
import com.spire.presentation.packages.sprjjaa;
import com.spire.presentation.packages.sprkgea;
import com.spire.presentation.packages.sproqca;
import java.io.IOException;
import java.util.Locale;
import javax.imageio.ImageReader;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.stream.ImageInputStream;

public class sprwpca extends ImageReaderSpi {
   private static final String[] spr_u2020_;
   private static final String[] spr_u2026_;
   private static final String[] spr_u203C_;
   private static final String spr_u201D_ = sprkgea.class.getName();
   private static final String[] spr_u2031_;

   @Override
   public String getDescription(Locale locale) {
      return sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\r\u0003\u000f\u000f]>4,;J\u0014\u0007\u001c\r\u0018J\u000f\u000f\u001c\u000e\u0018\u0018");
   }

   public sprwpca() {
      String[] astring = spr_u203C_;
      String[] astring1 = spr_u2026_;
      String[] astring2 = spr_u2020_;
      String s = spr_u201D_;
      Class[] aclass = new Class[2];
      boolean flag = true;
      aclass[0] = ImageInputStream.class;
      aclass[1] = spreen.class;
      super("", "1.0", astring, astring1, astring2, s, aclass, spr_u2031_, false, null, null, null, null, false, null, null, null, null);
   }

   @Override
   public boolean canDecodeInput(Object object) throws IOException {
      if (object instanceof ImageInputStream) {
         ImageInputStream imageinputstream = (ImageInputStream)object;
         byte[] abyte2 = new byte[4];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         imageinputstream.mark();
         imageinputstream.readFully(abyte1);
         imageinputstream.reset();
         return this.spr_u2018__u251B_/* $VF was: spr‘┛ */(abyte1);
      } else if (object instanceof spreen) {
         spreen spreen = (spreen)object;
         spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         byte[] abyte3 = new byte[4];
         boolean flag1 = true;
         byte[] abyte = abyte3;
         spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length);
         spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         return this.spr_u2018__u251B_/* $VF was: spr‘┛ */(abyte);
      } else {
         return false;
      }
   }

   @Override
   public ImageReader createReaderInstance(Object object) throws IOException {
      return new sprkgea(this);
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("TgF");
      astring[1] = sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">4,");
      astring[2] = sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("zIhF");
      astring[3] = sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(")#;,");
      spr_u203C_ = astring;
      astring = new String[2];
      flag = true;
      astring[0] = sprgui.spr_u2156__u201C_/* $VF was: spr⅖“ */("TgF");
      astring[1] = sprjjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u0003\u001b\f");
      spr_u2026_ = astring;
      astring = new String[1];
      flag = true;
      astring[0] = "image/tiff";
      spr_u2020_ = astring;
      astring = new String[1];
      flag = true;
      astring[0] = sproqca.class.getName();
      spr_u2031_ = astring;
   }

   private /* synthetic */ boolean spr_u2018__u251B_(byte[] arg0) {
        return arg0[0] == 73 && arg0[1] == 73 && arg0[2] == 42 && arg0[3] == 0 || arg0[0] == 77 && arg0[1] == 77 && arg0[2] == 0 && arg0[3] == 42;
    }
}
