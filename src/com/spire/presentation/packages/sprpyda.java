package com.spire.presentation.packages;

@sprrsa
public class sprpyda extends sprisq implements sproq {
   public void spr_u2550__u215E_/* $VF was: spr═⅞ */(spraxda[] aspraxda) {
      if (aspraxda == null) {
         throw new sprkyja("value");
      }

      int i;
      for (int j = i = 0; j < aspraxda.length; j = i) {
         this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(aspraxda[i++]);
      }
   }

   public void spr_u252C__u215E_/* $VF was: spr┬⅞ */(sprpyda sprpyda) {
      if (sprpyda == null) {
         throw new sprkyja("value");
      }

      int i;
      for (int j = i = 0; j < sprpyda.spr_u2546__u2506_/* $VF was: spr╆┆ */().size(); j = i) {
         this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprpyda.spr_u232C__u00A9_/* $VF was: spr⌬© */(i++));
      }
   }

   public boolean spr_u25A9__u215E_/* $VF was: spr▩⅞ */(spraxda spraxda) {
      return this.spr_u2019__u215F_/* $VF was: spr’⅟ */(spraxda) != -1;
   }

   @Override
   public boolean equals(Object object) {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().equals(object);
   }

   public sprpyda(sprpyda sprpyda) {
      this.spr_u252C__u215E_/* $VF was: spr┬⅞ */(sprpyda);
   }

   public spraxda spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return (spraxda)this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   @sprtea
   @Override
   public sprtca iterator() {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().iterator();
   }

   public void spr_u232C__u215D_/* $VF was: spr⌬⅝ */(spraxda spraxda) {
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u2527__u00AC_/* $VF was: spr┧¬ */(spraxda);
   }

   public int spr_u2019__u215F_/* $VF was: spr’⅟ */(spraxda spraxda) {
      if (spraxda == null) {
         throw new sprkyja("value");
      }

      byte[] abyte = spraxda.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */();

      int i;
      for (int j = i = 0; j < this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size(); j = ++i) {
         spraxda spraxdax = (spraxda)this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
         if (this.spr_u25A0__u215C_/* $VF was: spr■⅜ */(spraxdax.spr_u322B__u20E1__uFE34_/* $VF was: spr㈫⃡︴ */(), abyte)) {
            return i;
         }
      }

      return -1;
   }

   public sprpyda(spraxda[] aspraxda) {
      this.spr_u2550__u215E_/* $VF was: spr═⅞ */(aspraxda);
   }

   public void spr_u2586__u215C_/* $VF was: spr▆⅜ */(int i, spraxda spraxda) {
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u2328__u00A9_/* $VF was: spr⌨© */(i, spraxda);
   }

   public sprpyda() {
   }

   @Override
   public int hashCode() {
      return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().hashCode();
   }

   public void spr_u2026__u215D_/* $VF was: spr…⅝ */(int i, spraxda spraxda) {
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u2500__u00AC_/* $VF was: spr─¬ */(i, spraxda);
   }

   public void spr_u3180__u215C_/* $VF was: sprㆀ⅜ */(spraxda[] aspraxda, int i) {
      this.spr_u2546__u2506_/* $VF was: spr╆┆ */().copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aspraxda), i);
   }

   public int spr_u2594__u215C_/* $VF was: spr▔⅜ */(spraxda spraxda) {
      if (spraxda == null) {
         throw new sprkyja("value");
      } else {
         return this.spr_u2546__u2506_/* $VF was: spr╆┆ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(spraxda);
      }
   }

   private boolean spr_u25A0__u215C_(byte[] arg0, byte[] arg1) {
      if (arg0 != null) {
         if (arg0 == null) {
            return ((0 & 1) != 0);
         } else {
            if (arg1 != null) {
               int recoveredValue0 = arg0.length;
               int recoveredValue1 = arg1.length;
               if (recoveredValue0 == recoveredValue1) {
                  int recoveredValue2 = 0;
                  int recoveredValue3 = (int)(recoveredValue2);
                  int recoveredValue4 = (int)(0);
                  looprecoveredValue5: while (true) {
                     int recoveredValue6 = arg0.length;
                     if (recoveredValue4 >= recoveredValue6) {
                        return ((1 & 1) != 0);
                     } else {
                        byte recoveredValue7 = arg0[recoveredValue3];
                        byte recoveredValue8 = arg1[recoveredValue3];
                        if (recoveredValue7 == recoveredValue8) {
                           int recoveredValue9 = recoveredValue3 + (1);
                           int recoveredValue10 = (int)(recoveredValue9);
                           int recoveredValue11 = (int)(recoveredValue9);
                           recoveredValue3 = recoveredValue10;
                           recoveredValue4 = recoveredValue11;
                           continue looprecoveredValue5;
                        } else {
                           return ((0 & 1) != 0);
                        }
                     }
                  }
               } else {
                  return ((0 & 1) != 0);
               }
            } else {
               return ((0 & 1) != 0);
            }
         }
      } else {
         if (arg1 != null) {
            if (arg0 == null) {
               return ((0 & 1) != 0);
            } else {
               if (arg1 != null) {
                  int recoveredValue12 = arg0.length;
                  int recoveredValue13 = arg1.length;
                  if (recoveredValue12 == recoveredValue13) {
                     int recoveredValue14 = 0;
                     int recoveredValue15 = (int)(recoveredValue14);
                     int recoveredValue16 = (int)(0);
                     looprecoveredValue17: while (true) {
                        int recoveredValue18 = arg0.length;
                        if (recoveredValue16 >= recoveredValue18) {
                           return ((1 & 1) != 0);
                        } else {
                           byte recoveredValue19 = arg0[recoveredValue15];
                           byte recoveredValue20 = arg1[recoveredValue15];
                           if (recoveredValue19 == recoveredValue20) {
                              int recoveredValue21 = recoveredValue15 + (1);
                              int recoveredValue22 = (int)(recoveredValue21);
                              int recoveredValue23 = (int)(recoveredValue21);
                              recoveredValue15 = recoveredValue22;
                              recoveredValue16 = recoveredValue23;
                              continue looprecoveredValue17;
                           } else {
                              return ((0 & 1) != 0);
                           }
                        }
                     }
                  } else {
                     return ((0 & 1) != 0);
                  }
               } else {
                  return ((0 & 1) != 0);
               }
            }
         } else {
            return ((1 & 1) != 0);
         }
      }
   }
}
