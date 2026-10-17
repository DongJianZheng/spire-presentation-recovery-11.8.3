package com.spire.presentation.packages;


import com.spire.presentation.packages.sprmija;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrpha;
import com.spire.presentation.packages.sprskia;
public class spriada {
   public static boolean spr_u233A__u201D_(java.lang.String arg0) {
      try {
         boolean recoveredValue0 = com.spire.presentation.packages.spriada.spr_u2018__u2159_((java.lang.String)(arg0));
         return recoveredValue0;
      } catch (com.spire.presentation.packages.sprrpha recoveredValue1) {
         return ((0 & 1) != 0);
      } catch (com.spire.presentation.packages.sprskia recoveredValue2) {
         return ((0 & 1) != 0);
      }
   }

   public static boolean spr_u233C__u201D_/* $VF was: spr⌼” */(String s) {
      int i;
      String s1 = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, (i = sprraia.spr_u222E__u2022__uFEFF__u2014_/* $VF was: spr∮•﻿— */(s, "/")) + 1);
      return i > 0
         && spr_u233A__u201D_/* $VF was: spr⌺” */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, i))
         && (spr_u233A__u201D_/* $VF was: spr⌺” */(s1) || spr_u215F__u201D_/* $VF was: spr⅟” */(s1, 128));
   }

   public static boolean spr_u2446__u201D_/* $VF was: spr⑆” */(String s) {
      return spr_u2023__u2021_/* $VF was: spr‣‡ */(s) || spr_u233C__u201D_/* $VF was: spr⌼” */(s);
   }

   public static boolean spr_u258E__u201D_/* $VF was: spr▎” */(String s) {
      try {
         return spr_u2031__u2159_/* $VF was: spr‱⅙ */(s);
      } catch (sprrpha sprrpha) {
      } catch (sprskia sprskia) {
      }

      return false;
   }

   public static boolean spr_u25A2__u201D_/* $VF was: spr▢” */(String s) {
      return spr_u258E__u201D_/* $VF was: spr▎” */(s) || spr_u233A__u201D_/* $VF was: spr⌺” */(s);
   }

   public static boolean spr_u2023__u2021_/* $VF was: spr‣‡ */(String s) {
      int i;
      String s1 = sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(s, (i = sprraia.spr_u222E__u2022__uFEFF__u2014_/* $VF was: spr∮•﻿— */(s, "/")) + 1);
      return i > 0
         && spr_u258E__u201D_/* $VF was: spr▎” */(sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, 0, i))
         && (spr_u258E__u201D_/* $VF was: spr▎” */(s1) || spr_u215F__u201D_/* $VF was: spr⅟” */(s1, 32));
   }

   private static /* synthetic */ boolean spr_u215F__u201D_(String arg0, int arg1) {
        int n = sprmija.spr_u251E__u2512_((String)arg0);
        try {
            if (n < 0) return false;
            if (n > arg1) return false;
            return true;
        }
        catch (sprrpha sprrpha2) {
            return false;
        }
        catch (sprskia sprskia2) {
            // empty catch block
        }
        return false;
    }

   private static boolean spr_u2031__u2159_(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      if (!(recoveredValue0 != 0)) {
         return ((0 & 1) != 0);
      }
      int recoveredValue1 = 0;
      java.lang.String[] recoveredValue2 = new java.lang.String[2];
      ((java.lang.Object[])(recoveredValue2))[0] = arg0;
      java.lang.String recoveredValue3 = ".";
      ((java.lang.Object[])(recoveredValue2))[1] = recoveredValue3;
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue2));
      java.lang.String recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue1);
      int recoveredValue8 = (int)(recoveredValue6);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         int recoveredValue11 = ((java.lang.String)(recoveredValue5)).length();
         if (recoveredValue9 >= recoveredValue11) {
            if (!(recoveredValue7 != 4)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         } else {
            int recoveredValue12 = com.spire.presentation.packages.sprraia.spr_u2538__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue5), (char)((char)(46)), (int)(recoveredValue8));
            int recoveredValue13 = recoveredValue12;
            if (recoveredValue12 <= recoveredValue8) {
               if (!(recoveredValue7 != 4)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            } else {
               if (!(recoveredValue7 != 4)) {
                  return ((0 & 1) != 0);
               }
               int recoveredValue14 = (recoveredValue13 - recoveredValue8);
               java.lang.String recoveredValue15 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue5), (int)(recoveredValue8), (int)(recoveredValue14));
               int recoveredValue16 = com.spire.presentation.packages.sprmija.spr_u251E__u2512_((java.lang.String)(recoveredValue15));
               int recoveredValue17 = recoveredValue16;
               if (recoveredValue16 < 0) {
                  return ((0 & 1) != 0);
               } else {
                  if (!(recoveredValue17 <= 255)) {
                     return ((0 & 1) != 0);
                  }
                  int recoveredValue18 = recoveredValue7 + (1);
                  int recoveredValue19 = (recoveredValue13 + 1);
                  int recoveredValue20 = recoveredValue19;
                  int recoveredValue21 = (int)(recoveredValue18);
                  int recoveredValue22 = (int)(recoveredValue20);
                  int recoveredValue23 = (int)(recoveredValue20);
                  recoveredValue7 = recoveredValue21;
                  recoveredValue8 = recoveredValue22;
                  recoveredValue9 = recoveredValue23;
                  continue looprecoveredValue10;
               }
            }
         }
      }
   }

   private static boolean spr_u2018__u2159_(java.lang.String arg0) {
      int recoveredValue0 = ((java.lang.String)(arg0)).length();
      if (!(recoveredValue0 != 0)) {
         return ((0 & 1) != 0);
      }
      int recoveredValue1 = 0;
      java.lang.String[] recoveredValue2 = new java.lang.String[2];
      ((java.lang.Object[])(recoveredValue2))[0] = arg0;
      java.lang.String recoveredValue3 = ":";
      ((java.lang.Object[])(recoveredValue2))[1] = recoveredValue3;
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue2));
      java.lang.String recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue1);
      int recoveredValue9 = (int)(recoveredValue6);
      int recoveredValue10 = (int)(recoveredValue7);
      int recoveredValue11 = (int)(0);
      looprecoveredValue12: while (true) {
         int recoveredValue13 = ((java.lang.String)(recoveredValue5)).length();
         if (recoveredValue11 >= recoveredValue13) {
            if (recoveredValue8 == 8) {
               return ((1 & 1) != 0);
            } else {
               if (!(recoveredValue9 == 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
         } else {
            int recoveredValue14 = com.spire.presentation.packages.sprraia.spr_u2538__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue5), (char)((char)(58)), (int)(recoveredValue10));
            int recoveredValue15 = recoveredValue14;
            if (recoveredValue14 < recoveredValue10) {
               if (recoveredValue8 == 8) {
                  return ((1 & 1) != 0);
               } else {
                  if (!(recoveredValue9 == 0)) {
                     return ((1 & 1) != 0);
                  }
                  return ((0 & 1) != 0);
               }
            } else {
               if (!(recoveredValue8 != 8)) {
                  return ((0 & 1) != 0);
               }
               if (recoveredValue10 == recoveredValue15) {
                  if (recoveredValue15 == 1) {
                     int recoveredValue16 = 1;
                     int recoveredValue17 = recoveredValue8 + (1);
                     int recoveredValue18 = (recoveredValue15 + 1);
                     int recoveredValue19 = recoveredValue18;
                     int recoveredValue20 = (int)(recoveredValue17);
                     int recoveredValue21 = (int)(recoveredValue16);
                     int recoveredValue22 = (int)(recoveredValue19);
                     int recoveredValue23 = (int)(recoveredValue19);
                     recoveredValue8 = recoveredValue20;
                     recoveredValue9 = recoveredValue21;
                     recoveredValue10 = recoveredValue22;
                     recoveredValue11 = recoveredValue23;
                     continue looprecoveredValue12;
                  } else {
                     int recoveredValue24 = ((java.lang.String)(recoveredValue5)).length();
                     int recoveredValue25 = (recoveredValue24 - 1);
                     if (recoveredValue15 == recoveredValue25) {
                        int recoveredValue26 = 1;
                        int recoveredValue27 = recoveredValue8 + (1);
                        int recoveredValue28 = (recoveredValue15 + 1);
                        int recoveredValue29 = recoveredValue28;
                        int recoveredValue30 = (int)(recoveredValue27);
                        int recoveredValue31 = (int)(recoveredValue26);
                        int recoveredValue32 = (int)(recoveredValue29);
                        int recoveredValue33 = (int)(recoveredValue29);
                        recoveredValue8 = recoveredValue30;
                        recoveredValue9 = recoveredValue31;
                        recoveredValue10 = recoveredValue32;
                        recoveredValue11 = recoveredValue33;
                        continue looprecoveredValue12;
                     } else {
                        if (!(recoveredValue9 == 0)) {
                           return ((0 & 1) != 0);
                        }
                        int recoveredValue34 = 1;
                        int recoveredValue35 = recoveredValue8 + (1);
                        int recoveredValue36 = (recoveredValue15 + 1);
                        int recoveredValue37 = recoveredValue36;
                        int recoveredValue38 = (int)(recoveredValue35);
                        int recoveredValue39 = (int)(recoveredValue34);
                        int recoveredValue40 = (int)(recoveredValue37);
                        int recoveredValue41 = (int)(recoveredValue37);
                        recoveredValue8 = recoveredValue38;
                        recoveredValue9 = recoveredValue39;
                        recoveredValue10 = recoveredValue40;
                        recoveredValue11 = recoveredValue41;
                        continue looprecoveredValue12;
                     }
                  }
               } else {
                  int recoveredValue42 = (recoveredValue15 - recoveredValue10);
                  java.lang.String recoveredValue43 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue5), (int)(recoveredValue10), (int)(recoveredValue42));
                  java.lang.String recoveredValue44 = recoveredValue43;
                  int recoveredValue45 = ((java.lang.String)(recoveredValue5)).length();
                  int recoveredValue46 = (recoveredValue45 - 1);
                  if (recoveredValue15 != recoveredValue46) {
                     int recoveredValue47 = (recoveredValue15 - recoveredValue10);
                     java.lang.String recoveredValue48 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue5), (int)(recoveredValue10), (int)(recoveredValue47));
                     int recoveredValue49 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue48), (int)(512));
                     int recoveredValue50 = recoveredValue49;
                     if (recoveredValue49 < 0) {
                        return ((0 & 1) != 0);
                     } else {
                        if (!(recoveredValue50 <= 65535)) {
                           return ((0 & 1) != 0);
                        }
                        int recoveredValue51 = recoveredValue8 + (1);
                        int recoveredValue52 = (recoveredValue15 + 1);
                        int recoveredValue53 = recoveredValue52;
                        int recoveredValue54 = (int)(recoveredValue51);
                        int recoveredValue55 = (int)(recoveredValue9);
                        int recoveredValue56 = (int)(recoveredValue53);
                        int recoveredValue57 = (int)(recoveredValue53);
                        recoveredValue8 = recoveredValue54;
                        recoveredValue9 = recoveredValue55;
                        recoveredValue10 = recoveredValue56;
                        recoveredValue11 = recoveredValue57;
                        continue looprecoveredValue12;
                     }
                  } else {
                     int recoveredValue58 = com.spire.presentation.packages.sprraia.spr_u2522__u21C6__uFEFF__u2014_((java.lang.String)(recoveredValue44), (char)((char)(46)));
                     if (recoveredValue58 <= 0) {
                        int recoveredValue59 = (recoveredValue15 - recoveredValue10);
                        java.lang.String recoveredValue60 = com.spire.presentation.packages.sprraia.spr_u2247__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue5), (int)(recoveredValue10), (int)(recoveredValue59));
                        int recoveredValue61 = com.spire.presentation.packages.sprmija.spr_u215F__u2159_((java.lang.String)(recoveredValue60), (int)(512));
                        int recoveredValue62 = recoveredValue61;
                        if (recoveredValue61 < 0) {
                           return ((0 & 1) != 0);
                        } else {
                           if (!(recoveredValue62 <= 65535)) {
                              return ((0 & 1) != 0);
                           }
                           int recoveredValue63 = recoveredValue8 + (1);
                           int recoveredValue64 = (recoveredValue15 + 1);
                           int recoveredValue65 = recoveredValue64;
                           int recoveredValue66 = (int)(recoveredValue63);
                           int recoveredValue67 = (int)(recoveredValue9);
                           int recoveredValue68 = (int)(recoveredValue65);
                           int recoveredValue69 = (int)(recoveredValue65);
                           recoveredValue8 = recoveredValue66;
                           recoveredValue9 = recoveredValue67;
                           recoveredValue10 = recoveredValue68;
                           recoveredValue11 = recoveredValue69;
                           continue looprecoveredValue12;
                        }
                     } else {
                        boolean recoveredValue70 = com.spire.presentation.packages.spriada.spr_u258E__u201D_((java.lang.String)(recoveredValue44));
                        if (!((recoveredValue70 ? 1 : 0) != 0)) {
                           return ((0 & 1) != 0);
                        }
                        int recoveredValue71 = recoveredValue8 + (1);
                        int recoveredValue72 = recoveredValue71 + (1);
                        int recoveredValue73 = (recoveredValue15 + 1);
                        int recoveredValue74 = recoveredValue73;
                        int recoveredValue75 = (int)(recoveredValue72);
                        int recoveredValue76 = (int)(recoveredValue9);
                        int recoveredValue77 = (int)(recoveredValue74);
                        int recoveredValue78 = (int)(recoveredValue74);
                        recoveredValue8 = recoveredValue75;
                        recoveredValue9 = recoveredValue76;
                        recoveredValue10 = recoveredValue77;
                        recoveredValue11 = recoveredValue78;
                        continue looprecoveredValue12;
                     }
                  }
               }
            }
         }
      }
   }
}
