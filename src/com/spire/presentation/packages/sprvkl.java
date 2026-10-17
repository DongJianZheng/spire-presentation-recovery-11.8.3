package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprvkl implements spryy {
   private boolean spr_u00B6_;
   public byte[] spr_u201C_;
   private sprtpk spr_u2018_;
   public sprgf spr_u2020_ = sprkkk.spr_u2500__u2446_/* $VF was: spr─⑆ */();
   private byte[] spr_u2026_;
   private static final byte[] spr_u203C_;
   private sprhqk spr_u201D_;
   private sprkpk spr_u2031_;

   static {
      byte[] abyte = new byte[8];
      boolean flag = true;
      abyte[0] = 74;
      abyte[1] = -35;
      abyte[2] = -94;
      abyte[3] = 44;
      abyte[4] = 121;
      abyte[5] = -24;
      abyte[6] = 33;
      abyte[7] = 5;
      spr_u203C_ = abyte;
   }

   @Override
   public byte[] spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(byte[] abyte, int i, int j) throws sprull {
      if (this.spr_u00B6_) {
         throw new IllegalStateException(sprbye.spr_u2156__u201C_/* $VF was: spr⅖“ */("F`|/{j|/n`z/}a\u007f}i\u007fxffh"));
      }

      if (abyte == null) {
         throw new sprull(sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("K`iy%ej|ka`g%tv5f|u}`gqp}a"));
      }

      int k = this.spr_u201D_.spr_u257C_/* $VF was: spr╼ */();
      if (j % k != 0) {
         throw new sprull(new StringBuilder().insert(0, sprbye.spr_u2156__u201C_/* $VF was: spr⅖“ */("La\u007f`jz{mw|/f`|/ezd{a\u007fdj(`n/")).append(k).toString());
      }

      sprkpk sprkpk = new sprkpk(this.spr_u2018_, spr_u203C_);
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, sprkpk);
      byte[] abyte6 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte6;

      int l;
      for (int j1 = l = 0; j1 != j; j1 = l) {
         this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte, i + l, abyte1, l);
         l += k;
      }

      sproze.spr_u201C__u222C_/* $VF was: spr“∬ */(abyte1);
      byte[] abyte7 = new byte[8];
      boolean flag1 = true;
      this.spr_u2026_ = abyte7;
      abyte6 = new byte[abyte1.length - 8];
      flag = true;
      byte[] abyte4 = abyte6;
      System.arraycopy(abyte1, 0, this.spr_u2026_, 0, 8);
      System.arraycopy(abyte1, 8, abyte4, 0, abyte1.length - 8);
      this.spr_u2031_ = new sprkpk(this.spr_u2018_, this.spr_u2026_);
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(false, this.spr_u2031_);
      abyte6 = new byte[abyte4.length];
      flag = true;
      byte[] abyte2 = abyte6;

      int i1;
      for (int k1 = i1 = 0; k1 != abyte2.length; k1 = i1) {
         this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte4, i1, abyte2, i1);
         i1 += k;
      }

      abyte6 = new byte[abyte2.length - 8];
      flag = true;
      byte[] abyte5 = abyte6;
      abyte6 = new byte[8];
      flag = true;
      byte[] abyte3 = abyte6;
      System.arraycopy(abyte2, 0, abyte5, 0, abyte2.length - 8);
      System.arraycopy(abyte2, abyte2.length - 8, abyte3, 0, 8);
      if (!this.spr_u222C__uFE3C_/* $VF was: spr∬︼ */(abyte5, abyte3)) {
         throw new sprull(sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vmpf~v`h5l{v|ap%vlempwa`mq5lf%vjgw`ua`q"));
      } else {
         return abyte5;
      }
   }

   public sprvkl() {
      byte[] abyte = new byte[20];
      boolean flag = true;
      this.spr_u201C_ = abyte;
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_(boolean arg0, com.spire.presentation.packages.sprbj arg1) {
      ((com.spire.presentation.packages.sprvkl)(this)).spr_u00B6_ = arg0;
      com.spire.presentation.packages.sprhqk recoveredValue3 = new com.spire.presentation.packages.sprhqk((com.spire.presentation.packages.sprmr)((new com.spire.presentation.packages.sprxhl())));
      ((com.spire.presentation.packages.sprvkl)(this)).spr_u201D_ = recoveredValue3;
      boolean recoveredValue4 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprbgk);
      if ((recoveredValue4 ? 1 : 0) == 0) {
         java.security.SecureRandom recoveredValue5 = com.spire.presentation.packages.sprybl.spr_u21C6__uFEFF__u2014_();
         java.security.SecureRandom recoveredValue6 = recoveredValue5;
         boolean recoveredValue7 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprtpk);
         if ((recoveredValue7 ? 1 : 0) == 0) {
            boolean recoveredValue8 = ((java.lang.Object)(arg1) instanceof com.spire.presentation.packages.sprkpk);
            if ((recoveredValue8 ? 1 : 0) == 0) {
               return;
            } else {
               com.spire.presentation.packages.sprkpk recoveredValue9 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(arg1));
               ((com.spire.presentation.packages.sprvkl)(this)).spr_u2031_ = recoveredValue9;
               com.spire.presentation.packages.sprkpk recoveredValue10 = ((com.spire.presentation.packages.sprvkl)(this)).spr_u2031_;
               byte[] recoveredValue11 = ((com.spire.presentation.packages.sprkpk)(recoveredValue10)).spr_u252A_();
               ((com.spire.presentation.packages.sprvkl)(this)).spr_u2026_ = recoveredValue11;
               com.spire.presentation.packages.sprkpk recoveredValue12 = ((com.spire.presentation.packages.sprvkl)(this)).spr_u2031_;
               com.spire.presentation.packages.sprbj recoveredValue13 = ((com.spire.presentation.packages.sprkpk)(recoveredValue12)).spr_u25D1_();
               com.spire.presentation.packages.sprtpk recoveredValue14 = (com.spire.presentation.packages.sprtpk)((java.lang.Object)(recoveredValue13));
               ((com.spire.presentation.packages.sprvkl)(this)).spr_u2018_ = recoveredValue14;
               boolean recoveredValue15 = ((com.spire.presentation.packages.sprvkl)(this)).spr_u00B6_;
               if ((recoveredValue15 ? 1 : 0) == 0) {
                  java.lang.IllegalArgumentException recoveredValue19 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpnn.spr_u2156__u201C_((java.lang.String)(("\\zp5v}j`iq%{ja%fpeuy|5d{%\\S5czw5p{rgdeu|kr"))))));
                  throw recoveredValue19;
               } else {
                  byte[] recoveredValue20 = ((com.spire.presentation.packages.sprvkl)(this)).spr_u2026_;
                  if (recoveredValue20 == null) {
                     java.lang.IllegalArgumentException recoveredValue24 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(("AY(f{/f`|/0/gl|j||"))))));
                     throw recoveredValue24;
                  } else {
                     byte[] recoveredValue25 = ((com.spire.presentation.packages.sprvkl)(this)).spr_u2026_;
                     int recoveredValue26 = recoveredValue25.length;
                     if (!(recoveredValue26 == 8)) {
                        java.lang.IllegalArgumentException recoveredValue30 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(("AY(f{/f`|/0/gl|j||"))))));
                        throw recoveredValue30;
                     }
                     return;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprtpk recoveredValue31 = (com.spire.presentation.packages.sprtpk)((java.lang.Object)(arg1));
            ((com.spire.presentation.packages.sprvkl)(this)).spr_u2018_ = recoveredValue31;
            boolean recoveredValue32 = ((com.spire.presentation.packages.sprvkl)(this)).spr_u00B6_;
            if (!((recoveredValue32 ? 1 : 0) == 0)) {
               byte[] recoveredValue33 = new byte[8];
               ((com.spire.presentation.packages.sprvkl)(this)).spr_u2026_ = recoveredValue33;
               byte[] recoveredValue34 = ((com.spire.presentation.packages.sprvkl)(this)).spr_u2026_;
               ((java.security.SecureRandom)(recoveredValue6)).nextBytes((byte[])(recoveredValue34));
               com.spire.presentation.packages.sprkpk recoveredValue38 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)((((com.spire.presentation.packages.sprvkl)(this)).spr_u2018_)), (byte[])((((com.spire.presentation.packages.sprvkl)(this)).spr_u2026_)));
               ((com.spire.presentation.packages.sprvkl)(this)).spr_u2031_ = recoveredValue38;
               return;
            }
            return;
         }
      } else {
         com.spire.presentation.packages.sprbgk recoveredValue39 = (com.spire.presentation.packages.sprbgk)((java.lang.Object)(arg1));
         com.spire.presentation.packages.sprbj recoveredValue40 = ((com.spire.presentation.packages.sprbgk)(recoveredValue39)).spr_u25D1_();
         com.spire.presentation.packages.sprbj recoveredValue41 = recoveredValue40;
         java.security.SecureRandom recoveredValue42 = ((com.spire.presentation.packages.sprbgk)(recoveredValue39)).spr_u257D__u2046_();
         java.security.SecureRandom recoveredValue43 = recoveredValue42;
         boolean recoveredValue44 = ((java.lang.Object)(recoveredValue41) instanceof com.spire.presentation.packages.sprtpk);
         if ((recoveredValue44 ? 1 : 0) == 0) {
            boolean recoveredValue45 = ((java.lang.Object)(recoveredValue41) instanceof com.spire.presentation.packages.sprkpk);
            if ((recoveredValue45 ? 1 : 0) == 0) {
               return;
            } else {
               com.spire.presentation.packages.sprkpk recoveredValue46 = (com.spire.presentation.packages.sprkpk)((java.lang.Object)(recoveredValue41));
               ((com.spire.presentation.packages.sprvkl)(this)).spr_u2031_ = recoveredValue46;
               com.spire.presentation.packages.sprkpk recoveredValue47 = ((com.spire.presentation.packages.sprvkl)(this)).spr_u2031_;
               byte[] recoveredValue48 = ((com.spire.presentation.packages.sprkpk)(recoveredValue47)).spr_u252A_();
               ((com.spire.presentation.packages.sprvkl)(this)).spr_u2026_ = recoveredValue48;
               com.spire.presentation.packages.sprkpk recoveredValue49 = ((com.spire.presentation.packages.sprvkl)(this)).spr_u2031_;
               com.spire.presentation.packages.sprbj recoveredValue50 = ((com.spire.presentation.packages.sprkpk)(recoveredValue49)).spr_u25D1_();
               com.spire.presentation.packages.sprtpk recoveredValue51 = (com.spire.presentation.packages.sprtpk)((java.lang.Object)(recoveredValue50));
               ((com.spire.presentation.packages.sprvkl)(this)).spr_u2018_ = recoveredValue51;
               boolean recoveredValue52 = ((com.spire.presentation.packages.sprvkl)(this)).spr_u00B6_;
               if ((recoveredValue52 ? 1 : 0) == 0) {
                  java.lang.IllegalArgumentException recoveredValue56 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprpnn.spr_u2156__u201C_((java.lang.String)(("\\zp5v}j`iq%{ja%fpeuy|5d{%\\S5czw5p{rgdeu|kr"))))));
                  throw recoveredValue56;
               } else {
                  byte[] recoveredValue57 = ((com.spire.presentation.packages.sprvkl)(this)).spr_u2026_;
                  if (recoveredValue57 == null) {
                     java.lang.IllegalArgumentException recoveredValue61 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(("AY(f{/f`|/0/gl|j||"))))));
                     throw recoveredValue61;
                  } else {
                     byte[] recoveredValue62 = ((com.spire.presentation.packages.sprvkl)(this)).spr_u2026_;
                     int recoveredValue63 = recoveredValue62.length;
                     if (!(recoveredValue63 == 8)) {
                        java.lang.IllegalArgumentException recoveredValue67 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbye.spr_u2156__u201C_((java.lang.String)(("AY(f{/f`|/0/gl|j||"))))));
                        throw recoveredValue67;
                     }
                     return;
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprtpk recoveredValue68 = (com.spire.presentation.packages.sprtpk)((java.lang.Object)(recoveredValue41));
            ((com.spire.presentation.packages.sprvkl)(this)).spr_u2018_ = recoveredValue68;
            boolean recoveredValue69 = ((com.spire.presentation.packages.sprvkl)(this)).spr_u00B6_;
            if (!((recoveredValue69 ? 1 : 0) == 0)) {
               byte[] recoveredValue70 = new byte[8];
               ((com.spire.presentation.packages.sprvkl)(this)).spr_u2026_ = recoveredValue70;
               byte[] recoveredValue71 = ((com.spire.presentation.packages.sprvkl)(this)).spr_u2026_;
               ((java.security.SecureRandom)(recoveredValue43)).nextBytes((byte[])(recoveredValue71));
               com.spire.presentation.packages.sprkpk recoveredValue75 = new com.spire.presentation.packages.sprkpk((com.spire.presentation.packages.sprbj)((((com.spire.presentation.packages.sprvkl)(this)).spr_u2018_)), (byte[])((((com.spire.presentation.packages.sprvkl)(this)).spr_u2026_)));
               ((com.spire.presentation.packages.sprvkl)(this)).spr_u2031_ = recoveredValue75;
               return;
            }
            return;
         }
      }
   }

   @Override
   public byte[] spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(byte[] abyte, int i, int j) {
      if (!this.spr_u00B6_) {
         throw new IllegalStateException(sprbye.spr_u2156__u201C_/* $VF was: spr⅖“ */("F`|/aaa{andfrjl/n`z/\u007f}i\u007fxffh"));
      }

      byte[] abyte6 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte6;
      System.arraycopy(abyte, i, abyte1, 0, j);
      byte[] abyte2 = this.spr_uFE3C__uFE3C_/* $VF was: spr︼︼ */(abyte1);
      abyte6 = new byte[abyte1.length + abyte2.length];
      flag = true;
      byte[] abyte3 = abyte6;
      System.arraycopy(abyte1, 0, abyte3, 0, abyte1.length);
      System.arraycopy(abyte2, 0, abyte3, abyte1.length, abyte2.length);
      int k = this.spr_u201D_.spr_u257C_/* $VF was: spr╼ */();
      if (abyte3.length % k != 0) {
         throw new IllegalStateException(sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Kzq5h`ialeip%zc5gyjvn5ipkrq}"));
      }

      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, this.spr_u2031_);
      abyte6 = new byte[abyte3.length];
      flag = true;
      byte[] abyte4 = abyte6;

      int l;
      for (int j1 = l = 0; j1 != abyte3.length; j1 = l) {
         this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte3, l, abyte4, l);
         l += k;
      }

      abyte6 = new byte[this.spr_u2026_.length + abyte4.length];
      flag = true;
      byte[] abyte5 = abyte6;
      System.arraycopy(this.spr_u2026_, 0, abyte5, 0, this.spr_u2026_.length);
      System.arraycopy(abyte4, 0, abyte5, this.spr_u2026_.length, abyte4.length);
      sproze.spr_u201C__u222C_/* $VF was: spr“∬ */(abyte5);
      sprkpk sprkpk = new sprkpk(this.spr_u2018_, spr_u203C_);
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(true, sprkpk);
      int i1 = 0;

      for (int k1 = i1; k1 != abyte5.length; k1 = i1) {
         this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte5, i1, abyte5, i1);
         i1 += k;
      }

      return abyte5;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprbye.spr_u2156__u201C_/* $VF was: spr⅖“ */("LJ[jlj");
   }

   private boolean spr_u222C__uFE3C_(byte[] arg0, byte[] arg1) {
      byte[] recoveredValue0 = this.spr_uFE3C__uFE3C_((byte[])(arg0));
      boolean recoveredValue1 = com.spire.presentation.packages.sproze.spr_u233C__u2021_((byte[])(recoveredValue0), (byte[])(arg1));
      return recoveredValue1;
   }

   private byte[] spr_uFE3C__uFE3C_(byte[] arg0) {
      byte[] recoveredValue0 = new byte[8];
      byte[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprgf recoveredValue2 = this.spr_u2020_;
      int recoveredValue3 = arg0.length;
      ((com.spire.presentation.packages.sprgf)(recoveredValue2)).spr_u2449_((byte[])(arg0), (int)(0), (int)(recoveredValue3));
      com.spire.presentation.packages.sprgf recoveredValue4 = this.spr_u2020_;
      byte[] recoveredValue5 = this.spr_u201C_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprgf)(recoveredValue4)).spr_u257E_((byte[])(recoveredValue5), (int)(0));
      byte[] recoveredValue7 = this.spr_u201C_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue7), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(8));
      return (byte[])(recoveredValue1);
   }
}
