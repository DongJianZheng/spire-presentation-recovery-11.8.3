package com.spire.presentation.packages;

@sprtea
public class spreyo {
   private static final int spr_u2026_ = 22;
   private static final char spr_u203C_ = 'ת';
   private static char[][] spr_u201D_;
   private static final String spr_u2031_ = "אבגדהוזחטיכלמנסעפצקרש";

   @sprtea
   public static String spr_u2536__u2516_/* $VF was: spr┶┖ */(int i) {
      if (i == 0) {
         return "";
      }

      sprtvp sprtvp = sprlxo.spr_u2587__u2516_/* $VF was: spr▇┖ */(sprdzo.spr_u2512__u251A_/* $VF was: spr┒┚ */(i), 1);
      StringBuilder stringbuilder = new StringBuilder();

      int j;
      for (int l = j = sprtvp.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1; l >= 0; l = --j) {
         String s;
         if ((s = spr_u00AC__u251A_/* $VF was: spr¬┚ */(sprtvp, j)) != null) {
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, s);
            return stringbuilder.toString();
         }

         int k;
         if ((k = sprtvp.spr_u2534_/* $VF was: spr┴ */(j)) != 0) {
            stringbuilder.append(spr_u201D_[j][k - 1]);
         }
      }

      return stringbuilder.toString();
   }

   @sprtea
   public static String spr_u2578__u2516_/* $VF was: spr╸┖ */(int i) {
      i = sprdzo.spr_u2512__u251A_/* $VF was: spr┒┚ */(i);
      StringBuilder stringbuilder = new StringBuilder();
      int j = i / 22;
      sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprraia.spr_u203C__u222B__uFEFF__u2014_/* $VF was: spr‼∫﻿— */('ת', j));
      int k = i % 22;
      if (k > 0) {
         stringbuilder.append("אבגדהוזחטיכלמנסעפצקרש".charAt(k - 1));
      }

      return stringbuilder.toString();
   }

   static {
      char[][] achar3 = new char[3][];
      boolean flag = true;
      char[] achar = new char[9];
      boolean flag1 = true;
      achar[0] = 1488;
      achar[1] = 1489;
      achar[2] = 1490;
      achar[3] = 1491;
      achar[4] = 1492;
      achar[5] = 1493;
      achar[6] = 1494;
      achar[7] = 1495;
      achar[8] = 1496;
      achar3[0] = achar;
      char[] achar1 = new char[9];
      flag1 = true;
      achar1[0] = 1497;
      achar1[1] = 1499;
      achar1[2] = 1500;
      achar1[3] = 1502;
      achar1[4] = 1504;
      achar1[5] = 1505;
      achar1[6] = 1506;
      achar1[7] = 1508;
      achar1[8] = 1510;
      achar3[1] = achar1;
      char[] achar2 = new char[3];
      flag1 = true;
      achar2[0] = 1511;
      achar2[1] = 1512;
      achar2[2] = 1513;
      achar3[2] = achar2;
      spr_u201D_ = achar3;
   }


    private static  String spr_u00AC__u251A_(sprtvp arg0, int arg1) {
        if (arg1 != 1) {
            return null;
        }
        int n = arg0.spr_u2534_(arg1);
        if (n == 1) {
            n = arg0.spr_u2534_(arg1 - 1);
            if (n == 5) {
                return sprliy.spr_u2156__u201C_("\u05b5\u05f6");
            }
            if (n == 6) {
                return sprrgo.spr_u2156__u201C_("\u05fe\u05e1");
            }
        }
        return null;
    }
}
