package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;

public class sprpzl extends sprpnl {
   public static final int spr_u2026_ = 2;
   public static final int spr_u203C_ = 4;
   public static final int spr_u201D_ = 2;

   public sprpzl(boolean i, boolean j, String s, String s1) {
      super(20, (boolean)i, false, spr_u2510__u2476_/* $VF was: spr┐⑶ */((boolean)j, s, s1));
   }

   public String spr_u2031__u2476_/* $VF was: spr‱⑶ */() {
      return sprkoe.spr_u2102__u201D_/* $VF was: sprℂ” */(this.spr_u25A7__u2476_/* $VF was: spr▧⑶ */());
   }

   public byte[] spr_u25A7__u2476_/* $VF was: spr▧⑶ */() {
      int i = ((super.spr_u203C_[4] & 255) << 8) + (super.spr_u203C_[5] & 255);
      int j;
      byte[] abyte1 = new byte[j = ((super.spr_u203C_[6] & 255) << 8) + (super.spr_u203C_[7] & 255)];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u203C_, 8 + i, abyte, 0, j);
      return abyte;
   }

   public boolean spr_u2583__u2476_/* $VF was: spr▃⑶ */() {
      return super.spr_u203C_[0] == -128;
   }

   public sprpzl(boolean i, boolean j, byte[] abyte) {
      super(20, (boolean)i, (boolean)j, abyte);
   }

   public String spr_u224B__u2476_/* $VF was: spr≋⑶ */() {
      int i;
      byte[] abyte1 = new byte[i = ((super.spr_u203C_[4] & 255) << 8) + (super.spr_u203C_[5] & 255)];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u203C_, 8, abyte, 0, i);
      return sprkoe.spr_u2102__u201D_/* $VF was: sprℂ” */(abyte);
   }

   private static byte[] spr_u2510__u2476_(boolean compressed, String first, String second) {
      ByteArrayOutputStream output = new ByteArrayOutputStream();
      output.write(compressed ? 128 : 0);
      output.write(0);
      output.write(0);
      output.write(0);
      byte[] firstBytes = sprkoe.spr_u2026__u2021_(first);
      int firstLength = Math.min(firstBytes.length, 65535);
      if (firstLength != firstBytes.length) {
         throw new IllegalArgumentException(sprkro.spr_u2156__u201C_("NLTBTJOMnBMF\u0000FX@EFDP\u0000NA[INUN\u0000OEMGWH\r"));
      }
      byte[] secondBytes = sprkoe.spr_u2026__u2021_(second);
      int secondLength = Math.min(secondBytes.length, 65535);
      if (secondLength != secondBytes.length) {
         throw new IllegalArgumentException(sprsjo.spr_u2156__u201C_("c#y-y%b\"[-a9hlh4n)h(~l`-u%`9`la)c+y$#"));
      }
      output.write(firstLength >>> 8 & 0xFF);
      output.write(firstLength & 0xFF);
      output.write(secondLength >>> 8 & 0xFF);
      output.write(secondLength & 0xFF);
      output.write(firstBytes, 0, firstLength);
      output.write(secondBytes, 0, secondLength);
      return output.toByteArray();
   }
}
