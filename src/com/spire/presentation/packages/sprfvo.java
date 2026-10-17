package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprfvo {
   private sprcx spr_u201D_;
   private sprwvn spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3 ^ 2;
      int k1 = 5 << 3 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprwvn spr_u201D__u2516_/* $VF was: spr”┖ */(spruq spruq) {
      this.spr_u2031_ = new sprwvn();
      Iterator iterator = spruq.spr_u2247__u00A9_/* $VF was: spr≇© */().iterator();

      while (iterator.hasNext()) {
         sprbs sprbs;
         if ((sprbs = (sprbs)iterator.next()) instanceof sprmu) {
            this.spr_u2588__u2519_/* $VF was: spr█┙ */((sprmu)sprbs);
         } else if (sprbs instanceof sprnz) {
            this.spr_u3027__u2519_/* $VF was: spr〧┙ */();
         }
      }

      return this.spr_u2031_;
   }

   public sprfvo(sprcx sprcx) {
      this.spr_u201D_ = sprcx;
   }

   private void spr_u3027__u2519_() {
      com.spire.presentation.packages.sprwvn recoveredValue0 = this.spr_u2031_;
      com.spire.presentation.packages.sprhwo recoveredValue2 = new com.spire.presentation.packages.sprhwo();
      int recoveredValue3 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue0), (java.lang.Object)(recoveredValue2));
      return;
   }

   private void spr_u2588__u2519_(com.spire.presentation.packages.sprmu arg0) {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.sprwvn recoveredValue1 = ((com.spire.presentation.packages.sprfvo)(this)).spr_u2031_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1)).size();
      if (recoveredValue2 <= 0) {
         com.spire.presentation.packages.sprlso recoveredValue5 = new com.spire.presentation.packages.sprlso((com.spire.presentation.packages.sprcx)((((com.spire.presentation.packages.sprfvo)(this)).spr_u201D_)));
         com.spire.presentation.packages.sprwvn recoveredValue6 = ((com.spire.presentation.packages.sprlso)(recoveredValue5)).spr_u25D0__u2515_((com.spire.presentation.packages.sprmu)(arg0));
         java.util.Iterator recoveredValue7 = ((java.lang.Iterable)(recoveredValue6)).iterator();
         java.util.Iterator recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprkr recoveredValue9 = (com.spire.presentation.packages.sprkr)((com.spire.presentation.packages.sprkr)(recoveredValue0));
         looprecoveredValue10: while (true) {
            boolean recoveredValue11 = ((java.util.Iterator)(recoveredValue8)).hasNext();
            if ((recoveredValue11 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue12 = ((java.util.Iterator)(recoveredValue8)).next();
               com.spire.presentation.packages.sprwz recoveredValue13 = (com.spire.presentation.packages.sprwz)(recoveredValue12);
               com.spire.presentation.packages.sprwz recoveredValue14 = recoveredValue13;
               boolean recoveredValue15 = com.spire.presentation.packages.sprfvo.spr_u252E__u2519_((com.spire.presentation.packages.sprwz)(recoveredValue13), (com.spire.presentation.packages.sprkr)(recoveredValue9));
               if ((recoveredValue15 ? 1 : 0) == 0) {
                  boolean recoveredValue16 = (recoveredValue9 instanceof com.spire.presentation.packages.sprwqo);
                  if ((recoveredValue16 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprkr recoveredValue17 = (com.spire.presentation.packages.sprkr)(recoveredValue9);
                     recoveredValue9 = recoveredValue17;
                     continue looprecoveredValue10;
                  } else {
                     com.spire.presentation.packages.sprwqo recoveredValue18 = (com.spire.presentation.packages.sprwqo)(recoveredValue9);
                     ((com.spire.presentation.packages.sprwqo)(recoveredValue18)).spr_u2556__u2519_((com.spire.presentation.packages.sprwz)(recoveredValue14));
                     com.spire.presentation.packages.sprkr recoveredValue19 = (com.spire.presentation.packages.sprkr)(recoveredValue9);
                     recoveredValue9 = recoveredValue19;
                     continue looprecoveredValue10;
                  }
               } else {
                  com.spire.presentation.packages.sprkr recoveredValue20 = this.spr_u215A__u2519_((com.spire.presentation.packages.sprwz)(recoveredValue14));
                  com.spire.presentation.packages.sprkr recoveredValue21 = recoveredValue20;
                  boolean recoveredValue22 = (recoveredValue21 instanceof com.spire.presentation.packages.sprwqo);
                  if ((recoveredValue22 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprkr recoveredValue23 = (com.spire.presentation.packages.sprkr)(recoveredValue21);
                     recoveredValue9 = recoveredValue23;
                     continue looprecoveredValue10;
                  } else {
                     com.spire.presentation.packages.sprwqo recoveredValue24 = (com.spire.presentation.packages.sprwqo)(recoveredValue21);
                     ((com.spire.presentation.packages.sprwqo)(recoveredValue24)).spr_u2556__u2519_((com.spire.presentation.packages.sprwz)(recoveredValue14));
                     com.spire.presentation.packages.sprkr recoveredValue25 = (com.spire.presentation.packages.sprkr)(recoveredValue21);
                     recoveredValue9 = recoveredValue25;
                     continue looprecoveredValue10;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprwvn recoveredValue26 = ((com.spire.presentation.packages.sprfvo)(this)).spr_u2031_;
         com.spire.presentation.packages.sprwvn recoveredValue27 = ((com.spire.presentation.packages.sprfvo)(this)).spr_u2031_;
         int recoveredValue28 = ((com.spire.presentation.packages.sprwvn)(recoveredValue27)).size();
         int recoveredValue29 = (recoveredValue28 - 1);
         java.lang.Object recoveredValue30 = ((com.spire.presentation.packages.sprwvn)(recoveredValue26)).get((int)(recoveredValue29));
         com.spire.presentation.packages.sprkr recoveredValue31 = (com.spire.presentation.packages.sprkr)(recoveredValue30);
         com.spire.presentation.packages.sprkr recoveredValue32 = recoveredValue31;
         com.spire.presentation.packages.sprlso recoveredValue35 = new com.spire.presentation.packages.sprlso((com.spire.presentation.packages.sprcx)((((com.spire.presentation.packages.sprfvo)(this)).spr_u201D_)));
         com.spire.presentation.packages.sprwvn recoveredValue36 = ((com.spire.presentation.packages.sprlso)(recoveredValue35)).spr_u25D0__u2515_((com.spire.presentation.packages.sprmu)(arg0));
         java.util.Iterator recoveredValue37 = ((java.lang.Iterable)(recoveredValue36)).iterator();
         java.util.Iterator recoveredValue38 = recoveredValue37;
         com.spire.presentation.packages.sprkr recoveredValue39 = (com.spire.presentation.packages.sprkr)(recoveredValue32);
         looprecoveredValue40: while (true) {
            boolean recoveredValue41 = ((java.util.Iterator)(recoveredValue38)).hasNext();
            if ((recoveredValue41 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue42 = ((java.util.Iterator)(recoveredValue38)).next();
               com.spire.presentation.packages.sprwz recoveredValue43 = (com.spire.presentation.packages.sprwz)(recoveredValue42);
               com.spire.presentation.packages.sprwz recoveredValue44 = recoveredValue43;
               boolean recoveredValue45 = com.spire.presentation.packages.sprfvo.spr_u252E__u2519_((com.spire.presentation.packages.sprwz)(recoveredValue43), (com.spire.presentation.packages.sprkr)(recoveredValue39));
               if ((recoveredValue45 ? 1 : 0) == 0) {
                  boolean recoveredValue46 = (recoveredValue39 instanceof com.spire.presentation.packages.sprwqo);
                  if ((recoveredValue46 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprkr recoveredValue47 = (com.spire.presentation.packages.sprkr)(recoveredValue39);
                     recoveredValue39 = recoveredValue47;
                     continue looprecoveredValue40;
                  } else {
                     com.spire.presentation.packages.sprwqo recoveredValue48 = (com.spire.presentation.packages.sprwqo)(recoveredValue39);
                     ((com.spire.presentation.packages.sprwqo)(recoveredValue48)).spr_u2556__u2519_((com.spire.presentation.packages.sprwz)(recoveredValue44));
                     com.spire.presentation.packages.sprkr recoveredValue49 = (com.spire.presentation.packages.sprkr)(recoveredValue39);
                     recoveredValue39 = recoveredValue49;
                     continue looprecoveredValue40;
                  }
               } else {
                  com.spire.presentation.packages.sprkr recoveredValue50 = this.spr_u215A__u2519_((com.spire.presentation.packages.sprwz)(recoveredValue44));
                  com.spire.presentation.packages.sprkr recoveredValue51 = recoveredValue50;
                  boolean recoveredValue52 = (recoveredValue51 instanceof com.spire.presentation.packages.sprwqo);
                  if ((recoveredValue52 ? 1 : 0) == 0) {
                     com.spire.presentation.packages.sprkr recoveredValue53 = (com.spire.presentation.packages.sprkr)(recoveredValue51);
                     recoveredValue39 = recoveredValue53;
                     continue looprecoveredValue40;
                  } else {
                     com.spire.presentation.packages.sprwqo recoveredValue54 = (com.spire.presentation.packages.sprwqo)(recoveredValue51);
                     ((com.spire.presentation.packages.sprwqo)(recoveredValue54)).spr_u2556__u2519_((com.spire.presentation.packages.sprwz)(recoveredValue44));
                     com.spire.presentation.packages.sprkr recoveredValue55 = (com.spire.presentation.packages.sprkr)(recoveredValue51);
                     recoveredValue39 = recoveredValue55;
                     continue looprecoveredValue40;
                  }
               }
            }
         }
      }
   }

   private static boolean spr_u252E__u2519_(com.spire.presentation.packages.sprwz arg0, com.spire.presentation.packages.sprkr arg1) {
      if (arg1 != null) {
         int recoveredValue0 = ((com.spire.presentation.packages.sprkr)(arg1)).spr_u2583_();
         if (recoveredValue0 != 2) {
            int recoveredValue1 = ((com.spire.presentation.packages.sprkr)(arg1)).spr_u2583_();
            if (recoveredValue1 != 0) {
               int recoveredValue2 = ((com.spire.presentation.packages.sprkr)(arg1)).spr_u2583_();
               if (recoveredValue2 != 1) {
                  return ((0 & 1) != 0);
               } else {
                  int recoveredValue3 = ((com.spire.presentation.packages.sprwz)(arg0)).spr_u2508__u00A9_();
                  if (recoveredValue3 == 1) {
                     return ((0 & 1) != 0);
                  } else {
                     return ((1 & 1) != 0);
                  }
               }
            } else {
               int recoveredValue4 = ((com.spire.presentation.packages.sprwz)(arg0)).spr_u2508__u00A9_();
               if (recoveredValue4 == 0) {
                  int recoveredValue5 = ((com.spire.presentation.packages.sprkr)(arg1)).spr_u2583_();
                  if (recoveredValue5 != 1) {
                     return ((0 & 1) != 0);
                  } else {
                     int recoveredValue6 = ((com.spire.presentation.packages.sprwz)(arg0)).spr_u2508__u00A9_();
                     if (recoveredValue6 == 1) {
                        return ((0 & 1) != 0);
                     } else {
                        return ((1 & 1) != 0);
                     }
                  }
               } else {
                  return ((1 & 1) != 0);
               }
            }
         } else {
            return ((1 & 1) != 0);
         }
      } else {
         return ((1 & 1) != 0);
      }
   }

   private com.spire.presentation.packages.sprkr spr_u215A__u2519_(com.spire.presentation.packages.sprwz arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwz)(arg0)).spr_u2508__u00A9_();
      switch (recoveredValue0) {
         case 0: case 3: {
         com.spire.presentation.packages.sprvuo recoveredValue2 = new com.spire.presentation.packages.sprvuo();
         com.spire.presentation.packages.sprvuo recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprwvn recoveredValue4 = ((com.spire.presentation.packages.sprfvo)(this)).spr_u2031_;
         int recoveredValue5 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue4), (java.lang.Object)(recoveredValue3));
         return (com.spire.presentation.packages.sprkr)(recoveredValue3);
         }
         case 1: {
         com.spire.presentation.packages.sprnap recoveredValue7 = new com.spire.presentation.packages.sprnap();
         com.spire.presentation.packages.sprnap recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprwvn recoveredValue9 = ((com.spire.presentation.packages.sprfvo)(this)).spr_u2031_;
         int recoveredValue10 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue9), (java.lang.Object)(recoveredValue8));
         return (com.spire.presentation.packages.sprkr)(recoveredValue8);
         }
         case 2: {
         com.spire.presentation.packages.sprhwo recoveredValue12 = new com.spire.presentation.packages.sprhwo();
         com.spire.presentation.packages.sprhwo recoveredValue13 = recoveredValue12;
         com.spire.presentation.packages.sprwvn recoveredValue14 = ((com.spire.presentation.packages.sprfvo)(this)).spr_u2031_;
         int recoveredValue15 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue14), (java.lang.Object)(recoveredValue13));
         return (com.spire.presentation.packages.sprkr)(recoveredValue13);
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException();
         throw recoveredValue17;
         }
      }
   }
}
