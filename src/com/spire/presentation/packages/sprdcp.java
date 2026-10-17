package com.spire.presentation.packages;

@sprtea
public class sprdcp {
   @sprtea
   public static final short spr_u2020_ = 247;
   @sprtea
   public static final short spr_u2026_ = 248;
   @sprtea
   public static final short spr_u203C_ = 238;
   @sprtea
   public static final short spr_u201D_ = 239;
   @sprtea
   public static final short spr_u2031_ = 255;

   @sprtea
   public static byte[] spr_u25A4__u251E_/* $VF was: spr▤┞ */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[abyte.length];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      abyte1[0] = (byte)((i & 65535) >> 8);
      abyte1[1] = (byte)(i & 65535);
      System.arraycopy(abyte, 2, abyte1, 2, abyte.length - 2);
      return abyte1;
   }

   @sprtea
   public static int spr_u2519__u2526_/* $VF was: spr┙┦ */(spruqo spruqo, sprsqo sprsqo, int i) {
      return ((64 * (spruqo.spr_u2031_ & 0xFF) * sprsqo.spr_u201D_ + (i & 65535) / 2) / (i & 65535) + 32) / 64;
   }
}
