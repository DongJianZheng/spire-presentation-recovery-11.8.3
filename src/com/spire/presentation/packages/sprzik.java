package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprzik {
   private sprzkm spr_u2031_;

   public boolean spr_u2512__u2446_/* $VF was: spr┒⑆ */(sprzo sprzo) throws sprbjk {
      try {
         OutputStream outputstream = sprzo.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(this.spr_u2031_.spr_u224B__uFE3B_/* $VF was: spr≋︻ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
         return sprzo.spr_u2519_/* $VF was: spr┙ */(this.spr_u2031_.spr_u2046_/* $VF was: spr⁆ */());
      } catch (Exception exception) {
         throw new sprbjk(
            new StringBuilder()
               .insert(0, sprvsz.spr_u2156__u201C_/* $VF was: spr⅖“ */("zDnHcO/^`\n\u007fX`IjY|\n|ChDn^zXj\u0010/"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public sprzkm spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   public sprzik(sprzkm sprzkm) {
      this.spr_u2031_ = sprzkm;
   }

   public sprzik(byte[] abyte) throws IOException {
      this(spr_u233E__u203B_/* $VF was: spr⌾※ */(abyte));
   }

   public sprfnm spr_u201C__u2022_/* $VF was: spr“• */() {
      return this.spr_u2031_.spr_u224B__uFE3B_/* $VF was: spr≋︻ */().spr_u2157_/* $VF was: spr⅗ */();
   }

   private static sprzkm spr_u233E__u203B_(byte[] arg0) throws IOException {
      try {
         return sprzkm.spr_u2531__u201C_(arg0);
      } catch (ClassCastException var2) {
         throw new sprgpk((new StringBuilder()).insert(0, sprcwr.spr_u2156__u201C_("a]`ZcNaYh\u001ch]x]6\u001c")).append(var2.getMessage()).toString(), var2);
      } catch (IllegalArgumentException var3) {
         throw new sprgpk((new StringBuilder()).insert(0, sprvsz.spr_u2156__u201C_("GnFiE}GjN/Nn^n\u0010/")).append(var3.getMessage()).toString(), var3);
      } catch (sprhbn var4) {
         if (var4.getCause() instanceof IOException) {
            throw (IOException)var4.getCause();
         } else {
            throw new sprgpk((new StringBuilder()).insert(0, sprcwr.spr_u2156__u201C_("a]`ZcNaYh\u001ch]x]6\u001c")).append(var4.getMessage()).toString(), var4);
         }
      }
   }
}
