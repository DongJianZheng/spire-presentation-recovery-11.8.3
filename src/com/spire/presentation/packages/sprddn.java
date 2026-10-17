package com.spire.presentation.packages;

@sprtea
public class sprddn implements sprqq, Cloneable {
   private boolean spr_u00B6_;
   public sprwen spr_u201C_;
   private sprtyo spr_u2018_;
   private sprpv spr_u2020_;
   private int spr_u2026_;
   private sprvrx<sprzvm> spr_u203C_;
   private byte[] spr_u201D_;
   private boolean spr_u2031_;

   public static long spr_u252E__u2504_/* $VF was: spr┮┄ */(spreen spreen, long i, int j) {
      if (spreen == null) {
         throw new NullPointerException("stream");
      }

      if (spreen.spr_u2046__u2502_/* $VF was: spr⁆│ */() && spreen.spr_u251D__u2502_/* $VF was: spr┝│ */()) {
         long k;
         if ((k = spreen.spr_u2031__u2013_/* $VF was: spr‱– */()) < 4L) {
            return -1L;
         }

         byte[] abyte1 = new byte[4];
         boolean flag1 = true;
         byte[] abyte = abyte1;
         long l = Math.max(0L, k - j);
         long i1 = k - 1L - 4L;
         spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(i1);
         spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 4);
         long j1 = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, 0);
         boolean flag = j1 == i;
         if (!flag) {
            while (i1 > l) {
               j1 <<= 8;
               spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(--i1);
               if ((j1 = (j1 & 4294967295L) + (spreen.spr_u2501__u00A9_/* $VF was: spr━© */() & 4294967295L)) == i) {
                  return (flag = true) ? i1 : -1L;
               }
            }
         }

         return flag ? i1 : -1L;
      } else {
         throw new IllegalArgumentException(sprhyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("yt[tDp]p[5GtDp\u00135~p\t{LpM5]z\t}HcL5ZpL~HwEp\ttGq\tgLtMtKyL5Za[pHx\u0007"));
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u203C_ != null ? this.spr_u203C_.size() : 0;
   }

   public boolean spr_u246B__u2503_/* $VF was: spr⑫┃ */() {
      return this.spr_u00B6_;
   }

   public void spr_u2030__u2504_/* $VF was: spr‰┄ */(int i) {
      this.spr_u2026_ = i;
   }

   public void spr_u252F__u2503_(com.spire.presentation.packages.spreen arg0, boolean arg1) {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue2 = new java.lang.NullPointerException((java.lang.String)(("stream")));
         throw recoveredValue2;
      }
      byte[] recoveredValue3 = new byte[4];
      byte[] recoveredValue4 = recoveredValue3;
      long recoveredValue5 = com.spire.presentation.packages.sprddn.spr_u252E__u2504_((com.spire.presentation.packages.spreen)(arg0), (long)(101010256L), (int)(65557));
      long recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (recoveredValue5 > 0L ? 1 : recoveredValue5 == 0L ? 0 : -1);
      if (!(recoveredValue7 >= 0)) {
         com.spire.presentation.packages.sprovm recoveredValue11 = new com.spire.presentation.packages.sprovm((java.lang.String)((com.spire.presentation.packages.sprgur.spr_u2156__u201C_((java.lang.String)(("YLt\nn\rvByLnH:HtI:B|\ryHtYhLv\r~DhHyYu_c\rhHyBhI4\rJBi^sOvH:ZhBtJ:KsA\u007f\r|Bh@{Y:Bh\r{_yEs[\u007f\rs^:Nu_hXjY4"))))));
         throw recoveredValue11;
      }
      long recoveredValue12 = (recoveredValue6 + 12L);
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(recoveredValue12));
      int recoveredValue13 = ((com.spire.presentation.packages.sprddn)(this)).spr_u2534__u2503_((com.spire.presentation.packages.spreen)(arg0));
      int recoveredValue14 = recoveredValue13;
      long recoveredValue15 = (long)(recoveredValue14);
      long recoveredValue16 = (recoveredValue6 - recoveredValue15);
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u25CF__u2501_((long)(recoveredValue16));
      this.spr_u2154__u2501_((com.spire.presentation.packages.spreen)(arg0));
      this.spr_u253E__u2503_((com.spire.presentation.packages.spreen)(arg0));
      return;
   }

   public sprzvm spr_u224C__u2504_/* $VF was: spr≌┄ */(String s, spreen spreen, boolean i, int j) throws Exception {
      if ((s = s.replace('\\', '/')).indexOf(58) != s.lastIndexOf(58)) {
         throw new IllegalArgumentException(
            sprhyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("@aLxgtDp$\u001fyt[tDp]p[5GtDp\u00135s|Y\\]pD5GtDp\tvF{]t@{Z5@yEpNtE5J}HgHv]p[f\u0007")
         );
      }

      if (this.spr_u2018_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(s)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("JLhLwHnHh\rtLwH \rSY\u007f@:"))
               .append(s)
               .append(sprhyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("5Hy[pHqP5Lm@f]f\t|G5]}L5HgJ}@cL"))
               .toString()
         );
      }

      sprzvm sprzvm = new sprzvm(this, s, spreen, (boolean)i, j);
      sprzvm.spr_u00B6__u2502_/* $VF was: spr¶│ */(this.spr_u2026_);
      return this.spr_u250D__u2504_/* $VF was: spr┍┄ */(sprzvm);
   }

   public sprzvm spr_u251A_/* $VF was: spr┚ */(String s) {
      Object object = null;
      sprzvm[] asprzvm1 = new sprzvm[1];
      boolean flag = true;
      asprzvm1[0] = (sprzvm)object;
      sprzvm[] asprzvm = asprzvm1;
      this.spr_u2018_.spr_u257B__u00AC_/* $VF was: spr╻¬ */(s, asprzvm);
      return asprzvm[0];
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      this.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public void spr_u2587__u2503_/* $VF was: spr▇┃ */(String s) {
      int i;
      if ((i = this.spr_u2524_/* $VF was: spr┤ */(s)) >= 0) {
         this.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
      }
   }

   public sprzvm spr_u203B__u2504_/* $VF was: spr※┄ */(String s, byte[] abyte) throws Exception {
      sprpdja sprpdja = new sprpdja(abyte);
      return this.spr_u224C__u2504_/* $VF was: spr≌┄ */(s, sprpdja, false, 32);
   }

   public sprzvm spr_u2534_/* $VF was: spr┴ */(int i) {
      if (i >= 0 && i <= this.spr_u203C_.size()) {
         return this.spr_u203C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
      } else {
         throw new IllegalArgumentException(sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("JLhLwHnHh\rtLwH \rsC~Hb"));
      }
   }

   public void spr_u2539__u2503_/* $VF was: spr┹┃ */(String s, spreen spreen, boolean i, int j) throws Exception {
      sprzvm sprzvm;
      if ((sprzvm = this.spr_u251A_/* $VF was: spr┚ */(s)) != null) {
         sprzvm.spr_u215E__u2501_/* $VF was: spr⅞━ */(spreen, (boolean)i);
      } else {
         this.spr_u224C__u2504_/* $VF was: spr≌┄ */(s, spreen, (boolean)i, j);
      }
   }

   public int spr_u3028__u2503_/* $VF was: spr〨┃ */(sprruha sprruha) {
      byte b0 = -1;
      int i = 0;
      int j = this.spr_u203C_.size();

      for (int k = i; k < j; k = ++i) {
         String s = this.spr_u203C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u2153__u2501_/* $VF was: spr⅓━ */();
         if (sprruha.spr_u2046__u3181_/* $VF was: spr⁆ㆁ */(s)) {
            return i;
         }
      }

      return b0;
   }

   public void spr_u233B__u2503_/* $VF was: spr⌻┃ */(String s, spreen spreen, boolean i) {
      sprzvm sprzvm;
      if ((sprzvm = this.spr_u251A_/* $VF was: spr┚ */(s)) == null) {
         throw new IllegalArgumentException(sprhyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("jtG{Fa\ts@{M5ZeLv@s@pM5@aLx\u0007\u0018#EHgHxLaLg\t{HxL/\t|]pD[HxL"));
      }

      sprzvm.spr_u215E__u2501_/* $VF was: spr⅞━ */(spreen, (boolean)i);
   }

   public sprddn spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprddn sprddn = (sprddn)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
      sprddn.spr_u203C_ = new sprvrx<>();
      sprddn.spr_u2018_ = new sprtyo();
      int i = 0;
      int j = this.spr_u203C_.size();

      for (int k = i; k < j; k = i) {
         sprzvm sprzvm = this.spr_u203C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         i++;
         sprddn.spr_u250D__u2504_/* $VF was: spr┍┄ */(sprzvm);
      }

      return sprddn;
   }

   public boolean spr_u2446__u2504_/* $VF was: spr⑆┄ */() {
      return this.spr_u2031_;
   }

   public void spr_u2517__u2503_/* $VF was: spr┗┃ */(boolean i) {
      this.spr_u00B6_ = (boolean)i;
   }

   public void spr_u215D__u2503_/* $VF was: spr⅝┃ */(sprruha sprruha) {
      int i = 0;
      int j = this.spr_u203C_.size();

      for (int k = i; k < j; k = ++i) {
         String s = this.spr_u203C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u2153__u2501_/* $VF was: spr⅓━ */();
         if (sprruha.spr_u2046__u3181_/* $VF was: spr⁆ㆁ */(s)) {
            this.spr_u203C_.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
            i--;
            this.spr_u2018_.spr_u250F__u00A9_/* $VF was: spr┏© */(s);
            j--;
         }
      }
   }

   public sprddn() {
      byte[] abyte = new byte[4];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u203C_ = new sprvrx<>();
      this.spr_u2018_ = new sprtyo();
      this.spr_u00B6_ = true;
      this.spr_u2026_ = 9;
      this.spr_u2031_ = false;
      this.spr_u201C_ = new sprwym(this);
   }

   @sprtea
   public static long spr_uFEFF__u2014__u2504_/* $VF was: spr﻿—┄ */(spreen spreen) {
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 4) != 4) {
         throw new sprovm(sprhyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("|{HwEp\taF5[pHq\tcHy\\p\tt]5]}L5ZeLv@s@pM5YzZ|]|F{\t8\tpGq\tzO5Za[pHx\tbHf\tgLtJ}Lq\u0007"));
      } else {
         return sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, 0);
      }
   }

   @Override
   public sprmba spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return this.spr_u203C_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public void spr_u2542__u2503_/* $VF was: spr╂┃ */(sprpv sprpv) {
      this.spr_u2020_ = sprpv;
   }

   public int spr_u2155__u2503_/* $VF was: spr⅕┃ */() {
      return this.spr_u2026_;
   }

   public sprpv spr_u25A9__u2503_/* $VF was: spr▩┃ */() {
      return this.spr_u2020_;
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      if (this.spr_u203C_ != null) {
         int i = 0;
         int j = this.spr_u203C_.size();

         for (int k = i; k < j; k = i) {
            this.spr_u203C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i++).spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }

         this.spr_u203C_.clear();
         this.spr_u203C_ = null;
      }

      if (this.spr_u2018_ != null) {
         this.spr_u2018_.clear();
         this.spr_u2018_ = null;
      }
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      if (i >= 0 && i < this.spr_u203C_.size()) {
         sprzvm sprzvm = this.spr_u2534_/* $VF was: spr┴ */(i);
         this.spr_u203C_.spr_u233B__u00A9_/* $VF was: spr⌻© */(i);
         this.spr_u2018_.spr_u250F__u00A9_/* $VF was: spr┏© */(sprzvm.spr_u2153__u2501_/* $VF was: spr⅓━ */());
      } else {
         throw new IllegalArgumentException(sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("JLhLwHnHh\rtLwH \rsC~Hb"));
      }
   }

   public sprzvm spr_u250D__u2504_/* $VF was: spr┍┄ */(sprzvm sprzvm) {
      if (sprzvm == null) {
         throw new NullPointerException("item");
      }

      this.spr_u203C_.add(sprzvm);
      this.spr_u2018_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprzvm.spr_u2153__u2501_/* $VF was: spr⅓━ */(), sprzvm);
      return sprzvm;
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public void spr_u2243__u2503_/* $VF was: spr≃┃ */(String s, boolean i) {
      if (s != null && s.length() != 0) {
         String s1;
         if (i && !sprsyia.spr_u2547__u2516_/* $VF was: spr╇┖ */(s1 = sprazia.spr_u2026__u2326__uFEFF__u2014_/* $VF was: spr…⌦﻿— */(sprazia.spr_u233B__u232B__uFEFF__u2014_/* $VF was: spr⌻⌫﻿— */(s)))) {
            sprsyia.spr_u3181__u2326__uFEFF__u2014_/* $VF was: sprㆁ⌦﻿— */(s1);
         }

         sprgfja sprgfja = new sprgfja(s, 2, 2);

         try {
            this.spr_u215B__u2503_/* $VF was: spr⅛┃ */(sprgfja, false);
         } finally {
            if (sprgfja != null) {
               sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      } else {
         throw new IllegalArgumentException(sprhyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("EHgHxLaLg\t{HxL/\tz\\aY`]S@yL[HxL"));
      }
   }

   public int spr_u2524_/* $VF was: spr┤ */(String s) {
      Object object = null;
      byte b0 = -1;
      sprzvm[] asprzvm1 = new sprzvm[1];
      boolean flag1 = true;
      asprzvm1[0] = (sprzvm)object;
      sprzvm[] asprzvm = asprzvm1;
      boolean flag = this.spr_u2018_.spr_u257B__u00AC_/* $VF was: spr╻¬ */(s, asprzvm);
      object = asprzvm[0];
      if (flag) {
         int i = 0;
         int j = this.spr_u203C_.size();

         for (int k = i; k < j; k = ++i) {
            if (this.spr_u203C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i) == object) {
               return i;
            }
         }
      }

      return b0;
   }

   public static int spr_u252D__u2503_/* $VF was: spr┭┃ */(spreen spreen) {
      byte[] abyte1 = new byte[2];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, 2) != 2) {
         throw new sprovm(
            sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("OC{OvH:Yu\rhH{I:[{AoH:Ln\rnE\u007f\ri]\u007fNsKsH~\rjBiDnDuC:\u0000:HtI:B|\riYhH{@:Z{^:_\u007fLyE\u007fI4")
         );
      } else {
         return sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, 0);
      }
   }

   public void spr_u2444__u2504_/* $VF was: spr⑄┄ */(String s) {
      if (s != null && s.length() != 0) {
         sprgfja sprgfja = new sprgfja(s, 3, 1);

         try {
            this.spr_u252F__u2503_/* $VF was: spr┯┃ */(sprgfja, false);
         } finally {
            if (sprgfja != null) {
               sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
            }
         }
      } else {
         throw new IllegalArgumentException(sprhyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("yt[tDp]p[5GtDp\u00135@{Y`]S@yL[HxL"));
      }
   }

   public void spr_u2042__u00AC_/* $VF was: spr⁂¬ */(String s) {
      if (s != null && s.length() != 0) {
         this.spr_u2243__u2503_/* $VF was: spr≃┃ */(s, false);
      } else {
         throw new IllegalArgumentException(sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("}{_{@\u007fY\u007f_:C{@\u007f\u0017:BoYjXnksA\u007fc{@\u007f"));
      }
   }

   public void spr_u215B__u2503_/* $VF was: spr⅛┃ */(spreen spreen, boolean i) {
      if (spreen == null) {
         throw new NullPointerException();
      }

      spreen spreenx = null;
      if (!spreen.spr_u2046__u2502_/* $VF was: spr⁆│ */()) {
         spreenx = spreen;
         spreen = new sprpdja();
      }

      int j = 0;
      int k = this.spr_u203C_.size();

      for (int l = j; l < k; l = j) {
         Object object = this.spr_u203C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(j);
         j++;
         ((sprzvm)object).spr_u201D__u2019_/* $VF was: spr”’ */(spreen);
      }

      this.spr_u2515__u2504_/* $VF was: spr┕┄ */(spreen);
      if (spreenx != null) {
         spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
         ((sprpdja)spreen).spr_u215B__u3181_/* $VF was: spr⅛ㆁ */(spreenx);
         spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         spreen = spreenx;
      }

      if (i) {
         spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   public sprzvm spr_u2544__u2503_/* $VF was: spr╄┃ */(String s) throws Exception {
      sprgfja sprgfja = new sprgfja(s, 3, 1);
      new sprzdja(s);
      byte b0 = 32;
      if (this.spr_u2020_ != null) {
         s = this.spr_u2020_.spr_u2327__u00AC_/* $VF was: spr⌧¬ */(s);
      }

      return this.spr_u224C__u2504_/* $VF was: spr≌┄ */(s, sprgfja, true, b0);
   }

   public void spr_u2501__u2503_/* $VF was: spr━┃ */() {
      if (this.spr_u201D_ == null) {
         byte[] abyte = new byte[4];
         boolean flag = true;
         this.spr_u201D_ = abyte;
      }
   }

   public void spr_u250C__u2503_/* $VF was: spr┌┃ */(String s, byte[] abyte) {
      sprzvm sprzvm;
      if ((sprzvm = this.spr_u251A_/* $VF was: spr┚ */(s)) == null) {
         throw new IllegalArgumentException(sprhyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("jtG{Fa\ts@{M5ZeLv@s@pM5@aLx\u0007\u0018#EHgHxLaLg\t{HxL/\t|]pD[HxL"));
      }

      sprpdja sprpdja = new sprpdja(abyte);
      sprzvm.spr_u215E__u2501_/* $VF was: spr⅞━ */(sprpdja, true);
   }

   public void spr_u2550__u2503_/* $VF was: spr═┃ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public sprzvm spr_u06E9__u2504_/* $VF was: spr۩┄ */(String s) throws Exception {
      if (s != null && s.length() != 0) {
         new sprigja(s);
         byte b0 = 32;
         if (this.spr_u2020_ != null) {
            s = this.spr_u2020_.spr_u2327__u00AC_/* $VF was: spr⌧¬ */(s);
         }

         return this.spr_u224C__u2504_/* $VF was: spr≌┄ */(s, null, false, b0);
      } else {
         throw new IllegalArgumentException(sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("JLhLwHnHh\rtLwH \r~DhHyYu_cc{@\u007f"));
      }
   }

   public int spr_u2534__u2503_/* $VF was: spr┴┃ */(spreen spreen) {
      this.spr_u2501__u2503_/* $VF was: spr━┃ */();
      if (spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u201D_, 0, 4) != 4) {
         throw new sprovm(sprhyo.spr_u2156__u201C_/* $VF was: spr⅖“ */("|{HwEp\taF5[pHq\tcHy\\p\tt]5]}L5ZeLv@s@pM5YzZ|]|F{\t8\tpGq\tzO5Za[pHx\tbHf\tgLtJ}Lq\u0007"));
      } else {
         return sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(this.spr_u201D_, 0);
      }
   }

   public short spr_u2526__u2503_/* $VF was: spr┦┃ */(spreen spreen) {
      this.spr_u2501__u2503_/* $VF was: spr━┃ */();
      if (spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(this.spr_u201D_, 0, 2) != 2) {
         throw new sprovm(
            sprgur.spr_u2156__u201C_/* $VF was: spr⅖“ */("OC{OvH:Yu\rhH{I:[{AoH:Ln\rnE\u007f\ri]\u007fNsKsH~\rjBiDnDuC:\u0000:HtI:B|\riYhH{@:Z{^:_\u007fLyE\u007fI4")
         );
      } else {
         return (short)sprtzja.spr_u258C__u2446__uFEFF__u2014_/* $VF was: spr▌⑆﻿— */(this.spr_u201D_, 0);
      }
   }
   @Override
   public sprtca iterator() {
      return this.spr_u222D__u00AC_();
   }


    public static  spreen spr_uFE3C__u2504_(sprddn arg0, spreen arg1) {
        return arg0.spr_u2122__u2503_(arg1);
    }

   private com.spire.presentation.packages.spreen spr_u2122__u2503_(com.spire.presentation.packages.spreen arg0) {
      boolean recoveredValue0 = this.spr_u2031_;
      if ((recoveredValue0 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprpxca recoveredValue2 = new com.spire.presentation.packages.sprpxca((com.spire.presentation.packages.spreen)(arg0), (int)(0), (boolean)(((1 & 1) != 0)));
         return (com.spire.presentation.packages.spreen)(recoveredValue2);
      } else {
         com.spire.presentation.packages.sprbzm recoveredValue4 = new com.spire.presentation.packages.sprbzm((int)(9), (com.spire.presentation.packages.spreen)(arg0));
         return (com.spire.presentation.packages.spreen)(recoveredValue4);
      }
   }

   private void spr_u2154__u2501_(com.spire.presentation.packages.spreen arg0) {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue2 = new java.lang.NullPointerException((java.lang.String)(("stream")));
         throw recoveredValue2;
      }
      com.spire.presentation.packages.sprddn recoveredValue3 = (com.spire.presentation.packages.sprddn)(this);
      looprecoveredValue4: while (true) {
         int recoveredValue5 = ((com.spire.presentation.packages.sprddn)(recoveredValue3)).spr_u2534__u2503_((com.spire.presentation.packages.spreen)(arg0));
         if (recoveredValue5 != 33639248) {
            return;
         } else {
            com.spire.presentation.packages.sprzvm recoveredValue7 = new com.spire.presentation.packages.sprzvm((com.spire.presentation.packages.sprddn)(this));
            com.spire.presentation.packages.sprzvm recoveredValue8 = recoveredValue7;
            ((com.spire.presentation.packages.sprzvm)(recoveredValue8)).spr_u2154__u2501_((com.spire.presentation.packages.spreen)(arg0));
            com.spire.presentation.packages.sprvrx recoveredValue9 = ((com.spire.presentation.packages.sprddn)(this)).spr_u203C_;
            boolean recoveredValue10 = ((com.spire.presentation.packages.sprvrx)(recoveredValue9)).add((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.sprddn recoveredValue11 = (com.spire.presentation.packages.sprddn)(this);
            recoveredValue3 = recoveredValue11;
            continue looprecoveredValue4;
         }
      }
   }

   private void spr_u2515__u2504_(com.spire.presentation.packages.spreen arg0) {
      long recoveredValue0 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
      long recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      com.spire.presentation.packages.sprvrx recoveredValue3 = ((com.spire.presentation.packages.sprddn)(this)).spr_u203C_;
      int recoveredValue4 = ((com.spire.presentation.packages.sprvrx)(recoveredValue3)).size();
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (int)(recoveredValue2);
      int recoveredValue7 = (int)(recoveredValue2);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= recoveredValue5) {
            this.spr_u232D__u2503_((com.spire.presentation.packages.spreen)(arg0), (long)(recoveredValue1));
            return;
         } else {
            com.spire.presentation.packages.sprvrx recoveredValue9 = ((com.spire.presentation.packages.sprddn)(this)).spr_u203C_;
            java.lang.Object recoveredValue10 = ((com.spire.presentation.packages.sprvrx)(recoveredValue9)).spr_u232C__u00A9_((int)(recoveredValue6));
            int recoveredValue11 = recoveredValue6 + (1);
            com.spire.presentation.packages.sprzvm recoveredValue12 = (com.spire.presentation.packages.sprzvm)(recoveredValue10);
            ((com.spire.presentation.packages.sprzvm)(recoveredValue12)).spr_u2583__u2502_((com.spire.presentation.packages.spreen)(arg0));
            int recoveredValue13 = (int)(recoveredValue11);
            int recoveredValue14 = (int)(recoveredValue11);
            recoveredValue6 = recoveredValue13;
            recoveredValue7 = recoveredValue14;
            continue looprecoveredValue8;
         }
      }
   }

   private void spr_u232D__u2503_(com.spire.presentation.packages.spreen arg0, long arg1) {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue2 = new java.lang.NullPointerException((java.lang.String)(("stream")));
         throw recoveredValue2;
      }
      long recoveredValue3 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u25A6_();
      long recoveredValue4 = (recoveredValue3 - arg1);
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = recoveredValue5;
      byte[] recoveredValue7 = com.spire.presentation.packages.sprtzja.spr_u2521__u2447__uFEFF__u2014_((int)(101010256));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue7), (int)(0), (int)(4));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
      com.spire.presentation.packages.sprvrx recoveredValue8 = ((com.spire.presentation.packages.sprddn)(this)).spr_u203C_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprvrx)(recoveredValue8)).size();
      short recoveredValue10 = (short)(recoveredValue9);
      byte[] recoveredValue11 = com.spire.presentation.packages.sprtzja.spr_u3180__u2446__uFEFF__u2014_((short)(recoveredValue10));
      byte[] recoveredValue12 = recoveredValue11;
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue11), (int)(0), (int)(2));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue12), (int)(0), (int)(2));
      byte[] recoveredValue13 = com.spire.presentation.packages.sprtzja.spr_u2521__u2447__uFEFF__u2014_((int)(recoveredValue6));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue13), (int)(0), (int)(4));
      int recoveredValue14 = (int)(arg1);
      byte[] recoveredValue15 = com.spire.presentation.packages.sprtzja.spr_u2521__u2447__uFEFF__u2014_((int)(recoveredValue14));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u215F__u00A9_((byte[])(recoveredValue15), (int)(0), (int)(4));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
      ((com.spire.presentation.packages.spreen)(arg0)).spr_u00AE__u2503_((byte)((byte)(0)));
      return;
   }

   private void spr_u253E__u2503_(com.spire.presentation.packages.spreen arg0) {
      if (!(arg0 != null)) {
         java.lang.NullPointerException recoveredValue1 = new java.lang.NullPointerException();
         throw recoveredValue1;
      }
      boolean recoveredValue2 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2046__u2502_();
      if ((recoveredValue2 ? 1 : 0) == 0) {
         java.lang.IllegalArgumentException recoveredValue6 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgur.spr_u2156__u201C_((java.lang.String)(("z\u007f\rtH\u007fI:^\u007fHqLxA\u007f\r{C~\rhH{I{OvH:^n_\u007fLw\rnB:]{_iH:DnHw^4 \u0010}{_{@\u007fY\u007f_:C{@\u007f\u0017:^n_\u007fLw"))))));
         throw recoveredValue6;
      } else {
         boolean recoveredValue7 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u251D__u2502_();
         if (!((recoveredValue7 ? 1 : 0) != 0)) {
            java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprgur.spr_u2156__u201C_((java.lang.String)(("z\u007f\rtH\u007fI:^\u007fHqLxA\u007f\r{C~\rhH{I{OvH:^n_\u007fLw\rnB:]{_iH:DnHw^4 \u0010}{_{@\u007fY\u007f_:C{@\u007f\u0017:^n_\u007fLw"))))));
            throw recoveredValue11;
         }
         int recoveredValue12 = 0;
         com.spire.presentation.packages.sprvrx recoveredValue13 = ((com.spire.presentation.packages.sprddn)(this)).spr_u203C_;
         int recoveredValue14 = ((com.spire.presentation.packages.sprvrx)(recoveredValue13)).size();
         int recoveredValue15 = recoveredValue14;
         int recoveredValue16 = (int)(recoveredValue12);
         int recoveredValue17 = (int)(recoveredValue12);
         looprecoveredValue18: while (true) {
            if (recoveredValue17 >= recoveredValue15) {
               return;
            } else {
               com.spire.presentation.packages.sprvrx recoveredValue19 = ((com.spire.presentation.packages.sprddn)(this)).spr_u203C_;
               java.lang.Object recoveredValue20 = ((com.spire.presentation.packages.sprvrx)(recoveredValue19)).spr_u232C__u00A9_((int)(recoveredValue16));
               com.spire.presentation.packages.sprzvm recoveredValue21 = (com.spire.presentation.packages.sprzvm)((java.lang.Object)(recoveredValue20));
               com.spire.presentation.packages.sprzvm recoveredValue22 = recoveredValue21;
               tryExitrecoveredValue23: {
         try {
                  boolean recoveredValue24 = ((com.spire.presentation.packages.sprddn)(this)).spr_u00B6_;
                  ((com.spire.presentation.packages.sprzvm)(recoveredValue22)).spr_u257E__u2502_((com.spire.presentation.packages.spreen)(arg0), (boolean)(recoveredValue24));
                  com.spire.presentation.packages.sprtyo recoveredValue25 = ((com.spire.presentation.packages.sprddn)(this)).spr_u2018_;
                  java.lang.String recoveredValue26 = ((com.spire.presentation.packages.sprzvm)(recoveredValue22)).spr_u2153__u2501_();
                  ((com.spire.presentation.packages.sprtyo)(recoveredValue25)).spr_u2545__u00AC_((java.lang.Object)(recoveredValue26), (java.lang.Object)(recoveredValue22));
                  
                  break tryExitrecoveredValue23;
               } catch (com.spire.presentation.packages.sprovm recoveredValue28) {
                  int recoveredValue29 = recoveredValue16 + (1);
                  int recoveredValue30 = (int)(recoveredValue29);
                  int recoveredValue31 = (int)(recoveredValue29);
                  recoveredValue16 = recoveredValue30;
                  recoveredValue17 = recoveredValue31;
                  continue looprecoveredValue18;
               }
               }
               int recoveredValue32 = recoveredValue16 + (1);
               int recoveredValue33 = (int)(recoveredValue32);
               int recoveredValue34 = (int)(recoveredValue32);
               recoveredValue16 = recoveredValue33;
               recoveredValue17 = recoveredValue34;
               continue looprecoveredValue18;
            }
         }
      }
   }
}
