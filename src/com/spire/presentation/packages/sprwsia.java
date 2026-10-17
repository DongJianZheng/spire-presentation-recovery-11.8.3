package com.spire.presentation.packages;

public class sprwsia {
   private sprdyia spr_u201D_;
   private long spr_u2031_;

   public sprdyia spr_u2555__u201C_/* $VF was: spr╕“ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 3 ^ 5;
      int k1 = 4 << 4 ^ 3 << 1;
      int l1 = 2 << 3 ^ 2;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public void spr_u222E__u2247__uFEFF__u2014_/* $VF was: spr∮≇﻿— */(sprdyia sprdyia) {
      if (sprdyia == null) {
         throw new sprkyja("value");
      }

      this.spr_u201D_ = sprdyia;
   }

   public sprwsia(sprdyia sprdyia, long i) {
      if (sprdyia == null) {
         throw new sprkyja("group");
      }

      if (i >= 0L && i <= spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(4294967295L, 10)) {
         this.spr_u201D_ = sprdyia;
         this.spr_u2031_ = i;
      } else {
         throw new sprawja(sprrgf.spr_u2156__u201C_/* $VF was: spr⅖“ */("h5h=e6y"));
      }
   }

   public long spr_u2505__u224C__uFEFF__u2014_/* $VF was: spr┅≌﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u2031__u224C__uFEFF__u2014_/* $VF was: spr‱≌﻿— */(long i) {
      if (i >= 0L && i <= spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(4294967295L, 10)) {
         this.spr_u2031_ = i;
      } else {
         throw new sprawja("value");
      }
   }

   public sprwsia(sprdyia sprdyia) {
      this(sprdyia, spresca.spr_u203B__u2158_/* $VF was: spr※⅘ */(0, 9));
   }
}
