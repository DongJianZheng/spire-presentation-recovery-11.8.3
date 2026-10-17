package com.spire.presentation.packages;

import java.io.IOException;

public class spreab {
   private final String spr_u2026_;
   private final byte[] spr_u203C_;
   private final sprnb spr_u201D_;
   private final byte[] spr_u2031_;

   public spreab(String s, byte[] abyte, byte[] abyte1, sprnb sprnb) {
      this.spr_u2026_ = s;
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = abyte1;
      this.spr_u201D_ = sprnb;
   }

   public sprmgb spr_u2326__u203B_/* $VF was: spr⌦※ */(sprwa sprwa) throws IOException {
      try {
         sprsa sprsa = sprwa.spr_u251A_/* $VF was: spr┚ */(this.spr_u2026_);
         return this.spr_u201D_.spr_u2529_/* $VF was: spr┩ */(sprsa.spr_u2521_/* $VF was: spr┡ */(this.spr_u203C_, this.spr_u2031_));
      } catch (IOException ioexception) {
         throw ioexception;
      } catch (sprfya sprfya) {
         throw new sprkza(
            new StringBuilder()
               .insert(
                  0,
                  sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u000b\u001a\u0006\u0015\u0007\u000fH\u0018\u001a\u001e\t\u000f\r[\r\u0003\u001c\t\t\u0018\u001c\u0012\u0007\u0015H\u0014\u0018\u001e\u001a\u001a\u001c\u0014\u001aAH"
                  )
               )
               .append(sprfya.getMessage())
               .toString(),
            sprfya
         );
      } catch (Exception exception) {
         throw new sprkza(
            new StringBuilder()
               .insert(
                  0, sprnra.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bI\rT\u001eE\u0007^\u0000\u0011\u001eC\u0001R\u000bB\u001dX\u0000VNZ\u000bHNA\u000fX\u001c\u000bN")
               )
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }
}
