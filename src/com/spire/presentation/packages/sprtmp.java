package com.spire.presentation.packages;

import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;

public class sprtmp extends sprqrp {
   private long remaining;
   // $VF: synthetic field
   public final sprtop spr_u2031_;

   public void close() throws IOException {
      if (!this.spr_u201D_) {
         if (this.remaining != 0L && !sprtpp.spr_u2444__u2535_/* $VF was: spr⑄┵ */(this, 100, TimeUnit.MILLISECONDS)) {
            this.spr_u25A8__u252B_/* $VF was: spr▨┫ */();
         }

         this.spr_u201D_ = true;
      }
   }

   public long spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp arg0, long arg1) throws IOException {
      if (arg1 < 0L) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r5\u001b),#\u001a\"\u001blSl_vO")).append(arg1).toString()
         );
      }

      if (this.spr_u201D_) {
         throw new IllegalStateException(sprwmaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\u0018r\u0007x\u0010"));
      }

      if (this.remaining == 0L) {
         return -1L;
      }

      long var4;
      if ((var4 = sprtop.spr_u2122__u2535_/* $VF was: spr™┵ */(this.spr_u2031_).spr_u251F__u00A9_/* $VF was: spr┟© */(arg0, Math.min(this.remaining, arg1))) == -1L) {
         this.spr_u25A8__u252B_/* $VF was: spr▨┫ */();
         throw new ProtocolException(sprwvj.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0001)\u0017<\n/\u001b)\u000bl\n\"\u000bl\u0000*O?\u001b>\n-\u0002"));
      }

      this.remaining -= var4;
      if (this.remaining == 0L) {
         this.spr_u2103__u252B_/* $VF was: spr℃┫ */();
      }

      return var4;
   }

   public sprtmp(sprtop arg0, long arg1) throws IOException {
      super(this.spr_u2031_ = arg0, null);
      this.remaining = arg1;
      if (this.remaining == 0L) {
         this.spr_u2103__u252B_/* $VF was: spr℃┫ */();
      }
   }
}
