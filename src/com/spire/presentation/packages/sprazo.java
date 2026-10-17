package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdso;
import com.spire.presentation.packages.sprhxo;
import com.spire.presentation.packages.spriho;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprqyo;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprwin;
import com.spire.presentation.packages.sprwro;
import com.spire.presentation.packages.sprwvn;
import java.util.Iterator;

@sprtea
public class sprazo {
   public static void spr_u25D1__u2515_/* $VF was: spr◑┕ */(sprhxo sprhxo, boolean i) {
      spr_u25A0__u2515_/* $VF was: spr■┕ */(sprhxo, sprhxo.spr_u258A__u2516_/* $VF was: spr▊┖ */(), "", (boolean)i);
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = sprhxo.spr_u257D__u2516_/* $VF was: spr╽┖ */().iterator();

      while (iterator.hasNext()) {
         sprqyo sprqyox;
         if ((sprqyox = (sprqyo)iterator.next()).spr_u258A__u2516_/* $VF was: spr▊┖ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprqyox);
         }
      }

      Iterator iterator1 = iterator = sprwvn.iterator();

      while (iterator1.hasNext()) {
         sprqyo sprqyo = (sprqyo)iterator.next();
         iterator1 = iterator;
         spr_u25A0__u2515_/* $VF was: spr■┕ */(sprhxo, sprqyo.spr_u258A__u2516_/* $VF was: spr▊┖ */(), sprqyo.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), (boolean)i);
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3 ^ 3 ^ 5;
      int k1 = 4 << 3;
      int l1 = 2 << 3 ^ 4;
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

   public static String spr_u2581__u2519_/* $VF was: spr▁┙ */(String s) {
      int i = s.lastIndexOf(47);
      String s1 = s.substring(0, 0 + i + 1);
      String s2 = s.substring(i + 1);
      String s3 = spriho.spr_u2156__u201C_/* $VF was: spr⅖“ */("B>Du\bsf|\\bJ!B<D KkU}");
      Object[] aobject = new Object[3];
      boolean flag = true;
      aobject[0] = s1.startsWith("/") ? "" : "/";
      aobject[1] = s1;
      aobject[2] = s2;
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s3, aobject);
   }

   private static /* synthetic */ void spr_u25A0__u2515_(sprhxo arg0, sprdso arg1, String arg2, boolean arg3) {
        Iterator iterator;
        sprwin sprwin2;
        sprqyo sprqyo2 = new sprqyo(sprazo.spr_u2581__u2519_(arg2), "application/vnd.openxmlformats-package.relationships+xml");
        sprwin sprwin3 = sprwin2 = new sprwin(sprqyo2.spr_u25D1__u250D_(), arg3);
        sprwin3.spr_u2594__u00AC_("Relationships");
        sprwin3.spr_u253B__u00A9_("xmlns", "http://schemas.openxmlformats.org/package/2006/relationships");
        Iterator iterator2 = iterator = arg1.iterator();
        while (iterator2.hasNext()) {
            sprwro sprwro2 = (sprwro)iterator.next();
            sprwin sprwin4 = sprwin2;
            sprwin2.spr_u2541__u00A9_("Relationship");
            sprwin4.spr_u253B__u00A9_("Id", sprwro2.spr_u2539__u2018_());
            sprwin4.spr_u253B__u00A9_("Type", sprwro2.spr_u2583_());
            sprwro sprwro3 = sprwro2;
            sprwin4.spr_u253B__u00A9_("Target", sprwro3.spr_u2504__u21C7_());
            if (sprwro3.spr_u250C__u251A_()) {
                sprwin2.spr_u253B__u00A9_("TargetMode", "External");
            }
            sprwin2.spr_u2109__u00AC_();
            iterator2 = iterator;
        }
        sprwin2.spr_u322E__u20DE__u00AC_();
        arg0.spr_u257D__u2516_().spr_u2154__u2516_(sprqyo2);
    }
}
