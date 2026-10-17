package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;

public class sprakg {
   private sprllm spr_u2031_;

   public byte[] spr_u06E9__u21C6_/* $VF was: spr۩⇆ */() {
      return this.spr_u2031_.spr_u06E9__u21C6_/* $VF was: spr۩⇆ */();
   }

   public sprddm spr_u2594__u21C7_/* $VF was: spr▔⇇ */() {
      return this.spr_u2031_.spr_u2594__u21C7_/* $VF was: spr▔⇇ */();
   }

   public sprakg(sprllm sprllm) {
      this.spr_u2031_ = sprllm;
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */();
   }

   public sprllm spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u2031_;
   }

   public sprcom spr_u224C__u2327_/* $VF was: spr≌⌧ */(sprxg sprxg) throws sprhng {
      try {
         sprfj sprfj = sprxg.spr_u2013__u00AC_/* $VF was: spr–¬ */(this.spr_u2031_.spr_u2594__u21C7_/* $VF was: spr▔⇇ */());
         ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(this.spr_u2031_.spr_u06E9__u21C6_/* $VF was: spr۩⇆ */());
         return sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(sprkqe.spr_u203C__u201D_/* $VF was: spr‼” */(sprfj.spr_u2508_/* $VF was: spr┈ */(bytearrayinputstream)));
      } catch (Exception exception) {
         throw new sprhng(
            new StringBuilder().insert(0, sprebaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("] I,D+\b:GnZ+I*\b+F-Z7X:M*\b*I:It\b")).append(exception.getMessage()).toString(),
            exception
         );
      }
   }

   public sprakg(byte[] abyte) throws IOException {
      this(spr_u233E__u203B_/* $VF was: spr⌾※ */(abyte));
   }

   private static sprllm spr_u233E__u203B_(byte[] arg0) throws IOException {
      try {
         return sprllm.spr_u2531__u201C_(sprxgf.spr_u25D1__u2019_(arg0));
      } catch (ClassCastException var2) {
         throw new sprdkg((new StringBuilder()).insert(0, sprebaa.spr_u2156__u201C_("#I\"N!Z#M*\b*I:It\b")).append(var2.getMessage()).toString(), var2);
      } catch (IllegalArgumentException var3) {
         throw new sprdkg((new StringBuilder()).insert(0, sprvtb.spr_u2156__u201C_("W(V/U;W,^i^(N(\u0000i")).append(var3.getMessage()).toString(), var3);
      }
   }
}
