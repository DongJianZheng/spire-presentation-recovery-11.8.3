package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;

public final class sprmkk extends ByteArrayOutputStream {
   public synchronized byte[] spr_u2019__u2446_/* $VF was: spr’⑆ */(sprbyk sprbyk, byte[] abyte) {
      byte[] abyte2 = new byte[64];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      sprbyk.spr_u257C__u2446_/* $VF was: spr╼⑆ */(1, abyte, this.buf, 0, this.count, abyte1, 0);
      this.reset();
      return abyte2;
   }

   @Override
   public synchronized void reset() {
      sproze.spr_u2557__u222C_/* $VF was: spr╗∬ */(this.buf, 0, this.count, (byte)0);
      this.count = 0;
   }

   public synchronized boolean spr_u2555__u2444_/* $VF was: spr╕⑄ */(sprnuk sprnuk, byte[] abyte, byte[] abyte1) {
      if (64 != abyte1.length) {
         this.reset();
         return false;
      } else {
         boolean flag = sprnuk.spr_u2516__u2446_/* $VF was: spr┖⑆ */(1, abyte, this.buf, 0, this.count, abyte1, 0);
         this.reset();
         return flag;
      }
   }

   private sprmkk() {
      super();
   }

   public sprmkk(com.spire.presentation.packages.sprohk arg0) {
      this();
   }
}
