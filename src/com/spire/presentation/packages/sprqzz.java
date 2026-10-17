package com.spire.presentation.packages;

@sprtea
public final class sprqzz {
   private sprutz spr_u201D_;
   private sprlbaa spr_u2031_;

   public sprqzz() {
      this(null, (sprutz)null);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 3 << 2 ^ 3;
      int l1 = 2 ^ 5;
      int i2 = 5 << 4 ^ 2 << 2 ^ 1;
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

   public void spr_u2013__u25CF_/* $VF was: spr–● */(sprywq sprywq, sprutz sprutz) {
      sprywq.spr_u2554__u253B_/* $VF was: spr╔┻ */(sprywq.spr_u257A__u253A_/* $VF was: spr╺┺ */("properties", "http://www.e-iceblue/Latex2MathML"));
   }

   public sprqzz(sprlbaa sprlbaa, sprutz sprutz) {
      this.spr_u2031_ = sprlbaa != null ? sprlbaa : new sprlbaa();
      this.spr_u201D_ = sprutz;
   }

   public sprywq spr_u2447__u25D0_/* $VF was: spr⑇◐ */(sprywq sprywq) {
      sprywq sprywqx = new sprywq();
      if (this.spr_u201D_ != null) {
         this.spr_u2013__u25CF_/* $VF was: spr–● */(sprywqx, this.spr_u201D_);
      }

      new spriwz(sprywqx);
      return new sprywq();
   }

   public sprqzz(sprutz sprutz) {
      this(null, sprutz);
   }

   public sprqzz(sprgla sprgla) {
      this(new sprlbaa(sprgla), (sprutz)null);
   }

   public sprqzz(sprlbaa sprlbaa, sprigaa sprigaa) {
      this(sprlbaa, sprigaa != null && sprigaa.spr_u222E__u25CD_/* $VF was: spr∮◍ */() ? sprebaa.spr_u250F__u25D0_/* $VF was: spr┏◐ */(sprigaa) : null);
   }
}
