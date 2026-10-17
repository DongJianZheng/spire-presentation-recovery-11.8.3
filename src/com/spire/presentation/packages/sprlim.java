package com.spire.presentation.packages;


import com.spire.presentation.packages.spraen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprhbn;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmem;
import com.spire.presentation.packages.sprnbm;
import com.spire.presentation.packages.sprtdm;
import com.spire.presentation.packages.spruu;
import com.spire.presentation.packages.sprwcs;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxjm;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Hashtable;

public abstract class sprlim implements spruu {
   @Override
   public int spr_u2505__u2013_/* $VF was: spr┅– */(sprnbm sprnbm) {
      int i = 0;
      sprxjm[] asprxjm = sprnbm.spr_u2525__u21C6_/* $VF was: spr┥⇆ */();

      int j;
      for (int l = j = 0; l != asprxjm.length; l = ++j) {
         if (asprxjm[j].spr_u2504__u21C6_/* $VF was: spr┄⇆ */()) {
            sprmem[] asprmem = asprxjm[j].spr_u2540__u21C6_/* $VF was: spr╀⇆ */();

            int k;
            for (l = k = 0; l != asprmem.length; l = k) {
               l = i ^ asprmem[k].spr_u2583_/* $VF was: spr▃ */().hashCode();
               sprco sprco = asprmem[k].spr_u2540_/* $VF was: spr╀ */();
               k++;
               i = l ^ this.spr_u250F__u2500_/* $VF was: spr┏─ */(sprco);
            }
         } else {
            i = i
               ^ asprxjm[j].spr_u2530__u21C7_/* $VF was: spr┰⇇ */().spr_u2583_/* $VF was: spr▃ */().hashCode()
               ^ this.spr_u250F__u2500_/* $VF was: spr┏─ */(asprxjm[j].spr_u2530__u21C7_/* $VF was: spr┰⇇ */().spr_u2540_/* $VF was: spr╀ */());
         }
      }

      return i;
   }

   @Override
   public sprco spr_u222C__u00AC_/* $VF was: spr∬¬ */(sprlem sprlem, String s) {
      if (s.length() != 0 && s.charAt(0) == '#') {
         try {
            return sprtdm.spr_u252A__u21C6_/* $VF was: spr┪⇆ */(s, 1);
         } catch (IOException ioexception) {
            throw new sprhbn(
               new StringBuilder()
                  .insert(0, sprwcs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010O\u001d\t\u0007\u000e\u0001K\u0010A\u0017KSX\u0012B\u0006KSH\u001c\\SA\u001aJS"))
                  .append(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */())
                  .toString()
            );
         }
      } else {
         if (s.length() != 0 && s.charAt(0) == '\\') {
            s = s.substring(1);
         }

         return this.spr_u201D__u2501_/* $VF was: spr”━ */(sprlem, s);
      }
   }

   public sprco spr_u201D__u2501_/* $VF was: spr”━ */(sprlem sprlem, String s) {
      return new spraen(s);
   }

      public boolean spr_u253C__u2501_(com.spire.presentation.packages.sprxjm arg0, com.spire.presentation.packages.sprxjm arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprtdm.spr_u3181__u2500_((com.spire.presentation.packages.sprxjm)(arg0), (com.spire.presentation.packages.sprxjm)(arg1));
      return recoveredValue0;
   }


   public static Hashtable spr_u2122__u21A0_/* $VF was: spr™↠ */(Hashtable hashtable) {
      Hashtable hashtable1 = new Hashtable();
      Enumeration enumeration;
      Enumeration enumeration1 = enumeration = hashtable.keys();

      while (enumeration1.hasMoreElements()) {
         enumeration1 = enumeration;
         Object object = enumeration.nextElement();
         hashtable1.put(object, hashtable.get(object));
      }

      return hashtable1;
   }

      public boolean spr_u25D1__u2013_(com.spire.presentation.packages.sprnbm arg0, com.spire.presentation.packages.sprnbm arg1) {
      com.spire.presentation.packages.sprxjm[] recoveredValue0 = ((com.spire.presentation.packages.sprnbm)(arg0)).spr_u2525__u21C6_();
      com.spire.presentation.packages.sprxjm[] recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprxjm[] recoveredValue2 = ((com.spire.presentation.packages.sprnbm)(arg1)).spr_u2525__u21C6_();
      com.spire.presentation.packages.sprxjm[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = recoveredValue1.length;
      int recoveredValue5 = recoveredValue3.length;
      if (!(recoveredValue4 == recoveredValue5)) {
         return ((0 & 1) != 0);
      }
      int recoveredValue6 = 0;
      com.spire.presentation.packages.sprxjm recoveredValue7 = recoveredValue1[0];
      com.spire.presentation.packages.sprmem recoveredValue8 = ((com.spire.presentation.packages.sprxjm)(recoveredValue7)).spr_u2530__u21C7_();
      if (recoveredValue8 == null) {
         int recoveredValue9 = 0;
         int recoveredValue10 = (int)(recoveredValue9);
         int recoveredValue11 = (int)(0);
         looprecoveredValue12: while (true) {
            int recoveredValue13 = recoveredValue1.length;
            if (recoveredValue11 == recoveredValue13) {
               return ((1 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprxjm recoveredValue14 = recoveredValue1[recoveredValue10];
               boolean recoveredValue15 = this.spr_u2154__u2500_((boolean)(((recoveredValue6 & 1) != 0)), (com.spire.presentation.packages.sprxjm)(recoveredValue14), (com.spire.presentation.packages.sprxjm[])(recoveredValue3));
               if (!((recoveredValue15 ? 1 : 0) != 0)) {
                  return ((0 & 1) != 0);
               }
               int recoveredValue16 = recoveredValue10 + (1);
               int recoveredValue17 = (int)(recoveredValue16);
               int recoveredValue18 = (int)(recoveredValue16);
               recoveredValue10 = recoveredValue17;
               recoveredValue11 = recoveredValue18;
               continue looprecoveredValue12;
            }
         }
      } else {
         com.spire.presentation.packages.sprxjm recoveredValue19 = recoveredValue3[0];
         com.spire.presentation.packages.sprmem recoveredValue20 = ((com.spire.presentation.packages.sprxjm)(recoveredValue19)).spr_u2530__u21C7_();
         if (recoveredValue20 == null) {
            int recoveredValue21 = 0;
            int recoveredValue22 = (int)(recoveredValue21);
            int recoveredValue23 = (int)(0);
            looprecoveredValue24: while (true) {
               int recoveredValue25 = recoveredValue1.length;
               if (recoveredValue23 == recoveredValue25) {
                  return ((1 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprxjm recoveredValue26 = recoveredValue1[recoveredValue22];
                  boolean recoveredValue27 = this.spr_u2154__u2500_((boolean)(((recoveredValue6 & 1) != 0)), (com.spire.presentation.packages.sprxjm)(recoveredValue26), (com.spire.presentation.packages.sprxjm[])(recoveredValue3));
                  if (!((recoveredValue27 ? 1 : 0) != 0)) {
                     return ((0 & 1) != 0);
                  }
                  int recoveredValue28 = recoveredValue22 + (1);
                  int recoveredValue29 = (int)(recoveredValue28);
                  int recoveredValue30 = (int)(recoveredValue28);
                  recoveredValue22 = recoveredValue29;
                  recoveredValue23 = recoveredValue30;
                  continue looprecoveredValue24;
               }
            }
         } else {
            com.spire.presentation.packages.sprxjm recoveredValue31 = recoveredValue1[0];
            com.spire.presentation.packages.sprmem recoveredValue32 = ((com.spire.presentation.packages.sprxjm)(recoveredValue31)).spr_u2530__u21C7_();
            com.spire.presentation.packages.sprlem recoveredValue33 = ((com.spire.presentation.packages.sprmem)(recoveredValue32)).spr_u2583_();
            com.spire.presentation.packages.sprxjm recoveredValue34 = recoveredValue3[0];
            com.spire.presentation.packages.sprmem recoveredValue35 = ((com.spire.presentation.packages.sprxjm)(recoveredValue34)).spr_u2530__u21C7_();
            com.spire.presentation.packages.sprlem recoveredValue36 = ((com.spire.presentation.packages.sprmem)(recoveredValue35)).spr_u2583_();
            boolean recoveredValue37 = ((com.spire.presentation.packages.sprlem)(recoveredValue33)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue36));
            if ((recoveredValue37 ? 1 : 0) != 0) {
               int recoveredValue38 = 0;
               int recoveredValue39 = 0;
               int recoveredValue40 = (int)(recoveredValue39);
               int recoveredValue41 = (int)(0);
               looprecoveredValue42: while (true) {
                  int recoveredValue43 = recoveredValue1.length;
                  if (recoveredValue41 == recoveredValue43) {
                     return ((1 & 1) != 0);
                  } else {
                     com.spire.presentation.packages.sprxjm recoveredValue44 = recoveredValue1[recoveredValue40];
                     boolean recoveredValue45 = this.spr_u2154__u2500_((boolean)(((recoveredValue38 & 1) != 0)), (com.spire.presentation.packages.sprxjm)(recoveredValue44), (com.spire.presentation.packages.sprxjm[])(recoveredValue3));
                     if (!((recoveredValue45 ? 1 : 0) != 0)) {
                        return ((0 & 1) != 0);
                     }
                     int recoveredValue46 = recoveredValue40 + (1);
                     int recoveredValue47 = (int)(recoveredValue46);
                     int recoveredValue48 = (int)(recoveredValue46);
                     recoveredValue40 = recoveredValue47;
                     recoveredValue41 = recoveredValue48;
                     continue looprecoveredValue42;
                  }
               }
            } else {
               int recoveredValue49 = 1;
               int recoveredValue50 = 0;
               int recoveredValue51 = (int)(recoveredValue50);
               int recoveredValue52 = (int)(0);
               looprecoveredValue53: while (true) {
                  int recoveredValue54 = recoveredValue1.length;
                  if (recoveredValue52 == recoveredValue54) {
                     return ((1 & 1) != 0);
                  } else {
                     com.spire.presentation.packages.sprxjm recoveredValue55 = recoveredValue1[recoveredValue51];
                     boolean recoveredValue56 = this.spr_u2154__u2500_((boolean)(((recoveredValue49 & 1) != 0)), (com.spire.presentation.packages.sprxjm)(recoveredValue55), (com.spire.presentation.packages.sprxjm[])(recoveredValue3));
                     if (!((recoveredValue56 ? 1 : 0) != 0)) {
                        return ((0 & 1) != 0);
                     }
                     int recoveredValue57 = recoveredValue51 + (1);
                     int recoveredValue58 = (int)(recoveredValue57);
                     int recoveredValue59 = (int)(recoveredValue57);
                     recoveredValue51 = recoveredValue58;
                     recoveredValue52 = recoveredValue59;
                     continue looprecoveredValue53;
                  }
               }
            }
         }
      }
   }


   private /* synthetic */ int spr_u250F__u2500_(sprco arg0) {
        return sprtdm.spr_u2520__u2501_((sprco)arg0).hashCode();
    }

   private boolean spr_u2154__u2500_(boolean arg0, com.spire.presentation.packages.sprxjm arg1, com.spire.presentation.packages.sprxjm[] arg2) {
      if ((arg0 ? 1 : 0) == 0) {
         int recoveredValue0 = 0;
         int recoveredValue1 = (int)(recoveredValue0);
         int recoveredValue2 = (int)(0);
         looprecoveredValue3: while (true) {
            int recoveredValue4 = arg2.length;
            if (recoveredValue2 == recoveredValue4) {
               return ((0 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprxjm recoveredValue5 = arg2[recoveredValue1];
               if (recoveredValue5 == null) {
                  int recoveredValue6 = recoveredValue1 + (1);
                  int recoveredValue7 = (int)(recoveredValue6);
                  int recoveredValue8 = (int)(recoveredValue6);
                  recoveredValue1 = recoveredValue7;
                  recoveredValue2 = recoveredValue8;
                  continue looprecoveredValue3;
               } else {
                  com.spire.presentation.packages.sprxjm recoveredValue9 = arg2[recoveredValue1];
                  boolean recoveredValue10 = ((com.spire.presentation.packages.sprlim)(this)).spr_u253C__u2501_((com.spire.presentation.packages.sprxjm)(arg1), (com.spire.presentation.packages.sprxjm)(recoveredValue9));
                  if ((recoveredValue10 ? 1 : 0) == 0) {
                     int recoveredValue11 = recoveredValue1 + (1);
                     int recoveredValue12 = (int)(recoveredValue11);
                     int recoveredValue13 = (int)(recoveredValue11);
                     recoveredValue1 = recoveredValue12;
                     recoveredValue2 = recoveredValue13;
                     continue looprecoveredValue3;
                  } else {
                     ((java.lang.Object[])(arg2))[recoveredValue1] = null;
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      } else {
         int recoveredValue14 = arg2.length;
         int recoveredValue15 = (recoveredValue14 - 1);
         int recoveredValue16 = recoveredValue15;
         int recoveredValue17 = (int)(recoveredValue16);
         int recoveredValue18 = (int)(recoveredValue15);
         looprecoveredValue19: while (true) {
            if (recoveredValue18 < 0) {
               return ((0 & 1) != 0);
            } else {
               com.spire.presentation.packages.sprxjm recoveredValue20 = arg2[recoveredValue17];
               if (recoveredValue20 == null) {
                  int recoveredValue21 = recoveredValue17 + (-1);
                  int recoveredValue22 = (int)(recoveredValue21);
                  int recoveredValue23 = (int)(recoveredValue21);
                  recoveredValue17 = recoveredValue22;
                  recoveredValue18 = recoveredValue23;
                  continue looprecoveredValue19;
               } else {
                  com.spire.presentation.packages.sprxjm recoveredValue24 = arg2[recoveredValue17];
                  boolean recoveredValue25 = ((com.spire.presentation.packages.sprlim)(this)).spr_u253C__u2501_((com.spire.presentation.packages.sprxjm)(arg1), (com.spire.presentation.packages.sprxjm)(recoveredValue24));
                  if ((recoveredValue25 ? 1 : 0) == 0) {
                     int recoveredValue26 = recoveredValue17 + (-1);
                     int recoveredValue27 = (int)(recoveredValue26);
                     int recoveredValue28 = (int)(recoveredValue26);
                     recoveredValue17 = recoveredValue27;
                     recoveredValue18 = recoveredValue28;
                     continue looprecoveredValue19;
                  } else {
                     ((java.lang.Object[])(arg2))[recoveredValue17] = null;
                     return ((1 & 1) != 0);
                  }
               }
            }
         }
      }
   }
}
