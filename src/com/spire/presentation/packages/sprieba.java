package com.spire.presentation.packages;


import com.spire.presentation.packages.sprlsn;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprvjn;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxln;
public class sprieba {
   public static void spr_u25CD__u322D__u20DF_/* $VF was: spr◍㈭⃟ */(sprxln[] asprxln, sprsuja[] asprsuja, int[] aint, boolean i) {
      sprlsn a = new sprlsn();
      asprxln[0].spr_u3181__u2509_/* $VF was: sprㆁ┉ */(a);
      if (i) {
         a.spr_u2476__u2509_/* $VF was: spr⑶┉ */((boolean)i);
         sprsuja[] asprsuja2 = new sprsuja[aint.length + 1];
         boolean flag = true;
         sprsuja[] asprsuja1 = asprsuja2;
         int[] aint2 = new int[aint.length + 1];
         flag = true;
         int[] aint1 = aint2;
         System.arraycopy(asprsuja, 0, asprsuja1, 0, asprsuja.length);
         asprsuja1[aint.length] = asprsuja[0];
         System.arraycopy(aint, 0, aint1, 0, asprsuja.length);
         aint1[aint.length] = aint[aint.length - 1];
         aint[aint.length - 1] = aint[aint.length - 1] & 7;
      }

      sprwvn sprwvn = null;
      int k = 0;

      int ax;
      for (int l = ax = 0; l < asprsuja.length; l = ++ax) {
         if (aint[ax] == 0) {
            sprwvn = new sprwvn();
         }

         if (k != 0 && k != aint[ax]) {
            spr_u2046__u322C__u20DD_/* $VF was: spr⁆㈬⃝ */(a, sprwvn, k);
            sprwvn = new sprwvn();
            if (ax > 0) {
               sprwvn.add(asprsuja[ax - 1]);
            }
         }

         if (sprwvn != null) {
            sprwvn.add(asprsuja[ax]);
         }

         k = aint[ax];
         if (ax == asprsuja.length - 1 && sprwvn != null) {
            spr_u2046__u322C__u20DD_/* $VF was: spr⁆㈬⃝ */(a, sprwvn, k);
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 3 ^ 5;
      int l1 = 4 << 4 ^ 3;
      int i2 = (3 ^ 5) << 3 ^ 2;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   private static /* synthetic */ void spr_u2046__u322C__u20DD_(sprlsn figure, sprwvn pointsList, int pointType) {
        switch (pointType & 7) {
            case 1: {
                int a;
                sprsuja[] a2 = new sprsuja[pointsList.size()];
                int n = a = 0;
                while (true) {
                    if (n >= pointsList.size()) {
                        figure.spr_u2556__u2509_(a2, true);
                        return;
                    }
                    int n2 = a++;
                    a2[n2] = (sprsuja)pointsList.get(n2);
                    n = a;
                }
            }
            case 3: {
                int a;
                sprsuja[] a2 = new sprsuja[pointsList.size()];
                int n = a = 0;
                while (n < pointsList.size()) {
                    int n3 = a++;
                    a2[n3] = (sprsuja)pointsList.get(n3);
                    n = a;
                }
                figure.spr_u21A0__u2509_(a2);
                return;
            }
        }
    }
}
