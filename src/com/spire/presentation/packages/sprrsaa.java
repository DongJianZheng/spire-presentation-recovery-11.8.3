package com.spire.presentation.packages;

import java.util.Iterator;

public class sprrsaa {
   private int spr_u2018_;
   public static String spr_u2020_ = "_PID_HLINKS";
   private sprkoaa spr_u2026_;
   public static String spr_u203C_ = "_PID_LINKBASE";
   private spragp spr_u201D_ = new spragp();
   private sprvsaa spr_u2031_;

   public long spr_u2156__u25A5_/* $VF was: spr⅖▥ */() {
      return ((Long)this.spr_u201D_.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(this.spr_u201D_.size() - 1) & 4294967295L) + 1L;
   }

   public void spr_u2500__u25A5_/* $VF was: spr─▥ */(String s) {
      if (this.spr_u2026_ != null && this.spr_u2026_.spr_u2510__u2013_/* $VF was: spr┐– */().spr_u2444__u00A9_/* $VF was: spr⑄© */(s)) {
         long i = (Long)this.spr_u2026_.spr_u2510__u2013_/* $VF was: spr┐– */().spr_u2447__u00A9_/* $VF was: spr⑇© */(s);
         this.spr_u2026_.spr_u2510__u2013_/* $VF was: spr┐– */().spr_u2527__u00AC_/* $VF was: spr┧¬ */(s);
         this.spr_u201D_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(i);
      }
   }

   public spragp spr_u25A5__u251F_/* $VF was: spr▥┟ */() {
      return this.spr_u201D_;
   }

   public void spr_u2339__u25A5_/* $VF was: spr⌹▥ */(String s, Object object) {
      if (this.spr_u2026_ == null) {
         this.spr_u00A7__u25A4_/* $VF was: spr§▤ */();
      }

      if (this.spr_u2026_.spr_u2510__u2013_/* $VF was: spr┐– */().spr_u2444__u00A9_/* $VF was: spr⑄© */(s)) {
         long j = (Long)this.spr_u2026_.spr_u2510__u2013_/* $VF was: spr┐– */().spr_u2447__u00A9_/* $VF was: spr⑇© */(s);
         this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(j, object);
      } else {
         long i = 2L;

         for (sprrsaa sprrsaa = this; sprrsaa.spr_u201D_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(i); sprrsaa = this) {
            i++;
         }

         this.spr_u2026_.spr_u2510__u2013_/* $VF was: spr┐– */().spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, i);
         this.spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(i, object);
      }
   }

   public byte[] spr_u244A__u2122_/* $VF was: spr⑊™ */() throws Exception {
      sprpdja sprpdja = new sprpdja();
      sprfgja a = new sprfgja(sprpdja);
      a.spr_u2121__u251A_/* $VF was: spr℡┚ */(0L);
      a.spr_u2121__u251A_/* $VF was: spr℡┚ */(0L);
      int ax;
      byte[] abyte1 = new byte[(ax = this.spr_u201D_.size()) * 8];
      boolean flag1 = true;
      a.spr_u2551__u2444_/* $VF was: spr║⑄ */(abyte1);
      int[] aint1 = new int[ax];
      boolean flag = true;
      int[] aint = aint1;
      int j = 0;

      Iterator axx;
      for (Iterator iterator2 = axx = this.spr_u201D_.iterator(); iterator2.hasNext(); iterator2 = axx) {
         byte[] axxx = ((sprkla)((sprnyja)axx.next()).getValue()).spr_u244A__u2122_/* $VF was: spr⑊™ */();
         int i1 = j++;
         a.spr_u2551__u2444_/* $VF was: spr║⑄ */(axxx);
         aint[i1] = axxx.length;
      }

      sprpdja.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
      a.spr_u2121__u251A_/* $VF was: spr℡┚ */(sprpdja.spr_u2031__u2013_/* $VF was: spr‱– */());
      a.spr_u2121__u251A_/* $VF was: spr℡┚ */(ax);
      int l = 8 + ax * 8;
      j = 0;
      Iterator axxx = this.spr_u201D_.iterator();

      for (Iterator iterator3 = axxx; iterator3.hasNext(); j++) {
         long axxxx = (Long)((sprnyja)axxx.next()).getKey();
         iterator3 = axxx;
         a.spr_u2121__u251A_/* $VF was: spr℡┚ */(axxxx);
         a.spr_u2121__u251A_/* $VF was: spr℡┚ */(l);
         l += aint[j];
      }

      a.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   public sprrsaa(spreen spreen, long i, int j) throws Exception {
      this.spr_u2018_ = 1252;
      spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(i & 4294967295L, 0);
      sprujo a;
      sprujo sprujox = a = new sprujo(spreen);
      long ax = sprujox.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      long axx = sprujox.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      if ((axx & 4294967295L & 4369L) == 0L && (axx & 4294967295L & 286326784L) != 0L) {
         throw new sprpvaa(sprvei.spr_u2156__u201C_/* $VF was: spr⅖“ */("V!i#c!r*& c'& r<t6bso=&\u0011o4C=b:g=&5i!k2r"));
      }

      spragp spragp = new spragp();
      spragp spragpx = new spragp();

      int axxx;
      for (int j4 = axxx = 0; j4 < (axx & 4294967295L); j4 = axxx) {
         long axxxx = a.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         Long olong = a.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         axxx++;
         spragp.spr_u257A__u00AC_/* $VF was: spr╺¬ */(olong, axxxx);
      }

      for (int i4 = axxx = 0; i4 < spragp.size(); i4 = axxx) {
         long i3 = (Long)spragp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(axxx);
         long l1 = (Long)spragp.spr_u2447__u00A9_/* $VF was: spr⑇© */(i3);
         long j2;
         spragp spragpxx;
         if (axxx + 1 < spragp.size()) {
            j2 = ((Long)spragp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(axxx + 1) & 4294967295L) - (i3 & 4294967295L);
            spragpxx = spragpx;
         } else {
            j2 = (ax & 4294967295L) - (i3 & 4294967295L);
            spragpxx = spragpx;
         }

         Long olong1 = l1;
         axxx++;
         spragpxx.spr_u257A__u00AC_/* $VF was: spr╺¬ */(olong1, j2);
      }

      Iterator iterator = spragp.iterator();

      while (iterator.hasNext()) {
         sprnyja sprnyjax;
         long k1 = (Long)(sprnyjax = (sprnyja)iterator.next()).getKey();
         long i2 = (Long)sprnyjax.getValue();
         long k2 = (Long)spragpx.spr_u2447__u00A9_/* $VF was: spr⑇© */(i2);
         spreen.spr_u2509__u2502_/* $VF was: spr┉│ */((i & 4294967295L) + (k1 & 4294967295L), 0);
         byte[] axxxx = a.spr_u2046__u2514_/* $VF was: spr⁆└ */((int)(k2 & 4294967295L));
         if ((i2 & 4294967295L) != 0L) {
            this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(i2, new sprbzaa(axxxx));
         }
      }

      sprbzaa sprbzaa = (sprbzaa)this.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(1L);
      this.spr_u2018_ = sprbzaa != null ? (Short)sprbzaa.spr_u25A0__u25A5_/* $VF was: spr■▥ */(sprbzaa, 0) : 1252;
      Iterator iterator1 = spragp.iterator();

      while (iterator1.hasNext()) {
         sprnyja sprnyja;
         long k3;
         if (((k3 = (Long)(sprnyja = (sprnyja)iterator1.next()).getValue()) & 4294967295L) == 0L) {
            long l3 = (Long)sprnyja.getKey();
            long l2 = (Long)spragpx.spr_u2447__u00A9_/* $VF was: spr⑇© */(k3);
            spreen.spr_u2509__u2502_/* $VF was: spr┉│ */((i & 4294967295L) + (l3 & 4294967295L), 0);
            byte[] abyte1 = a.spr_u2046__u2514_/* $VF was: spr⁆└ */((int)(l2 & 4294967295L));
            this.spr_u2026_ = new sprkoaa(abyte1, this.spr_u2018_);
            this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(k3, this.spr_u2026_);
         }
      }

      Object object;
      if (j == 1 && this.spr_u2026_ != null && (object = this.spr_u2026_.spr_u2510__u2013_/* $VF was: spr┐– */().spr_u2447__u00A9_/* $VF was: spr⑇© */(spr_u2020_)) != null) {
         long j3 = (Long)object;
         sprbzaa sprbzaax = (sprbzaa)this.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(j3);
         this.spr_u2031_ = new sprvsaa(sprbzaax);
         this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(j3, this.spr_u2031_);
      }
   }

   public void spr_u00A7__u25A4_/* $VF was: spr§▤ */() {
      this.spr_u2026_ = new sprkoaa();
      this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(0, this.spr_u2026_);
   }

   public int spr_u232D__u25A5_/* $VF was: spr⌭▥ */() {
      return this.spr_u2018_;
   }

   public sprkoaa spr_u2526__u252F_/* $VF was: spr┦┯ */() {
      return this.spr_u2026_;
   }

   public Object spr_u2593__u25A5_/* $VF was: spr▓▥ */(String s) {
      return this.spr_u2026_ != null && this.spr_u2026_.spr_u2510__u2013_/* $VF was: spr┐– */().spr_u2444__u00A9_/* $VF was: spr⑄© */(s)
         ? this.spr_u233A__u25A5_/* $VF was: spr⌺▥ */((Long)this.spr_u2026_.spr_u2510__u2013_/* $VF was: spr┐– */().spr_u2447__u00A9_/* $VF was: spr⑇© */(s))
         : null;
   }

   public sprrsaa() {
      this.spr_u2018_ = 1252;
      this.spr_u2026_ = new sprkoaa();
      this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(0L, this.spr_u2026_);
      this.spr_u2018_ = 1200;
      this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(1L, new sprbzaa((short)(this.spr_u2018_ & 65535)));
      this.spr_u2026_.spr_u2510__u2013_/* $VF was: spr┐– */().spr_u257A__u00AC_/* $VF was: spr╺¬ */(spr_u2020_, 2L);
      this.spr_u2031_ = new sprvsaa();
      this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(2L, this.spr_u2031_);
   }

   public Object spr_u233A__u25A5_/* $VF was: spr⌺▥ */(long i) {
      Object a;
      if ((a = this.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(i)) != null) {
         return a instanceof sprbzaa ? sprbzaa.spr_u25A0__u25A5_/* $VF was: spr■▥ */((sprbzaa)a, this.spr_u2018_ & 65535) : a;
      } else {
         return null;
      }
   }
}
