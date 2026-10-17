package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class spraxa {
   private sprmke spr_u2031_;

   public spraxa(sprmke sprmke) {
      this.spr_u2031_ = sprmke;
   }

   public sprdgb spr_u253B__u203B_/* $VF was: spr┻※ */(sproa sproa) {
      try {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
         OutputStream outputstream = sproa.spr_u2440_/* $VF was: spr⑀ */(bytearrayoutputstream);
         outputstream.write(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
         outputstream.close();
         return new sprdgb(new sprbbe(sproa.spr_u250C_/* $VF was: spr┌ */(), bytearrayoutputstream.toByteArray()));
      } catch (IOException ioexception) {
         throw new IllegalStateException(sprarg.spr_u2156__u201C_/* $VF was: spr⅖“ */("HGEHDR\u000bCEEDBN\u0006[TBPJRNmN_bHMI"));
      }
   }
}
