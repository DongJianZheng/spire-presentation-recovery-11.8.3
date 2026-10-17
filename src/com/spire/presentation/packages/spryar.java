package com.spire.presentation.packages;


import com.spire.presentation.packages.sprgmja;
import com.spire.presentation.packages.sprkfr;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprvdr;
import com.spire.presentation.packages.sprvkja;
import java.awt.image.BufferedImage;

public class spryar {
   private int spr_u2020_;
   private int spr_u2026_;
   private sprkfr spr_u203C_;
   private int[] spr_u201D_;
   private int[][] spr_u2031_;

   public void spr_u2529__u253A_/* $VF was: spr┩┺ */(int i) {
      if (i < 1) {
      }

      this.spr_u2026_ = i;
      this.spr_u215A__u2026_/* $VF was: spr⅚… */();
   }

   public int spr_u2242__u232E_/* $VF was: spr≂⌮ */() {
      return this.spr_u2026_;
   }

   public sprvkja spr_u253D__u253A_/* $VF was: spr┽┺ */(sprgmja sprgmja, sprmqja sprmqja) {
      sprvdr sprvdr = new sprvdr(new sprvkja(sprgmja));

      try {
         sprvdr sprvdrx = new sprvdr(new sprvkja(sprgmja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgmja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));

         try {
            int a;
            int[] aint3 = new int[a = sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */() * sprvdr.spr_u2541__u251B_/* $VF was: spr╁┛ */()];
            int j7 = 1;
            int[] aint = aint3;
            aint3 = new int[a];
            j7 = 1;
            int[] aint1 = aint3;
            int k2 = 0;

            int j;
            for (int j3 = j = 0; j3 < a - 1; j3 = j) {
               int i7 = j;
               k2 += 3;
               j7 = sprvdr.spr_u222F__u253A_/* $VF was: spr∯┺ */()[k2] & 255;
               k2++;
               j++;
               aint[i7] = j7;
            }

            int l = 0;
            int i1 = 0;
            int j1;
            if (this.spr_u203C_ != sprkfr.spr_u2031_) {
               for (int k3 = j1 = 0; k3 < a; k3 = ++j1) {
                  j = 0;
                  int k = j1 - this.spr_u2026_;

                  int ax;
                  for (int l3 = ax = 0; l3 < this.spr_u201D_.length; l3 = ++ax) {
                     int i4;
                     if (k < l) {
                        k2 = l;
                        i4 = j;
                     } else if (k > l + sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */() - 1) {
                        k2 = l + sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */() - 1;
                        i4 = j;
                     } else {
                        k2 = k;
                        i4 = j;
                     }

                     int[] aint2 = this.spr_u2031_[ax];
                     j7 = aint[k2];
                     k++;
                     j = i4 + aint2[j7];
                  }

                  aint1[j1] = j / this.spr_u2020_;
                  if (this.spr_u203C_ == sprkfr.spr_u203C_) {
                     byte[] abyte7 = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                     int k7 = i1;
                     byte b7 = (byte)sprmqja.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();
                     i1++;
                     abyte7[k7] = b7;
                     byte[] abyte4 = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                     int j6 = i1;
                     byte b4 = (byte)sprmqja.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */();
                     i1++;
                     abyte4[j6] = b4;
                     byte[] abyte2 = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                     j7 = i1;
                     byte b2 = (byte)sprmqja.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */();
                     i1++;
                     abyte2[j7] = b2;
                     byte[] abyte = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                     int l5 = i1;
                     byte b0 = (byte)(j / this.spr_u2020_);
                     i1++;
                     abyte[l5] = b0;
                  }

                  if (j1 > 0 && j1 % sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */() == 0) {
                     l += sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */();
                  }
               }
            }

            if (this.spr_u203C_ == sprkfr.spr_u203C_) {
               return sprvdrx.spr_u3020__u00AC_/* $VF was: spr〠¬ */();
            }

            i1 = 0;

            int i3;
            for (int j4 = i3 = 0; j4 < sprvdr.spr_u2541__u251B_/* $VF was: spr╁┛ */(); j4 = ++i3) {
               int ax;
               l = (ax = i3 - this.spr_u2026_) * sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */();

               int axx;
               for (int k4 = axx = 0; k4 < sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */(); k4 = ++axx) {
                  j = 0;
                  int l2 = l + axx;
                  j1 = ax;

                  int axxx;
                  for (int l4 = axxx = 0; l4 < this.spr_u201D_.length; l4 = ++axxx) {
                     int j5;
                     if (this.spr_u203C_ == sprkfr.spr_u2031_) {
                        int i5;
                        if (j1 < 0) {
                           k2 = axx;
                           i5 = j;
                        } else if (j1 > sprvdr.spr_u2541__u251B_/* $VF was: spr╁┛ */() - 1) {
                           k2 = a - (sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */() - axx);
                           i5 = j;
                        } else {
                           k2 = l2;
                           i5 = j;
                        }

                        j = i5 + this.spr_u2031_[axxx][aint[k2]];
                        j5 = l2;
                     } else {
                        int k5;
                        if (j1 < 0) {
                           k2 = axx;
                           k5 = j;
                        } else if (j1 > sprvdr.spr_u2541__u251B_/* $VF was: spr╁┛ */() - 1) {
                           k2 = a - (sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */() - axx);
                           k5 = j;
                        } else {
                           k2 = l2;
                           k5 = j;
                        }

                        j = k5 + this.spr_u2031_[axxx][aint1[k2]];
                        j5 = l2;
                     }

                     j1++;
                     l2 = j5 + sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */();
                  }

                  byte[] abyte6 = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                  int l6 = i1;
                  byte b6 = (byte)sprmqja.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */();
                  i1++;
                  abyte6[l6] = b6;
                  byte[] abyte5 = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                  int k6 = i1;
                  byte b5 = (byte)sprmqja.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */();
                  i1++;
                  abyte5[k6] = b5;
                  byte[] abyte3 = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                  j7 = i1;
                  byte b3 = (byte)sprmqja.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */();
                  i1++;
                  abyte3[j7] = b3;
                  byte[] abyte1 = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                  int i6 = i1;
                  byte b1 = (byte)(j / this.spr_u2020_);
                  i1++;
                  abyte1[i6] = b1;
               }
            }

            return sprvdrx.spr_u3020__u00AC_/* $VF was: spr〠¬ */();
         } finally {
            if (sprvdrx != null) {
               sprvdrx.spr_u215D__u2122_/* $VF was: spr⅝™ */();
            }
         }
      } finally {
         if (sprvdr != null) {
            sprvdr.spr_u215D__u2122_/* $VF was: spr⅝™ */();
         }
      }
   }

   public spryar(int i, sprkfr sprkfr) {
      this.spr_u2026_ = i;
      this.spr_u203C_ = sprkfr;
      this.spr_u215A__u2026_/* $VF was: spr⅚… */();
   }

   public sprkfr spr_u252B__u2539_/* $VF was: spr┫┹ */() {
      return this.spr_u203C_;
   }

   public void spr_u253F__u253A_/* $VF was: spr┿┺ */(sprkfr sprkfr) {
      this.spr_u203C_ = sprkfr;
   }

   public spryar() {
      this(1, sprkfr.spr_u2020_);
   }

   public spryar(int i) {
      this(i, sprkfr.spr_u2020_);
   }

   public java.awt.image.BufferedImage spr_uFE3B__u253A_(java.awt.image.BufferedImage arg0, int arg1, int arg2) {
      com.spire.presentation.packages.sprvdr recoveredValue2 = new com.spire.presentation.packages.sprvdr((com.spire.presentation.packages.sprvkja)((com.spire.presentation.packages.sprvkja.spr_u257C__u233E__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0)))));
      com.spire.presentation.packages.sprvdr recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprvdr recoveredValue350;
      int recoveredValue351;
      int[] recoveredValue352;
      int[] recoveredValue353;
      int[] recoveredValue354;
      int[] recoveredValue355;
      int[] recoveredValue356;
      int[] recoveredValue357;
      int[] recoveredValue358;
      int[] recoveredValue359;
      int recoveredValue360;
      int recoveredValue361;
      int recoveredValue362;
      int recoveredValue363;
      int[] recoveredValue364;
      int recoveredValue365;
      int recoveredValue366;
      int recoveredValue367;
      int recoveredValue368;
      java.awt.image.BufferedImage recoveredValue369;
      tryExitrecoveredValue4: {
try {
         com.spire.presentation.packages.sprvdr recoveredValue10 = new com.spire.presentation.packages.sprvdr((com.spire.presentation.packages.sprvkja)((new com.spire.presentation.packages.sprvkja((int)((((java.awt.image.BufferedImage)(arg0)).getWidth())), (int)((((java.awt.image.BufferedImage)(arg0)).getHeight()))))));
         com.spire.presentation.packages.sprvdr recoveredValue11 = recoveredValue10;
         int recoveredValue328;
         int[] recoveredValue329;
         int[] recoveredValue330;
         int[] recoveredValue331;
         int[] recoveredValue332;
         int[] recoveredValue333;
         int[] recoveredValue334;
         int[] recoveredValue335;
         int[] recoveredValue336;
         int recoveredValue337;
         int recoveredValue338;
         int recoveredValue339;
         int recoveredValue340;
         int[] recoveredValue341;
         int recoveredValue342;
         int recoveredValue343;
         int recoveredValue344;
         int recoveredValue345;
         java.awt.image.BufferedImage recoveredValue346;
         tryExitrecoveredValue12: {
   try {
            int recoveredValue13 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u257E__u251B_();
            int recoveredValue14 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u2541__u251B_();
            int recoveredValue15 = (recoveredValue13 * recoveredValue14);
            int recoveredValue16 = recoveredValue15;
            int[] recoveredValue17 = new int[recoveredValue15];
            int[] recoveredValue18 = recoveredValue17;
            int[] recoveredValue19 = new int[recoveredValue16];
            int[] recoveredValue20 = recoveredValue19;
            int[] recoveredValue21 = new int[recoveredValue16];
            int[] recoveredValue22 = recoveredValue21;
            int[] recoveredValue23 = new int[recoveredValue16];
            int[] recoveredValue24 = recoveredValue23;
            int[] recoveredValue25 = new int[recoveredValue16];
            int[] recoveredValue26 = recoveredValue25;
            int[] recoveredValue27 = new int[recoveredValue16];
            int[] recoveredValue28 = recoveredValue27;
            int[] recoveredValue29 = new int[recoveredValue16];
            int[] recoveredValue30 = recoveredValue29;
            int[] recoveredValue31 = new int[recoveredValue16];
            int[] recoveredValue32 = recoveredValue31;
            byte[] recoveredValue33 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u222F__u253A_();
            int recoveredValue34 = recoveredValue33.length;
            int recoveredValue35 = (recoveredValue34 - 1);
            int recoveredValue36 = recoveredValue35;
            int recoveredValue37 = 0;
            int recoveredValue38 = 0;
            int recoveredValue39 = 0;
            int[] recoveredValue40 = new int[4];
            int[] recoveredValue41 = recoveredValue40;
            int recoveredValue42 = 0;
            int recoveredValue43 = (int)(recoveredValue37);
            int recoveredValue44 = (int)(recoveredValue38);
            int recoveredValue45 = (int)(recoveredValue42);
            int recoveredValue46 = (int)(0);
            looprecoveredValue47: while (true) {
               int recoveredValue83;
               int recoveredValue84;
               joinrecoveredValue48: {
         if (recoveredValue46 >= recoveredValue16) {
                  recoveredValue83 = (int)(recoveredValue43);
         recoveredValue84 = (int)(recoveredValue44);
                  break joinrecoveredValue48;
               } else {
                  byte[] recoveredValue50 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u222F__u253A_();
                  byte recoveredValue51 = recoveredValue50[recoveredValue43];
                  int recoveredValue52 = (recoveredValue51 & 255);
                  int recoveredValue53 = recoveredValue43 + (1);
                  recoveredValue41[0] = recoveredValue52;
                  byte[] recoveredValue54 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u222F__u253A_();
                  byte recoveredValue55 = recoveredValue54[recoveredValue53];
                  int recoveredValue56 = (recoveredValue55 & 255);
                  recoveredValue41[1] = recoveredValue56;
                  int recoveredValue57 = recoveredValue53 + (1);
                  byte[] recoveredValue58 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u222F__u253A_();
                  byte recoveredValue59 = recoveredValue58[recoveredValue57];
                  int recoveredValue60 = (recoveredValue59 & 255);
                  recoveredValue41[2] = recoveredValue60;
                  int recoveredValue61 = recoveredValue57 + (1);
                  byte[] recoveredValue62 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u222F__u253A_();
                  byte recoveredValue63 = recoveredValue62[recoveredValue61];
                  int recoveredValue64 = (recoveredValue63 & 255);
                  int recoveredValue65 = recoveredValue61 + (1);
                  recoveredValue41[3] = recoveredValue64;
                  int recoveredValue66 = recoveredValue41[0];
                  joinrecoveredValue67: {
            if (recoveredValue66 != 0) {
                     
                     break joinrecoveredValue67;
                  } else {
                     int recoveredValue69 = recoveredValue41[1];
                     if (recoveredValue69 != 0) {
                        
                        break joinrecoveredValue67;
                     } else {
                        int recoveredValue71 = recoveredValue41[2];
                        if (recoveredValue71 != 0) {
                           
                           break joinrecoveredValue67;
                        } else {
                           int recoveredValue73 = recoveredValue41[3];
                           if (recoveredValue73 == 0) {
                              int recoveredValue74 = recoveredValue45 + (1);
                              int recoveredValue75 = (int)(recoveredValue65);
                              int recoveredValue76 = (int)(recoveredValue44);
                              int recoveredValue77 = (int)(recoveredValue74);
                              int recoveredValue78 = (int)(recoveredValue74);
                              recoveredValue43 = recoveredValue75;
                              recoveredValue44 = recoveredValue76;
                              recoveredValue45 = recoveredValue77;
                              recoveredValue46 = recoveredValue78;
                              continue looprecoveredValue47;
                           } else {
                              
                              break joinrecoveredValue67;
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue80 = recoveredValue65 + (-4);
                  int recoveredValue81 = recoveredValue45;
                  recoveredValue83 = (int)(recoveredValue80);
         recoveredValue84 = (int)(recoveredValue81);
                  break joinrecoveredValue48;
               }
               }
               int recoveredValue85 = (recoveredValue16 - 1);
               int recoveredValue86 = recoveredValue85;
               int recoveredValue87 = (int)(recoveredValue36);
               int recoveredValue88 = (int)(recoveredValue39);
               int recoveredValue89 = (int)(recoveredValue86);
               int recoveredValue90 = (int)(recoveredValue85);
               looprecoveredValue91: while (true) {
                  int recoveredValue131;
                  int recoveredValue132;
                  joinrecoveredValue92: {
            if (recoveredValue90 <= recoveredValue84) {
                     recoveredValue131 = (int)(recoveredValue87);
            recoveredValue132 = (int)(recoveredValue88);
                     break joinrecoveredValue92;
                  } else {
                     byte[] recoveredValue94 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u222F__u253A_();
                     byte recoveredValue95 = recoveredValue94[recoveredValue87];
                     int recoveredValue96 = (recoveredValue95 & 255);
                     int recoveredValue97 = recoveredValue87 + (-1);
                     recoveredValue41[0] = recoveredValue96;
                     byte[] recoveredValue98 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u222F__u253A_();
                     byte recoveredValue99 = recoveredValue98[recoveredValue97];
                     int recoveredValue100 = (recoveredValue99 & 255);
                     recoveredValue41[1] = recoveredValue100;
                     int recoveredValue101 = recoveredValue97 + (-1);
                     byte[] recoveredValue102 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u222F__u253A_();
                     byte recoveredValue103 = recoveredValue102[recoveredValue101];
                     int recoveredValue104 = (recoveredValue103 & 255);
                     recoveredValue41[2] = recoveredValue104;
                     int recoveredValue105 = recoveredValue101 + (-1);
                     byte[] recoveredValue106 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u222F__u253A_();
                     byte recoveredValue107 = recoveredValue106[recoveredValue105];
                     int recoveredValue108 = (recoveredValue107 & 255);
                     int recoveredValue109 = recoveredValue105 + (-1);
                     recoveredValue41[3] = recoveredValue108;
                     int recoveredValue110 = recoveredValue41[0];
                     if (recoveredValue110 != 0) {
                        int recoveredValue111 = recoveredValue109 + (4);
                        int recoveredValue112 = recoveredValue89;
                        recoveredValue131 = (int)(recoveredValue111);
            recoveredValue132 = (int)(recoveredValue112);
                        break joinrecoveredValue92;
                     } else {
                        int recoveredValue114 = recoveredValue41[1];
                        if (recoveredValue114 != 0) {
                           int recoveredValue115 = recoveredValue109 + (4);
                           int recoveredValue116 = recoveredValue89;
                           recoveredValue131 = (int)(recoveredValue115);
            recoveredValue132 = (int)(recoveredValue116);
                           break joinrecoveredValue92;
                        } else {
                           int recoveredValue118 = recoveredValue41[2];
                           if (recoveredValue118 != 0) {
                              int recoveredValue119 = recoveredValue109 + (4);
                              int recoveredValue120 = recoveredValue89;
                              recoveredValue131 = (int)(recoveredValue119);
            recoveredValue132 = (int)(recoveredValue120);
                              break joinrecoveredValue92;
                           } else {
                              int recoveredValue122 = recoveredValue41[3];
                              if (recoveredValue122 == 0) {
                                 int recoveredValue123 = recoveredValue89 + (-1);
                                 int recoveredValue124 = (int)(recoveredValue109);
                                 int recoveredValue125 = (int)(recoveredValue88);
                                 int recoveredValue126 = (int)(recoveredValue123);
                                 int recoveredValue127 = (int)(recoveredValue123);
                                 recoveredValue87 = recoveredValue124;
                                 recoveredValue88 = recoveredValue125;
                                 recoveredValue89 = recoveredValue126;
                                 recoveredValue90 = recoveredValue127;
                                 continue looprecoveredValue91;
                              } else {
                                 int recoveredValue128 = recoveredValue109 + (4);
                                 int recoveredValue129 = recoveredValue89;
                                 recoveredValue131 = (int)(recoveredValue128);
            recoveredValue132 = (int)(recoveredValue129);
                                 break joinrecoveredValue92;
                              }
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue133 = recoveredValue84;
                  int recoveredValue135 = (int)(recoveredValue83);
                  int recoveredValue136 = (int)(recoveredValue133);
                  int recoveredValue137 = (int)(recoveredValue133);
                  int recoveredValue160;
                  int recoveredValue161;
                  loopExitrecoveredValue134: {
            looprecoveredValue138: while (true) {
                     if (recoveredValue137 >= recoveredValue16) {
                        recoveredValue160 = (int)(recoveredValue135);
            recoveredValue161 = (int)(recoveredValue136);
                        break loopExitrecoveredValue134;
                     } else {
                        byte[] recoveredValue140 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u222F__u253A_();
                        byte recoveredValue141 = recoveredValue140[recoveredValue135];
                        int recoveredValue142 = (recoveredValue141 & 255);
                        int recoveredValue143 = recoveredValue135 + (1);
                        recoveredValue18[recoveredValue136] = recoveredValue142;
                        byte[] recoveredValue144 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u222F__u253A_();
                        byte recoveredValue145 = recoveredValue144[recoveredValue143];
                        int recoveredValue146 = (recoveredValue145 & 255);
                        recoveredValue22[recoveredValue136] = recoveredValue146;
                        int recoveredValue147 = recoveredValue143 + (1);
                        byte[] recoveredValue148 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u222F__u253A_();
                        byte recoveredValue149 = recoveredValue148[recoveredValue147];
                        int recoveredValue150 = (recoveredValue149 & 255);
                        recoveredValue26[recoveredValue136] = recoveredValue150;
                        int recoveredValue151 = recoveredValue147 + (1);
                        byte[] recoveredValue152 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u222F__u253A_();
                        byte recoveredValue153 = recoveredValue152[recoveredValue151];
                        int recoveredValue154 = (recoveredValue153 & 255);
                        int recoveredValue155 = recoveredValue151 + (1);
                        recoveredValue30[recoveredValue136] = recoveredValue154;
                        int recoveredValue156 = recoveredValue136 + (1);
                        int recoveredValue157 = (int)(recoveredValue155);
                        int recoveredValue158 = (int)(recoveredValue156);
                        int recoveredValue159 = (int)(recoveredValue156);
                        recoveredValue135 = recoveredValue157;
                        recoveredValue136 = recoveredValue158;
                        recoveredValue137 = recoveredValue159;
                        continue looprecoveredValue138;
                     }
                  }
                  }
                  int recoveredValue162 = (recoveredValue132 - recoveredValue84);
                  int recoveredValue163 = recoveredValue162;
                  int recoveredValue164 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u257E__u251B_();
                  int recoveredValue165 = (recoveredValue132 / recoveredValue164);
                  int recoveredValue166 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u257E__u251B_();
                  int recoveredValue167 = (recoveredValue84 / recoveredValue166);
                  int recoveredValue168 = (recoveredValue165 - recoveredValue167);
                  int recoveredValue169 = recoveredValue168;
                  int recoveredValue170 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u257E__u251B_();
                  int recoveredValue171 = (recoveredValue84 - recoveredValue170);
                  int recoveredValue172 = (recoveredValue171 + 2);
                  int recoveredValue173 = recoveredValue172;
                  int recoveredValue174 = 0;
                  int recoveredValue175 = recoveredValue84;
                  int recoveredValue177 = (int)(recoveredValue175);
                  int recoveredValue178 = (int)(recoveredValue84);
                  int recoveredValue188;
                  loopExitrecoveredValue176: {
            looprecoveredValue179: while (true) {
                     if (recoveredValue178 >= recoveredValue132) {
                        recoveredValue188 = (int)(recoveredValue177);
                        break loopExitrecoveredValue176;
                     } else {
                        int recoveredValue181 = recoveredValue18[recoveredValue177];
                        recoveredValue20[recoveredValue177] = recoveredValue181;
                        int recoveredValue182 = recoveredValue22[recoveredValue177];
                        recoveredValue24[recoveredValue177] = recoveredValue182;
                        int recoveredValue183 = recoveredValue26[recoveredValue177];
                        recoveredValue28[recoveredValue177] = recoveredValue183;
                        int recoveredValue184 = recoveredValue30[recoveredValue177];
                        int recoveredValue185 = recoveredValue177 + (1);
                        recoveredValue32[recoveredValue177] = recoveredValue184;
                        int recoveredValue186 = (int)(recoveredValue185);
                        int recoveredValue187 = (int)(recoveredValue185);
                        recoveredValue177 = recoveredValue186;
                        recoveredValue178 = recoveredValue187;
                        continue looprecoveredValue179;
                     }
                  }
                  }
                  int recoveredValue189 = recoveredValue84;
                  int recoveredValue191 = (int)(recoveredValue189);
                  int recoveredValue192 = (int)(recoveredValue84);
                  int recoveredValue212;
                  loopExitrecoveredValue190: {
            looprecoveredValue193: while (true) {
                     int recoveredValue194 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u257E__u251B_();
                     int recoveredValue195 = (recoveredValue194 * arg2);
                     int recoveredValue196 = (recoveredValue84 + recoveredValue195);
                     if (recoveredValue192 >= recoveredValue196) {
                        recoveredValue212 = (int)(recoveredValue191);
                        break loopExitrecoveredValue190;
                     } else {
                        int recoveredValue198 = (recoveredValue191 - recoveredValue84);
                        double recoveredValue199 = (double)(recoveredValue198);
                        int recoveredValue200 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u257E__u251B_();
                        int recoveredValue201 = (recoveredValue200 * arg2);
                        double recoveredValue202 = (double)(recoveredValue201);
                        double recoveredValue203 = (recoveredValue199 / recoveredValue202);
                        double recoveredValue204 = recoveredValue203;
                        int recoveredValue205 = recoveredValue32[recoveredValue191];
                        double recoveredValue206 = (double)(recoveredValue205);
                        double recoveredValue207 = (recoveredValue206 * recoveredValue204);
                        int recoveredValue208 = (int)(recoveredValue207);
                        int recoveredValue209 = recoveredValue191 + (1);
                        recoveredValue32[recoveredValue191] = recoveredValue208;
                        int recoveredValue210 = (int)(recoveredValue209);
                        int recoveredValue211 = (int)(recoveredValue209);
                        recoveredValue191 = recoveredValue210;
                        recoveredValue192 = recoveredValue211;
                        continue looprecoveredValue193;
                     }
                  }
                  }
                  int recoveredValue213 = recoveredValue132;
                  int recoveredValue215 = (int)(recoveredValue213);
                  int recoveredValue216 = (int)(recoveredValue132);
                  int recoveredValue236;
                  loopExitrecoveredValue214: {
            looprecoveredValue217: while (true) {
                     int recoveredValue218 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u257E__u251B_();
                     int recoveredValue219 = (recoveredValue218 * arg2);
                     int recoveredValue220 = (recoveredValue132 - recoveredValue219);
                     if (recoveredValue216 <= recoveredValue220) {
                        recoveredValue236 = (int)(recoveredValue215);
                        break loopExitrecoveredValue214;
                     } else {
                        int recoveredValue222 = (recoveredValue132 - recoveredValue215);
                        double recoveredValue223 = (double)(recoveredValue222);
                        int recoveredValue224 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u257E__u251B_();
                        int recoveredValue225 = (recoveredValue224 * arg2);
                        double recoveredValue226 = (double)(recoveredValue225);
                        double recoveredValue227 = (recoveredValue223 / recoveredValue226);
                        double recoveredValue228 = recoveredValue227;
                        int recoveredValue229 = recoveredValue32[recoveredValue215];
                        double recoveredValue230 = (double)(recoveredValue229);
                        double recoveredValue231 = (recoveredValue230 * recoveredValue228);
                        int recoveredValue232 = (int)(recoveredValue231);
                        int recoveredValue233 = recoveredValue215 + (-1);
                        recoveredValue32[recoveredValue215] = recoveredValue232;
                        int recoveredValue234 = (int)(recoveredValue233);
                        int recoveredValue235 = (int)(recoveredValue233);
                        recoveredValue215 = recoveredValue234;
                        recoveredValue216 = recoveredValue235;
                        continue looprecoveredValue217;
                     }
                  }
                  }
                  int recoveredValue237 = 0;
                  int recoveredValue239 = (int)(recoveredValue237);
                  int recoveredValue240 = (int)(0);
                  int recoveredValue264;
                  loopExitrecoveredValue238: {
            looprecoveredValue241: while (true) {
                     if (recoveredValue240 >= arg1) {
                        recoveredValue264 = (int)(recoveredValue239);
                        break loopExitrecoveredValue238;
                     } else {
                        int recoveredValue243 = (recoveredValue84 + recoveredValue239);
                        int recoveredValue244 = recoveredValue243;
                        int recoveredValue245 = (int)(recoveredValue244);
                        int recoveredValue246 = (int)(recoveredValue243);
                        looprecoveredValue247: while (true) {
                           if (recoveredValue246 >= recoveredValue132) {
                              int recoveredValue248 = recoveredValue239 + (1);
                              int recoveredValue249 = (int)(recoveredValue248);
                              int recoveredValue250 = (int)(recoveredValue248);
                              recoveredValue239 = recoveredValue249;
                              recoveredValue240 = recoveredValue250;
                              continue looprecoveredValue241;
                           } else {
                              double recoveredValue251 = (double)(recoveredValue239);
                              double recoveredValue252 = (double)(arg1);
                              double recoveredValue253 = (recoveredValue251 / recoveredValue252);
                              double recoveredValue254 = recoveredValue253;
                              int recoveredValue255 = recoveredValue32[recoveredValue245];
                              double recoveredValue256 = (double)(recoveredValue255);
                              double recoveredValue257 = (recoveredValue256 * recoveredValue254);
                              int recoveredValue258 = (int)(recoveredValue257);
                              recoveredValue32[recoveredValue245] = recoveredValue258;
                              int recoveredValue259 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u257E__u251B_();
                              int recoveredValue260 = (recoveredValue245 + recoveredValue259);
                              int recoveredValue261 = recoveredValue260;
                              int recoveredValue262 = (int)(recoveredValue261);
                              int recoveredValue263 = (int)(recoveredValue260);
                              recoveredValue245 = recoveredValue262;
                              recoveredValue246 = recoveredValue263;
                              continue looprecoveredValue247;
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue265 = 0;
                  int recoveredValue267 = (int)(recoveredValue265);
                  int recoveredValue268 = (int)(0);
                  int recoveredValue292;
                  loopExitrecoveredValue266: {
            looprecoveredValue269: while (true) {
                     if (recoveredValue268 >= arg1) {
                        recoveredValue292 = (int)(recoveredValue267);
                        break loopExitrecoveredValue266;
                     } else {
                        int recoveredValue271 = (recoveredValue132 - recoveredValue267);
                        int recoveredValue272 = recoveredValue271;
                        int recoveredValue273 = (int)(recoveredValue272);
                        int recoveredValue274 = (int)(recoveredValue271);
                        looprecoveredValue275: while (true) {
                           if (recoveredValue274 <= recoveredValue84) {
                              int recoveredValue276 = recoveredValue267 + (1);
                              int recoveredValue277 = (int)(recoveredValue276);
                              int recoveredValue278 = (int)(recoveredValue276);
                              recoveredValue267 = recoveredValue277;
                              recoveredValue268 = recoveredValue278;
                              continue looprecoveredValue269;
                           } else {
                              double recoveredValue279 = (double)(recoveredValue267);
                              double recoveredValue280 = (double)(arg1);
                              double recoveredValue281 = (recoveredValue279 / recoveredValue280);
                              double recoveredValue282 = recoveredValue281;
                              int recoveredValue283 = recoveredValue32[recoveredValue273];
                              double recoveredValue284 = (double)(recoveredValue283);
                              double recoveredValue285 = (recoveredValue284 * recoveredValue282);
                              int recoveredValue286 = (int)(recoveredValue285);
                              recoveredValue32[recoveredValue273] = recoveredValue286;
                              int recoveredValue287 = ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u257E__u251B_();
                              int recoveredValue288 = (recoveredValue273 - recoveredValue287);
                              int recoveredValue289 = recoveredValue288;
                              int recoveredValue290 = (int)(recoveredValue289);
                              int recoveredValue291 = (int)(recoveredValue288);
                              recoveredValue273 = recoveredValue290;
                              recoveredValue274 = recoveredValue291;
                              continue looprecoveredValue275;
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue293 = 0;
                  int recoveredValue294 = 0;
                  int recoveredValue296 = (int)(recoveredValue293);
                  int recoveredValue297 = (int)(recoveredValue294);
                  int recoveredValue298 = (int)(0);
                  int recoveredValue321;
                  int recoveredValue322;
                  loopExitrecoveredValue295: {
            looprecoveredValue299: while (true) {
                     if (recoveredValue298 >= recoveredValue16) {
                        recoveredValue321 = (int)(recoveredValue296);
            recoveredValue322 = (int)(recoveredValue297);
                        break loopExitrecoveredValue295;
                     } else {
                        byte[] recoveredValue301 = ((com.spire.presentation.packages.sprvdr)(recoveredValue11)).spr_u222F__u253A_();
                        int recoveredValue302 = recoveredValue20[recoveredValue297];
                        byte recoveredValue303 = (byte)(recoveredValue302);
                        int recoveredValue304 = recoveredValue296 + (1);
                        recoveredValue301[recoveredValue296] = recoveredValue303;
                        byte[] recoveredValue305 = ((com.spire.presentation.packages.sprvdr)(recoveredValue11)).spr_u222F__u253A_();
                        int recoveredValue306 = recoveredValue24[recoveredValue297];
                        byte recoveredValue307 = (byte)(recoveredValue306);
                        int recoveredValue308 = recoveredValue304 + (1);
                        recoveredValue305[recoveredValue304] = recoveredValue307;
                        byte[] recoveredValue309 = ((com.spire.presentation.packages.sprvdr)(recoveredValue11)).spr_u222F__u253A_();
                        int recoveredValue310 = recoveredValue28[recoveredValue297];
                        byte recoveredValue311 = (byte)(recoveredValue310);
                        int recoveredValue312 = recoveredValue308 + (1);
                        recoveredValue309[recoveredValue308] = recoveredValue311;
                        byte[] recoveredValue313 = ((com.spire.presentation.packages.sprvdr)(recoveredValue11)).spr_u222F__u253A_();
                        int recoveredValue314 = recoveredValue32[recoveredValue297];
                        byte recoveredValue315 = (byte)(recoveredValue314);
                        int recoveredValue316 = recoveredValue312 + (1);
                        recoveredValue313[recoveredValue312] = recoveredValue315;
                        int recoveredValue317 = recoveredValue297 + (1);
                        int recoveredValue318 = (int)(recoveredValue316);
                        int recoveredValue319 = (int)(recoveredValue317);
                        int recoveredValue320 = (int)(recoveredValue317);
                        recoveredValue296 = recoveredValue318;
                        recoveredValue297 = recoveredValue319;
                        recoveredValue298 = recoveredValue320;
                        continue looprecoveredValue299;
                     }
                  }
                  }
                  com.spire.presentation.packages.sprvkja recoveredValue323 = ((com.spire.presentation.packages.sprvdr)(recoveredValue11)).spr_u3020__u00AC_();
                  java.awt.image.BufferedImage recoveredValue324 = com.spire.presentation.packages.sprvkja.spr_u258B__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue323));
                  java.awt.image.BufferedImage recoveredValue325 = recoveredValue324;
                  recoveredValue328 = (int)(recoveredValue16);
   recoveredValue329 = (int[])(recoveredValue18);
   recoveredValue330 = (int[])(recoveredValue20);
   recoveredValue331 = (int[])(recoveredValue22);
   recoveredValue332 = (int[])(recoveredValue24);
   recoveredValue333 = (int[])(recoveredValue26);
   recoveredValue334 = (int[])(recoveredValue28);
   recoveredValue335 = (int[])(recoveredValue30);
   recoveredValue336 = (int[])(recoveredValue32);
   recoveredValue337 = (int)(recoveredValue131);
   recoveredValue338 = (int)(recoveredValue160);
   recoveredValue339 = (int)(recoveredValue84);
   recoveredValue340 = (int)(recoveredValue132);
   recoveredValue341 = (int[])(recoveredValue41);
   recoveredValue342 = (int)(recoveredValue163);
   recoveredValue343 = (int)(recoveredValue169);
   recoveredValue344 = (int)(recoveredValue173);
   recoveredValue345 = (int)(recoveredValue321);
   recoveredValue346 = (java.awt.image.BufferedImage)(recoveredValue325);
                  break tryExitrecoveredValue12;
               }
            }
         } catch (java.lang.Throwable recoveredValue327) {
            if (recoveredValue11 == null) {
               throw recoveredValue327;
            } else {
               ((com.spire.presentation.packages.sprvdr)(recoveredValue11)).spr_u215D__u2122_();
               throw recoveredValue327;
            }
         }
         }
         if (recoveredValue11 == null) {
            recoveredValue350 = (com.spire.presentation.packages.sprvdr)(recoveredValue11);
recoveredValue351 = (int)(recoveredValue328);
recoveredValue352 = (int[])(recoveredValue329);
recoveredValue353 = (int[])(recoveredValue330);
recoveredValue354 = (int[])(recoveredValue331);
recoveredValue355 = (int[])(recoveredValue332);
recoveredValue356 = (int[])(recoveredValue333);
recoveredValue357 = (int[])(recoveredValue334);
recoveredValue358 = (int[])(recoveredValue335);
recoveredValue359 = (int[])(recoveredValue336);
recoveredValue360 = (int)(recoveredValue337);
recoveredValue361 = (int)(recoveredValue338);
recoveredValue362 = (int)(recoveredValue339);
recoveredValue363 = (int)(recoveredValue340);
recoveredValue364 = (int[])(recoveredValue341);
recoveredValue365 = (int)(recoveredValue342);
recoveredValue366 = (int)(recoveredValue343);
recoveredValue367 = (int)(recoveredValue344);
recoveredValue368 = (int)(recoveredValue345);
recoveredValue369 = (java.awt.image.BufferedImage)(recoveredValue346);
            break tryExitrecoveredValue4;
         } else {
            ((com.spire.presentation.packages.sprvdr)(recoveredValue11)).spr_u215D__u2122_();
            recoveredValue350 = (com.spire.presentation.packages.sprvdr)(recoveredValue11);
recoveredValue351 = (int)(recoveredValue328);
recoveredValue352 = (int[])(recoveredValue329);
recoveredValue353 = (int[])(recoveredValue330);
recoveredValue354 = (int[])(recoveredValue331);
recoveredValue355 = (int[])(recoveredValue332);
recoveredValue356 = (int[])(recoveredValue333);
recoveredValue357 = (int[])(recoveredValue334);
recoveredValue358 = (int[])(recoveredValue335);
recoveredValue359 = (int[])(recoveredValue336);
recoveredValue360 = (int)(recoveredValue337);
recoveredValue361 = (int)(recoveredValue338);
recoveredValue362 = (int)(recoveredValue339);
recoveredValue363 = (int)(recoveredValue340);
recoveredValue364 = (int[])(recoveredValue341);
recoveredValue365 = (int)(recoveredValue342);
recoveredValue366 = (int)(recoveredValue343);
recoveredValue367 = (int)(recoveredValue344);
recoveredValue368 = (int)(recoveredValue345);
recoveredValue369 = (java.awt.image.BufferedImage)(recoveredValue346);
            break tryExitrecoveredValue4;
         }
      } catch (java.lang.Throwable recoveredValue349) {
         if (recoveredValue3 == null) {
            throw recoveredValue349;
         } else {
            ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u215D__u2122_();
            throw recoveredValue349;
         }
      }
      }
      joinrecoveredValue370: {
if (recoveredValue3 == null) {
         
         break joinrecoveredValue370;
      } else {
         ((com.spire.presentation.packages.sprvdr)(recoveredValue3)).spr_u215D__u2122_();
         
         break joinrecoveredValue370;
      }
      }
      return (java.awt.image.BufferedImage)(recoveredValue369);
   }

   public sprvkja spr_u25A0__u2539_/* $VF was: spr■┹ */(sprgmja sprgmja) {
      sprvdr sprvdr = new sprvdr(new sprvkja(sprgmja));

      try {
         sprvdr sprvdrx = new sprvdr(new sprvkja(sprgmja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgmja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));

         try {
            int a;
            int[] aint8 = new int[a = sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */() * sprvdr.spr_u2541__u251B_/* $VF was: spr╁┛ */()];
            int k8 = 1;
            int[] aint = aint8;
            aint8 = new int[a];
            k8 = 1;
            int[] aint1 = aint8;
            aint8 = new int[a];
            k8 = 1;
            int[] aint2 = aint8;
            aint8 = new int[a];
            k8 = 1;
            int[] aint3 = aint8;
            aint8 = new int[a];
            k8 = 1;
            int[] aint4 = aint8;
            aint8 = new int[a];
            k8 = 1;
            int[] aint5 = aint8;
            aint8 = new int[a];
            k8 = 1;
            int[] aint6 = aint8;
            aint8 = new int[a];
            k8 = 1;
            int[] aint7 = aint8;
            int j = 0;

            int k;
            for (int l4 = k = 0; l4 < a; l4 = ++k) {
               int i9 = sprvdr.spr_u222F__u253A_/* $VF was: spr∯┺ */()[j] & 255;
               j++;
               aint[k] = i9;
               aint2[k] = sprvdr.spr_u222F__u253A_/* $VF was: spr∯┺ */()[j] & 255;
               aint4[k] = sprvdr.spr_u222F__u253A_/* $VF was: spr∯┺ */()[++j] & 255;
               k8 = sprvdr.spr_u222F__u253A_/* $VF was: spr∯┺ */()[++j] & 255;
               j++;
               aint6[k] = k8;
            }

            int l1 = 0;
            int i2 = 0;
            int j2;
            if (this.spr_u203C_ != sprkfr.spr_u2031_) {
               for (int i5 = j2 = 0; i5 < a; i5 = ++j2) {
                  int j1 = 0;
                  int i1 = 0;
                  int l = 0;
                  k = 0;
                  int k1 = j2 - this.spr_u2026_;

                  int ax;
                  for (int j5 = ax = 0; j5 < this.spr_u201D_.length; j5 = ++ax) {
                     int k5;
                     if (k1 < l1) {
                        j = l1;
                        k5 = k;
                     } else if (k1 > l1 + sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */() - 1) {
                        j = l1 + sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */() - 1;
                        k5 = k;
                     } else {
                        j = k1;
                        k5 = k;
                     }

                     k = k5 + this.spr_u2031_[ax][aint[j]];
                     l += this.spr_u2031_[ax][aint2[j]];
                     i1 += this.spr_u2031_[ax][aint4[j]];
                     int[] aint9 = this.spr_u2031_[ax];
                     k8 = aint6[j];
                     k1++;
                     j1 += aint9[k8];
                  }

                  aint1[j2] = k / this.spr_u2020_;
                  aint3[j2] = l / this.spr_u2020_;
                  aint5[j2] = i1 / this.spr_u2020_;
                  aint7[j2] = j1 / this.spr_u2020_;
                  if (this.spr_u203C_ == sprkfr.spr_u203C_) {
                     byte[] abyte7 = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                     int l8 = i2;
                     byte b7 = (byte)(k / this.spr_u2020_);
                     i2++;
                     abyte7[l8] = b7;
                     byte[] abyte4 = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                     int l7 = i2;
                     byte b4 = (byte)(l / this.spr_u2020_);
                     i2++;
                     abyte4[l7] = b4;
                     byte[] abyte2 = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                     k8 = i2;
                     byte b2 = (byte)(i1 / this.spr_u2020_);
                     i2++;
                     abyte2[k8] = b2;
                     byte[] abyte = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                     int j7 = i2;
                     byte b0 = (byte)(j1 / this.spr_u2020_);
                     i2++;
                     abyte[j7] = b0;
                  }

                  if (j2 > 0 && j2 % sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */() == 0) {
                     l1 += sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */();
                  }
               }
            }

            if (this.spr_u203C_ == sprkfr.spr_u203C_) {
               return sprvdrx.spr_u3020__u00AC_/* $VF was: spr〠¬ */();
            }

            i2 = 0;

            int k4;
            for (int l5 = k4 = 0; l5 < sprvdr.spr_u2541__u251B_/* $VF was: spr╁┛ */(); l5 = ++k4) {
               int ax;
               l1 = (ax = k4 - this.spr_u2026_) * sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */();

               int axx;
               for (int i6 = axx = 0; i6 < sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */(); i6 = ++axx) {
                  int i4 = 0;
                  int l3 = 0;
                  int k3 = 0;
                  k = 0;
                  int j4 = l1 + axx;
                  j2 = ax;

                  int axxx;
                  for (int j6 = axxx = 0; j6 < this.spr_u201D_.length; j6 = ++axxx) {
                     int l6;
                     if (this.spr_u203C_ == sprkfr.spr_u2031_) {
                        int k6;
                        if (j2 < 0) {
                           j = axx;
                           k6 = k;
                        } else if (j2 > sprvdr.spr_u2541__u251B_/* $VF was: spr╁┛ */() - 1) {
                           j = a - (sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */() - axx);
                           k6 = k;
                        } else {
                           j = j4;
                           k6 = k;
                        }

                        k = k6 + this.spr_u2031_[axxx][aint[j]];
                        k3 += this.spr_u2031_[axxx][aint2[j]];
                        l3 += this.spr_u2031_[axxx][aint4[j]];
                        i4 += this.spr_u2031_[axxx][aint6[j]];
                        l6 = j4;
                     } else {
                        int i7;
                        if (j2 < 0) {
                           j = axx;
                           i7 = k;
                        } else if (j2 > sprvdr.spr_u2541__u251B_/* $VF was: spr╁┛ */() - 1) {
                           j = a - (sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */() - axx);
                           i7 = k;
                        } else {
                           j = j4;
                           i7 = k;
                        }

                        k = i7 + this.spr_u2031_[axxx][aint1[j]];
                        k3 += this.spr_u2031_[axxx][aint3[j]];
                        l3 += this.spr_u2031_[axxx][aint5[j]];
                        i4 += this.spr_u2031_[axxx][aint7[j]];
                        l6 = j4;
                     }

                     j2++;
                     j4 = l6 + sprvdr.spr_u257E__u251B_/* $VF was: spr╾┛ */();
                  }

                  byte[] abyte6 = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                  int j8 = i2;
                  byte b6 = (byte)(k / this.spr_u2020_);
                  i2++;
                  abyte6[j8] = b6;
                  byte[] abyte5 = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                  int i8 = i2;
                  byte b5 = (byte)(k3 / this.spr_u2020_);
                  i2++;
                  abyte5[i8] = b5;
                  byte[] abyte3 = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                  k8 = i2;
                  byte b3 = (byte)(l3 / this.spr_u2020_);
                  i2++;
                  abyte3[k8] = b3;
                  byte[] abyte1 = sprvdrx.spr_u222F__u253A_/* $VF was: spr∯┺ */();
                  int k7 = i2;
                  byte b1 = (byte)(i4 / this.spr_u2020_);
                  i2++;
                  abyte1[k7] = b1;
               }
            }

            return sprvdrx.spr_u3020__u00AC_/* $VF was: spr〠¬ */();
         } finally {
            if (sprvdrx != null) {
               sprvdrx.spr_u215D__u2122_/* $VF was: spr⅝™ */();
            }
         }
      } finally {
         if (sprvdr != null) {
            sprvdr.spr_u215D__u2122_/* $VF was: spr⅝™ */();
         }
      }
   }

   private /* synthetic */ void spr_u215A__u2026_() {
        int a;
        int a2 = this.spr_u2026_ * 2 + 1;
        this.spr_u201D_ = new int[a2];
        this.spr_u2031_ = new int[a2][256];
        int n = a = 1;
        while (n <= this.spr_u2026_) {
            int a3;
            spryar spryar2 = this;
            int a4 = spryar2.spr_u2026_ - a;
            int a5 = spryar2.spr_u2026_ + a;
            int n2 = a4;
            int n3 = (a4 + 1) * (n2 + 1);
            this.spr_u201D_[n2] = n3;
            spryar2.spr_u201D_[a5] = n3;
            this.spr_u2020_ += this.spr_u201D_[a5] + this.spr_u201D_[a4];
            int n4 = a3 = 0;
            while (n4 < 256) {
                int n5 = a3;
                int n6 = this.spr_u201D_[a5] * a3;
                this.spr_u2031_[a4][n5] = n6;
                this.spr_u2031_[a5][n5] = n6;
                n4 = ++a3;
            }
            n = ++a;
        }
        spryar spryar3 = this;
        spryar3.spr_u201D_[spryar3.spr_u2026_] = (this.spr_u2026_ + 1) * (this.spr_u2026_ + 1);
        spryar spryar4 = this;
        spryar3.spr_u2020_ += spryar4.spr_u201D_[spryar4.spr_u2026_];
        int n7 = a = 0;
        while (n7 < 256) {
            spryar spryar5 = this;
            spryar spryar6 = this;
            int n8 = a++;
            spryar5.spr_u2031_[spryar5.spr_u2026_][n8] = spryar6.spr_u201D_[spryar6.spr_u2026_] * n8;
            n7 = a;
        }
    }
}
