package com.spire.presentation.packages;

@sprtea
public class sprsso {
   private byte spr_u201D_ = 1;
   private int spr_u2031_;

   @sprtea
   public void spr_u2157__u2516_/* $VF was: spr⅗┖ */(boolean i) {
      this.spr_u201D_ = (byte)(this.spr_u201D_ & 0xFF & 251 | (i ? 1 : 0) << 2);
   }

   @sprtea
   public void spr_u222E__u2516_/* $VF was: spr∮┖ */(boolean i) {
      this.spr_u201D_ = (byte)(this.spr_u201D_ & 0xFF & 239 | (i ? 1 : 0) << 4);
   }

   @sprtea
   public void spr_u233B__u251A_/* $VF was: spr⌻┚ */(boolean i) {
      this.spr_u201D_ = (byte)(this.spr_u201D_ & 0xFF & 191 | (i ? 1 : 0) << 6);
   }

   @sprtea
   public boolean spr_u322B__u20E1__u2511_/* $VF was: spr㈫⃡┑ */() {
      return (this.spr_u201D_ & 255 & 64) >> 6 != 0;
   }

   @sprtea
   public void spr_u2447__u2516_/* $VF was: spr⑇┖ */(boolean i) {
      this.spr_u201D_ = (byte)(this.spr_u201D_ & 0xFF & 247 | (i ? 1 : 0) << 3);
   }

   @sprtea
   public boolean spr_u2505__u2516_/* $VF was: spr┅┖ */() {
      return (this.spr_u201D_ & 255 & 8) >> 3 != 0;
   }

   @sprtea
   public void spr_u2524__u251A_/* $VF was: spr┤┚ */(boolean i) {
      this.spr_u201D_ = (byte)(this.spr_u201D_ & 0xFF & 253 | (i ? 1 : 0) << 1);
   }

   @sprtea
   public sprsso spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprsso sprsso = new sprsso();
      sprsso.spr_u233B__u251A_/* $VF was: spr⌻┚ */(this.spr_u322B__u20E1__u2511_/* $VF was: spr㈫⃡┑ */());
      sprsso.spr_u2524__u251A_/* $VF was: spr┤┚ */(this.spr_u322D__u20DF__u2511_/* $VF was: spr㈭⃟┑ */());
      sprsso.spr_u2447__u2516_/* $VF was: spr⑇┖ */(this.spr_u2505__u2516_/* $VF was: spr┅┖ */());
      sprsso.spr_u2157__u2516_/* $VF was: spr⅗┖ */(this.spr_u2583__u2516_/* $VF was: spr▃┖ */());
      sprsso.spr_u222E__u2516_/* $VF was: spr∮┖ */(this.spr_u253F__u2516_/* $VF was: spr┿┖ */());
      sprsso.spr_u250F__u2516_/* $VF was: spr┏┖ */(this.spr_u2446__u251A_/* $VF was: spr⑆┚ */());
      return sprsso;
   }

   @sprtea
   public boolean spr_u2583__u2516_/* $VF was: spr▃┖ */() {
      return (this.spr_u201D_ & 255 & 4) >> 2 != 0;
   }

   @sprtea
   public boolean spr_u253F__u2516_/* $VF was: spr┿┖ */() {
      return (this.spr_u201D_ & 255 & 16) >> 4 != 0;
   }

   @sprtea
   public void spr_u250F__u2516_/* $VF was: spr┏┖ */(int i) {
      this.spr_u2031_ = i;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 3 ^ 5;
      int l1 = (2 ^ 5) << 4;
      int i2 = 4 << 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @sprtea
   public boolean spr_u322D__u20DF__u2511_/* $VF was: spr㈭⃟┑ */() {
      return (this.spr_u201D_ & 255 & 2) >> 1 != 0;
   }

   @sprtea
   public int spr_u2446__u251A_/* $VF was: spr⑆┚ */() {
      return this.spr_u2031_;
   }
}
