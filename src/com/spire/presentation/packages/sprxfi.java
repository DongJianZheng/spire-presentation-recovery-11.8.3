package com.spire.presentation.packages;

import java.security.spec.KeySpec;

public class sprxfi implements KeySpec {
   private final int spr_u2018_;
   private final char[] spr_u2020_;
   private final byte[] spr_u2026_;
   private final int spr_u203C_;
   private final int spr_u201D_;
   private final int spr_u2031_;

   public char[] spr_u2522_/* $VF was: spr┢ */() {
      return this.spr_u2020_;
   }

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2026_);
   }

   public sprxfi(char[] achar, byte[] abyte, int i, int j, int k, int l) {
      this.spr_u2020_ = achar;
      this.spr_u2026_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      this.spr_u2018_ = i;
      this.spr_u2031_ = j;
      this.spr_u201D_ = k;
      this.spr_u203C_ = l;
   }

   public int spr_u2513__u21C7_/* $VF was: spr┓⇇ */() {
      return this.spr_u203C_;
   }

   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2031_;
   }

   public int spr_u252C__u233E_/* $VF was: spr┬⌾ */() {
      return this.spr_u201D_;
   }

   public int spr_u2591__u233C_/* $VF was: spr░⌼ */() {
      return this.spr_u2018_;
   }
}
