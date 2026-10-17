package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class spracd {
   private sprgue spr_u2031_;

   public spracd(sprgue sprgue) {
      this.spr_u2031_ = sprgue;
   }

   public sprgue spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   public spracd(byte[] abyte) throws IOException {
      this(spr_u233E__u203B_/* $VF was: spr⌾※ */(abyte));
   }

   public sprvae spr_u201C__u2022_/* $VF was: spr“• */() {
      return this.spr_u2031_.spr_u224B__uFE3B_/* $VF was: spr≋︻ */().spr_u2157_/* $VF was: spr⅗ */();
   }

   public boolean spr_u252C__u2031_/* $VF was: spr┬‱ */(spryc spryc) throws spriad {
      try {
         OutputStream outputstream = spryc.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(this.spr_u2031_.spr_u224B__uFE3B_/* $VF was: spr≋︻ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
         return spryc.spr_u2519_/* $VF was: spr┙ */(this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */());
      } catch (Exception exception) {
         throw new spriad(
            new StringBuilder().insert(0, sprbye.spr_u2156__u201C_/* $VF was: spr⅖“ */("zfnjcm/|`(\u007fz`kj{|(|ahfn|zzj2/")).append(exception.getMessage()).toString(),
            exception
         );
      }
   }

   private static sprgue spr_u233E__u203B_(byte[] arg0) throws IOException {
      try {
         return sprgue.spr_u2531__u201C_(arg0);
      } catch (ClassCastException var2) {
         throw new sprcwc((new StringBuilder()).insert(0, sprunfa.spr_u2156__u201C_("Y\u0005X\u0002[\u0016Y\u0001PDP\u0005@\u0005\u000eD")).append(var2.getMessage()).toString(), var2);
      } catch (IllegalArgumentException var3) {
         throw new sprcwc((new StringBuilder()).insert(0, sprbye.spr_u2156__u201C_("endig}ejl/ln|n2/")).append(var3.getMessage()).toString(), var3);
      } catch (spraqe var4) {
         if (var4.getCause() instanceof IOException) {
            throw (IOException)var4.getCause();
         } else {
            throw new sprcwc((new StringBuilder()).insert(0, sprunfa.spr_u2156__u201C_("Y\u0005X\u0002[\u0016Y\u0001PDP\u0005@\u0005\u000eD")).append(var4.getMessage()).toString(), var4);
         }
      }
   }
}
