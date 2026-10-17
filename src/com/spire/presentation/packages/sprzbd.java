package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprzbd {
   private sprame spr_u2031_;

   public boolean spr_u2507__u2022_/* $VF was: spr┇• */(spryc spryc) throws spriad {
      try {
         OutputStream outputstream = spryc.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(this.spr_u2031_.spr_u25D0__u21C7_/* $VF was: spr◐⇇ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
         return spryc.spr_u2519_/* $VF was: spr┙ */(this.spr_u2031_.spr_u250A__u21C6_/* $VF was: spr┊⇆ */());
      } catch (Exception exception) {
         throw new spriad(
            new StringBuilder()
               .insert(0, sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("O\u0003[\u000fV\b\u001a\u0019UMJ\u001fU\u000e_\u001eIMI\u0004]\u0003[\u0019O\u001f_W\u001a"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public sprame spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   public sprzbd(sprame sprame) {
      this.spr_u2031_ = sprame;
   }

   public sprvae spr_u201C__u2022_/* $VF was: spr“• */() {
      return this.spr_u2031_.spr_u2157_/* $VF was: spr⅗ */();
   }

   public sprzbd(byte[] abyte) throws IOException {
      this(spr_u233E__u203B_/* $VF was: spr⌾※ */(abyte));
   }

   private static sprame spr_u233E__u203B_(byte[] arg0) throws IOException {
      try {
         return sprame.spr_u2531__u201C_(arg0);
      } catch (ClassCastException var2) {
         throw new sprcwc((new StringBuilder()).insert(0, sprgny.spr_u2156__u201C_("a\u000e`\tc\u001da\nhOh\u000ex\u000e6O")).append(var2.getMessage()).toString(), var2);
      } catch (IllegalArgumentException var3) {
         throw new sprcwc((new StringBuilder()).insert(0, sprzaq.spr_u2156__u201C_("\u0000[\u0001\\\u0002H\u0000_\t\u001a\t[\u0019[W\u001a")).append(var3.getMessage()).toString(), var3);
      } catch (spraqe var4) {
         if (var4.getCause() instanceof IOException) {
            throw (IOException)var4.getCause();
         } else {
            throw new sprcwc((new StringBuilder()).insert(0, sprgny.spr_u2156__u201C_("a\u000e`\tc\u001da\nhOh\u000ex\u000e6O")).append(var4.getMessage()).toString(), var4);
         }
      }
   }
}
