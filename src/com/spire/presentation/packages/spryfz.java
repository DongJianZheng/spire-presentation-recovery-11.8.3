package com.spire.presentation.packages;

public class spryfz {
   public sprkyq spr_u00B6_;
   public String spr_u201C_;
   public String spr_u2018_;
   public sprpcz spr_u2020_;
   public byte[] spr_u2026_;
   public long spr_u203C_ = Long.MIN_VALUE;
   public Object spr_u201D_;
   public sprvzm spr_u2031_;

   public spryfz(String s) {
      this.spr_u2018_ = null;
      this.spr_u201C_ = null;
      this.spr_u2026_ = null;
      this.spr_u2031_ = null;
      this.spr_u00B6_ = null;
      this.spr_u2020_ = null;
      this.spr_u201D_ = null;
      this.spr_u2018_ = s;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static byte[] spr_u3020__u2591_/* $VF was: spr〠░ */(sprhdn sprhdn, sprvzm sprvzm) throws Exception {
      byte[] abyte1 = new byte[(int)sprvzm.spr_u2546__u2504_/* $VF was: spr╆┄ */()];
      boolean flag1 = true;
      byte[] abyte = abyte1;
      sprhdn sprhdnx = sprhdn;
      synchronized (sprhdn) {
         spreen spreen = sprvzm.spr_u2527__u2505_/* $VF was: spr┧┅ */();
         boolean flag = false /* VF: Semaphore variable */;

         try {
            flag = true;
            int a = 0;

            while (a < abyte.length) {
               a += spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, a, abyte.length - a);
            }

            flag = false;
         } finally {
            if (flag) {
               if (spreen != null) {
                  spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
               }
            }
         }

         sprhdn sprhdnxx;
         if (spreen != null) {
            sprhdnxx = sprhdnx;
            spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         } else {
            sprhdnxx = sprhdnx;
         }

         // $VF: monitorexit
         return abyte;
      }
   }

   public spryfz(sprvzm sprvzm) {
      this.spr_u2018_ = null;
      this.spr_u201C_ = null;
      this.spr_u2026_ = null;
      this.spr_u2031_ = null;
      this.spr_u00B6_ = null;
      this.spr_u2020_ = null;
      this.spr_u201D_ = null;
      this.spr_u2018_ = "/" + sprvzm.spr_u2509__u2021_/* $VF was: spr┉‡ */();
      this.spr_u2031_ = sprvzm;
      this.spr_u203C_ = sprvzm.spr_u21A1__u2505_/* $VF was: spr↡┅ */();
   }

   public void spr_u2592__u2590_/* $VF was: spr▒▐ */(sprhdn sprhdn) throws Exception {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = spr_u3020__u2591_/* $VF was: spr〠░ */(sprhdn, this.spr_u2031_);
      }
   }

   public spryfz(String s, byte[] abyte) {
      this.spr_u2018_ = null;
      this.spr_u201C_ = null;
      this.spr_u2026_ = null;
      this.spr_u2031_ = null;
      this.spr_u00B6_ = null;
      this.spr_u2020_ = null;
      this.spr_u201D_ = null;
      this.spr_u2018_ = s;
      this.spr_u2026_ = abyte;
      this.spr_u203C_ = sprjvaa.spr_u25CF__u2528_/* $VF was: spr●┨ */(abyte);
   }

   public long spr_u252F__u2013_/* $VF was: spr┯– */() {
      if (this.spr_u2031_ != null) {
         return this.spr_u2031_.spr_u2546__u2504_/* $VF was: spr╆┄ */();
      } else {
         return this.spr_u2026_ != null ? this.spr_u2026_.length : -1L;
      }
   }

   public long spr_u25CD__u2501_/* $VF was: spr◍━ */() {
      return this.spr_u203C_;
   }
}
