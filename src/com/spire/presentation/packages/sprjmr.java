package com.spire.presentation.packages;

public class sprjmr {
   private double spr_u203C_;
   private double spr_u201D_;
   private double spr_u2031_;

   public double spr_u2242__u232E_/* $VF was: spr≂⌮ */() {
      return this.spr_u203C_;
   }

   public double[] spr_u2591__u253C_/* $VF was: spr░┼ */(int i, boolean j, double[] adouble) {
      double a = this.spr_u2031_;
      double d1;
      boolean flag;
      if (this.spr_u201D_ > 0.0) {
         d1 = a + this.spr_u201D_;
         flag = (boolean)j;
      } else {
         d1 = (a = sprynr.spr_u00AC__u253D_/* $VF was: spr¬┽ */(this.spr_u201D_ + a, false)) - this.spr_u201D_;
         flag = (boolean)j;
      }

      int k = flag ? i - 1 : i;
      sprwvn sprwvn = new sprwvn();
      if (j) {
         sprwvn.add(Double.NaN);
      }

      if (k > 0) {
         double d2 = d1 - a;
         adouble[0] = Math.abs(this.spr_u201D_) != 360.0 && k != 1 ? d2 / (k - 1) : d2 / k;

         int ax;
         for (int l1 = ax = 0; l1 < k; l1 = ax) {
            sprwvn.add(sprynr.spr_u00AC__u253D_/* $VF was: spr¬┽ */(a, false));
            ax++;
            a += adouble[0];
         }

         if (this.spr_u201D_ < 0.0) {
            double[] adouble2 = new double[sprwvn.size()];
            boolean flag1 = true;
            double[] adouble1 = adouble2;
            int i1 = 0;
            if (j) {
               boolean flag2 = false;
               double d3 = new Double(sprwvn.get(0).toString());
               i1++;
               adouble1[0] = d3;
            }

            if (this.spr_u201D_ == -360.0) {
               int j2 = i1;
               double d4 = new Double(sprwvn.get(i1).toString());
               i1++;
               adouble1[j2] = d4;
            }

            int j1 = adouble1.length - 1;

            int axx;
            for (int i2 = axx = i1; i2 < adouble1.length; i2 = ++axx) {
               double d5 = new Double(sprwvn.get(j1).toString());
               j1--;
               adouble1[axx] = d5;
            }

            return adouble1;
         }
      } else {
         adouble[0] = 0.0;
      }

      return sprsgq.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u2538__u2531_/* $VF was: spr┸┱ */(sprwvn.toArray());
   }

   public sprjmr(double d0, double d1, double d2, double d3, boolean i) {
      this.spr_u2031_ = d2 - 90.0;
      if (this.spr_u2031_ < 0.0) {
         this.spr_u2031_ += 360.0;
      }

      this.spr_u201D_ = d3;
      sprrnr a = spr_u2585__u253C_/* $VF was: spr▅┼ */(spr_u2524__u253D_/* $VF was: spr┤┽ */(this.spr_u2031_, this.spr_u201D_), (boolean)i);
      this.spr_u203C_ = Math.min(
         d0 / (a.spr_u222B__u00AC_/* $VF was: spr∫¬ */() != 0.0 ? a.spr_u222B__u00AC_/* $VF was: spr∫¬ */() : 1.0),
         d1 / (a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() != 0.0 ? a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() : 1.0)
      );
   }

   private static double[] spr_u2524__u253D_(double arg0, double arg1) {
      int recoveredValue0 = (arg1 > 360.0D ? 1 : arg1 == 360.0D ? 0 : -1);
      if (recoveredValue0 != 0) {
         com.spire.presentation.packages.sprwvn recoveredValue2 = new com.spire.presentation.packages.sprwvn();
         com.spire.presentation.packages.sprwvn recoveredValue3 = recoveredValue2;
         int recoveredValue4 = (arg1 > 0.0D ? 1 : arg1 == 0.0D ? 0 : -1);
         if (recoveredValue4 <= 0) {
            double recoveredValue5 = (arg1 + arg0);
            double recoveredValue6 = com.spire.presentation.packages.sprynr.spr_u00AC__u253D_((double)(recoveredValue5), (boolean)(((0 & 1) != 0)));
            double recoveredValue7 = recoveredValue6;
            double recoveredValue8 = (recoveredValue6 - arg1);
            double recoveredValue9 = recoveredValue8;
            java.lang.Double recoveredValue10 = java.lang.Double.valueOf((double)(recoveredValue7));
            boolean recoveredValue11 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).add((java.lang.Object)(recoveredValue10));
            double recoveredValue12 = (double)(recoveredValue7);
            double recoveredValue13 = (double)(recoveredValue7);
            looprecoveredValue14: while (true) {
               int recoveredValue15 = (recoveredValue13 < recoveredValue9 ? -1 : recoveredValue13 == recoveredValue9 ? 0 : 1);
               if (recoveredValue15 >= 0) {
                  double recoveredValue16 = com.spire.presentation.packages.sprynr.spr_u00AC__u253D_((double)(recoveredValue9), (boolean)(((0 & 1) != 0)));
                  double recoveredValue17 = recoveredValue16;
                  java.lang.Double recoveredValue18 = java.lang.Double.valueOf((double)(recoveredValue17));
                  boolean recoveredValue19 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).contains((java.lang.Object)(recoveredValue18));
                  if ((recoveredValue19 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprsgq recoveredValue20 = com.spire.presentation.packages.sprsgq.spr_u232C__u2527_();
                     java.lang.Object[] recoveredValue21 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).toArray();
                     double[] recoveredValue22 = ((com.spire.presentation.packages.sprsgq)(recoveredValue20)).spr_u2538__u2531_((java.lang.Object[])(recoveredValue21));
                     return (double[])(recoveredValue22);
                  } else {
                     double recoveredValue23 = com.spire.presentation.packages.sprynr.spr_u00AC__u253D_((double)(recoveredValue17), (boolean)(((0 & 1) != 0)));
                     java.lang.Double recoveredValue24 = java.lang.Double.valueOf((double)(recoveredValue23));
                     boolean recoveredValue25 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).add((java.lang.Object)(recoveredValue24));
                     com.spire.presentation.packages.sprsgq recoveredValue26 = com.spire.presentation.packages.sprsgq.spr_u232C__u2527_();
                     java.lang.Object[] recoveredValue27 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).toArray();
                     double[] recoveredValue28 = ((com.spire.presentation.packages.sprsgq)(recoveredValue26)).spr_u2538__u2531_((java.lang.Object[])(recoveredValue27));
                     return (double[])(recoveredValue28);
                  }
               } else {
                  double recoveredValue29 = com.spire.presentation.packages.sprynr.spr_u00AC__u253D_((double)(recoveredValue12), (boolean)(((0 & 1) != 0)));
                  double recoveredValue30 = com.spire.presentation.packages.sprjmr.spr_u21A0__u253D_((double)(recoveredValue29));
                  double recoveredValue31 = recoveredValue30;
                  int recoveredValue32 = (recoveredValue12 > 360.0D ? 1 : recoveredValue12 == 360.0D ? 0 : -1);
                  if (recoveredValue32 <= 0) {
                     double recoveredValue33 = (double)(0);
                     double recoveredValue34 = (recoveredValue33 + recoveredValue31);
                     double recoveredValue35 = com.spire.presentation.packages.sprynr.spr_u00AC__u253D_((double)(recoveredValue9), (boolean)(((1 & 1) != 0)));
                     int recoveredValue36 = (recoveredValue34 < recoveredValue35 ? -1 : recoveredValue34 == recoveredValue35 ? 0 : 1);
                     if (recoveredValue36 >= 0) {
                        double recoveredValue37 = (recoveredValue12 + 90.0D);
                        double recoveredValue38 = recoveredValue37;
                        double recoveredValue39 = (double)(recoveredValue38);
                        double recoveredValue40 = (double)(recoveredValue37);
                        recoveredValue12 = recoveredValue39;
                        recoveredValue13 = recoveredValue40;
                        continue looprecoveredValue14;
                     } else {
                        java.lang.Double recoveredValue41 = java.lang.Double.valueOf((double)(recoveredValue31));
                        boolean recoveredValue42 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).contains((java.lang.Object)(recoveredValue41));
                        if ((recoveredValue42 ? 1 : 0) != 0) {
                           double recoveredValue43 = (recoveredValue12 + 90.0D);
                           double recoveredValue44 = recoveredValue43;
                           double recoveredValue45 = (double)(recoveredValue44);
                           double recoveredValue46 = (double)(recoveredValue43);
                           recoveredValue12 = recoveredValue45;
                           recoveredValue13 = recoveredValue46;
                           continue looprecoveredValue14;
                        } else {
                           java.lang.Double recoveredValue47 = java.lang.Double.valueOf((double)(recoveredValue31));
                           boolean recoveredValue48 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).add((java.lang.Object)(recoveredValue47));
                           double recoveredValue49 = (recoveredValue12 + 90.0D);
                           double recoveredValue50 = recoveredValue49;
                           double recoveredValue51 = (double)(recoveredValue50);
                           double recoveredValue52 = (double)(recoveredValue49);
                           recoveredValue12 = recoveredValue51;
                           recoveredValue13 = recoveredValue52;
                           continue looprecoveredValue14;
                        }
                     }
                  } else {
                     double recoveredValue53 = (double)(360);
                     double recoveredValue54 = (recoveredValue53 + recoveredValue31);
                     double recoveredValue55 = com.spire.presentation.packages.sprynr.spr_u00AC__u253D_((double)(recoveredValue9), (boolean)(((1 & 1) != 0)));
                     int recoveredValue56 = (recoveredValue54 < recoveredValue55 ? -1 : recoveredValue54 == recoveredValue55 ? 0 : 1);
                     if (recoveredValue56 >= 0) {
                        double recoveredValue57 = (recoveredValue12 + 90.0D);
                        double recoveredValue58 = recoveredValue57;
                        double recoveredValue59 = (double)(recoveredValue58);
                        double recoveredValue60 = (double)(recoveredValue57);
                        recoveredValue12 = recoveredValue59;
                        recoveredValue13 = recoveredValue60;
                        continue looprecoveredValue14;
                     } else {
                        java.lang.Double recoveredValue61 = java.lang.Double.valueOf((double)(recoveredValue31));
                        boolean recoveredValue62 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).contains((java.lang.Object)(recoveredValue61));
                        if ((recoveredValue62 ? 1 : 0) != 0) {
                           double recoveredValue63 = (recoveredValue12 + 90.0D);
                           double recoveredValue64 = recoveredValue63;
                           double recoveredValue65 = (double)(recoveredValue64);
                           double recoveredValue66 = (double)(recoveredValue63);
                           recoveredValue12 = recoveredValue65;
                           recoveredValue13 = recoveredValue66;
                           continue looprecoveredValue14;
                        } else {
                           java.lang.Double recoveredValue67 = java.lang.Double.valueOf((double)(recoveredValue31));
                           boolean recoveredValue68 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).add((java.lang.Object)(recoveredValue67));
                           double recoveredValue69 = (recoveredValue12 + 90.0D);
                           double recoveredValue70 = recoveredValue69;
                           double recoveredValue71 = (double)(recoveredValue70);
                           double recoveredValue72 = (double)(recoveredValue69);
                           recoveredValue12 = recoveredValue71;
                           recoveredValue13 = recoveredValue72;
                           continue looprecoveredValue14;
                        }
                     }
                  }
               }
            }
         } else {
            double recoveredValue73 = (arg0 + arg1);
            double recoveredValue74 = recoveredValue73;
            java.lang.Double recoveredValue75 = java.lang.Double.valueOf((double)(arg0));
            boolean recoveredValue76 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).add((java.lang.Object)(recoveredValue75));
            double recoveredValue77 = (double)(arg0);
            double recoveredValue78 = (double)(arg0);
            looprecoveredValue79: while (true) {
               int recoveredValue80 = (recoveredValue78 < recoveredValue74 ? -1 : recoveredValue78 == recoveredValue74 ? 0 : 1);
               if (recoveredValue80 >= 0) {
                  double recoveredValue81 = com.spire.presentation.packages.sprynr.spr_u00AC__u253D_((double)(recoveredValue74), (boolean)(((0 & 1) != 0)));
                  double recoveredValue82 = recoveredValue81;
                  java.lang.Double recoveredValue83 = java.lang.Double.valueOf((double)(recoveredValue82));
                  boolean recoveredValue84 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).contains((java.lang.Object)(recoveredValue83));
                  if ((recoveredValue84 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprsgq recoveredValue85 = com.spire.presentation.packages.sprsgq.spr_u232C__u2527_();
                     java.lang.Object[] recoveredValue86 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).toArray();
                     double[] recoveredValue87 = ((com.spire.presentation.packages.sprsgq)(recoveredValue85)).spr_u2538__u2531_((java.lang.Object[])(recoveredValue86));
                     return (double[])(recoveredValue87);
                  } else {
                     double recoveredValue88 = com.spire.presentation.packages.sprynr.spr_u00AC__u253D_((double)(recoveredValue82), (boolean)(((0 & 1) != 0)));
                     java.lang.Double recoveredValue89 = java.lang.Double.valueOf((double)(recoveredValue88));
                     boolean recoveredValue90 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).add((java.lang.Object)(recoveredValue89));
                     com.spire.presentation.packages.sprsgq recoveredValue91 = com.spire.presentation.packages.sprsgq.spr_u232C__u2527_();
                     java.lang.Object[] recoveredValue92 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).toArray();
                     double[] recoveredValue93 = ((com.spire.presentation.packages.sprsgq)(recoveredValue91)).spr_u2538__u2531_((java.lang.Object[])(recoveredValue92));
                     return (double[])(recoveredValue93);
                  }
               } else {
                  double recoveredValue94 = com.spire.presentation.packages.sprynr.spr_u00AC__u253D_((double)(recoveredValue77), (boolean)(((0 & 1) != 0)));
                  double recoveredValue95 = com.spire.presentation.packages.sprjmr.spr_u21A0__u253D_((double)(recoveredValue94));
                  double recoveredValue96 = recoveredValue95;
                  int recoveredValue97 = (recoveredValue77 > 360.0D ? 1 : recoveredValue77 == 360.0D ? 0 : -1);
                  if (recoveredValue97 <= 0) {
                     double recoveredValue98 = (double)(0);
                     double recoveredValue99 = (recoveredValue98 + recoveredValue96);
                     double recoveredValue100 = com.spire.presentation.packages.sprynr.spr_u00AC__u253D_((double)(recoveredValue74), (boolean)(((1 & 1) != 0)));
                     int recoveredValue101 = (recoveredValue99 < recoveredValue100 ? -1 : recoveredValue99 == recoveredValue100 ? 0 : 1);
                     if (recoveredValue101 >= 0) {
                        double recoveredValue102 = (recoveredValue77 + 90.0D);
                        double recoveredValue103 = recoveredValue102;
                        double recoveredValue104 = (double)(recoveredValue103);
                        double recoveredValue105 = (double)(recoveredValue102);
                        recoveredValue77 = recoveredValue104;
                        recoveredValue78 = recoveredValue105;
                        continue looprecoveredValue79;
                     } else {
                        java.lang.Double recoveredValue106 = java.lang.Double.valueOf((double)(recoveredValue96));
                        boolean recoveredValue107 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).contains((java.lang.Object)(recoveredValue106));
                        if ((recoveredValue107 ? 1 : 0) != 0) {
                           double recoveredValue108 = (recoveredValue77 + 90.0D);
                           double recoveredValue109 = recoveredValue108;
                           double recoveredValue110 = (double)(recoveredValue109);
                           double recoveredValue111 = (double)(recoveredValue108);
                           recoveredValue77 = recoveredValue110;
                           recoveredValue78 = recoveredValue111;
                           continue looprecoveredValue79;
                        } else {
                           java.lang.Double recoveredValue112 = java.lang.Double.valueOf((double)(recoveredValue96));
                           boolean recoveredValue113 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).add((java.lang.Object)(recoveredValue112));
                           double recoveredValue114 = (recoveredValue77 + 90.0D);
                           double recoveredValue115 = recoveredValue114;
                           double recoveredValue116 = (double)(recoveredValue115);
                           double recoveredValue117 = (double)(recoveredValue114);
                           recoveredValue77 = recoveredValue116;
                           recoveredValue78 = recoveredValue117;
                           continue looprecoveredValue79;
                        }
                     }
                  } else {
                     double recoveredValue118 = (double)(360);
                     double recoveredValue119 = (recoveredValue118 + recoveredValue96);
                     double recoveredValue120 = com.spire.presentation.packages.sprynr.spr_u00AC__u253D_((double)(recoveredValue74), (boolean)(((1 & 1) != 0)));
                     int recoveredValue121 = (recoveredValue119 < recoveredValue120 ? -1 : recoveredValue119 == recoveredValue120 ? 0 : 1);
                     if (recoveredValue121 >= 0) {
                        double recoveredValue122 = (recoveredValue77 + 90.0D);
                        double recoveredValue123 = recoveredValue122;
                        double recoveredValue124 = (double)(recoveredValue123);
                        double recoveredValue125 = (double)(recoveredValue122);
                        recoveredValue77 = recoveredValue124;
                        recoveredValue78 = recoveredValue125;
                        continue looprecoveredValue79;
                     } else {
                        java.lang.Double recoveredValue126 = java.lang.Double.valueOf((double)(recoveredValue96));
                        boolean recoveredValue127 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).contains((java.lang.Object)(recoveredValue126));
                        if ((recoveredValue127 ? 1 : 0) != 0) {
                           double recoveredValue128 = (recoveredValue77 + 90.0D);
                           double recoveredValue129 = recoveredValue128;
                           double recoveredValue130 = (double)(recoveredValue129);
                           double recoveredValue131 = (double)(recoveredValue128);
                           recoveredValue77 = recoveredValue130;
                           recoveredValue78 = recoveredValue131;
                           continue looprecoveredValue79;
                        } else {
                           java.lang.Double recoveredValue132 = java.lang.Double.valueOf((double)(recoveredValue96));
                           boolean recoveredValue133 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3)).add((java.lang.Object)(recoveredValue132));
                           double recoveredValue134 = (recoveredValue77 + 90.0D);
                           double recoveredValue135 = recoveredValue134;
                           double recoveredValue136 = (double)(recoveredValue135);
                           double recoveredValue137 = (double)(recoveredValue134);
                           recoveredValue77 = recoveredValue136;
                           recoveredValue78 = recoveredValue137;
                           continue looprecoveredValue79;
                        }
                     }
                  }
               }
            }
         }
      } else {
         double[] recoveredValue138 = new double[1];
         recoveredValue138[0] = arg0;
         return (double[])(recoveredValue138);
      }
   }

   private static double spr_u21A0__u253D_(double arg0) {
      int recoveredValue0 = (arg0 > 0.0D ? 1 : arg0 == 0.0D ? 0 : -1);
      if (recoveredValue0 != 0) {
         int recoveredValue1 = (arg0 > 0.0D ? 1 : arg0 == 0.0D ? 0 : -1);
         if (recoveredValue1 <= 0) {
            int recoveredValue2 = (arg0 > 90.0D ? 1 : arg0 == 90.0D ? 0 : -1);
            if (recoveredValue2 <= 0) {
               int recoveredValue3 = (arg0 > 180.0D ? 1 : arg0 == 180.0D ? 0 : -1);
               if (recoveredValue3 <= 0) {
                  return (double)(360.0D);
               } else {
                  int recoveredValue4 = (arg0 < 270.0D ? -1 : arg0 == 270.0D ? 0 : 1);
                  if (recoveredValue4 > 0) {
                     return (double)(360.0D);
                  } else {
                     return (double)(270.0D);
                  }
               }
            } else {
               int recoveredValue5 = (arg0 < 180.0D ? -1 : arg0 == 180.0D ? 0 : 1);
               if (recoveredValue5 > 0) {
                  int recoveredValue6 = (arg0 > 180.0D ? 1 : arg0 == 180.0D ? 0 : -1);
                  if (recoveredValue6 <= 0) {
                     return (double)(360.0D);
                  } else {
                     int recoveredValue7 = (arg0 < 270.0D ? -1 : arg0 == 270.0D ? 0 : 1);
                     if (recoveredValue7 > 0) {
                        return (double)(360.0D);
                     } else {
                        return (double)(270.0D);
                     }
                  }
               } else {
                  return (double)(180.0D);
               }
            }
         } else {
            int recoveredValue8 = (arg0 < 90.0D ? -1 : arg0 == 90.0D ? 0 : 1);
            if (recoveredValue8 > 0) {
               int recoveredValue9 = (arg0 > 90.0D ? 1 : arg0 == 90.0D ? 0 : -1);
               if (recoveredValue9 <= 0) {
                  int recoveredValue10 = (arg0 > 180.0D ? 1 : arg0 == 180.0D ? 0 : -1);
                  if (recoveredValue10 <= 0) {
                     return (double)(360.0D);
                  } else {
                     int recoveredValue11 = (arg0 < 270.0D ? -1 : arg0 == 270.0D ? 0 : 1);
                     if (recoveredValue11 > 0) {
                        return (double)(360.0D);
                     } else {
                        return (double)(270.0D);
                     }
                  }
               } else {
                  int recoveredValue12 = (arg0 < 180.0D ? -1 : arg0 == 180.0D ? 0 : 1);
                  if (recoveredValue12 > 0) {
                     int recoveredValue13 = (arg0 > 180.0D ? 1 : arg0 == 180.0D ? 0 : -1);
                     if (recoveredValue13 <= 0) {
                        return (double)(360.0D);
                     } else {
                        int recoveredValue14 = (arg0 < 270.0D ? -1 : arg0 == 270.0D ? 0 : 1);
                        if (recoveredValue14 > 0) {
                           return (double)(360.0D);
                        } else {
                           return (double)(270.0D);
                        }
                     }
                  } else {
                     return (double)(180.0D);
                  }
               }
            } else {
               return (double)(90.0D);
            }
         }
      } else {
         return (double)(arg0);
      }
   }

   private static com.spire.presentation.packages.sprrnr spr_u2585__u253C_(double[] arg0, boolean arg1) {
      com.spire.presentation.packages.sprrnr recoveredValue1 = new com.spire.presentation.packages.sprrnr((double)(0.0D), (double)(0.0D), (double)(0.0D), (double)(0.0D));
      com.spire.presentation.packages.sprrnr recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprgpr recoveredValue10 = new com.spire.presentation.packages.sprgpr((double)((java.lang.Math.cos((double)((com.spire.presentation.packages.sprynr.spr_u2444__u253C_((double)((arg0[0])))))))), (double)((java.lang.Math.sin((double)((com.spire.presentation.packages.sprynr.spr_u2444__u253C_((double)((arg0[0])))))))));
      com.spire.presentation.packages.sprgpr recoveredValue11 = recoveredValue10;
      int recoveredValue12 = 1;
      com.spire.presentation.packages.sprrnr recoveredValue13 = (com.spire.presentation.packages.sprrnr)(recoveredValue2);
      com.spire.presentation.packages.sprgpr recoveredValue14 = (com.spire.presentation.packages.sprgpr)(recoveredValue11);
      int recoveredValue15 = (int)(recoveredValue12);
      int recoveredValue16 = (int)(1);
      looprecoveredValue17: while (true) {
         int recoveredValue18 = arg0.length;
         if (recoveredValue16 >= recoveredValue18) {
            return (com.spire.presentation.packages.sprrnr)(recoveredValue13);
         } else {
            com.spire.presentation.packages.sprgpr recoveredValue26 = new com.spire.presentation.packages.sprgpr((double)((java.lang.Math.cos((double)((com.spire.presentation.packages.sprynr.spr_u2444__u253C_((double)((arg0[recoveredValue15])))))))), (double)((java.lang.Math.sin((double)((com.spire.presentation.packages.sprynr.spr_u2444__u253C_((double)((arg0[recoveredValue15])))))))));
            com.spire.presentation.packages.sprgpr recoveredValue27 = recoveredValue26;
            if (recoveredValue15 != 1) {
               com.spire.presentation.packages.sprrnr recoveredValue33 = new com.spire.presentation.packages.sprrnr((double)((((com.spire.presentation.packages.sprgpr)(recoveredValue14)).spr_u2595__u253E_())), (double)((((com.spire.presentation.packages.sprgpr)(recoveredValue14)).spr_u3180__u253D_())), (double)((((com.spire.presentation.packages.sprgpr)(recoveredValue27)).spr_u2595__u253E_())), (double)((((com.spire.presentation.packages.sprgpr)(recoveredValue27)).spr_u3180__u253D_())));
               com.spire.presentation.packages.sprrnr recoveredValue34 = ((com.spire.presentation.packages.sprrnr)(recoveredValue13)).spr_u215F__u253D_((com.spire.presentation.packages.sprrnr)(recoveredValue33));
               com.spire.presentation.packages.sprgpr recoveredValue35 = recoveredValue27;
               int recoveredValue36 = recoveredValue15 + (1);
               com.spire.presentation.packages.sprrnr recoveredValue37 = (com.spire.presentation.packages.sprrnr)(recoveredValue13);
               com.spire.presentation.packages.sprgpr recoveredValue38 = (com.spire.presentation.packages.sprgpr)(recoveredValue35);
               int recoveredValue39 = (int)(recoveredValue36);
               int recoveredValue40 = (int)(recoveredValue36);
               recoveredValue13 = recoveredValue37;
               recoveredValue14 = recoveredValue38;
               recoveredValue15 = recoveredValue39;
               recoveredValue16 = recoveredValue40;
               continue looprecoveredValue17;
            } else {
               if ((arg1 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprrnr recoveredValue46 = new com.spire.presentation.packages.sprrnr((double)((((com.spire.presentation.packages.sprgpr)(recoveredValue14)).spr_u2595__u253E_())), (double)((((com.spire.presentation.packages.sprgpr)(recoveredValue14)).spr_u3180__u253D_())), (double)((((com.spire.presentation.packages.sprgpr)(recoveredValue27)).spr_u2595__u253E_())), (double)((((com.spire.presentation.packages.sprgpr)(recoveredValue27)).spr_u3180__u253D_())));
                  com.spire.presentation.packages.sprrnr recoveredValue47 = ((com.spire.presentation.packages.sprrnr)(recoveredValue13)).spr_u215F__u253D_((com.spire.presentation.packages.sprrnr)(recoveredValue46));
                  com.spire.presentation.packages.sprgpr recoveredValue48 = recoveredValue27;
                  int recoveredValue49 = recoveredValue15 + (1);
                  com.spire.presentation.packages.sprrnr recoveredValue50 = (com.spire.presentation.packages.sprrnr)(recoveredValue13);
                  com.spire.presentation.packages.sprgpr recoveredValue51 = (com.spire.presentation.packages.sprgpr)(recoveredValue48);
                  int recoveredValue52 = (int)(recoveredValue49);
                  int recoveredValue53 = (int)(recoveredValue49);
                  recoveredValue13 = recoveredValue50;
                  recoveredValue14 = recoveredValue51;
                  recoveredValue15 = recoveredValue52;
                  recoveredValue16 = recoveredValue53;
                  continue looprecoveredValue17;
               } else {
                  com.spire.presentation.packages.sprrnr recoveredValue59 = new com.spire.presentation.packages.sprrnr((double)((((com.spire.presentation.packages.sprgpr)(recoveredValue14)).spr_u2595__u253E_())), (double)((((com.spire.presentation.packages.sprgpr)(recoveredValue14)).spr_u3180__u253D_())), (double)((((com.spire.presentation.packages.sprgpr)(recoveredValue27)).spr_u2595__u253E_())), (double)((((com.spire.presentation.packages.sprgpr)(recoveredValue27)).spr_u3180__u253D_())));
                  com.spire.presentation.packages.sprrnr recoveredValue60 = recoveredValue59;
                  com.spire.presentation.packages.sprgpr recoveredValue61 = recoveredValue27;
                  int recoveredValue62 = recoveredValue15 + (1);
                  com.spire.presentation.packages.sprrnr recoveredValue63 = (com.spire.presentation.packages.sprrnr)(recoveredValue60);
                  com.spire.presentation.packages.sprgpr recoveredValue64 = (com.spire.presentation.packages.sprgpr)(recoveredValue61);
                  int recoveredValue65 = (int)(recoveredValue62);
                  int recoveredValue66 = (int)(recoveredValue62);
                  recoveredValue13 = recoveredValue63;
                  recoveredValue14 = recoveredValue64;
                  recoveredValue15 = recoveredValue65;
                  recoveredValue16 = recoveredValue66;
                  continue looprecoveredValue17;
               }
            }
         }
      }
   }
}
