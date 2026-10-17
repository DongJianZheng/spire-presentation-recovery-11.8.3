package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;

public final class sprznk extends ByteArrayOutputStream {
   public synchronized byte[] spr_u251C__u2444_/* $VF was: spr├⑄ */(sprbyk sprbyk) {
      byte[] abyte1 = new byte[64];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprbyk.spr_u257C__u2446_/* $VF was: spr╼⑆ */(0, null, this.buf, 0, this.count, abyte, 0);
      this.reset();
      return abyte1;
   }

   @Override
   public synchronized void reset() {
      sproze.spr_u2557__u222C_/* $VF was: spr╗∬ */(this.buf, 0, this.count, (byte)0);
      this.count = 0;
   }

   public synchronized boolean spr_u2527__u2444_/* $VF was: spr┧⑄ */(sprnuk sprnuk, byte[] abyte) {
      if (64 != abyte.length) {
         this.reset();
         return false;
      } else {
         boolean flag = sprnuk.spr_u2516__u2446_/* $VF was: spr┖⑆ */(0, null, this.buf, 0, this.count, abyte, 0);
         this.reset();
         return flag;
      }
   }

   private sprznk() {
      super();
   }

   public sprznk(com.spire.presentation.packages.sprrjk arg0) {
      this();
   }
}
