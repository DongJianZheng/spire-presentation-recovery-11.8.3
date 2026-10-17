package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprnip implements Iterable {
   private sprwvn spr_u2031_ = new sprwvn();

   @Override
   public Iterator iterator() {
      return this.spr_u2031_.iterator();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = 5 << 4 ^ 4 << 1;
      int i2 = (3 ^ 5) << 4 ^ 3 << 2 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 1;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         k1 = s.charAt(j);
         j--;
         achar[i1] = (char)(k1 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @sprtea
   public sprihp spr_u258B__u251F_/* $VF was: spr▋┟ */(sprihp sprihp, long i) {
      return i != 4294967295L && (i & 4294967295L) >= 0L && (i & 4294967295L) < this.spr_u2031_.size() && sprihp != this.spr_u251D__u251E_/* $VF was: spr┝┞ */(i)
         ? this.spr_u251D__u251E_/* $VF was: spr┝┞ */(i)
         : null;
   }

   @sprtea
   public sprihp spr_u251D__u251E_/* $VF was: spr┝┞ */(long i) {
      return (sprihp)this.spr_u2031_.get((int)(i & 4294967295L));
   }

   @sprtea
   public void spr_u251B__u251F_/* $VF was: spr┛┟ */(sprihp sprihp) {
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprihp);
   }

   @sprtea
   public sprihp spr_u2158__u2526_/* $VF was: spr⅘┦ */(String s) {
      return this.spr_u3027__u251F_/* $VF was: spr〧┟ */(
         this.spr_u258B__u251F_/* $VF was: spr▋┟ */(this.spr_u251D__u251E_/* $VF was: spr┝┞ */(0L), this.spr_u251D__u251E_/* $VF was: spr┝┞ */(0L).spr_u201D_), s, new sprdsp()
      );
   }

   @sprtea
   public sprpdja spr_u2523__u2524_/* $VF was: spr┣┤ */() {
      sprpdja sprpdjax = new sprpdja();
      sprfgja sprfgja = new sprfgja(sprpdjax, sprszca.spr_u2542__u00A9_/* $VF was: spr╂© */());

      long i;
      for (long j = i = 0L; (j & 4294967295L) < this.spr_u2031_.size(); j = ++i) {
         this.spr_u251D__u251E_/* $VF was: spr┝┞ */(i).spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
      }

      sprihp sprihp = new sprihp();
      sprpdja sprpdjax__local80_15 = sprpdjax;

      while (sprpdjax__local80_15.spr_u2031__u2013_/* $VF was: spr‱– */() % 512L != 0L) {
         sprpdjax__local80_15 = sprpdjax__local80_15;
         sprihp.spr_u00A9__u251B_/* $VF was: spr©┛ */(sprfgja);
      }

      return sprpdjax__local80_15;
   }

   @sprtea
   public void spr_u25A9__u251F_/* $VF was: spr▩┟ */(long i, sprihp sprihp) {
      this.spr_u2031_.set((int)(i & 4294967295L), sprihp);
   }

   @sprtea
   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   private com.spire.presentation.packages.sprihp spr_u3027__u251F_(com.spire.presentation.packages.sprihp arg0, java.lang.String arg1, com.spire.presentation.packages.sprdsp arg2) {
      java.lang.String recoveredValue0 = ((com.spire.presentation.packages.sprihp)(arg0)).spr_u2019_;
      boolean recoveredValue1 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue0), (java.lang.String)(arg1));
      if ((recoveredValue1 ? 1 : 0) == 0) {
         long recoveredValue2 = ((com.spire.presentation.packages.sprihp)(arg0)).spr_u2031_;
         com.spire.presentation.packages.sprihp recoveredValue3 = ((com.spire.presentation.packages.sprnip)(this)).spr_u258B__u251F_((com.spire.presentation.packages.sprihp)(arg0), (long)(recoveredValue2));
         com.spire.presentation.packages.sprihp recoveredValue4 = recoveredValue3;
         if (recoveredValue3 == null) {
            long recoveredValue5 = ((com.spire.presentation.packages.sprihp)(arg0)).spr_u2046_;
            com.spire.presentation.packages.sprihp recoveredValue6 = ((com.spire.presentation.packages.sprnip)(this)).spr_u258B__u251F_((com.spire.presentation.packages.sprihp)(arg0), (long)(recoveredValue5));
            com.spire.presentation.packages.sprihp recoveredValue7 = recoveredValue6;
            if (recoveredValue6 == null) {
               return (com.spire.presentation.packages.sprihp)(null);
            } else {
               long recoveredValue8 = ((com.spire.presentation.packages.sprihp)(arg0)).spr_u2046_;
               long recoveredValue9 = (recoveredValue8 & 4294967295L);
               int recoveredValue10 = (int)(recoveredValue9);
               boolean recoveredValue11 = ((com.spire.presentation.packages.sprdsp)(arg2)).spr_u2534__u2522_((int)(recoveredValue10));
               if ((recoveredValue11 ? 1 : 0) != 0) {
                  return (com.spire.presentation.packages.sprihp)(null);
               } else {
                  long recoveredValue12 = ((com.spire.presentation.packages.sprihp)(arg0)).spr_u2046_;
                  long recoveredValue13 = (recoveredValue12 & 4294967295L);
                  int recoveredValue14 = (int)(recoveredValue13);
                  ((com.spire.presentation.packages.sprdsp)(arg2)).spr_u222B__u2514_((int)(recoveredValue14), (java.lang.Object)(null));
                  com.spire.presentation.packages.sprihp recoveredValue15 = this.spr_u3027__u251F_((com.spire.presentation.packages.sprihp)(recoveredValue7), (java.lang.String)(arg1), (com.spire.presentation.packages.sprdsp)(arg2));
                  com.spire.presentation.packages.sprihp recoveredValue16 = recoveredValue15;
                  if (recoveredValue15 == null) {
                     return (com.spire.presentation.packages.sprihp)(null);
                  } else {
                     return (com.spire.presentation.packages.sprihp)(recoveredValue16);
                  }
               }
            }
         } else {
            long recoveredValue17 = ((com.spire.presentation.packages.sprihp)(arg0)).spr_u2031_;
            long recoveredValue18 = (recoveredValue17 & 4294967295L);
            int recoveredValue19 = (int)(recoveredValue18);
            boolean recoveredValue20 = ((com.spire.presentation.packages.sprdsp)(arg2)).spr_u252B__u2529_((int)(recoveredValue19));
            if ((recoveredValue20 ? 1 : 0) != 0) {
               long recoveredValue21 = ((com.spire.presentation.packages.sprihp)(arg0)).spr_u2046_;
               com.spire.presentation.packages.sprihp recoveredValue22 = ((com.spire.presentation.packages.sprnip)(this)).spr_u258B__u251F_((com.spire.presentation.packages.sprihp)(arg0), (long)(recoveredValue21));
               com.spire.presentation.packages.sprihp recoveredValue23 = recoveredValue22;
               if (recoveredValue22 == null) {
                  return (com.spire.presentation.packages.sprihp)(null);
               } else {
                  long recoveredValue24 = ((com.spire.presentation.packages.sprihp)(arg0)).spr_u2046_;
                  long recoveredValue25 = (recoveredValue24 & 4294967295L);
                  int recoveredValue26 = (int)(recoveredValue25);
                  boolean recoveredValue27 = ((com.spire.presentation.packages.sprdsp)(arg2)).spr_u2534__u2522_((int)(recoveredValue26));
                  if ((recoveredValue27 ? 1 : 0) != 0) {
                     return (com.spire.presentation.packages.sprihp)(null);
                  } else {
                     long recoveredValue28 = ((com.spire.presentation.packages.sprihp)(arg0)).spr_u2046_;
                     long recoveredValue29 = (recoveredValue28 & 4294967295L);
                     int recoveredValue30 = (int)(recoveredValue29);
                     ((com.spire.presentation.packages.sprdsp)(arg2)).spr_u222B__u2514_((int)(recoveredValue30), (java.lang.Object)(null));
                     com.spire.presentation.packages.sprihp recoveredValue31 = this.spr_u3027__u251F_((com.spire.presentation.packages.sprihp)(recoveredValue23), (java.lang.String)(arg1), (com.spire.presentation.packages.sprdsp)(arg2));
                     com.spire.presentation.packages.sprihp recoveredValue32 = recoveredValue31;
                     if (recoveredValue31 == null) {
                        return (com.spire.presentation.packages.sprihp)(null);
                     } else {
                        return (com.spire.presentation.packages.sprihp)(recoveredValue32);
                     }
                  }
               }
            } else {
               long recoveredValue33 = ((com.spire.presentation.packages.sprihp)(arg0)).spr_u2031_;
               long recoveredValue34 = (recoveredValue33 & 4294967295L);
               int recoveredValue35 = (int)(recoveredValue34);
               ((com.spire.presentation.packages.sprdsp)(arg2)).spr_u222B__u2514_((int)(recoveredValue35), (java.lang.Object)(null));
               com.spire.presentation.packages.sprihp recoveredValue36 = this.spr_u3027__u251F_((com.spire.presentation.packages.sprihp)(recoveredValue4), (java.lang.String)(arg1), (com.spire.presentation.packages.sprdsp)(arg2));
               com.spire.presentation.packages.sprihp recoveredValue37 = recoveredValue36;
               if (recoveredValue36 == null) {
                  long recoveredValue38 = ((com.spire.presentation.packages.sprihp)(arg0)).spr_u2046_;
                  com.spire.presentation.packages.sprihp recoveredValue39 = ((com.spire.presentation.packages.sprnip)(this)).spr_u258B__u251F_((com.spire.presentation.packages.sprihp)(arg0), (long)(recoveredValue38));
                  com.spire.presentation.packages.sprihp recoveredValue40 = recoveredValue39;
                  if (recoveredValue39 == null) {
                     return (com.spire.presentation.packages.sprihp)(null);
                  } else {
                     long recoveredValue41 = ((com.spire.presentation.packages.sprihp)(arg0)).spr_u2046_;
                     long recoveredValue42 = (recoveredValue41 & 4294967295L);
                     int recoveredValue43 = (int)(recoveredValue42);
                     boolean recoveredValue44 = ((com.spire.presentation.packages.sprdsp)(arg2)).spr_u2534__u2522_((int)(recoveredValue43));
                     if ((recoveredValue44 ? 1 : 0) != 0) {
                        return (com.spire.presentation.packages.sprihp)(null);
                     } else {
                        long recoveredValue45 = ((com.spire.presentation.packages.sprihp)(arg0)).spr_u2046_;
                        long recoveredValue46 = (recoveredValue45 & 4294967295L);
                        int recoveredValue47 = (int)(recoveredValue46);
                        ((com.spire.presentation.packages.sprdsp)(arg2)).spr_u222B__u2514_((int)(recoveredValue47), (java.lang.Object)(null));
                        com.spire.presentation.packages.sprihp recoveredValue48 = this.spr_u3027__u251F_((com.spire.presentation.packages.sprihp)(recoveredValue40), (java.lang.String)(arg1), (com.spire.presentation.packages.sprdsp)(arg2));
                        com.spire.presentation.packages.sprihp recoveredValue49 = recoveredValue48;
                        if (recoveredValue48 == null) {
                           return (com.spire.presentation.packages.sprihp)(null);
                        } else {
                           return (com.spire.presentation.packages.sprihp)(recoveredValue49);
                        }
                     }
                  }
               } else {
                  return (com.spire.presentation.packages.sprihp)(recoveredValue37);
               }
            }
         }
      } else {
         return (com.spire.presentation.packages.sprihp)(arg0);
      }
   }
}
