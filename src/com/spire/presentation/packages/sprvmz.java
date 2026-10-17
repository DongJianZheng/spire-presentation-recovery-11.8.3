package com.spire.presentation.packages;

public class sprvmz {
   public sprvgz spr_u2020_;
   private sprgmja spr_u2026_;
   public float spr_u203C_;
   public sprrbca spr_u201D_;
   public float spr_u2031_;

   public sprsuja spr_u2327__u253A_/* $VF was: spr⌧┺ */() throws Exception {
      this.spr_u224B__u253A_/* $VF was: spr≋┺ */();
      return new sprsuja(this.spr_u2031_, this.spr_u203C_);
   }

   public String spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u2020_.spr_u2020_;
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() throws Exception {
      this.spr_u224B__u253A_/* $VF was: spr≋┺ */();
      return this.spr_u2026_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprvmz(sprvgz sprvgz, sprcjz sprcjz) throws Exception {
      sprvgz sprvgzx;
      label62: {
         this.spr_u201D_ = null;
         this.spr_u2020_ = sprvgz;
         if (this.spr_u2020_.spr_u2031_ == null) {
            spreen spreen = this.spr_u2020_.spr_u2026_.spr_u2527__u2505_/* $VF was: spr┧┅ */();
            boolean flag = false /* VF: Semaphore variable */;

            try {
               flag = true;
               sprvgzx = this.spr_u2020_;
               byte[] abyte = new byte[(int)this.spr_u2020_.spr_u2026_.spr_u2546__u2504_/* $VF was: spr╆┄ */()];
               boolean flag1 = true;
               sprvgzx.spr_u2031_ = abyte;
               int a = 0;

               int j;
               do {
                  j = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u2020_.spr_u2031_, a, this.spr_u2020_.spr_u2031_.length - a);
                  a += j;
               } while (j > 0 && this.spr_u2020_.spr_u2031_.length - a > 0);

               sprvgz.spr_u2026_ = null;
               flag = false;
            } finally {
               if (flag) {
                  if (spreen != null) {
                     spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  }
               }
            }

            if (spreen != null) {
               sprvgzx = sprvgz;
               spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               break label62;
            }
         }

         sprvgzx = sprvgz;
      }

      sprvgzx.spr_u201D_ = this;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 1;
      int l1 = 1 << 3 ^ 3 ^ 5;
      int i2 = 3 << 3 ^ 4;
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

   public long spr_u2536__u2539_/* $VF was: spr┶┹ */() {
      return this.spr_u2020_.spr_u25CD__u2501_/* $VF was: spr◍━ */();
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() throws Exception {
      this.spr_u224B__u253A_/* $VF was: spr≋┺ */();
      return this.spr_u2026_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   public sprgmja spr_u2523__u00A7_/* $VF was: spr┣§ */() throws Exception {
      this.spr_u224B__u253A_/* $VF was: spr≋┺ */();
      super.clone();
      return (sprgmja)super.clone();
   }

   public byte[] spr_u2157__u2593_/* $VF was: spr⅗▓ */() {
      return this.spr_u2020_.spr_u2031_;
   }

   public sprgmja spr_u2532__u253A_/* $VF was: spr┲┺ */() throws Exception {
      this.spr_u224B__u253A_/* $VF was: spr≋┺ */();
      return this.spr_u2026_;
   }

   public byte[] spr_u2525__u2594_/* $VF was: spr┥▔ */() {
      return (byte[])this.spr_u2020_.spr_u2031_.clone();
   }

   public String spr_u25D1__u2539_/* $VF was: spr◑┹ */() {
      return this.spr_u2020_.spr_u203C_;
   }

   @Override
   public int hashCode() {
      return (int)(this.spr_u2536__u2539_/* $VF was: spr┶┹ */() & 4294967295L);
   }

   public sprvmz(sprvgz sprvgz, sprcjz sprcjz, sprgmja sprgmja) throws Exception {
      this(sprvgz, sprcjz);
      this.spr_u2026_ = sprgmja;
   }

   private void spr_u224B__u253A_() throws Exception {
      if (this.spr_u2026_ == null) {
         sprpdja a = new sprpdja(this.spr_u2020_.spr_u2031_, false);
         this.spr_u2026_ = sprgmja.spr_u21C7__u201C_(a);
         this.spr_u2031_ = this.spr_u2026_.spr_u2026__u2513_();
         this.spr_u203C_ = this.spr_u2026_.spr_u2544__u250F_();
         if (this.spr_u2026_ instanceof sprvkja) {
            sprgmja a__local152_21 = this.spr_u2026_;
            this.spr_u2026_ = new sprvkja(this.spr_u2026_);
            a__local152_21.dispose();
         }

         a.spr_u222C__uFEFF__u2014_();
      }
   }
}
