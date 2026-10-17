package com.spire.presentation.packages;

import java.io.FileInputStream;
import java.security.Security;
import java.util.Iterator;

public class sprnxg {
   public static String spr_u251E__u2326_/* $VF was: spr┞⌦ */(int i) {
      switch (i) {
         case 1:

            return spriye.spr_u2156__u201C_/* $VF was: spr⅖“ */("x_kSmIdIxMf");
         case 2:
            return sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("y[jWnFhZrX\u007f");
         case 3:
            return spriye.spr_u2156__u201C_/* $VF was: spr⅖“ */("^yMu_cKd");
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         default:
            return "unknown";
         case 16:
            return sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("nDlIfIgWnFhZrX\u007f");
         case 17:
            return "DSA";
         case 18:
            return spriye.spr_u2156__u201C_/* $VF was: spr⅖“ */("IiHb");
         case 19:
            return sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("nKo[j");
         case 20:
            return spriye.spr_u2156__u201C_/* $VF was: spr⅖“ */("o@mMgMfSmIdIxMf");
         case 21:
            return sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("LbNmAnWcMgDfIe");
      }
   }

   public static void main(String[] astring) throws Exception {
      Security.addProvider(new sprsci());
      Iterator iterator = new sprryg(sprmxg.spr_u250D__u232B_/* $VF was: spr┍⌫ */(new FileInputStream(astring[0])), new sprmwg()).spr_u258D__u2326_/* $VF was: spr▍⌦ */();

      while (true) {
         Iterator iterator3 = iterator;

         sprtbh sprtbh;
         while (true) {
            if (!iterator3.hasNext()) {
               return;
            }

            sprtbh = (sprtbh)iterator.next();

            try {
               sprtbh.spr_u2157_/* $VF was: spr⅗ */();
               break;
            } catch (Exception exception) {
               iterator3 = iterator;
               exception.printStackTrace();
            }
         }

         Iterator iterator1 = sprtbh.spr_u2339__u232B_/* $VF was: spr⌹⌫ */();
         boolean flag = true;

         for (Iterator iterator2 = iterator1; iterator2.hasNext(); iterator2 = iterator1) {
            sprvbh sprvbh = (sprvbh)iterator1.next();
            if (flag) {
               System.out
                  .println(
                     new StringBuilder()
                        .insert(0, spriye.spr_u2156__u201C_/* $VF was: spr⅖“ */("GOu\nEn6\n"))
                        .append(Long.toHexString(sprvbh.spr_u2595__u2013_/* $VF was: spr▕– */()))
                        .toString()
                  );
               flag = false;
            } else {
               System.out
                  .println(
                     new StringBuilder()
                        .insert(0, sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("CNq\u000bAo2\u000b"))
                        .append(Long.toHexString(sprvbh.spr_u2595__u2013_/* $VF was: spr▕– */()))
                        .append(spriye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n$YyHgOu\u0003"))
                        .toString()
                  );
            }

            System.out
               .println(
                  new StringBuilder()
                     .insert(0, sprdtd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b(\u000b(\u000b(\u000b(\u000b(\u000b(jdLgYa_`F2\u000b"))
                     .append(spr_u251E__u2326_/* $VF was: spr┞⌦ */(sprvbh.spr_u250F_/* $VF was: spr┏ */()))
                     .toString()
               );
            System.out
               .println(
                  new StringBuilder()
                     .insert(0, spriye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n,\n,\n,\n,\n,\n,leDkO~Z~Cb^6\n"))
                     .append(new String(sprfqe.spr_u251C__u201D_/* $VF was: spr├” */(sprvbh.spr_u2326__u222C_/* $VF was: spr⌦∬ */())))
                     .toString()
               );
         }
      }
   }
}
