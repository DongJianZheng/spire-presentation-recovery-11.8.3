package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprehea;
import com.spire.presentation.packages.sprzmg;
import java.awt.geom.CubicCurve2D;
import java.awt.geom.QuadCurve2D;
import java.awt.geom.PathIterator;
import java.util.NoSuchElementException;

public class sprlbga implements PathIterator {
   public int spr_u00A7_;
   public double spr_u2046_;
   public int spr_u2122_;
   public int[] spr_u2021_;
   public double spr_u2022_;
   public double spr_u00AE_;
   public int spr_u00A9_;
   public double spr_u2019_;
   public double[] spr_u00B6_;
   public double spr_u201C_;
   public int spr_u2018_;
   public boolean spr_u2020_;
   public static final int spr_u2026_ = 24;
   public PathIterator spr_u203C_;
   public int spr_u201D_;
   public boolean spr_u2031_;

   public int spr_u2587__u2046__uFEFF__u2014_/* $VF was: spr▇⁆﻿— */() {
      return this.spr_u00A9_;
   }

   @Override
   public int currentSegment(float[] afloat) {
      if (this.isDone()) {
         throw new NoSuchElementException(sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */(":>=&(72;25|;(7.3(=.r3'(r34|03'26/"));
      }

      int i = this.spr_u00A7_;
      if (this.spr_u00A7_ != 4 && i != 128) {
         afloat[0] = (float)this.spr_u00B6_[this.spr_u2122_ + 0];
         afloat[1] = (float)this.spr_u00B6_[this.spr_u2122_ + 1];
         if (i != 0) {
            i = 1;
            if ((this.spr_u00A7_ & 128) == 128) {
               i |= 128;
            }
         }
      }

      return i;
   }

   public double spr_u257E__u00AC_/* $VF was: spr╾¬ */() {
      return Math.sqrt(this.spr_u201C_);
   }

   @Override
   public int getWindingRule() {
      return this.spr_u203C_.getWindingRule();
   }

   public sprlbga(PathIterator pathiterator, double d0) {
      this(pathiterator, d0, 10);
   }

   @Override
   public int currentSegment(double[] adouble) {
      if (this.isDone()) {
         throw new NoSuchElementException(
            sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\bi\u0010|\u0001f\rf\u0003(\r|\u0001z\u0005|\u000bzDg\u0011|Dg\u0002(\u0006g\u0011f\u0000{")
         );
      }

      int i = this.spr_u00A7_;
      if (this.spr_u00A7_ != 4 && i != 128) {
         adouble[0] = this.spr_u00B6_[this.spr_u2122_ + 0];
         adouble[1] = this.spr_u00B6_[this.spr_u2122_ + 1];
         if (i != 0) {
            i = 1;
            if ((this.spr_u00A7_ & 128) == 128) {
               i |= 128;
            }
         }
      }

      return i;
   }

   @Override
   public boolean isDone() {
      if (this.spr_u2020_ && ((this.spr_u00A7_ & 128) == 128 || (this.spr_u00A7_ & 4) == 4)) {
         this.spr_u2019_ = this.spr_u2046_;
         this.spr_u2022_ = this.spr_u00AE_;
         this.spr_u2122_ = 0;
         this.spr_u201D_ = 0;
      }

      return this.spr_u2020_;
   }

   public void spr_u322B__u20E1__u2020__uFEFF__u2014_/* $VF was: spr㈫⃡†﻿— */(int i) {
      if (this.spr_u2122_ - i < 0) {
         int j = this.spr_u00B6_.length - this.spr_u2122_;
         double[] adouble1 = new double[this.spr_u00B6_.length + 24];
         boolean flag = true;
         double[] adouble = adouble1;
         System.arraycopy(this.spr_u00B6_, this.spr_u2122_, adouble, this.spr_u2122_ + 24, j);
         this.spr_u00B6_ = adouble;
         this.spr_u2122_ += 24;
         this.spr_u201D_ += 24;
      }
   }

   @Override
   public void next() {
      this.spr_u232B__u2046__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
      return;
   }

   public sprlbga(PathIterator pathiterator, double d0, int i) {
      double[] adouble = new double[14];
      boolean flag1 = true;
      this.spr_u00B6_ = adouble;
      this.spr_u2031_ = false;
      if (d0 < 0.0) {
         throw new sprawja(sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("403(<9!/"), sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\bi\u0010f\u0001{\u0017(\t}\u0017|Dj\u0001(Z5D8"));
      }

      if (i < 0) {
         throw new sprawja(sprzmg.spr_u2156__u201C_/* $VF was: spr⅖“ */("0;1;("), sprehea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ba\ta\u0010(\t}\u0017|Dj\u0001(Z5D8"));
      }

      this.spr_u203C_ = pathiterator;
      this.spr_u201C_ = d0 * d0;
      this.spr_u00A9_ = i;
      int[] aint = new int[i + 1];
      boolean flag = true;
      this.spr_u2021_ = aint;
      this.spr_u232B__u2046__uFEFF__u2014_/* $VF was: spr⌫⁆﻿— */(false);
   }


   private void spr_u232B__u2046__uFEFF__u2014_(boolean arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
      if (recoveredValue0 < recoveredValue1) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
         int recoveredValue3 = (recoveredValue2 & 7);
         int recoveredValue4 = recoveredValue3;
         switch (recoveredValue3) {
            case 0: case 1: {
            com.spire.presentation.packages.sprlbga recoveredValue5 = (com.spire.presentation.packages.sprlbga)(this);
            looprecoveredValue6: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprlbga recoveredValue7 = (com.spire.presentation.packages.sprlbga)(recoveredValue5);
                  recoveredValue5 = recoveredValue7;
                  continue looprecoveredValue6;
               } else {
                  double[] recoveredValue8 = ((com.spire.presentation.packages.sprlbga)(recoveredValue5)).spr_u00B6_;
                  double recoveredValue9 = recoveredValue8[0];
                  ((com.spire.presentation.packages.sprlbga)(recoveredValue5)).spr_u2019_ = recoveredValue9;
                  double[] recoveredValue10 = ((com.spire.presentation.packages.sprlbga)(recoveredValue5)).spr_u00B6_;
                  double recoveredValue11 = recoveredValue10[1];
                  ((com.spire.presentation.packages.sprlbga)(recoveredValue5)).spr_u2022_ = recoveredValue11;
                  joinrecoveredValue12: {
            if (recoveredValue4 != 0) {
                     
                     break joinrecoveredValue12;
                  } else {
                     double recoveredValue14 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2019_;
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2046_ = recoveredValue14;
                     double recoveredValue15 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2022_;
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u00AE_ = recoveredValue15;
                     
                     break joinrecoveredValue12;
                  }
                  }
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = 0;
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_ = 0;
                  int recoveredValue17 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                  int recoveredValue18 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
                  joinrecoveredValue19: {
            if (recoveredValue17 < recoveredValue18) {
                     
                     break joinrecoveredValue19;
                  } else {
                     int recoveredValue21 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                     int recoveredValue22 = (recoveredValue21 & 128);
                     if (recoveredValue22 == 128) {
                        int recoveredValue23 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                        int recoveredValue24 = (recoveredValue23 | 128);
                        ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue24;
                        ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                        
                        break joinrecoveredValue19;
                     } else {
                        boolean recoveredValue26 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_;
                        if ((recoveredValue26 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue19;
                        } else {
                           int recoveredValue28 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                           int recoveredValue29 = (recoveredValue28 | 128);
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue29;
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                           
                           break joinrecoveredValue19;
                        }
                     }
                  }
                  }
                  return;
               }
            }
            }
            case 2: {
            int recoveredValue31 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
            int recoveredValue32 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
            joinrecoveredValue33: {
      if (recoveredValue31 < recoveredValue32) {
               
               break joinrecoveredValue33;
            } else {
               double[] recoveredValue35 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue36 = recoveredValue35.length;
               int recoveredValue37 = (recoveredValue36 - 6);
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue37;
               double[] recoveredValue38 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue39 = recoveredValue38.length;
               int recoveredValue40 = (recoveredValue39 - 2);
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_ = recoveredValue40;
               double[] recoveredValue41 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue42 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue43 = (recoveredValue42 + 0);
               double recoveredValue44 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2019_;
               recoveredValue41[recoveredValue43] = recoveredValue44;
               double[] recoveredValue45 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue46 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue47 = (recoveredValue46 + 1);
               double recoveredValue48 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2022_;
               recoveredValue45[recoveredValue47] = recoveredValue48;
               double[] recoveredValue49 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue50 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue51 = (recoveredValue50 + 2);
               double[] recoveredValue52 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue53 = recoveredValue52[0];
               recoveredValue49[recoveredValue51] = recoveredValue53;
               double[] recoveredValue54 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue55 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue56 = (recoveredValue55 + 3);
               double[] recoveredValue57 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue58 = recoveredValue57[1];
               recoveredValue54[recoveredValue56] = recoveredValue58;
               double[] recoveredValue59 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue60 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue61 = (recoveredValue60 + 4);
               double[] recoveredValue62 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue63 = recoveredValue62[2];
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u2019_ = recoveredValue63;
               recoveredValue59[recoveredValue61] = recoveredValue63;
               double[] recoveredValue64 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue65 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue66 = (recoveredValue65 + 5);
               double[] recoveredValue67 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue68 = recoveredValue67[3];
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u2022_ = recoveredValue68;
               recoveredValue64[recoveredValue66] = recoveredValue68;
               
               break joinrecoveredValue33;
            }
            }
            int[] recoveredValue70 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2021_;
            int recoveredValue71 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
            int recoveredValue72 = recoveredValue70[recoveredValue71];
            int recoveredValue73 = recoveredValue72;
            int recoveredValue74 = (int)(recoveredValue73);
            int recoveredValue75 = (int)(recoveredValue72);
            looprecoveredValue76: while (true) {
               int recoveredValue77 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A9_;
               if (recoveredValue75 >= recoveredValue77) {
                  int recoveredValue78 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                  int recoveredValue79 = (recoveredValue78 + 4);
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue79;
                  int recoveredValue80 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                  int recoveredValue81 = (recoveredValue80 - 1);
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_ = recoveredValue81;
                  int recoveredValue82 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                  int recoveredValue83 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
                  joinrecoveredValue84: {
            if (recoveredValue82 < recoveredValue83) {
                     
                     break joinrecoveredValue84;
                  } else {
                     int recoveredValue86 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                     int recoveredValue87 = (recoveredValue86 & 128);
                     if (recoveredValue87 == 128) {
                        int recoveredValue88 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                        int recoveredValue89 = (recoveredValue88 | 128);
                        ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue89;
                        ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                        
                        break joinrecoveredValue84;
                     } else {
                        boolean recoveredValue91 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_;
                        if ((recoveredValue91 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue84;
                        } else {
                           int recoveredValue93 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                           int recoveredValue94 = (recoveredValue93 | 128);
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue94;
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                           
                           break joinrecoveredValue84;
                        }
                     }
                  }
                  }
                  return;
               } else {
                  double[] recoveredValue96 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                  int recoveredValue97 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                  double recoveredValue98 = java.awt.geom.QuadCurve2D.getFlatnessSq((double[])(recoveredValue96), (int)(recoveredValue97));
                  double recoveredValue99 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201C_;
                  int recoveredValue100 = (recoveredValue98 < recoveredValue99 ? -1 : recoveredValue98 == recoveredValue99 ? 0 : 1);
                  if (recoveredValue100 >= 0) {
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u322B__u20E1__u2020__uFEFF__u2014_((int)(4));
                     double[] recoveredValue101 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                     int recoveredValue102 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     double[] recoveredValue103 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                     int recoveredValue104 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue105 = (recoveredValue104 - 4);
                     double[] recoveredValue106 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                     int recoveredValue107 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     java.awt.geom.QuadCurve2D.subdivide((double[])(recoveredValue101), (int)(recoveredValue102), (double[])(recoveredValue103), (int)(recoveredValue105), (double[])(recoveredValue106), (int)(recoveredValue107));
                     int recoveredValue108 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue109 = recoveredValue74 + (1);
                     int recoveredValue110 = (recoveredValue108 - 4);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue110;
                     int[] recoveredValue111 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2021_;
                     int recoveredValue112 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     recoveredValue111[recoveredValue112] = recoveredValue109;
                     int recoveredValue113 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     int recoveredValue114 = (recoveredValue113 + 1);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_ = recoveredValue114;
                     int[] recoveredValue115 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2021_;
                     int recoveredValue116 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     recoveredValue115[recoveredValue116] = recoveredValue109;
                     int recoveredValue117 = (int)(recoveredValue109);
                     int recoveredValue118 = (int)(recoveredValue109);
                     recoveredValue74 = recoveredValue117;
                     recoveredValue75 = recoveredValue118;
                     continue looprecoveredValue76;
                  } else {
                     int recoveredValue119 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue120 = (recoveredValue119 + 4);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue120;
                     int recoveredValue121 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     int recoveredValue122 = (recoveredValue121 - 1);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_ = recoveredValue122;
                     int recoveredValue123 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue124 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
                     joinrecoveredValue125: {
               if (recoveredValue123 < recoveredValue124) {
                        
                        break joinrecoveredValue125;
                     } else {
                        int recoveredValue127 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                        int recoveredValue128 = (recoveredValue127 & 128);
                        if (recoveredValue128 == 128) {
                           int recoveredValue129 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                           int recoveredValue130 = (recoveredValue129 | 128);
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue130;
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                           
                           break joinrecoveredValue125;
                        } else {
                           boolean recoveredValue132 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_;
                           if ((recoveredValue132 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue125;
                           } else {
                              int recoveredValue134 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                              int recoveredValue135 = (recoveredValue134 | 128);
                              ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue135;
                              ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                              
                              break joinrecoveredValue125;
                           }
                        }
                     }
                     }
                     return;
                  }
               }
            }
            }
            case 3: {
            int recoveredValue137 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
            int recoveredValue138 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
            joinrecoveredValue139: {
      if (recoveredValue137 < recoveredValue138) {
               
               break joinrecoveredValue139;
            } else {
               double[] recoveredValue141 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue142 = recoveredValue141.length;
               int recoveredValue143 = (recoveredValue142 - 8);
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue143;
               double[] recoveredValue144 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue145 = recoveredValue144.length;
               int recoveredValue146 = (recoveredValue145 - 2);
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_ = recoveredValue146;
               double[] recoveredValue147 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue148 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue149 = (recoveredValue148 + 0);
               double recoveredValue150 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2019_;
               recoveredValue147[recoveredValue149] = recoveredValue150;
               double[] recoveredValue151 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue152 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue153 = (recoveredValue152 + 1);
               double recoveredValue154 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2022_;
               recoveredValue151[recoveredValue153] = recoveredValue154;
               double[] recoveredValue155 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue156 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue157 = (recoveredValue156 + 2);
               double[] recoveredValue158 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue159 = recoveredValue158[0];
               recoveredValue155[recoveredValue157] = recoveredValue159;
               double[] recoveredValue160 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue161 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue162 = (recoveredValue161 + 3);
               double[] recoveredValue163 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue164 = recoveredValue163[1];
               recoveredValue160[recoveredValue162] = recoveredValue164;
               double[] recoveredValue165 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue166 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue167 = (recoveredValue166 + 4);
               double[] recoveredValue168 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue169 = recoveredValue168[2];
               recoveredValue165[recoveredValue167] = recoveredValue169;
               double[] recoveredValue170 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue171 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue172 = (recoveredValue171 + 5);
               double[] recoveredValue173 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue174 = recoveredValue173[3];
               recoveredValue170[recoveredValue172] = recoveredValue174;
               double[] recoveredValue175 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue176 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue177 = (recoveredValue176 + 6);
               double[] recoveredValue178 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue179 = recoveredValue178[4];
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u2019_ = recoveredValue179;
               recoveredValue175[recoveredValue177] = recoveredValue179;
               double[] recoveredValue180 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue181 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue182 = (recoveredValue181 + 7);
               double[] recoveredValue183 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue184 = recoveredValue183[5];
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u2022_ = recoveredValue184;
               recoveredValue180[recoveredValue182] = recoveredValue184;
               
               break joinrecoveredValue139;
            }
            }
            int[] recoveredValue186 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2021_;
            int recoveredValue187 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
            int recoveredValue188 = recoveredValue186[recoveredValue187];
            int recoveredValue189 = recoveredValue188;
            int recoveredValue190 = (int)(recoveredValue189);
            int recoveredValue191 = (int)(recoveredValue188);
            looprecoveredValue192: while (true) {
               int recoveredValue193 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A9_;
               if (recoveredValue191 >= recoveredValue193) {
                  int recoveredValue194 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                  int recoveredValue195 = (recoveredValue194 + 6);
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue195;
                  int recoveredValue196 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                  int recoveredValue197 = (recoveredValue196 - 1);
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_ = recoveredValue197;
                  int recoveredValue198 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                  int recoveredValue199 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
                  joinrecoveredValue200: {
            if (recoveredValue198 < recoveredValue199) {
                     
                     break joinrecoveredValue200;
                  } else {
                     int recoveredValue202 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                     int recoveredValue203 = (recoveredValue202 & 128);
                     if (recoveredValue203 == 128) {
                        int recoveredValue204 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                        int recoveredValue205 = (recoveredValue204 | 128);
                        ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue205;
                        ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                        
                        break joinrecoveredValue200;
                     } else {
                        boolean recoveredValue207 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_;
                        if ((recoveredValue207 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue200;
                        } else {
                           int recoveredValue209 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                           int recoveredValue210 = (recoveredValue209 | 128);
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue210;
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                           
                           break joinrecoveredValue200;
                        }
                     }
                  }
                  }
                  return;
               } else {
                  double[] recoveredValue212 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                  int recoveredValue213 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                  double recoveredValue214 = java.awt.geom.CubicCurve2D.getFlatnessSq((double[])(recoveredValue212), (int)(recoveredValue213));
                  double recoveredValue215 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201C_;
                  int recoveredValue216 = (recoveredValue214 < recoveredValue215 ? -1 : recoveredValue214 == recoveredValue215 ? 0 : 1);
                  if (recoveredValue216 >= 0) {
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u322B__u20E1__u2020__uFEFF__u2014_((int)(6));
                     double[] recoveredValue217 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                     int recoveredValue218 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     double[] recoveredValue219 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                     int recoveredValue220 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue221 = (recoveredValue220 - 6);
                     double[] recoveredValue222 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                     int recoveredValue223 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     java.awt.geom.CubicCurve2D.subdivide((double[])(recoveredValue217), (int)(recoveredValue218), (double[])(recoveredValue219), (int)(recoveredValue221), (double[])(recoveredValue222), (int)(recoveredValue223));
                     int recoveredValue224 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue225 = recoveredValue190 + (1);
                     int recoveredValue226 = (recoveredValue224 - 6);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue226;
                     int[] recoveredValue227 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2021_;
                     int recoveredValue228 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     recoveredValue227[recoveredValue228] = recoveredValue225;
                     int recoveredValue229 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     int recoveredValue230 = (recoveredValue229 + 1);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_ = recoveredValue230;
                     int[] recoveredValue231 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2021_;
                     int recoveredValue232 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     recoveredValue231[recoveredValue232] = recoveredValue225;
                     int recoveredValue233 = (int)(recoveredValue225);
                     int recoveredValue234 = (int)(recoveredValue225);
                     recoveredValue190 = recoveredValue233;
                     recoveredValue191 = recoveredValue234;
                     continue looprecoveredValue192;
                  } else {
                     int recoveredValue235 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue236 = (recoveredValue235 + 6);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue236;
                     int recoveredValue237 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     int recoveredValue238 = (recoveredValue237 - 1);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_ = recoveredValue238;
                     int recoveredValue239 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue240 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
                     joinrecoveredValue241: {
               if (recoveredValue239 < recoveredValue240) {
                        
                        break joinrecoveredValue241;
                     } else {
                        int recoveredValue243 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                        int recoveredValue244 = (recoveredValue243 & 128);
                        if (recoveredValue244 == 128) {
                           int recoveredValue245 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                           int recoveredValue246 = (recoveredValue245 | 128);
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue246;
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                           
                           break joinrecoveredValue241;
                        } else {
                           boolean recoveredValue248 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_;
                           if ((recoveredValue248 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue241;
                           } else {
                              int recoveredValue250 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                              int recoveredValue251 = (recoveredValue250 | 128);
                              ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue251;
                              ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                              
                              break joinrecoveredValue241;
                           }
                        }
                     }
                     }
                     return;
                  }
               }
            }
            }
            case 4: case 128: {
            double recoveredValue253 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2046_;
            ((com.spire.presentation.packages.sprlbga)(this)).spr_u2019_ = recoveredValue253;
            double recoveredValue254 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00AE_;
            ((com.spire.presentation.packages.sprlbga)(this)).spr_u2022_ = recoveredValue254;
            ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = 0;
            ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_ = 0;
            int recoveredValue255 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
            int recoveredValue256 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
            joinrecoveredValue257: {
      if (recoveredValue255 < recoveredValue256) {
               
               break joinrecoveredValue257;
            } else {
               int recoveredValue259 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
               int recoveredValue260 = (recoveredValue259 & 128);
               if (recoveredValue260 == 128) {
                  int recoveredValue261 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                  int recoveredValue262 = (recoveredValue261 | 128);
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue262;
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                  
                  break joinrecoveredValue257;
               } else {
                  boolean recoveredValue264 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_;
                  if ((recoveredValue264 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue257;
                  } else {
                     int recoveredValue266 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                     int recoveredValue267 = (recoveredValue266 | 128);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue267;
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                     
                     break joinrecoveredValue257;
                  }
               }
            }
            }
            return;
            }
            default: {
            int recoveredValue269 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
            int recoveredValue270 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
            joinrecoveredValue271: {
      if (recoveredValue269 < recoveredValue270) {
               
               break joinrecoveredValue271;
            } else {
               int recoveredValue273 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
               int recoveredValue274 = (recoveredValue273 & 128);
               if (recoveredValue274 == 128) {
                  int recoveredValue275 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                  int recoveredValue276 = (recoveredValue275 | 128);
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue276;
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                  
                  break joinrecoveredValue271;
               } else {
                  boolean recoveredValue278 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_;
                  if ((recoveredValue278 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue271;
                  } else {
                     int recoveredValue280 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                     int recoveredValue281 = (recoveredValue280 | 128);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue281;
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                     
                     break joinrecoveredValue271;
                  }
               }
            }
            }
            return;
            }
         }
      } else {
         joinrecoveredValue283: {
   if ((arg0 ? 1 : 0) == 0) {
            
            break joinrecoveredValue283;
         } else {
            java.awt.geom.PathIterator recoveredValue285 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u203C_;
            ((java.awt.geom.PathIterator)(recoveredValue285)).next();
            
            break joinrecoveredValue283;
         }
         }
         java.awt.geom.PathIterator recoveredValue287 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u203C_;
         boolean recoveredValue288 = ((java.awt.geom.PathIterator)(recoveredValue287)).isDone();
         if (!((recoveredValue288 ? 1 : 0) == 0)) {
            ((com.spire.presentation.packages.sprlbga)(this)).spr_u2020_ = ((1 & 1) != 0);
            return;
         }
         ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
         java.awt.geom.PathIterator recoveredValue289 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u203C_;
         double[] recoveredValue290 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
         int recoveredValue291 = ((java.awt.geom.PathIterator)(recoveredValue289)).currentSegment((double[])(recoveredValue290));
         int recoveredValue292 = (recoveredValue291 & 255);
         ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue292;
         int recoveredValue293 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
         int recoveredValue294 = (recoveredValue293 & 128);
         joinrecoveredValue295: {
   if (recoveredValue294 != 128) {
            
            break joinrecoveredValue295;
         } else {
            int recoveredValue297 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
            int recoveredValue298 = (recoveredValue297 & -129);
            ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue298;
            ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((1 & 1) != 0);
            
            break joinrecoveredValue295;
         }
         }
         ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_ = 0;
         int[] recoveredValue300 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2021_;
         recoveredValue300[0] = 0;
         int recoveredValue301 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
         int recoveredValue302 = (recoveredValue301 & 7);
         int recoveredValue303 = recoveredValue302;
         switch (recoveredValue302) {
            case 0: case 1: {
            com.spire.presentation.packages.sprlbga recoveredValue304 = (com.spire.presentation.packages.sprlbga)(this);
            looprecoveredValue305: while (true) {
               if (0 != 0) {
                  com.spire.presentation.packages.sprlbga recoveredValue306 = (com.spire.presentation.packages.sprlbga)(recoveredValue304);
                  recoveredValue304 = recoveredValue306;
                  continue looprecoveredValue305;
               } else {
                  double[] recoveredValue307 = ((com.spire.presentation.packages.sprlbga)(recoveredValue304)).spr_u00B6_;
                  double recoveredValue308 = recoveredValue307[0];
                  ((com.spire.presentation.packages.sprlbga)(recoveredValue304)).spr_u2019_ = recoveredValue308;
                  double[] recoveredValue309 = ((com.spire.presentation.packages.sprlbga)(recoveredValue304)).spr_u00B6_;
                  double recoveredValue310 = recoveredValue309[1];
                  ((com.spire.presentation.packages.sprlbga)(recoveredValue304)).spr_u2022_ = recoveredValue310;
                  joinrecoveredValue311: {
            if (recoveredValue303 != 0) {
                     
                     break joinrecoveredValue311;
                  } else {
                     double recoveredValue313 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2019_;
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2046_ = recoveredValue313;
                     double recoveredValue314 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2022_;
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u00AE_ = recoveredValue314;
                     
                     break joinrecoveredValue311;
                  }
                  }
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = 0;
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_ = 0;
                  int recoveredValue316 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                  int recoveredValue317 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
                  joinrecoveredValue318: {
            if (recoveredValue316 < recoveredValue317) {
                     
                     break joinrecoveredValue318;
                  } else {
                     int recoveredValue320 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                     int recoveredValue321 = (recoveredValue320 & 128);
                     if (recoveredValue321 == 128) {
                        int recoveredValue322 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                        int recoveredValue323 = (recoveredValue322 | 128);
                        ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue323;
                        ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                        
                        break joinrecoveredValue318;
                     } else {
                        boolean recoveredValue325 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_;
                        if ((recoveredValue325 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue318;
                        } else {
                           int recoveredValue327 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                           int recoveredValue328 = (recoveredValue327 | 128);
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue328;
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                           
                           break joinrecoveredValue318;
                        }
                     }
                  }
                  }
                  return;
               }
            }
            }
            case 2: {
            int recoveredValue330 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
            int recoveredValue331 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
            joinrecoveredValue332: {
      if (recoveredValue330 < recoveredValue331) {
               
               break joinrecoveredValue332;
            } else {
               double[] recoveredValue334 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue335 = recoveredValue334.length;
               int recoveredValue336 = (recoveredValue335 - 6);
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue336;
               double[] recoveredValue337 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue338 = recoveredValue337.length;
               int recoveredValue339 = (recoveredValue338 - 2);
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_ = recoveredValue339;
               double[] recoveredValue340 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue341 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue342 = (recoveredValue341 + 0);
               double recoveredValue343 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2019_;
               recoveredValue340[recoveredValue342] = recoveredValue343;
               double[] recoveredValue344 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue345 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue346 = (recoveredValue345 + 1);
               double recoveredValue347 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2022_;
               recoveredValue344[recoveredValue346] = recoveredValue347;
               double[] recoveredValue348 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue349 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue350 = (recoveredValue349 + 2);
               double[] recoveredValue351 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue352 = recoveredValue351[0];
               recoveredValue348[recoveredValue350] = recoveredValue352;
               double[] recoveredValue353 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue354 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue355 = (recoveredValue354 + 3);
               double[] recoveredValue356 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue357 = recoveredValue356[1];
               recoveredValue353[recoveredValue355] = recoveredValue357;
               double[] recoveredValue358 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue359 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue360 = (recoveredValue359 + 4);
               double[] recoveredValue361 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue362 = recoveredValue361[2];
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u2019_ = recoveredValue362;
               recoveredValue358[recoveredValue360] = recoveredValue362;
               double[] recoveredValue363 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue364 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue365 = (recoveredValue364 + 5);
               double[] recoveredValue366 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue367 = recoveredValue366[3];
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u2022_ = recoveredValue367;
               recoveredValue363[recoveredValue365] = recoveredValue367;
               
               break joinrecoveredValue332;
            }
            }
            int[] recoveredValue369 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2021_;
            int recoveredValue370 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
            int recoveredValue371 = recoveredValue369[recoveredValue370];
            int recoveredValue372 = recoveredValue371;
            int recoveredValue373 = (int)(recoveredValue372);
            int recoveredValue374 = (int)(recoveredValue371);
            looprecoveredValue375: while (true) {
               int recoveredValue376 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A9_;
               if (recoveredValue374 >= recoveredValue376) {
                  int recoveredValue377 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                  int recoveredValue378 = (recoveredValue377 + 4);
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue378;
                  int recoveredValue379 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                  int recoveredValue380 = (recoveredValue379 - 1);
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_ = recoveredValue380;
                  int recoveredValue381 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                  int recoveredValue382 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
                  joinrecoveredValue383: {
            if (recoveredValue381 < recoveredValue382) {
                     
                     break joinrecoveredValue383;
                  } else {
                     int recoveredValue385 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                     int recoveredValue386 = (recoveredValue385 & 128);
                     if (recoveredValue386 == 128) {
                        int recoveredValue387 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                        int recoveredValue388 = (recoveredValue387 | 128);
                        ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue388;
                        ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                        
                        break joinrecoveredValue383;
                     } else {
                        boolean recoveredValue390 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_;
                        if ((recoveredValue390 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue383;
                        } else {
                           int recoveredValue392 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                           int recoveredValue393 = (recoveredValue392 | 128);
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue393;
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                           
                           break joinrecoveredValue383;
                        }
                     }
                  }
                  }
                  return;
               } else {
                  double[] recoveredValue395 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                  int recoveredValue396 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                  double recoveredValue397 = java.awt.geom.QuadCurve2D.getFlatnessSq((double[])(recoveredValue395), (int)(recoveredValue396));
                  double recoveredValue398 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201C_;
                  int recoveredValue399 = (recoveredValue397 < recoveredValue398 ? -1 : recoveredValue397 == recoveredValue398 ? 0 : 1);
                  if (recoveredValue399 >= 0) {
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u322B__u20E1__u2020__uFEFF__u2014_((int)(4));
                     double[] recoveredValue400 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                     int recoveredValue401 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     double[] recoveredValue402 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                     int recoveredValue403 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue404 = (recoveredValue403 - 4);
                     double[] recoveredValue405 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                     int recoveredValue406 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     java.awt.geom.QuadCurve2D.subdivide((double[])(recoveredValue400), (int)(recoveredValue401), (double[])(recoveredValue402), (int)(recoveredValue404), (double[])(recoveredValue405), (int)(recoveredValue406));
                     int recoveredValue407 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue408 = recoveredValue373 + (1);
                     int recoveredValue409 = (recoveredValue407 - 4);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue409;
                     int[] recoveredValue410 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2021_;
                     int recoveredValue411 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     recoveredValue410[recoveredValue411] = recoveredValue408;
                     int recoveredValue412 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     int recoveredValue413 = (recoveredValue412 + 1);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_ = recoveredValue413;
                     int[] recoveredValue414 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2021_;
                     int recoveredValue415 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     recoveredValue414[recoveredValue415] = recoveredValue408;
                     int recoveredValue416 = (int)(recoveredValue408);
                     int recoveredValue417 = (int)(recoveredValue408);
                     recoveredValue373 = recoveredValue416;
                     recoveredValue374 = recoveredValue417;
                     continue looprecoveredValue375;
                  } else {
                     int recoveredValue418 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue419 = (recoveredValue418 + 4);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue419;
                     int recoveredValue420 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     int recoveredValue421 = (recoveredValue420 - 1);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_ = recoveredValue421;
                     int recoveredValue422 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue423 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
                     joinrecoveredValue424: {
               if (recoveredValue422 < recoveredValue423) {
                        
                        break joinrecoveredValue424;
                     } else {
                        int recoveredValue426 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                        int recoveredValue427 = (recoveredValue426 & 128);
                        if (recoveredValue427 == 128) {
                           int recoveredValue428 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                           int recoveredValue429 = (recoveredValue428 | 128);
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue429;
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                           
                           break joinrecoveredValue424;
                        } else {
                           boolean recoveredValue431 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_;
                           if ((recoveredValue431 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue424;
                           } else {
                              int recoveredValue433 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                              int recoveredValue434 = (recoveredValue433 | 128);
                              ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue434;
                              ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                              
                              break joinrecoveredValue424;
                           }
                        }
                     }
                     }
                     return;
                  }
               }
            }
            }
            case 3: {
            int recoveredValue436 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
            int recoveredValue437 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
            joinrecoveredValue438: {
      if (recoveredValue436 < recoveredValue437) {
               
               break joinrecoveredValue438;
            } else {
               double[] recoveredValue440 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue441 = recoveredValue440.length;
               int recoveredValue442 = (recoveredValue441 - 8);
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue442;
               double[] recoveredValue443 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue444 = recoveredValue443.length;
               int recoveredValue445 = (recoveredValue444 - 2);
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_ = recoveredValue445;
               double[] recoveredValue446 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue447 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue448 = (recoveredValue447 + 0);
               double recoveredValue449 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2019_;
               recoveredValue446[recoveredValue448] = recoveredValue449;
               double[] recoveredValue450 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue451 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue452 = (recoveredValue451 + 1);
               double recoveredValue453 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2022_;
               recoveredValue450[recoveredValue452] = recoveredValue453;
               double[] recoveredValue454 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue455 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue456 = (recoveredValue455 + 2);
               double[] recoveredValue457 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue458 = recoveredValue457[0];
               recoveredValue454[recoveredValue456] = recoveredValue458;
               double[] recoveredValue459 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue460 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue461 = (recoveredValue460 + 3);
               double[] recoveredValue462 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue463 = recoveredValue462[1];
               recoveredValue459[recoveredValue461] = recoveredValue463;
               double[] recoveredValue464 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue465 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue466 = (recoveredValue465 + 4);
               double[] recoveredValue467 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue468 = recoveredValue467[2];
               recoveredValue464[recoveredValue466] = recoveredValue468;
               double[] recoveredValue469 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue470 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue471 = (recoveredValue470 + 5);
               double[] recoveredValue472 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue473 = recoveredValue472[3];
               recoveredValue469[recoveredValue471] = recoveredValue473;
               double[] recoveredValue474 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue475 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue476 = (recoveredValue475 + 6);
               double[] recoveredValue477 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue478 = recoveredValue477[4];
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u2019_ = recoveredValue478;
               recoveredValue474[recoveredValue476] = recoveredValue478;
               double[] recoveredValue479 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               int recoveredValue480 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
               int recoveredValue481 = (recoveredValue480 + 7);
               double[] recoveredValue482 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
               double recoveredValue483 = recoveredValue482[5];
               ((com.spire.presentation.packages.sprlbga)(this)).spr_u2022_ = recoveredValue483;
               recoveredValue479[recoveredValue481] = recoveredValue483;
               
               break joinrecoveredValue438;
            }
            }
            int[] recoveredValue485 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2021_;
            int recoveredValue486 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
            int recoveredValue487 = recoveredValue485[recoveredValue486];
            int recoveredValue488 = recoveredValue487;
            int recoveredValue489 = (int)(recoveredValue488);
            int recoveredValue490 = (int)(recoveredValue487);
            looprecoveredValue491: while (true) {
               int recoveredValue492 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A9_;
               if (recoveredValue490 >= recoveredValue492) {
                  int recoveredValue493 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                  int recoveredValue494 = (recoveredValue493 + 6);
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue494;
                  int recoveredValue495 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                  int recoveredValue496 = (recoveredValue495 - 1);
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_ = recoveredValue496;
                  int recoveredValue497 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                  int recoveredValue498 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
                  joinrecoveredValue499: {
            if (recoveredValue497 < recoveredValue498) {
                     
                     break joinrecoveredValue499;
                  } else {
                     int recoveredValue501 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                     int recoveredValue502 = (recoveredValue501 & 128);
                     if (recoveredValue502 == 128) {
                        int recoveredValue503 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                        int recoveredValue504 = (recoveredValue503 | 128);
                        ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue504;
                        ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                        
                        break joinrecoveredValue499;
                     } else {
                        boolean recoveredValue506 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_;
                        if ((recoveredValue506 ? 1 : 0) == 0) {
                           
                           break joinrecoveredValue499;
                        } else {
                           int recoveredValue508 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                           int recoveredValue509 = (recoveredValue508 | 128);
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue509;
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                           
                           break joinrecoveredValue499;
                        }
                     }
                  }
                  }
                  return;
               } else {
                  double[] recoveredValue511 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                  int recoveredValue512 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                  double recoveredValue513 = java.awt.geom.CubicCurve2D.getFlatnessSq((double[])(recoveredValue511), (int)(recoveredValue512));
                  double recoveredValue514 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201C_;
                  int recoveredValue515 = (recoveredValue513 < recoveredValue514 ? -1 : recoveredValue513 == recoveredValue514 ? 0 : 1);
                  if (recoveredValue515 >= 0) {
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u322B__u20E1__u2020__uFEFF__u2014_((int)(6));
                     double[] recoveredValue516 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                     int recoveredValue517 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     double[] recoveredValue518 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                     int recoveredValue519 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue520 = (recoveredValue519 - 6);
                     double[] recoveredValue521 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00B6_;
                     int recoveredValue522 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     java.awt.geom.CubicCurve2D.subdivide((double[])(recoveredValue516), (int)(recoveredValue517), (double[])(recoveredValue518), (int)(recoveredValue520), (double[])(recoveredValue521), (int)(recoveredValue522));
                     int recoveredValue523 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue524 = recoveredValue489 + (1);
                     int recoveredValue525 = (recoveredValue523 - 6);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue525;
                     int[] recoveredValue526 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2021_;
                     int recoveredValue527 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     recoveredValue526[recoveredValue527] = recoveredValue524;
                     int recoveredValue528 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     int recoveredValue529 = (recoveredValue528 + 1);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_ = recoveredValue529;
                     int[] recoveredValue530 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2021_;
                     int recoveredValue531 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     recoveredValue530[recoveredValue531] = recoveredValue524;
                     int recoveredValue532 = (int)(recoveredValue524);
                     int recoveredValue533 = (int)(recoveredValue524);
                     recoveredValue489 = recoveredValue532;
                     recoveredValue490 = recoveredValue533;
                     continue looprecoveredValue491;
                  } else {
                     int recoveredValue534 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue535 = (recoveredValue534 + 6);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = recoveredValue535;
                     int recoveredValue536 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_;
                     int recoveredValue537 = (recoveredValue536 - 1);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2018_ = recoveredValue537;
                     int recoveredValue538 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
                     int recoveredValue539 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
                     joinrecoveredValue540: {
               if (recoveredValue538 < recoveredValue539) {
                        
                        break joinrecoveredValue540;
                     } else {
                        int recoveredValue542 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                        int recoveredValue543 = (recoveredValue542 & 128);
                        if (recoveredValue543 == 128) {
                           int recoveredValue544 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                           int recoveredValue545 = (recoveredValue544 | 128);
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue545;
                           ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                           
                           break joinrecoveredValue540;
                        } else {
                           boolean recoveredValue547 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_;
                           if ((recoveredValue547 ? 1 : 0) == 0) {
                              
                              break joinrecoveredValue540;
                           } else {
                              int recoveredValue549 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                              int recoveredValue550 = (recoveredValue549 | 128);
                              ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue550;
                              ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                              
                              break joinrecoveredValue540;
                           }
                        }
                     }
                     }
                     return;
                  }
               }
            }
            }
            case 4: case 128: {
            double recoveredValue552 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2046_;
            ((com.spire.presentation.packages.sprlbga)(this)).spr_u2019_ = recoveredValue552;
            double recoveredValue553 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00AE_;
            ((com.spire.presentation.packages.sprlbga)(this)).spr_u2022_ = recoveredValue553;
            ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_ = 0;
            ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_ = 0;
            int recoveredValue554 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
            int recoveredValue555 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
            joinrecoveredValue556: {
      if (recoveredValue554 < recoveredValue555) {
               
               break joinrecoveredValue556;
            } else {
               int recoveredValue558 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
               int recoveredValue559 = (recoveredValue558 & 128);
               if (recoveredValue559 == 128) {
                  int recoveredValue560 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                  int recoveredValue561 = (recoveredValue560 | 128);
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue561;
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                  
                  break joinrecoveredValue556;
               } else {
                  boolean recoveredValue563 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_;
                  if ((recoveredValue563 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue556;
                  } else {
                     int recoveredValue565 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                     int recoveredValue566 = (recoveredValue565 | 128);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue566;
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                     
                     break joinrecoveredValue556;
                  }
               }
            }
            }
            return;
            }
            default: {
            int recoveredValue568 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2122_;
            int recoveredValue569 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u201D_;
            joinrecoveredValue570: {
      if (recoveredValue568 < recoveredValue569) {
               
               break joinrecoveredValue570;
            } else {
               int recoveredValue572 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
               int recoveredValue573 = (recoveredValue572 & 128);
               if (recoveredValue573 == 128) {
                  int recoveredValue574 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                  int recoveredValue575 = (recoveredValue574 | 128);
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue575;
                  ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                  
                  break joinrecoveredValue570;
               } else {
                  boolean recoveredValue577 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_;
                  if ((recoveredValue577 ? 1 : 0) == 0) {
                     
                     break joinrecoveredValue570;
                  } else {
                     int recoveredValue579 = ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_;
                     int recoveredValue580 = (recoveredValue579 | 128);
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u00A7_ = recoveredValue580;
                     ((com.spire.presentation.packages.sprlbga)(this)).spr_u2031_ = ((0 & 1) != 0);
                     
                     break joinrecoveredValue570;
                  }
               }
            }
            }
            return;
            }
         }
      }
   }
}
