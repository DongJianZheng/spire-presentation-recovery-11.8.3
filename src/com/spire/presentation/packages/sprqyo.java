package com.spire.presentation.packages;

@sprtea
public class sprqyo implements Cloneable {
   private spreen spr_u2020_;
   private String spr_u2026_;
   private String spr_u203C_;
   private Object spr_u201D_ = new Object();
   private sprdso spr_u2031_;

   public void spr_u254B__u2516_/* $VF was: spr╋┖ */(spreen spreen) {
      this.spr_u2020_ = spreen;
   }

   public sprpdja spr_u00B6__u251A_/* $VF was: spr¶┚ */() {
      return sprmvo.spr_u2449__u2516_/* $VF was: spr⑉┖ */(this.spr_u2020_);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int k1 = 5 << 4 ^ 4 << 1;
      int l1 = (3 ^ 5) << 4 ^ 5 << 1;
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

   public sprqyo(String s, String s1) {
      sprpop.spr_u2543__u252B_/* $VF was: spr╃┫ */(s, sprrxj.spr_u2156__u201C_/* $VF was: spr⅖“ */("AtCa\u007ft\\p"));
      this.spr_u2026_ = s;
      this.spr_u203C_ = s1;
      this.spr_u2020_ = new sprpdja();
      this.spr_u2031_ = new sprdso(s);
   }

   public String spr_u00A9__u251A_/* $VF was: spr©┚ */(sprwro sprwro) {
      if (sprwro.spr_u250C__u251A_/* $VF was: spr┌┚ */()) {
         throw new IllegalStateException(sprbki.spr_u2156__u201C_/* $VF was: spr⅖“ */("B(#/m2f4m'ofw'q!f2#/pff>s#`2f\"#.f4fh"));
      } else {
         return sprhxo.spr_u2242__u2516_/* $VF was: spr≂┖ */(this.spr_u2026_, sprwro.spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
      }
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   public String spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u203C_;
   }

   public sprdso spr_u258A__u2516_/* $VF was: spr▊┖ */() {
      return this.spr_u2031_;
   }

   public void spr_u233C__u251A_/* $VF was: spr⌼┚ */(String s) {
      this.spr_u203C_ = s;
   }

   public sprqyo spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprqyo sprqyo = (sprqyo)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
      synchronized (this.spr_u201D_) {
         sprqyo.spr_u254B__u2516_/* $VF was: spr╋┖ */(new sprpdja());
         this.spr_u25D1__u250D_/* $VF was: spr◑┍ */().spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         sprmvo.spr_u25A5__u2516_/* $VF was: spr▥┖ */(this.spr_u25D1__u250D_/* $VF was: spr◑┍ */(), sprqyo.spr_u25D1__u250D_/* $VF was: spr◑┍ */());
         return sprqyo;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2519__u2516_/* $VF was: spr┙┖ */(String s) throws Exception {
      sprgfja sprgfja = sprbhja.spr_u252D__u215B_/* $VF was: spr┭⅛ */(s);

      try {
         this.spr_u2020_.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         sprmvo.spr_u25A5__u2516_/* $VF was: spr▥┖ */(this.spr_u2020_, sprgfja);
         this.spr_u2020_.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      } catch (Throwable throwable) {
         this.spr_u2020_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         throw throwable;
      }

      this.spr_u2020_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public String spr_u222D__u222B_/* $VF was: spr∭∫ */() {
      String s = sprazia.spr_u2541__u2326__uFEFF__u2014_/* $VF was: spr╁⌦﻿— */(this.spr_u2026_);
      char[] achar = new char[1];
      boolean flag = true;
      achar[0] = '.';
      return sprraia.spr_u257F__u21C6__uFEFF__u2014_/* $VF was: spr╿⇆﻿— */(s, achar);
   }

   public spreen spr_u25D1__u250D_/* $VF was: spr◑┍ */() {
      return this.spr_u2020_;
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public String spr_u2153__u2516_/* $VF was: spr⅓┖ */(String s) {
      if (!sprznp.spr_u2589__u252A_/* $VF was: spr▉┪ */(s)) {
         return "";
      }

      sprwro sprwro;
      if ((sprwro = this.spr_u2031_.spr_u2509__u2516_/* $VF was: spr┉┖ */(s)) == null) {
         return "";
      }

      if (sprwro.spr_u250C__u251A_/* $VF was: spr┌┚ */()) {
         String s1;
         if (sprrup.spr_u2031__u252A_/* $VF was: spr‱┪ */(s1 = sprwro.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())) {
            s1 = sprrup.spr_u257A__u252A_/* $VF was: spr╺┪ */(sprrup.spr_u25A9__u252A_/* $VF was: spr▩┪ */(s1));
         }

         return s1;
      } else {
         return sprrup.spr_u2122__u2522_/* $VF was: spr™┢ */(sprwro.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())
            ? sprwro.spr_u2504__u21C7_/* $VF was: spr┄⇇ */()
            : this.spr_u00A9__u251A_/* $VF was: spr©┚ */(sprwro);
      }
   }
}
