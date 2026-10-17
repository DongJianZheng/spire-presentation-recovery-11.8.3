package com.spire.presentation.packages;

public class sprcrq extends sprqpq {
   private sprysq[] spr_u203C_;
   private int[] spr_u201D_;
   private int[] spr_u2031_;

   @Override
   public int spr_u232D__u252D_/* $VF was: spr⌭┭ */(char i) {
      byte[] a;
      byte[] abyte1 = a = sprtzja.spr_u3180__u2446__uFEFF__u2014_/* $VF was: sprㆀ⑆﻿— */((short)i);
      int ax = a[1];
      int axx = this.spr_u201D_[ax & 0xFF] / 8;
      int axxx = abyte1[0];
      sprysq axxxx;
      if (((axxxx = this.spr_u203C_[axx]).spr_u201D_ & 65535) <= (axxx & 255) && (axxx & 255) < (axxxx.spr_u201D_ & 65535) + (axxxx.spr_u2026_ & 65535)) {
         int axxxxx;
         if ((axxxxx = this.spr_u2031_[(axxxx.spr_u201D_ & 65535) + (axxx & 255)] & 65535) != 0) {
            int l;
            axxxxx = (l = axxxxx + axxxx.spr_u203C_) % 65536;
         }

         return axxxxx;
      } else {
         return 0;
      }
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   @Override
   public void spr_u2547__u252E_(com.spire.presentation.packages.sprinq arg0) {
      tryExitrecoveredValue0: {
try {
         int recoveredValue1 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
         int recoveredValue2 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
         
         break tryExitrecoveredValue0;
      } catch (java.lang.Exception recoveredValue4) {
         ((java.lang.Exception)(recoveredValue4)).printStackTrace();
         
         break tryExitrecoveredValue0;
      }
      }
      com.spire.presentation.packages.spralq recoveredValue7 = new com.spire.presentation.packages.spralq();
      com.spire.presentation.packages.spralq recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = (int)(0);
      looprecoveredValue12: while (true) {
         if (recoveredValue11 >= 256) {
            int recoveredValue13 = ((com.spire.presentation.packages.spralq)(recoveredValue8)).size();
            com.spire.presentation.packages.sprysq[] recoveredValue14 = new com.spire.presentation.packages.sprysq[recoveredValue13];
            ((com.spire.presentation.packages.sprcrq)(this)).spr_u203C_ = recoveredValue14;
            long recoveredValue15 = 0L;
            long recoveredValue16 = (long)(recoveredValue15);
            long recoveredValue25;
            tryExitrecoveredValue17: {
      try {
               long recoveredValue18 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2554__u250C_();
               long recoveredValue19 = (recoveredValue18 - 1L);
               long recoveredValue20 = recoveredValue19;
               recoveredValue16 = (long)(recoveredValue20);
               recoveredValue25 = (long)(recoveredValue20);
               break tryExitrecoveredValue17;
            } catch (java.lang.Exception recoveredValue22) {
               long recoveredValue23 = recoveredValue16;
               ((java.lang.Exception)(recoveredValue22)).printStackTrace();
               recoveredValue25 = (long)(recoveredValue23);
               break tryExitrecoveredValue17;
            }
            }
            long recoveredValue26 = 0L;
            int recoveredValue27 = 0;
            long recoveredValue28 = (long)(recoveredValue25);
            long recoveredValue29 = (long)(recoveredValue26);
            int recoveredValue30 = (int)(recoveredValue27);
            int recoveredValue31 = (int)(0);
            looprecoveredValue32: while (true) {
               com.spire.presentation.packages.sprysq[] recoveredValue33 = ((com.spire.presentation.packages.sprcrq)(this)).spr_u203C_;
               int recoveredValue34 = recoveredValue33.length;
               if (recoveredValue31 >= recoveredValue34) {
                  long recoveredValue35 = (recoveredValue29 - recoveredValue28);
                  long recoveredValue36 = (recoveredValue35 + 1L);
                  int recoveredValue37 = (int)(recoveredValue36);
                  int[] recoveredValue38 = new int[recoveredValue37];
                  ((com.spire.presentation.packages.sprcrq)(this)).spr_u2031_ = recoveredValue38;
                  tryExitrecoveredValue39: {
            try {
                     ((com.spire.presentation.packages.sprinq)(arg0)).spr_u233C__u252D_((long)(recoveredValue28));
                     
                     break tryExitrecoveredValue39;
                  } catch (java.lang.Exception recoveredValue41) {
                     ((java.lang.Exception)(recoveredValue41)).printStackTrace();
                     
                     break tryExitrecoveredValue39;
                  }
                  }
                  long recoveredValue43 = 0L;
                  long recoveredValue44 = (long)(recoveredValue43);
                  long recoveredValue45 = (long)(0L);
                  looprecoveredValue46: while (true) {
                     int[] recoveredValue47 = ((com.spire.presentation.packages.sprcrq)(this)).spr_u2031_;
                     int recoveredValue48 = recoveredValue47.length;
                     long recoveredValue49 = (long)(recoveredValue48);
                     int recoveredValue50 = (recoveredValue45 > recoveredValue49 ? 1 : recoveredValue45 == recoveredValue49 ? 0 : -1);
                     if (recoveredValue50 >= 0) {
                        super.spr_u2547__u252E_((com.spire.presentation.packages.sprinq)(arg0));
                        return;
                     } else {
                        tryExitrecoveredValue51: {
                  try {
                           int[] recoveredValue52 = ((com.spire.presentation.packages.sprcrq)(this)).spr_u2031_;
                           int recoveredValue53 = (int)(recoveredValue44);
                           int recoveredValue54 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
                           recoveredValue52[recoveredValue53] = recoveredValue54;
                           
                           break tryExitrecoveredValue51;
                        } catch (java.lang.Exception recoveredValue56) {
                           ((java.lang.Exception)(recoveredValue56)).printStackTrace();
                           
                           break tryExitrecoveredValue51;
                        }
                        }
                        long recoveredValue58 = (recoveredValue44 + 1L);
                        long recoveredValue59 = recoveredValue58;
                        long recoveredValue60 = (long)(recoveredValue59);
                        long recoveredValue61 = (long)(recoveredValue58);
                        recoveredValue44 = recoveredValue60;
                        recoveredValue45 = recoveredValue61;
                        continue looprecoveredValue46;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprysq[] recoveredValue62 = ((com.spire.presentation.packages.sprcrq)(this)).spr_u203C_;
                  com.spire.presentation.packages.sprysq recoveredValue64 = new com.spire.presentation.packages.sprysq((com.spire.presentation.packages.sprcrq)(this));
                  ((java.lang.Object[])(recoveredValue62))[recoveredValue30] = recoveredValue64;
                  tryExitrecoveredValue65: {
            try {
                     com.spire.presentation.packages.sprysq[] recoveredValue66 = ((com.spire.presentation.packages.sprcrq)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprysq recoveredValue67 = recoveredValue66[recoveredValue30];
                     int recoveredValue68 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
                     ((com.spire.presentation.packages.sprysq)(recoveredValue67)).spr_u201D_ = recoveredValue68;
                     
                     break tryExitrecoveredValue65;
                  } catch (java.lang.Exception recoveredValue70) {
                     ((java.lang.Exception)(recoveredValue70)).printStackTrace();
                     
                     break tryExitrecoveredValue65;
                  }
                  }
                  tryExitrecoveredValue72: {
            try {
                     com.spire.presentation.packages.sprysq[] recoveredValue73 = ((com.spire.presentation.packages.sprcrq)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprysq recoveredValue74 = recoveredValue73[recoveredValue30];
                     int recoveredValue75 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
                     ((com.spire.presentation.packages.sprysq)(recoveredValue74)).spr_u2026_ = recoveredValue75;
                     
                     break tryExitrecoveredValue72;
                  } catch (java.lang.Exception recoveredValue77) {
                     ((java.lang.Exception)(recoveredValue77)).printStackTrace();
                     
                     break tryExitrecoveredValue72;
                  }
                  }
                  tryExitrecoveredValue79: {
            try {
                     com.spire.presentation.packages.sprysq[] recoveredValue80 = ((com.spire.presentation.packages.sprcrq)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprysq recoveredValue81 = recoveredValue80[recoveredValue30];
                     short recoveredValue82 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u2592__u2503_();
                     ((com.spire.presentation.packages.sprysq)(recoveredValue81)).spr_u203C_ = recoveredValue82;
                     
                     break tryExitrecoveredValue79;
                  } catch (java.lang.Exception recoveredValue84) {
                     ((java.lang.Exception)(recoveredValue84)).printStackTrace();
                     
                     break tryExitrecoveredValue79;
                  }
                  }
                  tryExitrecoveredValue86: {
            try {
                     com.spire.presentation.packages.sprysq[] recoveredValue87 = ((com.spire.presentation.packages.sprcrq)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprysq recoveredValue88 = recoveredValue87[recoveredValue30];
                     int recoveredValue89 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
                     ((com.spire.presentation.packages.sprysq)(recoveredValue88)).spr_u2031_ = recoveredValue89;
                     
                     break tryExitrecoveredValue86;
                  } catch (java.lang.Exception recoveredValue91) {
                     ((java.lang.Exception)(recoveredValue91)).printStackTrace();
                     
                     break tryExitrecoveredValue86;
                  }
                  }
                  long recoveredValue93 = 0L;
                  long recoveredValue94 = (long)(recoveredValue93);
                  long recoveredValue108;
                  tryExitrecoveredValue95: {
            try {
                     long recoveredValue96 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u25A6_();
                     com.spire.presentation.packages.sprysq[] recoveredValue97 = ((com.spire.presentation.packages.sprcrq)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprysq recoveredValue98 = recoveredValue97[recoveredValue30];
                     int recoveredValue99 = ((com.spire.presentation.packages.sprysq)(recoveredValue98)).spr_u2031_;
                     int recoveredValue100 = (recoveredValue99 & 65535);
                     long recoveredValue101 = (long)(recoveredValue100);
                     long recoveredValue102 = (recoveredValue96 + recoveredValue101);
                     long recoveredValue103 = recoveredValue102;
                     recoveredValue94 = (long)(recoveredValue103);
                     recoveredValue108 = (long)(recoveredValue103);
                     break tryExitrecoveredValue95;
                  } catch (java.lang.Exception recoveredValue105) {
                     long recoveredValue106 = recoveredValue94;
                     ((java.lang.Exception)(recoveredValue105)).printStackTrace();
                     recoveredValue108 = (long)(recoveredValue106);
                     break tryExitrecoveredValue95;
                  }
                  }
                  long recoveredValue109 = 0L;
                  long recoveredValue110 = (long)(recoveredValue109);
                  long recoveredValue130;
                  tryExitrecoveredValue111: {
            try {
                     long recoveredValue112 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u25A6_();
                     com.spire.presentation.packages.sprysq[] recoveredValue113 = ((com.spire.presentation.packages.sprcrq)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprysq recoveredValue114 = recoveredValue113[recoveredValue30];
                     int recoveredValue115 = ((com.spire.presentation.packages.sprysq)(recoveredValue114)).spr_u2031_;
                     int recoveredValue116 = (recoveredValue115 & 65535);
                     long recoveredValue117 = (long)(recoveredValue116);
                     long recoveredValue118 = (recoveredValue112 + recoveredValue117);
                     com.spire.presentation.packages.sprysq[] recoveredValue119 = ((com.spire.presentation.packages.sprcrq)(this)).spr_u203C_;
                     com.spire.presentation.packages.sprysq recoveredValue120 = recoveredValue119[recoveredValue30];
                     int recoveredValue121 = ((com.spire.presentation.packages.sprysq)(recoveredValue120)).spr_u2026_;
                     int recoveredValue122 = (recoveredValue121 & 65535);
                     long recoveredValue123 = (long)(recoveredValue122);
                     long recoveredValue124 = (recoveredValue118 + recoveredValue123);
                     long recoveredValue125 = recoveredValue124;
                     recoveredValue110 = (long)(recoveredValue125);
                     recoveredValue130 = (long)(recoveredValue125);
                     break tryExitrecoveredValue111;
                  } catch (java.lang.Exception recoveredValue127) {
                     long recoveredValue128 = recoveredValue110;
                     ((java.lang.Exception)(recoveredValue127)).printStackTrace();
                     recoveredValue130 = (long)(recoveredValue128);
                     break tryExitrecoveredValue111;
                  }
                  }
                  int recoveredValue131 = (recoveredValue108 > recoveredValue28 ? 1 : recoveredValue108 == recoveredValue28 ? 0 : -1);
                  long recoveredValue136;
                  joinrecoveredValue132: {
            if (recoveredValue131 >= 0) {
                     recoveredValue136 = (long)(recoveredValue28);
                     break joinrecoveredValue132;
                  } else {
                     long recoveredValue134 = recoveredValue108;
                     recoveredValue136 = (long)(recoveredValue134);
                     break joinrecoveredValue132;
                  }
                  }
                  int recoveredValue137 = (recoveredValue130 > recoveredValue29 ? 1 : recoveredValue130 == recoveredValue29 ? 0 : -1);
                  long recoveredValue142;
                  joinrecoveredValue138: {
            if (recoveredValue137 <= 0) {
                     recoveredValue142 = (long)(recoveredValue29);
                     break joinrecoveredValue138;
                  } else {
                     long recoveredValue140 = recoveredValue130;
                     recoveredValue142 = (long)(recoveredValue140);
                     break joinrecoveredValue138;
                  }
                  }
                  int recoveredValue143 = recoveredValue30 + (1);
                  long recoveredValue144 = (long)(recoveredValue136);
                  long recoveredValue145 = (long)(recoveredValue142);
                  int recoveredValue146 = (int)(recoveredValue143);
                  int recoveredValue147 = (int)(recoveredValue143);
                  recoveredValue28 = recoveredValue144;
                  recoveredValue29 = recoveredValue145;
                  recoveredValue30 = recoveredValue146;
                  recoveredValue31 = recoveredValue147;
                  continue looprecoveredValue32;
               }
            }
         } else {
            tryExitrecoveredValue148: {
      try {
               int[] recoveredValue149 = ((com.spire.presentation.packages.sprcrq)(this)).spr_u201D_;
               int recoveredValue150 = ((com.spire.presentation.packages.sprinq)(arg0)).spr_u201C__u2514_();
               int recoveredValue151 = (recoveredValue150 & 65535);
               recoveredValue149[recoveredValue10] = recoveredValue151;
               
               break tryExitrecoveredValue148;
            } catch (java.lang.Exception recoveredValue153) {
               ((java.lang.Exception)(recoveredValue153)).printStackTrace();
               
               break tryExitrecoveredValue148;
            }
            }
            int[] recoveredValue155 = ((com.spire.presentation.packages.sprcrq)(this)).spr_u201D_;
            int recoveredValue156 = recoveredValue155[recoveredValue10];
            int recoveredValue157 = recoveredValue10 + (1);
            java.lang.Integer recoveredValue158 = java.lang.Integer.valueOf((int)(recoveredValue156));
            java.lang.Object recoveredValue159 = ((com.spire.presentation.packages.spralq)(recoveredValue8)).put((java.lang.Object)(recoveredValue158), (java.lang.Object)(null));
            int recoveredValue160 = (int)(recoveredValue157);
            int recoveredValue161 = (int)(recoveredValue157);
            recoveredValue10 = recoveredValue160;
            recoveredValue11 = recoveredValue161;
            continue looprecoveredValue12;
         }
      }
   }

   public sprcrq(int i, int j) {
      super(i, j);
      int[] aint = new int[256];
      boolean flag = true;
      this.spr_u201D_ = aint;
   }
}
