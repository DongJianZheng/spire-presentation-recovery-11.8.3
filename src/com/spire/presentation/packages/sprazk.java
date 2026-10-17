package com.spire.presentation.packages;


import com.spire.presentation.packages.spracda;
import com.spire.presentation.packages.sprbj;
import com.spire.presentation.packages.sprddl;
import com.spire.presentation.packages.sprfdl;
import com.spire.presentation.packages.sprkrl;
import com.spire.presentation.packages.sprlrk;
import com.spire.presentation.packages.sprtpk;
import com.spire.presentation.packages.sprvv;
import com.spire.presentation.packages.sprwjl;
import com.spire.presentation.packages.sprxq;
import com.spire.presentation.packages.sprybl;
public class sprazk implements sprvv {
   private boolean spr_u2018_;
   private int spr_u2020_;
   private byte[] spr_u2026_;
   private static final int spr_u203C_ = 256;
   private byte[] spr_u201D_ = null;
   private int spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2501__u2022_/* $VF was: spr━• */(this.spr_u2026_);
   }

   @Override
   public byte spr_u2536_/* $VF was: spr┶ */(byte i) {
      this.spr_u2020_ = this.spr_u2020_ + 1 & 0xFF;
      this.spr_u2031_ = this.spr_u201D_[this.spr_u2020_] + this.spr_u2031_ & 0xFF;
      byte b0 = this.spr_u201D_[this.spr_u2020_];
      this.spr_u201D_[this.spr_u2020_] = this.spr_u201D_[this.spr_u2031_];
      this.spr_u201D_[this.spr_u2031_] = b0;
      return (byte)(i ^ this.spr_u201D_[this.spr_u201D_[this.spr_u2020_] + this.spr_u201D_[this.spr_u2031_] & 0xFF]);
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (i + j > abyte.length) {
         throw new sprddl(sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */(")<0'4r\"'&4% `&/=`!(=2&"));
      }

      if (k + j > abyte1.length) {
         throw new sprwjl(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u001c:\u0019;\u001dn\u000b;\u000f(\f<I:\u0006!I=\u0001!\u001b:"));
      }

      int l;
      for (int i1 = l = 0; i1 < j; i1 = l) {
         this.spr_u2020_ = this.spr_u2020_ + 1 & 0xFF;
         this.spr_u2031_ = this.spr_u201D_[this.spr_u2020_] + this.spr_u2031_ & 0xFF;
         byte b0 = this.spr_u201D_[this.spr_u2020_];
         this.spr_u201D_[this.spr_u2020_] = this.spr_u201D_[this.spr_u2031_];
         this.spr_u201D_[this.spr_u2031_] = b0;
         int j1 = l + k;
         byte b1 = (byte)(abyte[l + i] ^ this.spr_u201D_[this.spr_u201D_[this.spr_u2020_] + this.spr_u201D_[this.spr_u2031_] & 0xFF]);
         l++;
         abyte1[j1] = b1;
      }

      return j;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0003f");
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      if (sprbj instanceof sprtpk) {
         this.spr_u2026_ = ((sprtpk)sprbj).spr_u2447_/* $VF was: spr⑇ */();
         this.spr_u2018_ = (boolean)i;
         this.spr_u2501__u2022_/* $VF was: spr━• */(this.spr_u2026_);
         sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), 20, sprbj, sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)));
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u00078\b\"\u0000*I>\b<\b#\f:\f<I>\b=\u001a+\rn\u001d!I\u001c*zI'\u0007'\u001dnDn"))
               .append(sprbj.getClass().getName())
               .toString()
         );
      }
   }

   public sprazk() {
      this.spr_u2020_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u2026_ = null;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(new sprfdl(this.spr_u2589_/* $VF was: spr▉ */(), 20));
   }


       private void spr_u2501__u2022_(byte[] arg0) {
      ((com.spire.presentation.packages.sprazk)(this)).spr_u2026_ = arg0;
      ((com.spire.presentation.packages.sprazk)(this)).spr_u2020_ = 0;
      ((com.spire.presentation.packages.sprazk)(this)).spr_u2031_ = 0;
      byte[] recoveredValue0 = ((com.spire.presentation.packages.sprazk)(this)).spr_u201D_;
      if (recoveredValue0 != null) {
         int recoveredValue1 = 0;
         int recoveredValue2 = (int)(recoveredValue1);
         int recoveredValue3 = (int)(0);
         looprecoveredValue4: while (true) {
            if (recoveredValue3 >= 256) {
               int recoveredValue5 = 0;
               int recoveredValue6 = 0;
               int recoveredValue7 = 0;
               int recoveredValue8 = (int)(recoveredValue5);
               int recoveredValue9 = (int)(recoveredValue6);
               int recoveredValue10 = (int)(recoveredValue7);
               int recoveredValue11 = (int)(0);
               looprecoveredValue12: while (true) {
                  if (recoveredValue11 >= 256) {
                     return;
                  } else {
                     byte recoveredValue13 = arg0[recoveredValue8];
                     int recoveredValue14 = (recoveredValue13 & 255);
                     byte[] recoveredValue15 = ((com.spire.presentation.packages.sprazk)(this)).spr_u201D_;
                     byte recoveredValue16 = recoveredValue15[recoveredValue10];
                     int recoveredValue17 = (recoveredValue14 + recoveredValue16);
                     int recoveredValue18 = (recoveredValue17 + recoveredValue9);
                     int recoveredValue19 = (recoveredValue18 & 255);
                     int recoveredValue20 = recoveredValue19;
                     byte[] recoveredValue21 = ((com.spire.presentation.packages.sprazk)(this)).spr_u201D_;
                     byte recoveredValue22 = recoveredValue21[recoveredValue10];
                     byte recoveredValue23 = recoveredValue22;
                     byte[] recoveredValue24 = ((com.spire.presentation.packages.sprazk)(this)).spr_u201D_;
                     byte[] recoveredValue25 = ((com.spire.presentation.packages.sprazk)(this)).spr_u201D_;
                     byte recoveredValue26 = recoveredValue25[recoveredValue20];
                     recoveredValue24[recoveredValue10] = recoveredValue26;
                     byte[] recoveredValue27 = ((com.spire.presentation.packages.sprazk)(this)).spr_u201D_;
                     recoveredValue27[recoveredValue20] = recoveredValue23;
                     int recoveredValue28 = (recoveredValue8 + 1);
                     int recoveredValue29 = recoveredValue10 + (1);
                     int recoveredValue30 = arg0.length;
                     int recoveredValue31 = (recoveredValue28 % recoveredValue30);
                     int recoveredValue32 = recoveredValue31;
                     int recoveredValue33 = (int)(recoveredValue32);
                     int recoveredValue34 = (int)(recoveredValue20);
                     int recoveredValue35 = (int)(recoveredValue29);
                     int recoveredValue36 = (int)(recoveredValue29);
                     recoveredValue8 = recoveredValue33;
                     recoveredValue9 = recoveredValue34;
                     recoveredValue10 = recoveredValue35;
                     recoveredValue11 = recoveredValue36;
                     continue looprecoveredValue12;
                  }
               }
            } else {
               byte[] recoveredValue37 = ((com.spire.presentation.packages.sprazk)(this)).spr_u201D_;
               byte recoveredValue38 = (byte)(recoveredValue2);
               int recoveredValue39 = recoveredValue2 + (1);
               recoveredValue37[recoveredValue2] = recoveredValue38;
               int recoveredValue40 = (int)(recoveredValue39);
               int recoveredValue41 = (int)(recoveredValue39);
               recoveredValue2 = recoveredValue40;
               recoveredValue3 = recoveredValue41;
               continue looprecoveredValue4;
            }
         }
      } else {
         byte[] recoveredValue42 = new byte[256];
         ((com.spire.presentation.packages.sprazk)(this)).spr_u201D_ = recoveredValue42;
         int recoveredValue43 = 0;
         int recoveredValue44 = (int)(recoveredValue43);
         int recoveredValue45 = (int)(0);
         looprecoveredValue46: while (true) {
            if (recoveredValue45 >= 256) {
               int recoveredValue47 = 0;
               int recoveredValue48 = 0;
               int recoveredValue49 = 0;
               int recoveredValue50 = (int)(recoveredValue47);
               int recoveredValue51 = (int)(recoveredValue48);
               int recoveredValue52 = (int)(recoveredValue49);
               int recoveredValue53 = (int)(0);
               looprecoveredValue54: while (true) {
                  if (recoveredValue53 >= 256) {
                     return;
                  } else {
                     byte recoveredValue55 = arg0[recoveredValue50];
                     int recoveredValue56 = (recoveredValue55 & 255);
                     byte[] recoveredValue57 = ((com.spire.presentation.packages.sprazk)(this)).spr_u201D_;
                     byte recoveredValue58 = recoveredValue57[recoveredValue52];
                     int recoveredValue59 = (recoveredValue56 + recoveredValue58);
                     int recoveredValue60 = (recoveredValue59 + recoveredValue51);
                     int recoveredValue61 = (recoveredValue60 & 255);
                     int recoveredValue62 = recoveredValue61;
                     byte[] recoveredValue63 = ((com.spire.presentation.packages.sprazk)(this)).spr_u201D_;
                     byte recoveredValue64 = recoveredValue63[recoveredValue52];
                     byte recoveredValue65 = recoveredValue64;
                     byte[] recoveredValue66 = ((com.spire.presentation.packages.sprazk)(this)).spr_u201D_;
                     byte[] recoveredValue67 = ((com.spire.presentation.packages.sprazk)(this)).spr_u201D_;
                     byte recoveredValue68 = recoveredValue67[recoveredValue62];
                     recoveredValue66[recoveredValue52] = recoveredValue68;
                     byte[] recoveredValue69 = ((com.spire.presentation.packages.sprazk)(this)).spr_u201D_;
                     recoveredValue69[recoveredValue62] = recoveredValue65;
                     int recoveredValue70 = (recoveredValue50 + 1);
                     int recoveredValue71 = recoveredValue52 + (1);
                     int recoveredValue72 = arg0.length;
                     int recoveredValue73 = (recoveredValue70 % recoveredValue72);
                     int recoveredValue74 = recoveredValue73;
                     int recoveredValue75 = (int)(recoveredValue74);
                     int recoveredValue76 = (int)(recoveredValue62);
                     int recoveredValue77 = (int)(recoveredValue71);
                     int recoveredValue78 = (int)(recoveredValue71);
                     recoveredValue50 = recoveredValue75;
                     recoveredValue51 = recoveredValue76;
                     recoveredValue52 = recoveredValue77;
                     recoveredValue53 = recoveredValue78;
                     continue looprecoveredValue54;
                  }
               }
            } else {
               byte[] recoveredValue79 = ((com.spire.presentation.packages.sprazk)(this)).spr_u201D_;
               byte recoveredValue80 = (byte)(recoveredValue44);
               int recoveredValue81 = recoveredValue44 + (1);
               recoveredValue79[recoveredValue44] = recoveredValue80;
               int recoveredValue82 = (int)(recoveredValue81);
               int recoveredValue83 = (int)(recoveredValue81);
               recoveredValue44 = recoveredValue82;
               recoveredValue45 = recoveredValue83;
               continue looprecoveredValue46;
            }
         }
      }
   }
}
