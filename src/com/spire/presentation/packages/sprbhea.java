package com.spire.presentation.packages;

public class sprbhea {
   private final Object spr_u2018_ = new Object();
   private sprvkja spr_u2020_;
   private sprmfea spr_u2026_;
   private sprehea spr_u203C_;
   private Boolean spr_u201D_ = false;
   private sprniea spr_u2031_;

   public sprbhea(sprvkja sprvkja) {
      this.spr_u2026_ = new sprmfea();
      this.spr_u2031_ = new sprniea();
      this.spr_u2020_ = sprvkja;
   }

   public sprbnja spr_u25A2__u2121_/* $VF was: spr▢℡ */(sprpeja sprpeja, int i, int j, boolean k) {
      synchronized (this.spr_u2018_) {
         if (this.spr_u2524__u25D1_/* $VF was: spr┤◑ */()) {
            throw new spreica(sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("8{\u000e\u007f\u001bbZ{\t2\u001b~\bw\u001bv\u00032\u0016}\u0019y\u001fv"));
         }

         sprehea sprehea = new sprehea(sprpeja.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), i, j);
         sprbnja sprbnja = this.spr_u2527__u2121_/* $VF was: spr┧℡ */(this.spr_u2020_, sprehea).spr_u252F__u2019_/* $VF was: spr┯’ */((boolean)k);
         this.spr_u222C__u2120_/* $VF was: spr∬℠ */();
         this.spr_u203C_ = sprehea;
         return sprbnja;
      }
   }

   public void spr_u2326__u2120_/* $VF was: spr⌦℠ */(sprbnja sprbnja) {
      if (sprbnja == null) {
         throw new sprquha(sprjvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\t?\t \r9\r?H$\u001bm\u0006\"\u001cm\u001e,\u0004$\f"));
      }

      synchronized (this.spr_u2018_) {
         if (!this.spr_u2524__u25D1_/* $VF was: spr┤◑ */()) {
            throw new sprzxia(sprwrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\u0017s\u001dwZ{\t2\u0014}\u000e2\u0016}\u0019y\u001fv"));
         }

         this.spr_u00AC__u2120_/* $VF was: spr¬℠ */(sprbnja).spr_u2581__u2018_/* $VF was: spr▁‘ */();
         this.spr_u2153__u2122_/* $VF was: spr⅓™ */();
      }
   }

   public boolean spr_u2524__u25D1_/* $VF was: spr┤◑ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = (3 ^ 5) << 4 ^ 1;
      int i1 = 4 << 4 ^ 3 << 2 ^ 1;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 3;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   private void spr_u222C__u2120_() {
      java.lang.Boolean recoveredValue0 = java.lang.Boolean.valueOf((boolean)(true));
      this.spr_u201D_ = recoveredValue0;
      return;
   }

   private com.spire.presentation.packages.spraca spr_u00AC__u2120_(com.spire.presentation.packages.sprbnja arg0) {
      com.spire.presentation.packages.sprniea recoveredValue0 = this.spr_u2031_;
      com.spire.presentation.packages.sprvkja recoveredValue1 = this.spr_u2020_;
      com.spire.presentation.packages.sprehea recoveredValue2 = this.spr_u203C_;
      com.spire.presentation.packages.spraca recoveredValue3 = ((com.spire.presentation.packages.sprniea)(recoveredValue0)).spr_u00A9__u2121_((com.spire.presentation.packages.sprvkja)(recoveredValue1), (com.spire.presentation.packages.sprehea)(recoveredValue2), (com.spire.presentation.packages.sprbnja)(arg0));
      return recoveredValue3;
   }

   private com.spire.presentation.packages.sprmda spr_u2527__u2121_(com.spire.presentation.packages.sprvkja arg0, com.spire.presentation.packages.sprehea arg1) {
      com.spire.presentation.packages.sprmfea recoveredValue0 = this.spr_u2026_;
      com.spire.presentation.packages.sprmda recoveredValue1 = ((com.spire.presentation.packages.sprmfea)(recoveredValue0)).spr_u2527__u2121_((com.spire.presentation.packages.sprvkja)(arg0), (com.spire.presentation.packages.sprehea)(arg1));
      return recoveredValue1;
   }

   private void spr_u2153__u2122_() {
      java.lang.Boolean recoveredValue0 = java.lang.Boolean.valueOf((boolean)(false));
      this.spr_u201D_ = recoveredValue0;
      return;
   }
}
