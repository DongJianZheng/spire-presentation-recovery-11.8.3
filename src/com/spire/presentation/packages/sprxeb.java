package com.spire.presentation.packages;

import java.io.IOException;

public class sprxeb extends sprlza {
   public sprxeb(sprlza sprlza) {
      super(sprlza.spr_u2509__u201D_/* $VF was: spr┉” */());
   }

   public sprxeb(byte[] abyte) throws IOException {
      super(abyte);
   }

   public sprxeb(sprwjb sprwjb) {
      super(sprwjb);
   }

   public sprhgb spr_u2157_/* $VF was: spr⅗ */() throws sprfxa {
      try {
         return sprhcd.spr_u322B__u20E1__u2023_/* $VF was: spr㈫⃡‣ */(this.spr_u2503__u203B_/* $VF was: spr┃※ */());
      } catch (IOException ioexception) {
         throw new sprfxa(
            new StringBuilder()
               .insert(0, sprcnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001q\u0016l\u0016#\u0001{\u0010q\u0005`\u0010j\ndDh\u0001zDf\n`\u000bg\rm\u00039D"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }
}
