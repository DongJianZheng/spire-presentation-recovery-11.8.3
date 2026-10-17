package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;

public class sprqfk {
   private final ByteArrayOutputStream spr_u2031_ = new ByteArrayOutputStream();

   public void spr_u2538__u2444_/* $VF was: spr┸⑄ */(byte[] abyte) {
      this.spr_u2516__u2444_/* $VF was: spr┖⑄ */(abyte.length);

      try {
         this.spr_u2031_.write(abyte);
      } catch (IOException ioexception) {
         throw new IllegalStateException(ioexception.getMessage(), ioexception);
      }
   }

   public byte[] spr_u00AC__u2446_/* $VF was: spr¬⑆ */() {
      return this.spr_u322E__u20DE__u2444_/* $VF was: spr㈮⃞⑄ */(8);
   }

   public void spr_u2580__u2446_/* $VF was: spr▀⑆ */(BigInteger biginteger) {
      this.spr_u2538__u2444_/* $VF was: spr┸⑄ */(biginteger.toByteArray());
   }

   public void spr_u2516__u2444_/* $VF was: spr┖⑄ */(int i) {
      this.spr_u2031_.write(i >>> 24 & 0xFF);
      this.spr_u2031_.write(i >>> 16 & 0xFF);
      this.spr_u2031_.write(i >>> 8 & 0xFF);
      this.spr_u2031_.write(i & 0xFF);
   }

   public void spr_u2525__u00AC_/* $VF was: spr┥¬ */(String s) {
      this.spr_u2538__u2444_/* $VF was: spr┸⑄ */(sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(s));
   }

   public void spr_u2551__u2444_/* $VF was: spr║⑄ */(byte[] abyte) {
      try {
         this.spr_u2031_.write(abyte);
      } catch (IOException ioexception) {
         throw new IllegalStateException(ioexception.getMessage(), ioexception);
      }
   }

   public byte[] spr_u322E__u20DE__u2444_/* $VF was: spr㈮⃞⑄ */(int i) {
      int j = this.spr_u2031_.size() % i;
      if (0 != j) {
         int k = i - j;

         int l;
         for (int i1 = l = 1; i1 <= k; i1 = l) {
            this.spr_u2031_.write(l++);
         }
      }

      return this.spr_u2031_.toByteArray();
   }

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return this.spr_u2031_.toByteArray();
   }
}
