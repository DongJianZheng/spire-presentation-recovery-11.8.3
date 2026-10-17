package com.spire.presentation.packages;

public class sprcag {
   public int spr_u2538__u2328_/* $VF was: spr┸⌨ */(byte[] abyte, int i) {
      boolean flag = false;
      return this.spr_u258A__u2247_/* $VF was: spr▊≇ */(abyte[i + 0]) << 0
         | this.spr_u258A__u2247_/* $VF was: spr▊≇ */(abyte[i + 1]) << 8
         | this.spr_u258A__u2247_/* $VF was: spr▊≇ */(abyte[i + 2]) << 16
         | this.spr_u258A__u2247_/* $VF was: spr▊≇ */(abyte[i + 3]) << 24;
   }

   public byte[] spr_u25CF__u2247_/* $VF was: spr●≇ */(int i) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)(i >>> 0);
      abyte[1] = (byte)(i >>> 8);
      abyte[2] = (byte)(i >>> 16);
      abyte[3] = (byte)(i >>> 24);
      return abyte;
   }

   public long spr_u2153__u2247_/* $VF was: spr⅓≇ */(byte[] abyte, int i) {
      long j = 0L;
      return this.spr_u2593__u2328_/* $VF was: spr▓⌨ */(abyte[i + 0]) << 0
         | this.spr_u2593__u2328_/* $VF was: spr▓⌨ */(abyte[i + 1]) << 8
         | this.spr_u2593__u2328_/* $VF was: spr▓⌨ */(abyte[i + 2]) << 16
         | this.spr_u2593__u2328_/* $VF was: spr▓⌨ */(abyte[i + 3]) << 24
         | this.spr_u2593__u2328_/* $VF was: spr▓⌨ */(abyte[i + 4]) << 32
         | this.spr_u2593__u2328_/* $VF was: spr▓⌨ */(abyte[i + 5]) << 40
         | this.spr_u2593__u2328_/* $VF was: spr▓⌨ */(abyte[i + 6]) << 48
         | this.spr_u2593__u2328_/* $VF was: spr▓⌨ */(abyte[i + 7]) << 56;
   }

   public int[] spr_u2542__u2247_/* $VF was: spr╂≇ */(byte[] abyte, int i, int j) {
      int[] aint1 = new int[j];
      int j1 = 1;
      int[] aint = aint1;

      int k;
      for (int l = k = 0; l < j; l = k) {
         int i1 = k;
         j1 = this.spr_u2538__u2328_/* $VF was: spr┸⌨ */(abyte, i + 4 * k);
         k++;
         aint[i1] = j1;
      }

      return aint;
   }

   public byte[] spr_u222D__u2328_/* $VF was: spr∭⌨ */(long i) {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      abyte[0] = (byte)(i >>> 0);
      abyte[1] = (byte)(i >>> 8);
      abyte[2] = (byte)(i >>> 16);
      abyte[3] = (byte)(i >>> 24);
      abyte[4] = (byte)(i >>> 32);
      abyte[5] = (byte)(i >>> 40);
      abyte[6] = (byte)(i >>> 48);
      abyte[7] = (byte)(i >>> 56);
      return abyte;
   }

   private long spr_u2593__u2328_(byte arg0) {
      return (long)arg0 & 255L;
   }

   private int spr_u258A__u2247_(byte arg0) {
      return arg0 & 255;
   }
}
