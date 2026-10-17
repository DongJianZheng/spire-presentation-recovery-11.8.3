package com.spire.presentation.packages;

@sprtea
public class sprldp {
   private sprnip spr_u00B6_;
   private static byte[] spr_u201C_;
   private sprubp spr_u2018_;
   private sprpdja spr_u2020_;
   private spreen spr_u2026_;
   private sprtkp spr_u203C_;
   private sprfep spr_u201D_;
   private sprmcp spr_u2031_;

   @sprtea
   public void spr_u2555__u251F_/* $VF was: spr╕┟ */(sprihp sprihp, sprubp sprubp) {
      if (!sprihp.spr_uFE3B_) {
         sprihp.spr_uFE3B_ = true;
         sprldp sprldp;
         switch (sprihp.spr_u00AE_) {
            case 0:
               return;
            case 1:
            case 5:
               sprubp sprubpx = new sprubp(sprihp.spr_u2021_);
               if (sprihp.spr_u00AE_ == 5 && this.spr_u2018_ == null) {
                  sprldp = this;
                  this.spr_u2018_ = sprubpx;
               } else {
                  sprubp.spr_u2013__u251F_/* $VF was: spr–┟ */(sprihp.spr_u2019_, sprubpx);
                  sprldp = this;
               }

               sprihp sprihpx;
               if ((sprihpx = sprldp.spr_u00B6_.spr_u258B__u251F_/* $VF was: spr▋┟ */(sprihp, sprihp.spr_u201D_)) != null) {
                  sprldp = this;
                  this.spr_u2555__u251F_/* $VF was: spr╕┟ */(sprihpx, sprubpx);
               } else {
                  sprldp = this;
               }
               break;
            case 2:
               sprubp.spr_u2515__u251F_/* $VF was: spr┕┟ */(sprihp.spr_u2019_, this.spr_u2580__u251F_/* $VF was: spr▀┟ */(sprihp.spr_u2122_, (int)sprihp.spr_u2018_, (int)sprihp.spr_u2018_, false));
               sprldp = this;
               break;
            case 3:
            case 4:
            default:
               throw new IllegalStateException(sprvly.spr_u2156__u201C_/* $VF was: spr⅖“ */("N,p,t5ubo;k';-}b\u007f+i'x6t0bb~,o0bbr,;6s';1o0n!o7i'\u007fbh6t0z%~l"));
         }

         sprihp sprihpx;
         if ((sprihpx = sprldp.spr_u00B6_.spr_u258B__u251F_/* $VF was: spr▋┟ */(sprihp, sprihp.spr_u2031_)) != null) {
            this.spr_u2555__u251F_/* $VF was: spr╕┟ */(sprihpx, sprubp);
         }

         sprihp sprihpxx;
         if ((sprihpxx = this.spr_u00B6_.spr_u258B__u251F_/* $VF was: spr▋┟ */(sprihp, sprihp.spr_u2046_)) != null) {
            this.spr_u2555__u251F_/* $VF was: spr╕┟ */(sprihpxx, sprubp);
         }
      }
   }

   public sprldp(String s) {
      sprgfja sprgfja = sprbhja.spr_u203C__u2326__uFEFF__u2014_/* $VF was: spr‼⌦﻿— */(s);

      try {
         this.spr_u25D1__u251F_/* $VF was: spr◑┟ */(sprgfja);
         this.spr_u2242__u2527_/* $VF was: spr≂┧ */();
      } finally {
         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public static boolean spr_u2531__u251F_/* $VF was: spr┱┟ */(spreen spreen) {
      long i = spreen.spr_u25A6_/* $VF was: spr▦ */();
      byte[] abyte1 = new byte[4];
      boolean flag = true;
      byte[] abyte = abyte1;
      int j = spreen.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte1, 0, 4);
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(i);
      return spr_u2539__u251F_/* $VF was: spr┹┟ */(abyte, j);
   }

   public sprldp(sprlzia sprlzia) {
      this(new sprubp(sprlzia));
   }

   public static boolean spr_u2539__u251F_/* $VF was: spr┹┟ */(byte[] abyte, int i) {
      return i >= spr_u201C_.length && abyte[0] == spr_u201C_[0] && abyte[1] == spr_u201C_[1] && abyte[2] == spr_u201C_[2] && abyte[3] == spr_u201C_[3];
   }

   static {
      byte[] abyte = new byte[4];
      boolean flag = true;
      abyte[0] = -48;
      abyte[1] = -49;
      abyte[2] = 17;
      abyte[3] = -32;
      spr_u201C_ = abyte;
   }

   public sprpdja spr_u00A7__u251F_/* $VF was: spr§┟ */(String s) {
      sprihp sprihp;
      if ((sprihp = this.spr_u00B6_.spr_u2158__u2526_/* $VF was: spr⅘┦ */(s)) == null) {
         String s1 = sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eU3Z2@}R4Z9\u00149]/Q>@2F$\u00148Z)F$\u0014&\u0004 \u001a");
         Object[] aobject = new Object[1];
         boolean flag = true;
         aobject[0] = s;
         throw new IllegalStateException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject));
      } else {
         return this.spr_u2580__u251F_/* $VF was: spr▀┟ */(sprihp.spr_u2122_, (int)sprihp.spr_u2018_, 512, false);
      }
   }

   public sprldp(spreen spreen) {
      this.spr_u25D1__u251F_/* $VF was: spr◑┟ */(spreen);
   }

   public boolean spr_u2590__u251F_/* $VF was: spr▐┟ */(String s) {
      return this.spr_u00B6_.spr_u2158__u2526_/* $VF was: spr⅘┦ */(s) != null;
   }

   public sprldp(sprubp sprubp) {
      this.spr_u2018_ = sprubp;
   }

   public sprubp spr_u2531__u2042_/* $VF was: spr┱⁂ */() {
      if (this.spr_u2018_ == null) {
         this.spr_u2242__u2527_/* $VF was: spr≂┧ */();
      }

      return this.spr_u2018_;
   }

   @sprtea
   public sprtkp spr_u25A7__u251F_/* $VF was: spr▧┟ */() {
      return this.spr_u203C_;
   }

   public void spr_u215D__u2122_() {
      this.spr_u2026_ = null;
      this.spr_u201D_ = null;
      this.spr_u203C_ = null;
      this.spr_u2031_ = null;
      this.spr_u00B6_ = null;
      this.spr_u2020_ = null;
      this.spr_u2018_ = null;
      return;
   }

   public void spr_uFE34__u00AC_(com.spire.presentation.packages.spreen arg0) {
      ((com.spire.presentation.packages.sprldp)(this)).spr_u2026_ = arg0;
      com.spire.presentation.packages.spreen recoveredValue0 = ((com.spire.presentation.packages.sprldp)(this)).spr_u2026_;
      ((com.spire.presentation.packages.spreen)(recoveredValue0)).spr_u25CF__u2501_((long)(512L));
      com.spire.presentation.packages.sprfep recoveredValue2 = new com.spire.presentation.packages.sprfep();
      ((com.spire.presentation.packages.sprldp)(this)).spr_u201D_ = recoveredValue2;
      com.spire.presentation.packages.sprtkp recoveredValue6 = new com.spire.presentation.packages.sprtkp((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprldp)(this)).spr_u2026_)), (com.spire.presentation.packages.sprfep)((((com.spire.presentation.packages.sprldp)(this)).spr_u201D_)));
      ((com.spire.presentation.packages.sprldp)(this)).spr_u203C_ = recoveredValue6;
      com.spire.presentation.packages.sprmcp recoveredValue8 = new com.spire.presentation.packages.sprmcp();
      ((com.spire.presentation.packages.sprldp)(this)).spr_u2031_ = recoveredValue8;
      com.spire.presentation.packages.sprpdja recoveredValue10 = new com.spire.presentation.packages.sprpdja();
      ((com.spire.presentation.packages.sprldp)(this)).spr_u2020_ = recoveredValue10;
      com.spire.presentation.packages.sprnip recoveredValue12 = new com.spire.presentation.packages.sprnip();
      ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_ = recoveredValue12;
      com.spire.presentation.packages.sprubp recoveredValue13 = ((com.spire.presentation.packages.sprldp)(this)).spr_u2018_;
      this.spr_u2545__u251F_((com.spire.presentation.packages.sprubp)(recoveredValue13), (com.spire.presentation.packages.sprihp)(null));
      com.spire.presentation.packages.sprpdja recoveredValue14 = ((com.spire.presentation.packages.sprldp)(this)).spr_u2020_;
      long recoveredValue15 = ((com.spire.presentation.packages.sprpdja)(recoveredValue14)).spr_u2031__u2013_();
      int recoveredValue16 = (recoveredValue15 > 0L ? 1 : recoveredValue15 == 0L ? 0 : -1);
      if (recoveredValue16 <= 0) {
         com.spire.presentation.packages.sprfep recoveredValue17 = ((com.spire.presentation.packages.sprldp)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprfep)(recoveredValue17)).spr_u201C_ = 4294967294L;
         com.spire.presentation.packages.sprfep recoveredValue18 = ((com.spire.presentation.packages.sprldp)(this)).spr_u201D_;
         com.spire.presentation.packages.sprnip recoveredValue19 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprpdja recoveredValue20 = ((com.spire.presentation.packages.sprnip)(recoveredValue19)).spr_u2523__u2524_();
         long recoveredValue21 = this.spr_u00AC__u251F_((com.spire.presentation.packages.spreen)(recoveredValue20), (boolean)(((1 & 1) != 0)));
         ((com.spire.presentation.packages.sprfep)(recoveredValue18)).spr_u203B_ = recoveredValue21;
         com.spire.presentation.packages.sprtkp recoveredValue22 = ((com.spire.presentation.packages.sprldp)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprtkp)(recoveredValue22)).spr_u244A__u2122_();
         com.spire.presentation.packages.spreen recoveredValue23 = ((com.spire.presentation.packages.sprldp)(this)).spr_u2026_;
         ((com.spire.presentation.packages.spreen)(recoveredValue23)).spr_u25CF__u2501_((long)(0L));
         com.spire.presentation.packages.sprfep recoveredValue24 = ((com.spire.presentation.packages.sprldp)(this)).spr_u201D_;
         com.spire.presentation.packages.sprfgja recoveredValue28 = new com.spire.presentation.packages.sprfgja((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprldp)(this)).spr_u2026_)), (com.spire.presentation.packages.sprszca)((com.spire.presentation.packages.sprszca.spr_u2542__u00A9_())));
         ((com.spire.presentation.packages.sprfep)(recoveredValue24)).spr_u00A9__u251B_((com.spire.presentation.packages.sprfgja)(recoveredValue28));
         com.spire.presentation.packages.spreen recoveredValue29 = ((com.spire.presentation.packages.sprldp)(this)).spr_u2026_;
         com.spire.presentation.packages.spreen recoveredValue30 = ((com.spire.presentation.packages.sprldp)(this)).spr_u2026_;
         long recoveredValue31 = ((com.spire.presentation.packages.spreen)(recoveredValue30)).spr_u2031__u2013_();
         ((com.spire.presentation.packages.spreen)(recoveredValue29)).spr_u25CF__u2501_((long)(recoveredValue31));
         return;
      } else {
         com.spire.presentation.packages.sprnip recoveredValue32 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprihp recoveredValue33 = ((com.spire.presentation.packages.sprnip)(recoveredValue32)).spr_u251D__u251E_((long)(0L));
         com.spire.presentation.packages.sprpdja recoveredValue34 = ((com.spire.presentation.packages.sprldp)(this)).spr_u2020_;
         long recoveredValue35 = this.spr_u00AC__u251F_((com.spire.presentation.packages.spreen)(recoveredValue34), (boolean)(((1 & 1) != 0)));
         ((com.spire.presentation.packages.sprihp)(recoveredValue33)).spr_u2122_ = recoveredValue35;
         com.spire.presentation.packages.sprnip recoveredValue36 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprihp recoveredValue37 = ((com.spire.presentation.packages.sprnip)(recoveredValue36)).spr_u251D__u251E_((long)(0L));
         com.spire.presentation.packages.sprpdja recoveredValue38 = ((com.spire.presentation.packages.sprldp)(this)).spr_u2020_;
         long recoveredValue39 = ((com.spire.presentation.packages.sprpdja)(recoveredValue38)).spr_u2031__u2013_();
         ((com.spire.presentation.packages.sprihp)(recoveredValue37)).spr_u2018_ = recoveredValue39;
         int recoveredValue40 = 0;
         int[] recoveredValue41 = new int[1];
         recoveredValue41[0] = recoveredValue40;
         int[] recoveredValue42 = recoveredValue41;
         com.spire.presentation.packages.sprfep recoveredValue43 = ((com.spire.presentation.packages.sprldp)(this)).spr_u201D_;
         com.spire.presentation.packages.sprmcp recoveredValue44 = ((com.spire.presentation.packages.sprldp)(this)).spr_u2031_;
         com.spire.presentation.packages.sprpdja recoveredValue45 = ((com.spire.presentation.packages.sprmcp)(recoveredValue44)).spr_u2523__u2524_();
         long recoveredValue46 = this.spr_uFE34__u251F_((com.spire.presentation.packages.spreen)(recoveredValue45), (boolean)(((1 & 1) != 0)), (int[])(recoveredValue42));
         ((com.spire.presentation.packages.sprfep)(recoveredValue43)).spr_u201C_ = recoveredValue46;
         int recoveredValue47 = recoveredValue42[0];
         int recoveredValue48 = recoveredValue47;
         com.spire.presentation.packages.sprfep recoveredValue49 = ((com.spire.presentation.packages.sprldp)(this)).spr_u201D_;
         ((com.spire.presentation.packages.sprfep)(recoveredValue49)).spr_u203C_ = recoveredValue48;
         com.spire.presentation.packages.sprfep recoveredValue50 = ((com.spire.presentation.packages.sprldp)(this)).spr_u201D_;
         com.spire.presentation.packages.sprnip recoveredValue51 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
         com.spire.presentation.packages.sprpdja recoveredValue52 = ((com.spire.presentation.packages.sprnip)(recoveredValue51)).spr_u2523__u2524_();
         long recoveredValue53 = this.spr_u00AC__u251F_((com.spire.presentation.packages.spreen)(recoveredValue52), (boolean)(((1 & 1) != 0)));
         ((com.spire.presentation.packages.sprfep)(recoveredValue50)).spr_u203B_ = recoveredValue53;
         com.spire.presentation.packages.sprtkp recoveredValue54 = ((com.spire.presentation.packages.sprldp)(this)).spr_u203C_;
         ((com.spire.presentation.packages.sprtkp)(recoveredValue54)).spr_u244A__u2122_();
         com.spire.presentation.packages.spreen recoveredValue55 = ((com.spire.presentation.packages.sprldp)(this)).spr_u2026_;
         ((com.spire.presentation.packages.spreen)(recoveredValue55)).spr_u25CF__u2501_((long)(0L));
         com.spire.presentation.packages.sprfep recoveredValue56 = ((com.spire.presentation.packages.sprldp)(this)).spr_u201D_;
         com.spire.presentation.packages.sprfgja recoveredValue60 = new com.spire.presentation.packages.sprfgja((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprldp)(this)).spr_u2026_)), (com.spire.presentation.packages.sprszca)((com.spire.presentation.packages.sprszca.spr_u2542__u00A9_())));
         ((com.spire.presentation.packages.sprfep)(recoveredValue56)).spr_u00A9__u251B_((com.spire.presentation.packages.sprfgja)(recoveredValue60));
         com.spire.presentation.packages.spreen recoveredValue61 = ((com.spire.presentation.packages.sprldp)(this)).spr_u2026_;
         com.spire.presentation.packages.spreen recoveredValue62 = ((com.spire.presentation.packages.sprldp)(this)).spr_u2026_;
         long recoveredValue63 = ((com.spire.presentation.packages.spreen)(recoveredValue62)).spr_u2031__u2013_();
         ((com.spire.presentation.packages.spreen)(recoveredValue61)).spr_u25CF__u2501_((long)(recoveredValue63));
         return;
      }
   }

   public static byte[] spr_u251C__u251F_/* $VF was: spr├┟ */() {
      return spr_u201C_;
   }

   public void spr_u2042__u00AC_/* $VF was: spr⁂¬ */(String s) {
      sprgfja sprgfja = sprbhja.spr_u252D__u215B_/* $VF was: spr┭⅛ */(s);

      try {
         this.spr_uFE34__u00AC_/* $VF was: spr︴¬ */(sprgfja);
      } finally {
         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @sprtea
   public void spr_u00AC__u2527_/* $VF was: spr¬┧ */(sprubp sprubp, sprnip sprnip) {
   }

   private sprpdja spr_u2580__u251F_(long arg0, int arg1, int arg2, boolean arg3) {
      arg2 = sprrgga.spr_u2023__u2042__uFEFF__u2014_(arg1, arg2);
      sprpdja var6 = new sprpdja(arg2);
      var6.spr_u215C__u2501_((long)arg2);
      boolean var7 = arg3 || this.spr_u201D_.spr_u215B__u2526_((long)arg1);
      if (!var7) {
         sprihp var8;
         if ((var8 = this.spr_u00B6_.spr_u251D__u251E_(0L)).spr_u2122_ != 4294967295L && this.spr_u2020_ == null) {
            this.spr_u2020_ = this.spr_u2580__u251F_(var8.spr_u2122_, (int)var8.spr_u2018_, (int)var8.spr_u2018_, true);
         }

         if (this.spr_u201D_.spr_u257F__u251F_() == 0 || this.spr_u2020_ == null) {
            var6.spr_u215C__u2501_(0L);
            return var6;
         }
      }

      Object var22 = var7 ? this.spr_u203C_ : this.spr_u2031_;
      Object var9 = var7 ? this.spr_u2026_ : this.spr_u2020_;
      int var10 = var7 ? 512 : 64;
      int var11 = 0;
      long var12 = ((spreen)var9).spr_u25A6_();

      long var14;
      for(long var10000 = var14 = arg0; var10000 != 4294967294L && var14 != 4294967295L; var10000 = var14 = ((sprmcp)var22).spr_u251D__u251E_(var14)) {
         long var16 = sprvcp.spr_u222B__u251F_(var14, var7);
         if (var12 != var16) {
            var12 = var16;
            ((spreen)var9).spr_u25CF__u2501_(var16);
         }

         int var18;
         if ((var18 = arg2 - var11) == 0) {
            return var6;
         }

         int var19 = sprrgga.spr_u2023__u2042__uFEFF__u2014_(var10, var18);
         ((spreen)var9).spr_u2586__u00AC_(var6.spr_u2157__uFE3B_(), var11, var19);
         var11 += var19;
         var12 += (long)var19;
         if (var14 > (long)((sprmcp)var22).spr_u2593__u00AC_()) {
            return var6;
         }
      }

      return var6;
   }

   private void spr_u25D1__u251F_(com.spire.presentation.packages.spreen arg0) {
      ((com.spire.presentation.packages.sprldp)(this)).spr_u2026_ = arg0;
      com.spire.presentation.packages.spreen recoveredValue0 = ((com.spire.presentation.packages.sprldp)(this)).spr_u2026_;
      ((com.spire.presentation.packages.spreen)(recoveredValue0)).spr_u25CF__u2501_((long)(0L));
      com.spire.presentation.packages.sprfep recoveredValue6 = new com.spire.presentation.packages.sprfep((com.spire.presentation.packages.sprujo)((new com.spire.presentation.packages.sprujo((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprldp)(this)).spr_u2026_)), (com.spire.presentation.packages.sprszca)((com.spire.presentation.packages.sprszca.spr_u2542__u00A9_()))))));
      ((com.spire.presentation.packages.sprldp)(this)).spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprtkp recoveredValue10 = new com.spire.presentation.packages.sprtkp((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprldp)(this)).spr_u2026_)), (com.spire.presentation.packages.sprfep)((((com.spire.presentation.packages.sprldp)(this)).spr_u201D_)));
      ((com.spire.presentation.packages.sprldp)(this)).spr_u203C_ = recoveredValue10;
      com.spire.presentation.packages.sprtkp recoveredValue11 = ((com.spire.presentation.packages.sprldp)(this)).spr_u203C_;
      ((com.spire.presentation.packages.sprtkp)(recoveredValue11)).spr_u00A7_();
      this.spr_u251D__u251F_();
      com.spire.presentation.packages.sprmcp recoveredValue20 = new com.spire.presentation.packages.sprmcp((com.spire.presentation.packages.spreen)((this.spr_u2580__u251F_((long)((((com.spire.presentation.packages.sprfep)((((com.spire.presentation.packages.sprldp)(this)).spr_u201D_))).spr_u201C_)), (int)((((com.spire.presentation.packages.sprfep)((((com.spire.presentation.packages.sprldp)(this)).spr_u201D_))).spr_u257F__u251F_())), (int)((((com.spire.presentation.packages.sprfep)((((com.spire.presentation.packages.sprldp)(this)).spr_u201D_))).spr_u257F__u251F_())), (boolean)(((1 & 1) != 0))))));
      ((com.spire.presentation.packages.sprldp)(this)).spr_u2031_ = recoveredValue20;
      this.spr_u2526__u251F_();
      return;
   }

   private void spr_u2242__u2527_() {
      this.spr_u2555__u251F_(this.spr_u00B6_.spr_u251D__u251E_(0L), (sprubp)null);
      this.spr_u00AC__u2527_(this.spr_u2018_, this.spr_u00B6_);
   }

   private long spr_u00AC__u251F_(spreen arg0, boolean arg1) {
      int var3 = 0;
      int[] var10000 = new int[1];
      boolean var10002 = true;
      var10000[0] = var3;
      int[] var4 = var10000;
      long var5 = this.spr_uFE34__u251F_(arg0, (boolean)arg1, var4);
      var3 = var10000[0];
      return var5;
   }

   private long spr_uFE34__u251F_(spreen arg0, boolean arg1, int[] arg2) {
      arg2[0] = 0;
      if (arg0.spr_u2031__u2013_() == 0L) {
         return 4294967294L;
      } else {
         boolean var4 = this.spr_u201D_.spr_u215B__u2526_(arg0.spr_u2031__u2013_()) || arg1;
         Object var5 = var4 ? this.spr_u203C_ : this.spr_u2031_;
         Object var6 = var4 ? this.spr_u2026_ : this.spr_u2020_;
         int var7 = var4 ? 512 : 64;
         long var8 = sprvcp.spr_u2500__u251F_(((spreen)var6).spr_u25A6_(), var4);
         arg0.spr_u25CF__u2501_(0L);
         sprmvo.spr_u25A5__u2516_(arg0, (spreen)var6);
         sprmvo.spr_u2102__u2516_((spreen)var6, var7);
         arg2[0] = spryxp.spr_u25A6__u2523_(arg0.spr_u2031__u2013_(), var7);

         long var10;
         for(long var10000 = var10 = 1L; (var10000 & 4294967295L) < (long)arg2[0]; var10000 = ++var10) {
            ((sprmcp)var5).spr_u322B__u20E1__u251F_((var8 & 4294967295L) + (var10 & 4294967295L));
         }

         ((sprmcp)var5).spr_u322B__u20E1__u251F_(4294967294L);
         return var8;
      }
   }

   private void spr_u2545__u251F_(com.spire.presentation.packages.sprubp arg0, com.spire.presentation.packages.sprihp arg1) {
      if (arg1 != null) {
         int recoveredValue0 = ((com.spire.presentation.packages.sprubp)(arg0)).size();
         if (recoveredValue0 <= 0) {
            int recoveredValue1 = 0;
            int recoveredValue2 = (int)(recoveredValue1);
            int recoveredValue3 = (int)(0);
            looprecoveredValue4: while (true) {
               int recoveredValue5 = ((com.spire.presentation.packages.sprubp)(arg0)).size();
               if (recoveredValue3 >= recoveredValue5) {
                  return;
               } else {
                  java.lang.Object recoveredValue6 = ((com.spire.presentation.packages.sprubp)(arg0)).spr_u2153__u2326_((int)(recoveredValue2));
                  java.lang.String recoveredValue7 = (java.lang.String)((java.lang.Object)(recoveredValue6));
                  java.lang.String recoveredValue8 = recoveredValue7;
                  java.lang.Object recoveredValue9 = ((com.spire.presentation.packages.sprubp)(arg0)).spr_u253C__u250D_((int)(recoveredValue2));
                  java.lang.Object recoveredValue10 = recoveredValue9;
                  boolean recoveredValue11 = ((java.lang.Object)(recoveredValue9) instanceof com.spire.presentation.packages.sprubp);
                  if ((recoveredValue11 ? 1 : 0) == 0) {
                     boolean recoveredValue12 = ((java.lang.Object)(recoveredValue10) instanceof com.spire.presentation.packages.spreen);
                     if ((recoveredValue12 ? 1 : 0) == 0) {
                        java.lang.IllegalStateException recoveredValue16 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprpzz.spr_u2156__u201C_((java.lang.String)(("a3_3[*Z}[?^8W)\u00144Z}Y8Y2F$\u0014.@2F<S8\u001a"))))));
                        throw recoveredValue16;
                     } else {
                        com.spire.presentation.packages.spreen recoveredValue17 = (com.spire.presentation.packages.spreen)((java.lang.Object)(recoveredValue10));
                        com.spire.presentation.packages.spreen recoveredValue18 = recoveredValue17;
                        com.spire.presentation.packages.sprihp recoveredValue21 = new com.spire.presentation.packages.sprihp((java.lang.String)(recoveredValue8), (int)(2), (long)((((com.spire.presentation.packages.spreen)(recoveredValue18)).spr_u2031__u2013_())));
                        com.spire.presentation.packages.sprihp recoveredValue22 = recoveredValue21;
                        com.spire.presentation.packages.sprnip recoveredValue23 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                        ((com.spire.presentation.packages.sprnip)(recoveredValue23)).spr_u251B__u251F_((com.spire.presentation.packages.sprihp)(recoveredValue22));
                        long recoveredValue24 = this.spr_u00AC__u251F_((com.spire.presentation.packages.spreen)(recoveredValue18), (boolean)(((0 & 1) != 0)));
                        ((com.spire.presentation.packages.sprihp)(recoveredValue22)).spr_u2122_ = recoveredValue24;
                        int recoveredValue25 = ((com.spire.presentation.packages.sprubp)(arg0)).size();
                        int recoveredValue26 = (recoveredValue25 - 1);
                        if (recoveredValue2 >= recoveredValue26) {
                           int recoveredValue27 = recoveredValue2 + (1);
                           int recoveredValue28 = (int)(recoveredValue27);
                           int recoveredValue29 = (int)(recoveredValue27);
                           recoveredValue2 = recoveredValue28;
                           recoveredValue3 = recoveredValue29;
                           continue looprecoveredValue4;
                        } else {
                           com.spire.presentation.packages.sprnip recoveredValue30 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                           int recoveredValue31 = ((com.spire.presentation.packages.sprnip)(recoveredValue30)).spr_u2593__u00AC_();
                           long recoveredValue32 = (long)(recoveredValue31);
                           ((com.spire.presentation.packages.sprihp)(recoveredValue22)).spr_u2046_ = recoveredValue32;
                           int recoveredValue33 = recoveredValue2 + (1);
                           int recoveredValue34 = (int)(recoveredValue33);
                           int recoveredValue35 = (int)(recoveredValue33);
                           recoveredValue2 = recoveredValue34;
                           recoveredValue3 = recoveredValue35;
                           continue looprecoveredValue4;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprubp recoveredValue36 = (com.spire.presentation.packages.sprubp)((java.lang.Object)(recoveredValue10));
                     com.spire.presentation.packages.sprubp recoveredValue37 = recoveredValue36;
                     com.spire.presentation.packages.sprihp recoveredValue40 = new com.spire.presentation.packages.sprihp((java.lang.String)(recoveredValue8), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprlzia)((((com.spire.presentation.packages.sprubp)(recoveredValue37)).spr_u2022__u251F_())));
                     com.spire.presentation.packages.sprihp recoveredValue41 = recoveredValue40;
                     com.spire.presentation.packages.sprnip recoveredValue42 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                     ((com.spire.presentation.packages.sprnip)(recoveredValue42)).spr_u251B__u251F_((com.spire.presentation.packages.sprihp)(recoveredValue41));
                     this.spr_u2545__u251F_((com.spire.presentation.packages.sprubp)(recoveredValue37), (com.spire.presentation.packages.sprihp)(recoveredValue41));
                     int recoveredValue43 = ((com.spire.presentation.packages.sprubp)(arg0)).size();
                     int recoveredValue44 = (recoveredValue43 - 1);
                     if (recoveredValue2 >= recoveredValue44) {
                        int recoveredValue45 = recoveredValue2 + (1);
                        int recoveredValue46 = (int)(recoveredValue45);
                        int recoveredValue47 = (int)(recoveredValue45);
                        recoveredValue2 = recoveredValue46;
                        recoveredValue3 = recoveredValue47;
                        continue looprecoveredValue4;
                     } else {
                        com.spire.presentation.packages.sprnip recoveredValue48 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                        int recoveredValue49 = ((com.spire.presentation.packages.sprnip)(recoveredValue48)).spr_u2593__u00AC_();
                        long recoveredValue50 = (long)(recoveredValue49);
                        ((com.spire.presentation.packages.sprihp)(recoveredValue41)).spr_u2046_ = recoveredValue50;
                        int recoveredValue51 = recoveredValue2 + (1);
                        int recoveredValue52 = (int)(recoveredValue51);
                        int recoveredValue53 = (int)(recoveredValue51);
                        recoveredValue2 = recoveredValue52;
                        recoveredValue3 = recoveredValue53;
                        continue looprecoveredValue4;
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprnip recoveredValue54 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
            int recoveredValue55 = ((com.spire.presentation.packages.sprnip)(recoveredValue54)).spr_u2593__u00AC_();
            long recoveredValue56 = (long)(recoveredValue55);
            ((com.spire.presentation.packages.sprihp)(arg1)).spr_u201D_ = recoveredValue56;
            int recoveredValue57 = 0;
            int recoveredValue58 = (int)(recoveredValue57);
            int recoveredValue59 = (int)(0);
            looprecoveredValue60: while (true) {
               int recoveredValue61 = ((com.spire.presentation.packages.sprubp)(arg0)).size();
               if (recoveredValue59 >= recoveredValue61) {
                  return;
               } else {
                  java.lang.Object recoveredValue62 = ((com.spire.presentation.packages.sprubp)(arg0)).spr_u2153__u2326_((int)(recoveredValue58));
                  java.lang.String recoveredValue63 = (java.lang.String)((java.lang.Object)(recoveredValue62));
                  java.lang.String recoveredValue64 = recoveredValue63;
                  java.lang.Object recoveredValue65 = ((com.spire.presentation.packages.sprubp)(arg0)).spr_u253C__u250D_((int)(recoveredValue58));
                  java.lang.Object recoveredValue66 = recoveredValue65;
                  boolean recoveredValue67 = ((java.lang.Object)(recoveredValue65) instanceof com.spire.presentation.packages.sprubp);
                  if ((recoveredValue67 ? 1 : 0) == 0) {
                     boolean recoveredValue68 = ((java.lang.Object)(recoveredValue66) instanceof com.spire.presentation.packages.spreen);
                     if ((recoveredValue68 ? 1 : 0) == 0) {
                        java.lang.IllegalStateException recoveredValue72 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprpzz.spr_u2156__u201C_((java.lang.String)(("a3_3[*Z}[?^8W)\u00144Z}Y8Y2F$\u0014.@2F<S8\u001a"))))));
                        throw recoveredValue72;
                     } else {
                        com.spire.presentation.packages.spreen recoveredValue73 = (com.spire.presentation.packages.spreen)((java.lang.Object)(recoveredValue66));
                        com.spire.presentation.packages.spreen recoveredValue74 = recoveredValue73;
                        com.spire.presentation.packages.sprihp recoveredValue77 = new com.spire.presentation.packages.sprihp((java.lang.String)(recoveredValue64), (int)(2), (long)((((com.spire.presentation.packages.spreen)(recoveredValue74)).spr_u2031__u2013_())));
                        com.spire.presentation.packages.sprihp recoveredValue78 = recoveredValue77;
                        com.spire.presentation.packages.sprnip recoveredValue79 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                        ((com.spire.presentation.packages.sprnip)(recoveredValue79)).spr_u251B__u251F_((com.spire.presentation.packages.sprihp)(recoveredValue78));
                        long recoveredValue80 = this.spr_u00AC__u251F_((com.spire.presentation.packages.spreen)(recoveredValue74), (boolean)(((0 & 1) != 0)));
                        ((com.spire.presentation.packages.sprihp)(recoveredValue78)).spr_u2122_ = recoveredValue80;
                        int recoveredValue81 = ((com.spire.presentation.packages.sprubp)(arg0)).size();
                        int recoveredValue82 = (recoveredValue81 - 1);
                        if (recoveredValue58 >= recoveredValue82) {
                           int recoveredValue83 = recoveredValue58 + (1);
                           int recoveredValue84 = (int)(recoveredValue83);
                           int recoveredValue85 = (int)(recoveredValue83);
                           recoveredValue58 = recoveredValue84;
                           recoveredValue59 = recoveredValue85;
                           continue looprecoveredValue60;
                        } else {
                           com.spire.presentation.packages.sprnip recoveredValue86 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                           int recoveredValue87 = ((com.spire.presentation.packages.sprnip)(recoveredValue86)).spr_u2593__u00AC_();
                           long recoveredValue88 = (long)(recoveredValue87);
                           ((com.spire.presentation.packages.sprihp)(recoveredValue78)).spr_u2046_ = recoveredValue88;
                           int recoveredValue89 = recoveredValue58 + (1);
                           int recoveredValue90 = (int)(recoveredValue89);
                           int recoveredValue91 = (int)(recoveredValue89);
                           recoveredValue58 = recoveredValue90;
                           recoveredValue59 = recoveredValue91;
                           continue looprecoveredValue60;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprubp recoveredValue92 = (com.spire.presentation.packages.sprubp)((java.lang.Object)(recoveredValue66));
                     com.spire.presentation.packages.sprubp recoveredValue93 = recoveredValue92;
                     com.spire.presentation.packages.sprihp recoveredValue96 = new com.spire.presentation.packages.sprihp((java.lang.String)(recoveredValue64), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprlzia)((((com.spire.presentation.packages.sprubp)(recoveredValue93)).spr_u2022__u251F_())));
                     com.spire.presentation.packages.sprihp recoveredValue97 = recoveredValue96;
                     com.spire.presentation.packages.sprnip recoveredValue98 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                     ((com.spire.presentation.packages.sprnip)(recoveredValue98)).spr_u251B__u251F_((com.spire.presentation.packages.sprihp)(recoveredValue97));
                     this.spr_u2545__u251F_((com.spire.presentation.packages.sprubp)(recoveredValue93), (com.spire.presentation.packages.sprihp)(recoveredValue97));
                     int recoveredValue99 = ((com.spire.presentation.packages.sprubp)(arg0)).size();
                     int recoveredValue100 = (recoveredValue99 - 1);
                     if (recoveredValue58 >= recoveredValue100) {
                        int recoveredValue101 = recoveredValue58 + (1);
                        int recoveredValue102 = (int)(recoveredValue101);
                        int recoveredValue103 = (int)(recoveredValue101);
                        recoveredValue58 = recoveredValue102;
                        recoveredValue59 = recoveredValue103;
                        continue looprecoveredValue60;
                     } else {
                        com.spire.presentation.packages.sprnip recoveredValue104 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                        int recoveredValue105 = ((com.spire.presentation.packages.sprnip)(recoveredValue104)).spr_u2593__u00AC_();
                        long recoveredValue106 = (long)(recoveredValue105);
                        ((com.spire.presentation.packages.sprihp)(recoveredValue97)).spr_u2046_ = recoveredValue106;
                        int recoveredValue107 = recoveredValue58 + (1);
                        int recoveredValue108 = (int)(recoveredValue107);
                        int recoveredValue109 = (int)(recoveredValue107);
                        recoveredValue58 = recoveredValue108;
                        recoveredValue59 = recoveredValue109;
                        continue looprecoveredValue60;
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprihp recoveredValue114 = new com.spire.presentation.packages.sprihp((java.lang.String)((com.spire.presentation.packages.sprvly.spr_u2156__u201C_((java.lang.String)(("I-t6;\u0007u6i;"))))), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprlzia)((((com.spire.presentation.packages.sprubp)(arg0)).spr_u2022__u251F_())));
         com.spire.presentation.packages.sprihp recoveredValue115 = recoveredValue114;
         com.spire.presentation.packages.sprnip recoveredValue116 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
         ((com.spire.presentation.packages.sprnip)(recoveredValue116)).spr_u251B__u251F_((com.spire.presentation.packages.sprihp)(recoveredValue115));
         int recoveredValue117 = ((com.spire.presentation.packages.sprubp)(arg0)).size();
         if (recoveredValue117 <= 0) {
            int recoveredValue118 = 0;
            int recoveredValue119 = (int)(recoveredValue118);
            int recoveredValue120 = (int)(0);
            looprecoveredValue121: while (true) {
               int recoveredValue122 = ((com.spire.presentation.packages.sprubp)(arg0)).size();
               if (recoveredValue120 >= recoveredValue122) {
                  return;
               } else {
                  java.lang.Object recoveredValue123 = ((com.spire.presentation.packages.sprubp)(arg0)).spr_u2153__u2326_((int)(recoveredValue119));
                  java.lang.String recoveredValue124 = (java.lang.String)((java.lang.Object)(recoveredValue123));
                  java.lang.String recoveredValue125 = recoveredValue124;
                  java.lang.Object recoveredValue126 = ((com.spire.presentation.packages.sprubp)(arg0)).spr_u253C__u250D_((int)(recoveredValue119));
                  java.lang.Object recoveredValue127 = recoveredValue126;
                  boolean recoveredValue128 = ((java.lang.Object)(recoveredValue126) instanceof com.spire.presentation.packages.sprubp);
                  if ((recoveredValue128 ? 1 : 0) == 0) {
                     boolean recoveredValue129 = ((java.lang.Object)(recoveredValue127) instanceof com.spire.presentation.packages.spreen);
                     if ((recoveredValue129 ? 1 : 0) == 0) {
                        java.lang.IllegalStateException recoveredValue133 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprpzz.spr_u2156__u201C_((java.lang.String)(("a3_3[*Z}[?^8W)\u00144Z}Y8Y2F$\u0014.@2F<S8\u001a"))))));
                        throw recoveredValue133;
                     } else {
                        com.spire.presentation.packages.spreen recoveredValue134 = (com.spire.presentation.packages.spreen)((java.lang.Object)(recoveredValue127));
                        com.spire.presentation.packages.spreen recoveredValue135 = recoveredValue134;
                        com.spire.presentation.packages.sprihp recoveredValue138 = new com.spire.presentation.packages.sprihp((java.lang.String)(recoveredValue125), (int)(2), (long)((((com.spire.presentation.packages.spreen)(recoveredValue135)).spr_u2031__u2013_())));
                        com.spire.presentation.packages.sprihp recoveredValue139 = recoveredValue138;
                        com.spire.presentation.packages.sprnip recoveredValue140 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                        ((com.spire.presentation.packages.sprnip)(recoveredValue140)).spr_u251B__u251F_((com.spire.presentation.packages.sprihp)(recoveredValue139));
                        long recoveredValue141 = this.spr_u00AC__u251F_((com.spire.presentation.packages.spreen)(recoveredValue135), (boolean)(((0 & 1) != 0)));
                        ((com.spire.presentation.packages.sprihp)(recoveredValue139)).spr_u2122_ = recoveredValue141;
                        int recoveredValue142 = ((com.spire.presentation.packages.sprubp)(arg0)).size();
                        int recoveredValue143 = (recoveredValue142 - 1);
                        if (recoveredValue119 >= recoveredValue143) {
                           int recoveredValue144 = recoveredValue119 + (1);
                           int recoveredValue145 = (int)(recoveredValue144);
                           int recoveredValue146 = (int)(recoveredValue144);
                           recoveredValue119 = recoveredValue145;
                           recoveredValue120 = recoveredValue146;
                           continue looprecoveredValue121;
                        } else {
                           com.spire.presentation.packages.sprnip recoveredValue147 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                           int recoveredValue148 = ((com.spire.presentation.packages.sprnip)(recoveredValue147)).spr_u2593__u00AC_();
                           long recoveredValue149 = (long)(recoveredValue148);
                           ((com.spire.presentation.packages.sprihp)(recoveredValue139)).spr_u2046_ = recoveredValue149;
                           int recoveredValue150 = recoveredValue119 + (1);
                           int recoveredValue151 = (int)(recoveredValue150);
                           int recoveredValue152 = (int)(recoveredValue150);
                           recoveredValue119 = recoveredValue151;
                           recoveredValue120 = recoveredValue152;
                           continue looprecoveredValue121;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprubp recoveredValue153 = (com.spire.presentation.packages.sprubp)((java.lang.Object)(recoveredValue127));
                     com.spire.presentation.packages.sprubp recoveredValue154 = recoveredValue153;
                     com.spire.presentation.packages.sprihp recoveredValue157 = new com.spire.presentation.packages.sprihp((java.lang.String)(recoveredValue125), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprlzia)((((com.spire.presentation.packages.sprubp)(recoveredValue154)).spr_u2022__u251F_())));
                     com.spire.presentation.packages.sprihp recoveredValue158 = recoveredValue157;
                     com.spire.presentation.packages.sprnip recoveredValue159 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                     ((com.spire.presentation.packages.sprnip)(recoveredValue159)).spr_u251B__u251F_((com.spire.presentation.packages.sprihp)(recoveredValue158));
                     this.spr_u2545__u251F_((com.spire.presentation.packages.sprubp)(recoveredValue154), (com.spire.presentation.packages.sprihp)(recoveredValue158));
                     int recoveredValue160 = ((com.spire.presentation.packages.sprubp)(arg0)).size();
                     int recoveredValue161 = (recoveredValue160 - 1);
                     if (recoveredValue119 >= recoveredValue161) {
                        int recoveredValue162 = recoveredValue119 + (1);
                        int recoveredValue163 = (int)(recoveredValue162);
                        int recoveredValue164 = (int)(recoveredValue162);
                        recoveredValue119 = recoveredValue163;
                        recoveredValue120 = recoveredValue164;
                        continue looprecoveredValue121;
                     } else {
                        com.spire.presentation.packages.sprnip recoveredValue165 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                        int recoveredValue166 = ((com.spire.presentation.packages.sprnip)(recoveredValue165)).spr_u2593__u00AC_();
                        long recoveredValue167 = (long)(recoveredValue166);
                        ((com.spire.presentation.packages.sprihp)(recoveredValue158)).spr_u2046_ = recoveredValue167;
                        int recoveredValue168 = recoveredValue119 + (1);
                        int recoveredValue169 = (int)(recoveredValue168);
                        int recoveredValue170 = (int)(recoveredValue168);
                        recoveredValue119 = recoveredValue169;
                        recoveredValue120 = recoveredValue170;
                        continue looprecoveredValue121;
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprnip recoveredValue171 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
            int recoveredValue172 = ((com.spire.presentation.packages.sprnip)(recoveredValue171)).spr_u2593__u00AC_();
            long recoveredValue173 = (long)(recoveredValue172);
            ((com.spire.presentation.packages.sprihp)(recoveredValue115)).spr_u201D_ = recoveredValue173;
            int recoveredValue174 = 0;
            int recoveredValue175 = (int)(recoveredValue174);
            int recoveredValue176 = (int)(0);
            looprecoveredValue177: while (true) {
               int recoveredValue178 = ((com.spire.presentation.packages.sprubp)(arg0)).size();
               if (recoveredValue176 >= recoveredValue178) {
                  return;
               } else {
                  java.lang.Object recoveredValue179 = ((com.spire.presentation.packages.sprubp)(arg0)).spr_u2153__u2326_((int)(recoveredValue175));
                  java.lang.String recoveredValue180 = (java.lang.String)((java.lang.Object)(recoveredValue179));
                  java.lang.String recoveredValue181 = recoveredValue180;
                  java.lang.Object recoveredValue182 = ((com.spire.presentation.packages.sprubp)(arg0)).spr_u253C__u250D_((int)(recoveredValue175));
                  java.lang.Object recoveredValue183 = recoveredValue182;
                  boolean recoveredValue184 = ((java.lang.Object)(recoveredValue182) instanceof com.spire.presentation.packages.sprubp);
                  if ((recoveredValue184 ? 1 : 0) == 0) {
                     boolean recoveredValue185 = ((java.lang.Object)(recoveredValue183) instanceof com.spire.presentation.packages.spreen);
                     if ((recoveredValue185 ? 1 : 0) == 0) {
                        java.lang.IllegalStateException recoveredValue189 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprpzz.spr_u2156__u201C_((java.lang.String)(("a3_3[*Z}[?^8W)\u00144Z}Y8Y2F$\u0014.@2F<S8\u001a"))))));
                        throw recoveredValue189;
                     } else {
                        com.spire.presentation.packages.spreen recoveredValue190 = (com.spire.presentation.packages.spreen)((java.lang.Object)(recoveredValue183));
                        com.spire.presentation.packages.spreen recoveredValue191 = recoveredValue190;
                        com.spire.presentation.packages.sprihp recoveredValue194 = new com.spire.presentation.packages.sprihp((java.lang.String)(recoveredValue181), (int)(2), (long)((((com.spire.presentation.packages.spreen)(recoveredValue191)).spr_u2031__u2013_())));
                        com.spire.presentation.packages.sprihp recoveredValue195 = recoveredValue194;
                        com.spire.presentation.packages.sprnip recoveredValue196 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                        ((com.spire.presentation.packages.sprnip)(recoveredValue196)).spr_u251B__u251F_((com.spire.presentation.packages.sprihp)(recoveredValue195));
                        long recoveredValue197 = this.spr_u00AC__u251F_((com.spire.presentation.packages.spreen)(recoveredValue191), (boolean)(((0 & 1) != 0)));
                        ((com.spire.presentation.packages.sprihp)(recoveredValue195)).spr_u2122_ = recoveredValue197;
                        int recoveredValue198 = ((com.spire.presentation.packages.sprubp)(arg0)).size();
                        int recoveredValue199 = (recoveredValue198 - 1);
                        if (recoveredValue175 >= recoveredValue199) {
                           int recoveredValue200 = recoveredValue175 + (1);
                           int recoveredValue201 = (int)(recoveredValue200);
                           int recoveredValue202 = (int)(recoveredValue200);
                           recoveredValue175 = recoveredValue201;
                           recoveredValue176 = recoveredValue202;
                           continue looprecoveredValue177;
                        } else {
                           com.spire.presentation.packages.sprnip recoveredValue203 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                           int recoveredValue204 = ((com.spire.presentation.packages.sprnip)(recoveredValue203)).spr_u2593__u00AC_();
                           long recoveredValue205 = (long)(recoveredValue204);
                           ((com.spire.presentation.packages.sprihp)(recoveredValue195)).spr_u2046_ = recoveredValue205;
                           int recoveredValue206 = recoveredValue175 + (1);
                           int recoveredValue207 = (int)(recoveredValue206);
                           int recoveredValue208 = (int)(recoveredValue206);
                           recoveredValue175 = recoveredValue207;
                           recoveredValue176 = recoveredValue208;
                           continue looprecoveredValue177;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprubp recoveredValue209 = (com.spire.presentation.packages.sprubp)((java.lang.Object)(recoveredValue183));
                     com.spire.presentation.packages.sprubp recoveredValue210 = recoveredValue209;
                     com.spire.presentation.packages.sprihp recoveredValue213 = new com.spire.presentation.packages.sprihp((java.lang.String)(recoveredValue181), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprlzia)((((com.spire.presentation.packages.sprubp)(recoveredValue210)).spr_u2022__u251F_())));
                     com.spire.presentation.packages.sprihp recoveredValue214 = recoveredValue213;
                     com.spire.presentation.packages.sprnip recoveredValue215 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                     ((com.spire.presentation.packages.sprnip)(recoveredValue215)).spr_u251B__u251F_((com.spire.presentation.packages.sprihp)(recoveredValue214));
                     this.spr_u2545__u251F_((com.spire.presentation.packages.sprubp)(recoveredValue210), (com.spire.presentation.packages.sprihp)(recoveredValue214));
                     int recoveredValue216 = ((com.spire.presentation.packages.sprubp)(arg0)).size();
                     int recoveredValue217 = (recoveredValue216 - 1);
                     if (recoveredValue175 >= recoveredValue217) {
                        int recoveredValue218 = recoveredValue175 + (1);
                        int recoveredValue219 = (int)(recoveredValue218);
                        int recoveredValue220 = (int)(recoveredValue218);
                        recoveredValue175 = recoveredValue219;
                        recoveredValue176 = recoveredValue220;
                        continue looprecoveredValue177;
                     } else {
                        com.spire.presentation.packages.sprnip recoveredValue221 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                        int recoveredValue222 = ((com.spire.presentation.packages.sprnip)(recoveredValue221)).spr_u2593__u00AC_();
                        long recoveredValue223 = (long)(recoveredValue222);
                        ((com.spire.presentation.packages.sprihp)(recoveredValue214)).spr_u2046_ = recoveredValue223;
                        int recoveredValue224 = recoveredValue175 + (1);
                        int recoveredValue225 = (int)(recoveredValue224);
                        int recoveredValue226 = (int)(recoveredValue224);
                        recoveredValue175 = recoveredValue225;
                        recoveredValue176 = recoveredValue226;
                        continue looprecoveredValue177;
                     }
                  }
               }
            }
         }
      }
   }

   private void spr_u251D__u251F_() {
      com.spire.presentation.packages.sprtkp recoveredValue0 = ((com.spire.presentation.packages.sprldp)(this)).spr_u203C_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprtkp)(recoveredValue0)).spr_u2593__u00AC_();
      int recoveredValue2 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(10), (int)(recoveredValue1));
      int recoveredValue3 = recoveredValue2;
      long recoveredValue4 = 0L;
      long recoveredValue5 = (long)(recoveredValue4);
      long recoveredValue6 = (long)(0L);
      looprecoveredValue7: while (true) {
         long recoveredValue8 = (recoveredValue6 & 4294967295L);
         long recoveredValue9 = (long)(recoveredValue3);
         int recoveredValue10 = (recoveredValue8 > recoveredValue9 ? 1 : recoveredValue8 == recoveredValue9 ? 0 : -1);
         if (recoveredValue10 >= 0) {
            java.lang.IllegalStateException recoveredValue14 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprpzz.spr_u2156__u201C_((java.lang.String)(("`5Q}r\u001c`}]3\u0014)\\8\u0014.@/A>@(F8P}G)[/U:Q}P2W(Y8Z)\u0014.Q8Y.\u0014)[}V8\u0014>[/F(D)Q9\u001a"))))));
            throw recoveredValue14;
         } else {
            com.spire.presentation.packages.sprtkp recoveredValue15 = ((com.spire.presentation.packages.sprldp)(this)).spr_u203C_;
            long recoveredValue16 = ((com.spire.presentation.packages.sprtkp)(recoveredValue15)).spr_u251D__u251E_((long)(recoveredValue5));
            long recoveredValue17 = (recoveredValue16 & 4294967295L);
            int recoveredValue18 = (recoveredValue17 > 0L ? 1 : recoveredValue17 == 0L ? 0 : -1);
            if (!(recoveredValue18 == 0)) {
               return;
            }
            long recoveredValue19 = (recoveredValue5 + 1L);
            long recoveredValue20 = recoveredValue19;
            long recoveredValue21 = (long)(recoveredValue20);
            long recoveredValue22 = (long)(recoveredValue19);
            recoveredValue5 = recoveredValue21;
            recoveredValue6 = recoveredValue22;
            continue looprecoveredValue7;
         }
      }
   }

   private void spr_u2526__u251F_() {
      com.spire.presentation.packages.sprnip recoveredValue1 = new com.spire.presentation.packages.sprnip();
      ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_ = recoveredValue1;
      com.spire.presentation.packages.sprujo recoveredValue5 = new com.spire.presentation.packages.sprujo((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprldp)(this)).spr_u2026_)), (com.spire.presentation.packages.sprszca)((com.spire.presentation.packages.sprszca.spr_u2542__u00A9_())));
      com.spire.presentation.packages.sprujo recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 4;
      com.spire.presentation.packages.sprfep recoveredValue8 = ((com.spire.presentation.packages.sprldp)(this)).spr_u201D_;
      long recoveredValue9 = ((com.spire.presentation.packages.sprfep)(recoveredValue8)).spr_u203B_;
      long recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprsop recoveredValue12 = new com.spire.presentation.packages.sprsop();
      com.spire.presentation.packages.sprsop recoveredValue13 = recoveredValue12;
      long recoveredValue14 = (long)(recoveredValue10);
      looprecoveredValue15: while (true) {
         int recoveredValue16 = (recoveredValue14 > 4294967294L ? 1 : recoveredValue14 == 4294967294L ? 0 : -1);
         if (recoveredValue16 == 0) {
            return;
         } else {
            com.spire.presentation.packages.spreen recoveredValue17 = ((com.spire.presentation.packages.sprldp)(this)).spr_u2026_;
            long recoveredValue18 = com.spire.presentation.packages.sprvcp.spr_u222B__u251F_((long)(recoveredValue14), (boolean)(((1 & 1) != 0)));
            ((com.spire.presentation.packages.spreen)(recoveredValue17)).spr_u25CF__u2501_((long)(recoveredValue18));
            int recoveredValue19 = 0;
            int recoveredValue20 = (int)(recoveredValue19);
            int recoveredValue21 = (int)(0);
            looprecoveredValue22: while (true) {
               if (recoveredValue21 >= recoveredValue7) {
                  java.lang.Long recoveredValue23 = java.lang.Long.valueOf((long)(recoveredValue14));
                  boolean recoveredValue24 = ((com.spire.presentation.packages.sprsop)(recoveredValue13)).spr_u2122__u00AC_((java.lang.Object)(recoveredValue23));
                  com.spire.presentation.packages.sprtkp recoveredValue25 = ((com.spire.presentation.packages.sprldp)(this)).spr_u203C_;
                  long recoveredValue26 = ((com.spire.presentation.packages.sprtkp)(recoveredValue25)).spr_u251D__u251E_((long)(recoveredValue14));
                  long recoveredValue27 = recoveredValue26;
                  java.lang.Long recoveredValue28 = java.lang.Long.valueOf((long)(recoveredValue27));
                  boolean recoveredValue29 = ((com.spire.presentation.packages.sprsop)(recoveredValue13)).spr_u2444__u00A9_((java.lang.Object)(recoveredValue28));
                  if ((recoveredValue29 ? 1 : 0) == 0) {
                     long recoveredValue30 = (long)(recoveredValue27);
                     recoveredValue14 = recoveredValue30;
                     continue looprecoveredValue15;
                  } else {
                     java.lang.IllegalStateException recoveredValue34 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprvly.spr_u2156__u201C_((java.lang.String)(("\u0016s';1o0n!o7i'\u007fbh6t0z%~b}+w';1~'v1;6tby';!t0i7k65b]\u0003Obx-u6z+u1;!b!w'hl"))))));
                     throw recoveredValue34;
                  }
               } else {
                  com.spire.presentation.packages.sprnip recoveredValue35 = ((com.spire.presentation.packages.sprldp)(this)).spr_u00B6_;
                  int recoveredValue37;
                  com.spire.presentation.packages.sprihp recoveredValue38 = new com.spire.presentation.packages.sprihp((switch (0) { default -> {
                     recoveredValue37 = recoveredValue20 + (1);
                     yield (com.spire.presentation.packages.sprujo)(recoveredValue6);
                  } }));
                  ((com.spire.presentation.packages.sprnip)(recoveredValue35)).spr_u251B__u251F_((com.spire.presentation.packages.sprihp)(recoveredValue38));
                  int recoveredValue39 = (int)(recoveredValue37);
                  int recoveredValue40 = (int)(recoveredValue37);
                  recoveredValue20 = recoveredValue39;
                  recoveredValue21 = recoveredValue40;
                  continue looprecoveredValue22;
               }
            }
         }
      }
   }
}
