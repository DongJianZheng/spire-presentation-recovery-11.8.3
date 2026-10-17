package com.spire.presentation.packages;

import java.io.IOException;

public final class sprpof extends sprlsf implements sprnl, sprjn {
   private final sprvjf spr_u00B6_;
   private volatile long spr_u201C_;
   private final byte[] spr_u2018_;
   private final byte[] spr_u2020_;
   private final byte[] spr_u2026_;
   private volatile boolean spr_u203C_;
   private volatile sprrsf spr_u201D_;
   private final byte[] spr_u2031_;

   public long spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */() {
      synchronized (this) {
         return this.spr_u201D_.spr_u2109__u222E_/* $VF was: spr℉∮ */() - this.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() + 1L;
      }
   }

   public sprpof spr_uFEFF__u2014__u2242_/* $VF was: spr﻿—≂ */() {
      synchronized (this) {
         sprpof sprpof;
         if (this.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() < this.spr_u201D_.spr_u2109__u222E_/* $VF was: spr℉∮ */()) {
            sprpof = this;
            this.spr_u201D_.spr_u2514__u222F_/* $VF was: spr└∯ */(this.spr_u00B6_, this.spr_u201C_, this.spr_u2026_, this.spr_u2031_);
            this.spr_u201C_++;
            this.spr_u203C_ = false;
         } else {
            sprpof = this;
            this.spr_u201C_ = this.spr_u201D_.spr_u2109__u222E_/* $VF was: spr℉∮ */() + 1L;
            this.spr_u201D_ = new sprrsf(this.spr_u201D_.spr_u2109__u222E_/* $VF was: spr℉∮ */());
            this.spr_u203C_ = false;
         }

         return sprpof;
      }
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      synchronized (this) {
         return this.spr_u21C7_/* $VF was: spr⇇ */();
      }
   }

   /** @deprecated */
   @Override
   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      synchronized (this) {
         int i = this.spr_u00B6_.spr_u3027__u222E_/* $VF was: spr〧∮ */();
         int j = (this.spr_u00B6_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 7) / 8;
         int k = i;
         int l = i;
         int i1 = i;
         int j1 = i;
         byte[] abyte3 = new byte[j + k + l + i1 + j1];
         boolean flag = true;
         byte[] abyte = abyte3;
         int k1 = 0;
         byte[] abyte1 = sprvof.spr_u3028__u222E_/* $VF was: spr〨∮ */(this.spr_u201C_, j);
         sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, abyte1, k1);
         k1 += j;
         sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, this.spr_u2031_, k1);
         k1 += k;
         sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, this.spr_u2020_, k1);
         k1 += l;
         sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, this.spr_u2026_, k1);
         k1 += i1;
         sprvof.spr_u2042__u222F_/* $VF was: spr⁂∯ */(abyte, this.spr_u2018_, k1);

         byte[] abyte2;
         try {
            abyte2 = sproze.spr_u2339__u2021_/* $VF was: spr⌹‡ */(abyte, sprvof.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(this.spr_u201D_));
         } catch (IOException ioexception) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("_xHeH*IoHc[fSpSd]*XnI*I~[~_0\u001a"))
                  .append(ioexception.getMessage())
                  .toString(),
               ioexception
            );
         }

         return abyte2;
      }
   }

   public byte[] spr_u250F__u222F_/* $VF was: spr┏∯ */() {
      return sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(this.spr_u2026_);
   }

   public sprpof spr_u2449__uFEFF__u2014_/* $VF was: spr⑉﻿— */(int i) {
      if (i < 1) {
         throw new IllegalArgumentException(
            sprjod.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u0011=\u001e<\u0004s\u0011 \u001bs\u0016<\u0002s\u0011s\u0003;\u0011!\u0014s\u0007:\u0004;PcP8\u0015*\u0003")
         );
      }

      synchronized (this) {
         if (i > this.spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */()) {
            throw new IllegalArgumentException(sprtaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Oy[m_IU\u007fT~\u001aoBi_o^y\u001a\u007fIk]oI*HoWkSdSd]"));
         }

         sprpof sprpof = new sprdlf(this.spr_u00B6_)
            .spr_u2021__u2242_/* $VF was: spr‡≂ */(this.spr_u2031_)
            .spr_u21C6__u2242_/* $VF was: spr⇆≂ */(this.spr_u2020_)
            .spr_u2247__u2242_/* $VF was: spr≇≂ */(this.spr_u2026_)
            .spr_u2539__u222F_/* $VF was: spr┹∯ */(this.spr_u2018_)
            .spr_u25A1__u222F_/* $VF was: spr□∯ */(this.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */())
            .spr_u215D__u222F_/* $VF was: spr⅝∯ */(new sprrsf(this.spr_u201D_, this.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() + i - 1L))
            .spr_u2535__u2013_/* $VF was: spr┵– */();

         int j;
         for (int k = j = 0; k != i; k = j) {
            j++;
            this.spr_uFEFF__u2014__u2242_/* $VF was: spr﻿—≂ */();
         }

         return sprpof;
      }
   }

   public byte[] spr_u21A1__u222F_/* $VF was: spr↡∯ */() {
      return sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(this.spr_u2031_);
   }

   public byte[] spr_u215E__u222F_/* $VF was: spr⅞∯ */() {
      return sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(this.spr_u2020_);
   }

   public byte[] spr_u2531__u2042_/* $VF was: spr┱⁂ */() {
      return sprvof.spr_uFEFF__u2014__u222F_/* $VF was: spr﻿—∯ */(this.spr_u2018_);
   }

   public sprrsf spr_u224B__u222F_/* $VF was: spr≋∯ */() {
      return this.spr_u201D_;
   }

   public long spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u201C_;
   }

   public sprpof spr_u232C__u222F_/* $VF was: spr⌬∯ */() {
      synchronized (this) {
         return this.spr_u2449__uFEFF__u2014_/* $VF was: spr⑉﻿— */(1);
      }
   }

   public sprvjf spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u00B6_;
   }


   public sprpof(com.spire.presentation.packages.sprdlf arg0, com.spire.presentation.packages.sprcof arg1) {
      this((com.spire.presentation.packages.sprdlf)(arg0));
      return;
   }

   private sprpof(com.spire.presentation.packages.sprdlf arg0) {
      com.spire.presentation.packages.sprvjf recoveredValue0 = com.spire.presentation.packages.sprdlf.spr_u215A__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
      java.lang.String recoveredValue1 = ((com.spire.presentation.packages.sprvjf)(recoveredValue0)).spr_u2579__uFEFF__u2014_();
      super((boolean)(((1 & 1) != 0)), (java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprvjf recoveredValue2 = com.spire.presentation.packages.sprdlf.spr_u215A__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
      this.spr_u00B6_ = recoveredValue2;
      com.spire.presentation.packages.sprvjf recoveredValue3 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
      if (!(recoveredValue3 != null)) {
         java.lang.NullPointerException recoveredValue7 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprjod.spr_u2156__u201C_((java.lang.String)(("#\u0011!\u0011>\u0003sMnP=\u0005?\u001c"))))));
         throw recoveredValue7;
      }
      com.spire.presentation.packages.sprvjf recoveredValue8 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
      int recoveredValue9 = ((com.spire.presentation.packages.sprvjf)(recoveredValue8)).spr_u3027__u222E_();
      int recoveredValue10 = recoveredValue9;
      byte[] recoveredValue11 = com.spire.presentation.packages.sprdlf.spr_u2122__u222E_((com.spire.presentation.packages.sprdlf)(arg0));
      byte[] recoveredValue12 = recoveredValue11;
      if (!(recoveredValue11 == null)) {
         com.spire.presentation.packages.sprlpf recoveredValue13 = com.spire.presentation.packages.sprdlf.spr_u2500__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
         if (!(recoveredValue13 != null)) {
            java.lang.NullPointerException recoveredValue17 = new java.lang.NullPointerException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("rWyI*\u00077\u001adOfV"))))));
            throw recoveredValue17;
         }
         com.spire.presentation.packages.sprvjf recoveredValue18 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
         int recoveredValue19 = ((com.spire.presentation.packages.sprvjf)(recoveredValue18)).spr_u2525__uFEFF__u2014_();
         int recoveredValue20 = recoveredValue19;
         int recoveredValue21 = (recoveredValue19 + 7);
         int recoveredValue22 = (recoveredValue21 / 8);
         int recoveredValue23 = recoveredValue22;
         int recoveredValue24 = recoveredValue10;
         int recoveredValue25 = recoveredValue10;
         int recoveredValue26 = recoveredValue10;
         int recoveredValue27 = recoveredValue10;
         int recoveredValue28 = 0;
         long recoveredValue29 = com.spire.presentation.packages.sprvof.spr_u2584__u222F_((byte[])(recoveredValue12), (int)(0), (int)(recoveredValue23));
         this.spr_u201C_ = recoveredValue29;
         long recoveredValue30 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201C_;
         boolean recoveredValue31 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue20), (long)(recoveredValue30));
         if (!((recoveredValue31 ? 1 : 0) != 0)) {
            java.lang.IllegalArgumentException recoveredValue35 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjod.spr_u2156__u201C_((java.lang.String)(("\u0019=\u00146\bs\u001f&\u0004s\u001f5P1\u001f&\u001e7\u0003"))))));
            throw recoveredValue35;
         }
         int recoveredValue36 = (recoveredValue28 + recoveredValue23);
         int recoveredValue37 = recoveredValue36;
         byte[] recoveredValue38 = com.spire.presentation.packages.sprvof.spr_u322D__u20DF__u222F_((byte[])(recoveredValue12), (int)(recoveredValue37), (int)(recoveredValue24));
         this.spr_u2031_ = recoveredValue38;
         int recoveredValue39 = (recoveredValue37 + recoveredValue24);
         int recoveredValue40 = recoveredValue39;
         byte[] recoveredValue41 = com.spire.presentation.packages.sprvof.spr_u322D__u20DF__u222F_((byte[])(recoveredValue12), (int)(recoveredValue39), (int)(recoveredValue25));
         this.spr_u2020_ = recoveredValue41;
         int recoveredValue42 = (recoveredValue40 + recoveredValue25);
         int recoveredValue43 = recoveredValue42;
         byte[] recoveredValue44 = com.spire.presentation.packages.sprvof.spr_u322D__u20DF__u222F_((byte[])(recoveredValue12), (int)(recoveredValue42), (int)(recoveredValue26));
         this.spr_u2026_ = recoveredValue44;
         int recoveredValue45 = (recoveredValue43 + recoveredValue26);
         int recoveredValue46 = recoveredValue45;
         byte[] recoveredValue47 = com.spire.presentation.packages.sprvof.spr_u322D__u20DF__u222F_((byte[])(recoveredValue12), (int)(recoveredValue45), (int)(recoveredValue27));
         this.spr_u2018_ = recoveredValue47;
         int recoveredValue48 = (recoveredValue46 + recoveredValue27);
         int recoveredValue49 = recoveredValue48;
         int recoveredValue50 = recoveredValue12.length;
         int recoveredValue51 = (recoveredValue50 - recoveredValue49);
         byte[] recoveredValue52 = com.spire.presentation.packages.sprvof.spr_u322D__u20DF__u222F_((byte[])(recoveredValue12), (int)(recoveredValue48), (int)(recoveredValue51));
         byte[] recoveredValue53 = recoveredValue52;
         try {
            java.lang.Class recoveredValue54 = com.spire.presentation.packages.sprrsf.class;
            java.lang.Object recoveredValue55 = com.spire.presentation.packages.sprvof.spr_u2157__u222E_((byte[])(recoveredValue53), (java.lang.Class)(recoveredValue54));
            com.spire.presentation.packages.sprrsf recoveredValue56 = (com.spire.presentation.packages.sprrsf)((java.lang.Object)(recoveredValue55));
            com.spire.presentation.packages.sprrsf recoveredValue57 = recoveredValue56;
            com.spire.presentation.packages.sprlpf recoveredValue58 = com.spire.presentation.packages.sprdlf.spr_u2500__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
            com.spire.presentation.packages.sprlem recoveredValue59 = ((com.spire.presentation.packages.sprlpf)(recoveredValue58)).spr_u00A7__u222F_();
            com.spire.presentation.packages.sprrsf recoveredValue60 = ((com.spire.presentation.packages.sprrsf)(recoveredValue57)).spr_u25CF__u222E_((com.spire.presentation.packages.sprlem)(recoveredValue59));
            this.spr_u201D_ = recoveredValue60;
            return;
         } catch (java.io.IOException recoveredValue61) {
            java.lang.IllegalArgumentException recoveredValue64 = new java.lang.IllegalArgumentException((java.lang.String)((((java.io.IOException)(recoveredValue61)).getMessage())), (java.lang.Throwable)(recoveredValue61));
            throw recoveredValue64;
         } catch (java.lang.ClassNotFoundException recoveredValue65) {
            java.lang.IllegalArgumentException recoveredValue68 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.ClassNotFoundException)(recoveredValue65)).getMessage())), (java.lang.Throwable)(recoveredValue65));
            throw recoveredValue68;
         }
      }
      long recoveredValue69 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
      this.spr_u201C_ = recoveredValue69;
      byte[] recoveredValue70 = com.spire.presentation.packages.sprdlf.spr_u2523__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
      byte[] recoveredValue71 = recoveredValue70;
      if (recoveredValue70 == null) {
         byte[] recoveredValue72 = new byte[recoveredValue10];
         this.spr_u2031_ = recoveredValue72;
         byte[] recoveredValue73 = com.spire.presentation.packages.sprdlf.spr_u2540__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
         byte[] recoveredValue74 = recoveredValue73;
         if (recoveredValue73 == null) {
            byte[] recoveredValue75 = new byte[recoveredValue10];
            this.spr_u2020_ = recoveredValue75;
            byte[] recoveredValue76 = com.spire.presentation.packages.sprdlf.spr_u21AE__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
            byte[] recoveredValue77 = recoveredValue76;
            if (recoveredValue76 == null) {
               byte[] recoveredValue78 = new byte[recoveredValue10];
               this.spr_u2026_ = recoveredValue78;
               byte[] recoveredValue79 = com.spire.presentation.packages.sprdlf.spr_u250E__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
               byte[] recoveredValue80 = recoveredValue79;
               if (recoveredValue79 == null) {
                  byte[] recoveredValue81 = new byte[recoveredValue10];
                  this.spr_u2018_ = recoveredValue81;
                  com.spire.presentation.packages.sprrsf recoveredValue82 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue83 = recoveredValue82;
                  joinrecoveredValue84: {
            if (recoveredValue82 == null) {
                     long recoveredValue85 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue86 = recoveredValue85;
                     com.spire.presentation.packages.sprvjf recoveredValue87 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue88 = ((com.spire.presentation.packages.sprvjf)(recoveredValue87)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue89 = recoveredValue88;
                     boolean recoveredValue90 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue88), (long)(recoveredValue86));
                     if ((recoveredValue90 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue94 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue94;
                        
                        break joinrecoveredValue84;
                     } else {
                        if (recoveredValue77 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue99 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue99;
                           
                           break joinrecoveredValue84;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue104 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue104;
                              
                              break joinrecoveredValue84;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue109 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue77), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue109;
                              
                              break joinrecoveredValue84;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue83;
                     
                     break joinrecoveredValue84;
                  }
                  }
                  long recoveredValue112 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue113 = (recoveredValue112 > 0L ? 1 : recoveredValue112 == 0L ? 0 : -1);
                  if (recoveredValue113 < 0) {
                     return;
                  } else {
                     long recoveredValue114 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue115 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue116 = ((com.spire.presentation.packages.sprrsf)(recoveredValue115)).spr_u2109__u222E_();
                     int recoveredValue117 = (recoveredValue114 > recoveredValue116 ? 1 : recoveredValue114 == recoveredValue116 ? 0 : -1);
                     if (!(recoveredValue117 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue121 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue121;
                     }
                     return;
                  }
               } else {
                  int recoveredValue122 = recoveredValue80.length;
                  if (!(recoveredValue122 == recoveredValue10)) {
                     java.lang.IllegalArgumentException recoveredValue126 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjod.spr_u2156__u201C_((java.lang.String)(("\u0003:\n6P<\u0016s\u0002<\u001f'P=\u00156\u0014 P'\u001fs\u00126P6\u0001&\u0011?P \u0019)\u0015s\u001f5P7\u00194\u0015 \u0004"))))));
                     throw recoveredValue126;
                  }
                  this.spr_u2018_ = recoveredValue80;
                  com.spire.presentation.packages.sprrsf recoveredValue127 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue128 = recoveredValue127;
                  joinrecoveredValue129: {
            if (recoveredValue127 == null) {
                     long recoveredValue130 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue131 = recoveredValue130;
                     com.spire.presentation.packages.sprvjf recoveredValue132 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue133 = ((com.spire.presentation.packages.sprvjf)(recoveredValue132)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue134 = recoveredValue133;
                     boolean recoveredValue135 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue133), (long)(recoveredValue131));
                     if ((recoveredValue135 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue139 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue139;
                        
                        break joinrecoveredValue129;
                     } else {
                        if (recoveredValue77 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue144 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue144;
                           
                           break joinrecoveredValue129;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue149 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue149;
                              
                              break joinrecoveredValue129;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue154 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue77), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue154;
                              
                              break joinrecoveredValue129;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue128;
                     
                     break joinrecoveredValue129;
                  }
                  }
                  long recoveredValue157 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue158 = (recoveredValue157 > 0L ? 1 : recoveredValue157 == 0L ? 0 : -1);
                  if (recoveredValue158 < 0) {
                     return;
                  } else {
                     long recoveredValue159 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue160 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue161 = ((com.spire.presentation.packages.sprrsf)(recoveredValue160)).spr_u2109__u222E_();
                     int recoveredValue162 = (recoveredValue159 > recoveredValue161 ? 1 : recoveredValue159 == recoveredValue161 ? 0 : -1);
                     if (!(recoveredValue162 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue166 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue166;
                     }
                     return;
                  }
               }
            } else {
               int recoveredValue167 = recoveredValue77.length;
               if (!(recoveredValue167 == recoveredValue10)) {
                  java.lang.IllegalArgumentException recoveredValue171 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("Ic@o\u001ae\\*J\u007fXfSiio_n\u001ad_o^y\u001a~U*Xo\u001aoK\u007f[f\u001aySp_*Ul\u001anSm_yN"))))));
                  throw recoveredValue171;
               }
               this.spr_u2026_ = recoveredValue77;
               byte[] recoveredValue172 = com.spire.presentation.packages.sprdlf.spr_u250E__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
               byte[] recoveredValue173 = recoveredValue172;
               if (recoveredValue172 == null) {
                  byte[] recoveredValue174 = new byte[recoveredValue10];
                  this.spr_u2018_ = recoveredValue174;
                  com.spire.presentation.packages.sprrsf recoveredValue175 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue176 = recoveredValue175;
                  joinrecoveredValue177: {
            if (recoveredValue175 == null) {
                     long recoveredValue178 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue179 = recoveredValue178;
                     com.spire.presentation.packages.sprvjf recoveredValue180 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue181 = ((com.spire.presentation.packages.sprvjf)(recoveredValue180)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue182 = recoveredValue181;
                     boolean recoveredValue183 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue181), (long)(recoveredValue179));
                     if ((recoveredValue183 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue187 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue187;
                        
                        break joinrecoveredValue177;
                     } else {
                        if (recoveredValue77 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue192 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue192;
                           
                           break joinrecoveredValue177;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue197 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue197;
                              
                              break joinrecoveredValue177;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue202 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue77), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue202;
                              
                              break joinrecoveredValue177;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue176;
                     
                     break joinrecoveredValue177;
                  }
                  }
                  long recoveredValue205 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue206 = (recoveredValue205 > 0L ? 1 : recoveredValue205 == 0L ? 0 : -1);
                  if (recoveredValue206 < 0) {
                     return;
                  } else {
                     long recoveredValue207 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue208 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue209 = ((com.spire.presentation.packages.sprrsf)(recoveredValue208)).spr_u2109__u222E_();
                     int recoveredValue210 = (recoveredValue207 > recoveredValue209 ? 1 : recoveredValue207 == recoveredValue209 ? 0 : -1);
                     if (!(recoveredValue210 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue214 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue214;
                     }
                     return;
                  }
               } else {
                  int recoveredValue215 = recoveredValue173.length;
                  if (!(recoveredValue215 == recoveredValue10)) {
                     java.lang.IllegalArgumentException recoveredValue219 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjod.spr_u2156__u201C_((java.lang.String)(("\u0003:\n6P<\u0016s\u0002<\u001f'P=\u00156\u0014 P'\u001fs\u00126P6\u0001&\u0011?P \u0019)\u0015s\u001f5P7\u00194\u0015 \u0004"))))));
                     throw recoveredValue219;
                  }
                  this.spr_u2018_ = recoveredValue173;
                  com.spire.presentation.packages.sprrsf recoveredValue220 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue221 = recoveredValue220;
                  joinrecoveredValue222: {
            if (recoveredValue220 == null) {
                     long recoveredValue223 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue224 = recoveredValue223;
                     com.spire.presentation.packages.sprvjf recoveredValue225 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue226 = ((com.spire.presentation.packages.sprvjf)(recoveredValue225)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue227 = recoveredValue226;
                     boolean recoveredValue228 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue226), (long)(recoveredValue224));
                     if ((recoveredValue228 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue232 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue232;
                        
                        break joinrecoveredValue222;
                     } else {
                        if (recoveredValue77 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue237 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue237;
                           
                           break joinrecoveredValue222;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue242 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue242;
                              
                              break joinrecoveredValue222;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue247 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue77), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue247;
                              
                              break joinrecoveredValue222;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue221;
                     
                     break joinrecoveredValue222;
                  }
                  }
                  long recoveredValue250 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue251 = (recoveredValue250 > 0L ? 1 : recoveredValue250 == 0L ? 0 : -1);
                  if (recoveredValue251 < 0) {
                     return;
                  } else {
                     long recoveredValue252 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue253 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue254 = ((com.spire.presentation.packages.sprrsf)(recoveredValue253)).spr_u2109__u222E_();
                     int recoveredValue255 = (recoveredValue252 > recoveredValue254 ? 1 : recoveredValue252 == recoveredValue254 ? 0 : -1);
                     if (!(recoveredValue255 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue259 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue259;
                     }
                     return;
                  }
               }
            }
         } else {
            int recoveredValue260 = recoveredValue74.length;
            if (!(recoveredValue260 == recoveredValue10)) {
               java.lang.IllegalArgumentException recoveredValue264 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjod.spr_u2156__u201C_((java.lang.String)(("\u0003:\n6P<\u0016s\u00036\u0013!\u0015';6\t\u0003\"\u0015P=\u00156\u0014 P'\u001fs\u00126P6\u0001&\u0011?P \u0019)\u0015s\u001f5P7\u00194\u0015 \u0004"))))));
               throw recoveredValue264;
            }
            this.spr_u2020_ = recoveredValue74;
            byte[] recoveredValue265 = com.spire.presentation.packages.sprdlf.spr_u21AE__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
            byte[] recoveredValue266 = recoveredValue265;
            if (recoveredValue265 == null) {
               byte[] recoveredValue267 = new byte[recoveredValue10];
               this.spr_u2026_ = recoveredValue267;
               byte[] recoveredValue268 = com.spire.presentation.packages.sprdlf.spr_u250E__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
               byte[] recoveredValue269 = recoveredValue268;
               if (recoveredValue268 == null) {
                  byte[] recoveredValue270 = new byte[recoveredValue10];
                  this.spr_u2018_ = recoveredValue270;
                  com.spire.presentation.packages.sprrsf recoveredValue271 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue272 = recoveredValue271;
                  joinrecoveredValue273: {
            if (recoveredValue271 == null) {
                     long recoveredValue274 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue275 = recoveredValue274;
                     com.spire.presentation.packages.sprvjf recoveredValue276 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue277 = ((com.spire.presentation.packages.sprvjf)(recoveredValue276)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue278 = recoveredValue277;
                     boolean recoveredValue279 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue277), (long)(recoveredValue275));
                     if ((recoveredValue279 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue283 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue283;
                        
                        break joinrecoveredValue273;
                     } else {
                        if (recoveredValue266 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue288 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue288;
                           
                           break joinrecoveredValue273;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue293 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue293;
                              
                              break joinrecoveredValue273;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue298 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue266), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue298;
                              
                              break joinrecoveredValue273;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue272;
                     
                     break joinrecoveredValue273;
                  }
                  }
                  long recoveredValue301 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue302 = (recoveredValue301 > 0L ? 1 : recoveredValue301 == 0L ? 0 : -1);
                  if (recoveredValue302 < 0) {
                     return;
                  } else {
                     long recoveredValue303 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue304 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue305 = ((com.spire.presentation.packages.sprrsf)(recoveredValue304)).spr_u2109__u222E_();
                     int recoveredValue306 = (recoveredValue303 > recoveredValue305 ? 1 : recoveredValue303 == recoveredValue305 ? 0 : -1);
                     if (!(recoveredValue306 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue310 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue310;
                     }
                     return;
                  }
               } else {
                  int recoveredValue311 = recoveredValue269.length;
                  if (!(recoveredValue311 == recoveredValue10)) {
                     java.lang.IllegalArgumentException recoveredValue315 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjod.spr_u2156__u201C_((java.lang.String)(("\u0003:\n6P<\u0016s\u0002<\u001f'P=\u00156\u0014 P'\u001fs\u00126P6\u0001&\u0011?P \u0019)\u0015s\u001f5P7\u00194\u0015 \u0004"))))));
                     throw recoveredValue315;
                  }
                  this.spr_u2018_ = recoveredValue269;
                  com.spire.presentation.packages.sprrsf recoveredValue316 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue317 = recoveredValue316;
                  joinrecoveredValue318: {
            if (recoveredValue316 == null) {
                     long recoveredValue319 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue320 = recoveredValue319;
                     com.spire.presentation.packages.sprvjf recoveredValue321 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue322 = ((com.spire.presentation.packages.sprvjf)(recoveredValue321)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue323 = recoveredValue322;
                     boolean recoveredValue324 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue322), (long)(recoveredValue320));
                     if ((recoveredValue324 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue328 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue328;
                        
                        break joinrecoveredValue318;
                     } else {
                        if (recoveredValue266 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue333 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue333;
                           
                           break joinrecoveredValue318;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue338 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue338;
                              
                              break joinrecoveredValue318;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue343 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue266), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue343;
                              
                              break joinrecoveredValue318;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue317;
                     
                     break joinrecoveredValue318;
                  }
                  }
                  long recoveredValue346 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue347 = (recoveredValue346 > 0L ? 1 : recoveredValue346 == 0L ? 0 : -1);
                  if (recoveredValue347 < 0) {
                     return;
                  } else {
                     long recoveredValue348 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue349 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue350 = ((com.spire.presentation.packages.sprrsf)(recoveredValue349)).spr_u2109__u222E_();
                     int recoveredValue351 = (recoveredValue348 > recoveredValue350 ? 1 : recoveredValue348 == recoveredValue350 ? 0 : -1);
                     if (!(recoveredValue351 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue355 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue355;
                     }
                     return;
                  }
               }
            } else {
               int recoveredValue356 = recoveredValue266.length;
               if (!(recoveredValue356 == recoveredValue10)) {
                  java.lang.IllegalArgumentException recoveredValue360 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("Ic@o\u001ae\\*J\u007fXfSiio_n\u001ad_o^y\u001a~U*Xo\u001aoK\u007f[f\u001aySp_*Ul\u001anSm_yN"))))));
                  throw recoveredValue360;
               }
               this.spr_u2026_ = recoveredValue266;
               byte[] recoveredValue361 = com.spire.presentation.packages.sprdlf.spr_u250E__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
               byte[] recoveredValue362 = recoveredValue361;
               if (recoveredValue361 == null) {
                  byte[] recoveredValue363 = new byte[recoveredValue10];
                  this.spr_u2018_ = recoveredValue363;
                  com.spire.presentation.packages.sprrsf recoveredValue364 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue365 = recoveredValue364;
                  joinrecoveredValue366: {
            if (recoveredValue364 == null) {
                     long recoveredValue367 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue368 = recoveredValue367;
                     com.spire.presentation.packages.sprvjf recoveredValue369 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue370 = ((com.spire.presentation.packages.sprvjf)(recoveredValue369)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue371 = recoveredValue370;
                     boolean recoveredValue372 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue370), (long)(recoveredValue368));
                     if ((recoveredValue372 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue376 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue376;
                        
                        break joinrecoveredValue366;
                     } else {
                        if (recoveredValue266 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue381 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue381;
                           
                           break joinrecoveredValue366;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue386 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue386;
                              
                              break joinrecoveredValue366;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue391 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue266), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue391;
                              
                              break joinrecoveredValue366;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue365;
                     
                     break joinrecoveredValue366;
                  }
                  }
                  long recoveredValue394 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue395 = (recoveredValue394 > 0L ? 1 : recoveredValue394 == 0L ? 0 : -1);
                  if (recoveredValue395 < 0) {
                     return;
                  } else {
                     long recoveredValue396 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue397 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue398 = ((com.spire.presentation.packages.sprrsf)(recoveredValue397)).spr_u2109__u222E_();
                     int recoveredValue399 = (recoveredValue396 > recoveredValue398 ? 1 : recoveredValue396 == recoveredValue398 ? 0 : -1);
                     if (!(recoveredValue399 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue403 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue403;
                     }
                     return;
                  }
               } else {
                  int recoveredValue404 = recoveredValue362.length;
                  if (!(recoveredValue404 == recoveredValue10)) {
                     java.lang.IllegalArgumentException recoveredValue408 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjod.spr_u2156__u201C_((java.lang.String)(("\u0003:\n6P<\u0016s\u0002<\u001f'P=\u00156\u0014 P'\u001fs\u00126P6\u0001&\u0011?P \u0019)\u0015s\u001f5P7\u00194\u0015 \u0004"))))));
                     throw recoveredValue408;
                  }
                  this.spr_u2018_ = recoveredValue362;
                  com.spire.presentation.packages.sprrsf recoveredValue409 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue410 = recoveredValue409;
                  joinrecoveredValue411: {
            if (recoveredValue409 == null) {
                     long recoveredValue412 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue413 = recoveredValue412;
                     com.spire.presentation.packages.sprvjf recoveredValue414 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue415 = ((com.spire.presentation.packages.sprvjf)(recoveredValue414)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue416 = recoveredValue415;
                     boolean recoveredValue417 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue415), (long)(recoveredValue413));
                     if ((recoveredValue417 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue421 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue421;
                        
                        break joinrecoveredValue411;
                     } else {
                        if (recoveredValue266 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue426 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue426;
                           
                           break joinrecoveredValue411;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue431 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue431;
                              
                              break joinrecoveredValue411;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue436 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue266), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue436;
                              
                              break joinrecoveredValue411;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue410;
                     
                     break joinrecoveredValue411;
                  }
                  }
                  long recoveredValue439 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue440 = (recoveredValue439 > 0L ? 1 : recoveredValue439 == 0L ? 0 : -1);
                  if (recoveredValue440 < 0) {
                     return;
                  } else {
                     long recoveredValue441 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue442 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue443 = ((com.spire.presentation.packages.sprrsf)(recoveredValue442)).spr_u2109__u222E_();
                     int recoveredValue444 = (recoveredValue441 > recoveredValue443 ? 1 : recoveredValue441 == recoveredValue443 ? 0 : -1);
                     if (!(recoveredValue444 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue448 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue448;
                     }
                     return;
                  }
               }
            }
         }
      } else {
         int recoveredValue449 = recoveredValue71.length;
         if (!(recoveredValue449 == recoveredValue10)) {
            java.lang.IllegalArgumentException recoveredValue453 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("ySp_*Ul\u001ay_iHoNA_sio_n\u001ad_o^y\u001a~U*Xo\u001aoK\u007f[f\u001aySp_*Ul\u001anSm_yN"))))));
            throw recoveredValue453;
         }
         this.spr_u2031_ = recoveredValue71;
         byte[] recoveredValue454 = com.spire.presentation.packages.sprdlf.spr_u2540__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
         byte[] recoveredValue455 = recoveredValue454;
         if (recoveredValue454 == null) {
            byte[] recoveredValue456 = new byte[recoveredValue10];
            this.spr_u2020_ = recoveredValue456;
            byte[] recoveredValue457 = com.spire.presentation.packages.sprdlf.spr_u21AE__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
            byte[] recoveredValue458 = recoveredValue457;
            if (recoveredValue457 == null) {
               byte[] recoveredValue459 = new byte[recoveredValue10];
               this.spr_u2026_ = recoveredValue459;
               byte[] recoveredValue460 = com.spire.presentation.packages.sprdlf.spr_u250E__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
               byte[] recoveredValue461 = recoveredValue460;
               if (recoveredValue460 == null) {
                  byte[] recoveredValue462 = new byte[recoveredValue10];
                  this.spr_u2018_ = recoveredValue462;
                  com.spire.presentation.packages.sprrsf recoveredValue463 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue464 = recoveredValue463;
                  joinrecoveredValue465: {
            if (recoveredValue463 == null) {
                     long recoveredValue466 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue467 = recoveredValue466;
                     com.spire.presentation.packages.sprvjf recoveredValue468 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue469 = ((com.spire.presentation.packages.sprvjf)(recoveredValue468)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue470 = recoveredValue469;
                     boolean recoveredValue471 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue469), (long)(recoveredValue467));
                     if ((recoveredValue471 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue475 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue475;
                        
                        break joinrecoveredValue465;
                     } else {
                        if (recoveredValue458 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue480 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue480;
                           
                           break joinrecoveredValue465;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue485 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue485;
                              
                              break joinrecoveredValue465;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue490 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue458), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue490;
                              
                              break joinrecoveredValue465;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue464;
                     
                     break joinrecoveredValue465;
                  }
                  }
                  long recoveredValue493 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue494 = (recoveredValue493 > 0L ? 1 : recoveredValue493 == 0L ? 0 : -1);
                  if (recoveredValue494 < 0) {
                     return;
                  } else {
                     long recoveredValue495 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue496 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue497 = ((com.spire.presentation.packages.sprrsf)(recoveredValue496)).spr_u2109__u222E_();
                     int recoveredValue498 = (recoveredValue495 > recoveredValue497 ? 1 : recoveredValue495 == recoveredValue497 ? 0 : -1);
                     if (!(recoveredValue498 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue502 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue502;
                     }
                     return;
                  }
               } else {
                  int recoveredValue503 = recoveredValue461.length;
                  if (!(recoveredValue503 == recoveredValue10)) {
                     java.lang.IllegalArgumentException recoveredValue507 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjod.spr_u2156__u201C_((java.lang.String)(("\u0003:\n6P<\u0016s\u0002<\u001f'P=\u00156\u0014 P'\u001fs\u00126P6\u0001&\u0011?P \u0019)\u0015s\u001f5P7\u00194\u0015 \u0004"))))));
                     throw recoveredValue507;
                  }
                  this.spr_u2018_ = recoveredValue461;
                  com.spire.presentation.packages.sprrsf recoveredValue508 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue509 = recoveredValue508;
                  joinrecoveredValue510: {
            if (recoveredValue508 == null) {
                     long recoveredValue511 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue512 = recoveredValue511;
                     com.spire.presentation.packages.sprvjf recoveredValue513 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue514 = ((com.spire.presentation.packages.sprvjf)(recoveredValue513)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue515 = recoveredValue514;
                     boolean recoveredValue516 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue514), (long)(recoveredValue512));
                     if ((recoveredValue516 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue520 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue520;
                        
                        break joinrecoveredValue510;
                     } else {
                        if (recoveredValue458 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue525 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue525;
                           
                           break joinrecoveredValue510;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue530 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue530;
                              
                              break joinrecoveredValue510;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue535 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue458), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue535;
                              
                              break joinrecoveredValue510;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue509;
                     
                     break joinrecoveredValue510;
                  }
                  }
                  long recoveredValue538 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue539 = (recoveredValue538 > 0L ? 1 : recoveredValue538 == 0L ? 0 : -1);
                  if (recoveredValue539 < 0) {
                     return;
                  } else {
                     long recoveredValue540 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue541 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue542 = ((com.spire.presentation.packages.sprrsf)(recoveredValue541)).spr_u2109__u222E_();
                     int recoveredValue543 = (recoveredValue540 > recoveredValue542 ? 1 : recoveredValue540 == recoveredValue542 ? 0 : -1);
                     if (!(recoveredValue543 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue547 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue547;
                     }
                     return;
                  }
               }
            } else {
               int recoveredValue548 = recoveredValue458.length;
               if (!(recoveredValue548 == recoveredValue10)) {
                  java.lang.IllegalArgumentException recoveredValue552 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("Ic@o\u001ae\\*J\u007fXfSiio_n\u001ad_o^y\u001a~U*Xo\u001aoK\u007f[f\u001aySp_*Ul\u001anSm_yN"))))));
                  throw recoveredValue552;
               }
               this.spr_u2026_ = recoveredValue458;
               byte[] recoveredValue553 = com.spire.presentation.packages.sprdlf.spr_u250E__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
               byte[] recoveredValue554 = recoveredValue553;
               if (recoveredValue553 == null) {
                  byte[] recoveredValue555 = new byte[recoveredValue10];
                  this.spr_u2018_ = recoveredValue555;
                  com.spire.presentation.packages.sprrsf recoveredValue556 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue557 = recoveredValue556;
                  joinrecoveredValue558: {
            if (recoveredValue556 == null) {
                     long recoveredValue559 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue560 = recoveredValue559;
                     com.spire.presentation.packages.sprvjf recoveredValue561 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue562 = ((com.spire.presentation.packages.sprvjf)(recoveredValue561)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue563 = recoveredValue562;
                     boolean recoveredValue564 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue562), (long)(recoveredValue560));
                     if ((recoveredValue564 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue568 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue568;
                        
                        break joinrecoveredValue558;
                     } else {
                        if (recoveredValue458 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue573 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue573;
                           
                           break joinrecoveredValue558;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue578 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue578;
                              
                              break joinrecoveredValue558;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue583 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue458), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue583;
                              
                              break joinrecoveredValue558;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue557;
                     
                     break joinrecoveredValue558;
                  }
                  }
                  long recoveredValue586 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue587 = (recoveredValue586 > 0L ? 1 : recoveredValue586 == 0L ? 0 : -1);
                  if (recoveredValue587 < 0) {
                     return;
                  } else {
                     long recoveredValue588 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue589 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue590 = ((com.spire.presentation.packages.sprrsf)(recoveredValue589)).spr_u2109__u222E_();
                     int recoveredValue591 = (recoveredValue588 > recoveredValue590 ? 1 : recoveredValue588 == recoveredValue590 ? 0 : -1);
                     if (!(recoveredValue591 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue595 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue595;
                     }
                     return;
                  }
               } else {
                  int recoveredValue596 = recoveredValue554.length;
                  if (!(recoveredValue596 == recoveredValue10)) {
                     java.lang.IllegalArgumentException recoveredValue600 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjod.spr_u2156__u201C_((java.lang.String)(("\u0003:\n6P<\u0016s\u0002<\u001f'P=\u00156\u0014 P'\u001fs\u00126P6\u0001&\u0011?P \u0019)\u0015s\u001f5P7\u00194\u0015 \u0004"))))));
                     throw recoveredValue600;
                  }
                  this.spr_u2018_ = recoveredValue554;
                  com.spire.presentation.packages.sprrsf recoveredValue601 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue602 = recoveredValue601;
                  joinrecoveredValue603: {
            if (recoveredValue601 == null) {
                     long recoveredValue604 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue605 = recoveredValue604;
                     com.spire.presentation.packages.sprvjf recoveredValue606 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue607 = ((com.spire.presentation.packages.sprvjf)(recoveredValue606)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue608 = recoveredValue607;
                     boolean recoveredValue609 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue607), (long)(recoveredValue605));
                     if ((recoveredValue609 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue613 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue613;
                        
                        break joinrecoveredValue603;
                     } else {
                        if (recoveredValue458 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue618 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue618;
                           
                           break joinrecoveredValue603;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue623 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue623;
                              
                              break joinrecoveredValue603;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue628 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue458), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue628;
                              
                              break joinrecoveredValue603;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue602;
                     
                     break joinrecoveredValue603;
                  }
                  }
                  long recoveredValue631 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue632 = (recoveredValue631 > 0L ? 1 : recoveredValue631 == 0L ? 0 : -1);
                  if (recoveredValue632 < 0) {
                     return;
                  } else {
                     long recoveredValue633 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue634 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue635 = ((com.spire.presentation.packages.sprrsf)(recoveredValue634)).spr_u2109__u222E_();
                     int recoveredValue636 = (recoveredValue633 > recoveredValue635 ? 1 : recoveredValue633 == recoveredValue635 ? 0 : -1);
                     if (!(recoveredValue636 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue640 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue640;
                     }
                     return;
                  }
               }
            }
         } else {
            int recoveredValue641 = recoveredValue455.length;
            if (!(recoveredValue641 == recoveredValue10)) {
               java.lang.IllegalArgumentException recoveredValue645 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjod.spr_u2156__u201C_((java.lang.String)(("\u0003:\n6P<\u0016s\u00036\u0013!\u0015';6\t\u0003\"\u0015P=\u00156\u0014 P'\u001fs\u00126P6\u0001&\u0011?P \u0019)\u0015s\u001f5P7\u00194\u0015 \u0004"))))));
               throw recoveredValue645;
            }
            this.spr_u2020_ = recoveredValue455;
            byte[] recoveredValue646 = com.spire.presentation.packages.sprdlf.spr_u21AE__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
            byte[] recoveredValue647 = recoveredValue646;
            if (recoveredValue646 == null) {
               byte[] recoveredValue648 = new byte[recoveredValue10];
               this.spr_u2026_ = recoveredValue648;
               byte[] recoveredValue649 = com.spire.presentation.packages.sprdlf.spr_u250E__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
               byte[] recoveredValue650 = recoveredValue649;
               if (recoveredValue649 == null) {
                  byte[] recoveredValue651 = new byte[recoveredValue10];
                  this.spr_u2018_ = recoveredValue651;
                  com.spire.presentation.packages.sprrsf recoveredValue652 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue653 = recoveredValue652;
                  joinrecoveredValue654: {
            if (recoveredValue652 == null) {
                     long recoveredValue655 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue656 = recoveredValue655;
                     com.spire.presentation.packages.sprvjf recoveredValue657 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue658 = ((com.spire.presentation.packages.sprvjf)(recoveredValue657)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue659 = recoveredValue658;
                     boolean recoveredValue660 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue658), (long)(recoveredValue656));
                     if ((recoveredValue660 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue664 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue664;
                        
                        break joinrecoveredValue654;
                     } else {
                        if (recoveredValue647 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue669 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue669;
                           
                           break joinrecoveredValue654;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue674 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue674;
                              
                              break joinrecoveredValue654;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue679 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue647), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue679;
                              
                              break joinrecoveredValue654;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue653;
                     
                     break joinrecoveredValue654;
                  }
                  }
                  long recoveredValue682 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue683 = (recoveredValue682 > 0L ? 1 : recoveredValue682 == 0L ? 0 : -1);
                  if (recoveredValue683 < 0) {
                     return;
                  } else {
                     long recoveredValue684 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue685 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue686 = ((com.spire.presentation.packages.sprrsf)(recoveredValue685)).spr_u2109__u222E_();
                     int recoveredValue687 = (recoveredValue684 > recoveredValue686 ? 1 : recoveredValue684 == recoveredValue686 ? 0 : -1);
                     if (!(recoveredValue687 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue691 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue691;
                     }
                     return;
                  }
               } else {
                  int recoveredValue692 = recoveredValue650.length;
                  if (!(recoveredValue692 == recoveredValue10)) {
                     java.lang.IllegalArgumentException recoveredValue696 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjod.spr_u2156__u201C_((java.lang.String)(("\u0003:\n6P<\u0016s\u0002<\u001f'P=\u00156\u0014 P'\u001fs\u00126P6\u0001&\u0011?P \u0019)\u0015s\u001f5P7\u00194\u0015 \u0004"))))));
                     throw recoveredValue696;
                  }
                  this.spr_u2018_ = recoveredValue650;
                  com.spire.presentation.packages.sprrsf recoveredValue697 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue698 = recoveredValue697;
                  joinrecoveredValue699: {
            if (recoveredValue697 == null) {
                     long recoveredValue700 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue701 = recoveredValue700;
                     com.spire.presentation.packages.sprvjf recoveredValue702 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue703 = ((com.spire.presentation.packages.sprvjf)(recoveredValue702)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue704 = recoveredValue703;
                     boolean recoveredValue705 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue703), (long)(recoveredValue701));
                     if ((recoveredValue705 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue709 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue709;
                        
                        break joinrecoveredValue699;
                     } else {
                        if (recoveredValue647 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue714 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue714;
                           
                           break joinrecoveredValue699;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue719 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue719;
                              
                              break joinrecoveredValue699;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue724 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue647), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue724;
                              
                              break joinrecoveredValue699;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue698;
                     
                     break joinrecoveredValue699;
                  }
                  }
                  long recoveredValue727 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue728 = (recoveredValue727 > 0L ? 1 : recoveredValue727 == 0L ? 0 : -1);
                  if (recoveredValue728 < 0) {
                     return;
                  } else {
                     long recoveredValue729 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue730 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue731 = ((com.spire.presentation.packages.sprrsf)(recoveredValue730)).spr_u2109__u222E_();
                     int recoveredValue732 = (recoveredValue729 > recoveredValue731 ? 1 : recoveredValue729 == recoveredValue731 ? 0 : -1);
                     if (!(recoveredValue732 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue736 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue736;
                     }
                     return;
                  }
               }
            } else {
               int recoveredValue737 = recoveredValue647.length;
               if (!(recoveredValue737 == recoveredValue10)) {
                  java.lang.IllegalArgumentException recoveredValue741 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("Ic@o\u001ae\\*J\u007fXfSiio_n\u001ad_o^y\u001a~U*Xo\u001aoK\u007f[f\u001aySp_*Ul\u001anSm_yN"))))));
                  throw recoveredValue741;
               }
               this.spr_u2026_ = recoveredValue647;
               byte[] recoveredValue742 = com.spire.presentation.packages.sprdlf.spr_u250E__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
               byte[] recoveredValue743 = recoveredValue742;
               if (recoveredValue742 == null) {
                  byte[] recoveredValue744 = new byte[recoveredValue10];
                  this.spr_u2018_ = recoveredValue744;
                  com.spire.presentation.packages.sprrsf recoveredValue745 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue746 = recoveredValue745;
                  joinrecoveredValue747: {
            if (recoveredValue745 == null) {
                     long recoveredValue748 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue749 = recoveredValue748;
                     com.spire.presentation.packages.sprvjf recoveredValue750 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue751 = ((com.spire.presentation.packages.sprvjf)(recoveredValue750)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue752 = recoveredValue751;
                     boolean recoveredValue753 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue751), (long)(recoveredValue749));
                     if ((recoveredValue753 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue757 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue757;
                        
                        break joinrecoveredValue747;
                     } else {
                        if (recoveredValue647 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue762 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue762;
                           
                           break joinrecoveredValue747;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue767 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue767;
                              
                              break joinrecoveredValue747;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue772 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue647), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue772;
                              
                              break joinrecoveredValue747;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue746;
                     
                     break joinrecoveredValue747;
                  }
                  }
                  long recoveredValue775 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue776 = (recoveredValue775 > 0L ? 1 : recoveredValue775 == 0L ? 0 : -1);
                  if (recoveredValue776 < 0) {
                     return;
                  } else {
                     long recoveredValue777 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue778 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue779 = ((com.spire.presentation.packages.sprrsf)(recoveredValue778)).spr_u2109__u222E_();
                     int recoveredValue780 = (recoveredValue777 > recoveredValue779 ? 1 : recoveredValue777 == recoveredValue779 ? 0 : -1);
                     if (!(recoveredValue780 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue784 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue784;
                     }
                     return;
                  }
               } else {
                  int recoveredValue785 = recoveredValue743.length;
                  if (!(recoveredValue785 == recoveredValue10)) {
                     java.lang.IllegalArgumentException recoveredValue789 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprjod.spr_u2156__u201C_((java.lang.String)(("\u0003:\n6P<\u0016s\u0002<\u001f'P=\u00156\u0014 P'\u001fs\u00126P6\u0001&\u0011?P \u0019)\u0015s\u001f5P7\u00194\u0015 \u0004"))))));
                     throw recoveredValue789;
                  }
                  this.spr_u2018_ = recoveredValue743;
                  com.spire.presentation.packages.sprrsf recoveredValue790 = com.spire.presentation.packages.sprdlf.spr_u2020__u2242_((com.spire.presentation.packages.sprdlf)(arg0));
                  com.spire.presentation.packages.sprrsf recoveredValue791 = recoveredValue790;
                  joinrecoveredValue792: {
            if (recoveredValue790 == null) {
                     long recoveredValue793 = com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     long recoveredValue794 = recoveredValue793;
                     com.spire.presentation.packages.sprvjf recoveredValue795 = ((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_;
                     int recoveredValue796 = ((com.spire.presentation.packages.sprvjf)(recoveredValue795)).spr_u2525__uFEFF__u2014_();
                     int recoveredValue797 = recoveredValue796;
                     boolean recoveredValue798 = com.spire.presentation.packages.sprvof.spr_u2023__u2242_((int)(recoveredValue796), (long)(recoveredValue794));
                     if ((recoveredValue798 ? 1 : 0) == 0) {
                        com.spire.presentation.packages.sprrsf recoveredValue802 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                        this.spr_u201D_ = recoveredValue802;
                        
                        break joinrecoveredValue792;
                     } else {
                        if (recoveredValue647 == null) {
                           com.spire.presentation.packages.sprrsf recoveredValue807 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                           this.spr_u201D_ = recoveredValue807;
                           
                           break joinrecoveredValue792;
                        } else {
                           if (recoveredValue71 == null) {
                              com.spire.presentation.packages.sprrsf recoveredValue812 = new com.spire.presentation.packages.sprrsf((long)((((com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0))) + 1L))));
                              this.spr_u201D_ = recoveredValue812;
                              
                              break joinrecoveredValue792;
                           } else {
                              com.spire.presentation.packages.sprrsf recoveredValue817 = new com.spire.presentation.packages.sprrsf((com.spire.presentation.packages.sprvjf)((((com.spire.presentation.packages.sprpof)(this)).spr_u00B6_)), (long)((com.spire.presentation.packages.sprdlf.spr_u252C__u222F_((com.spire.presentation.packages.sprdlf)(arg0)))), (byte[])(recoveredValue647), (byte[])(recoveredValue71));
                              this.spr_u201D_ = recoveredValue817;
                              
                              break joinrecoveredValue792;
                           }
                        }
                     }
                  } else {
                     this.spr_u201D_ = recoveredValue791;
                     
                     break joinrecoveredValue792;
                  }
                  }
                  long recoveredValue820 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                  int recoveredValue821 = (recoveredValue820 > 0L ? 1 : recoveredValue820 == 0L ? 0 : -1);
                  if (recoveredValue821 < 0) {
                     return;
                  } else {
                     long recoveredValue822 = com.spire.presentation.packages.sprdlf.spr_u2593__u222F_((com.spire.presentation.packages.sprdlf)(arg0));
                     com.spire.presentation.packages.sprrsf recoveredValue823 = ((com.spire.presentation.packages.sprpof)(this)).spr_u201D_;
                     long recoveredValue824 = ((com.spire.presentation.packages.sprrsf)(recoveredValue823)).spr_u2109__u222E_();
                     int recoveredValue825 = (recoveredValue822 > recoveredValue824 ? 1 : recoveredValue822 == recoveredValue824 ? 0 : -1);
                     if (!(recoveredValue825 == 0)) {
                        java.lang.IllegalArgumentException recoveredValue829 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprtaz.spr_u2156__u201C_((java.lang.String)(("WkBCTn_r\u001ay_~\u001ahO~\u001adU~\u001ax_lVoY~_n\u001acT*I~[~_"))))));
                        throw recoveredValue829;
                     }
                     return;
                  }
               }
            }
         }
      }
   }
}
