package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;

public final class spremk extends ByteArrayOutputStream {
   @Override
   public synchronized void reset() {
      sproze.spr_u2557__u222C_/* $VF was: spr╗∬ */(this.buf, 0, this.count, (byte)0);
      this.count = 0;
   }

   public synchronized byte[] spr_u2542__u2444_/* $VF was: spr╂⑄ */(sprhzk sprhzk, byte[] abyte) {
      byte[] abyte2 = new byte[114];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprhzk.spr_u257C__u2446_/* $VF was: spr╼⑆ */(0, abyte, this.buf, 0, this.count, abyte1, 0);
      this.reset();
      return abyte2;
   }

   public synchronized boolean spr_u2339__u2446_/* $VF was: spr⌹⑆ */(sprpxk sprpxk, byte[] abyte, byte[] abyte1) {
      if (114 != abyte1.length) {
         this.reset();
         return false;
      } else {
         boolean flag = sprpxk.spr_u2516__u2446_/* $VF was: spr┖⑆ */(0, abyte, this.buf, 0, this.count, abyte1, 0);
         this.reset();
         return flag;
      }
   }

   public spremk(com.spire.presentation.packages.sprjnk arg0) {
      this();
   }

   private spremk() {
      super();
   }
}
