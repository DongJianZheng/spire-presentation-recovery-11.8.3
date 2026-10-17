package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class spralk {
   private sprhqm spr_u2031_;

   public spralk(byte[] abyte) throws IOException {
      this(spr_u233E__u203B_/* $VF was: spr⌾※ */(abyte));
   }

   public boolean spr_u2102__u2444_/* $VF was: sprℂ⑄ */(sprzo sprzo) throws sprbjk {
      try {
         OutputStream outputstream = sprzo.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(this.spr_u2031_.spr_u25D0__u21C7_/* $VF was: spr◐⇇ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
         return sprzo.spr_u2519_/* $VF was: spr┙ */(this.spr_u2031_.spr_u250A__u21C6_/* $VF was: spr┊⇆ */());
      } catch (Exception exception) {
         throw new sprbjk(
            new StringBuilder()
               .insert(0, spryky.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u00133\u001f>\u0018r\t=]\"\u000f=\u001e7\u000e!]!\u00145\u00133\t'\u000f7Gr"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }

   public sprfnm spr_u201C__u2022_/* $VF was: spr“• */() {
      return this.spr_u2031_.spr_u2157_/* $VF was: spr⅗ */();
   }

   public sprhqm spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   public spralk(sprhqm sprhqm) {
      this.spr_u2031_ = sprhqm;
   }

   private static sprhqm spr_u233E__u203B_(byte[] arg0) throws IOException {
      try {
         return sprhqm.spr_u2531__u201C_(arg0);
      } catch (ClassCastException var2) {
         throw new sprgpk((new StringBuilder()).insert(0, sprbgp.spr_u2156__u201C_("!# $#0!'(b(#8#vb")).append(var2.getMessage()).toString(), var2);
      } catch (IllegalArgumentException var3) {
         throw new sprgpk((new StringBuilder()).insert(0, spryky.spr_u2156__u201C_("\u00103\u00114\u0012 \u00107\u0019r\u00193\t3Gr")).append(var3.getMessage()).toString(), var3);
      } catch (sprhbn var4) {
         if (var4.getCause() instanceof IOException) {
            throw (IOException)var4.getCause();
         } else {
            throw new sprgpk((new StringBuilder()).insert(0, sprbgp.spr_u2156__u201C_("!# $#0!'(b(#8#vb")).append(var4.getMessage()).toString(), var4);
         }
      }
   }
}
