package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbr;
import com.spire.presentation.packages.sprbuk;
import com.spire.presentation.packages.sprcgm;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdl;
import com.spire.presentation.packages.sprdt;
import com.spire.presentation.packages.sprfan;
import com.spire.presentation.packages.sprfim;
import com.spire.presentation.packages.sprfvg;
import com.spire.presentation.packages.sprfvm;
import com.spire.presentation.packages.sprhfm;
import com.spire.presentation.packages.sprkik;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprlnk;
import com.spire.presentation.packages.sprmqk;
import com.spire.presentation.packages.sprnuk;
import com.spire.presentation.packages.sprnzk;
import com.spire.presentation.packages.sprpen;
import com.spire.presentation.packages.sprpxk;
import com.spire.presentation.packages.sprqo;
import com.spire.presentation.packages.sprqxk;
import com.spire.presentation.packages.sprsjg;
import com.spire.presentation.packages.sprtu;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprwgk;
import com.spire.presentation.packages.sprxem;
import com.spire.presentation.packages.sprxrk;
import com.spire.presentation.packages.sprxum;
import com.spire.presentation.packages.sprytk;
import com.spire.presentation.packages.spryye;
import java.io.IOException;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.Set;

public class sprcok {
   private static Set spr_u2031_ = new HashSet(5);

   public static sprvhm spr_u2535__u222F_/* $VF was: spr┵∯ */(spryye spryye) throws IOException {
      if (spryye instanceof sprkik) {
         sprkik sprkik = (sprkik)spryye;
         return new sprvhm(new sprddm(sprdl.spr_u252A_, sprpen.spr_u2031_), new sprfvm(sprkik.spr_u2542__uFE3B_/* $VF was: spr╂︻ */(), sprkik.spr_u2555__uFE3B_/* $VF was: spr╕︻ */()));
      }

      if (spryye instanceof sprytk) {
         sprytk sprytk = (sprytk)spryye;
         sprxem sprxem = null;
         sprmqk sprmqk;
         if ((sprmqk = sprytk.spr_u25D1_/* $VF was: spr◑ */()) != null) {
            sprxem = new sprxem(sprmqk.spr_u2523__u2046_/* $VF was: spr┣⁆ */(), sprmqk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(), sprmqk.spr_u2584__u2020_/* $VF was: spr▄† */());
         }

         return new sprvhm(new sprddm(sprbr.spr_u2339_, sprxem), new sprktm(sprytk.spr_u3181_()));
      } else if (spryye instanceof sprnzk) {
         sprqxk sprqxk;
         sprcgm sprcgm;
         sprnzk sprnzkx;
         sprnzk sprnzkx__local30_17;
         if ((sprqxk = (sprnzkx__local30_17 = (sprnzk)spryye).spr_u25D1_/* $VF was: spr◑ */()) == null) {
            sprcgm = new sprcgm(sprpen.spr_u2031_);
            sprnzkx__local30_17 = sprnzkx__local30_17;
         } else {
            if (sprqxk instanceof sprbuk) {
               sprbuk sprbuk = (sprbuk)sprqxk;
               BigInteger biginteger = sprnzkx__local30_17.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */();
               BigInteger biginteger1 = sprnzkx__local30_17.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u2578__u203C_/* $VF was: spr╸‼ */().spr_u2158__u203C_/* $VF was: spr⅘‼ */();
               sprxum sprxum = new sprxum(sprbuk.spr_u25D1__u222B_/* $VF was: spr◑∫ */(), sprbuk.spr_u2444__u222B_/* $VF was: spr⑄∫ */());
               short short1;
               byte b0;
               sprlem sprlem;
               short short2;
               if (spr_u2031_.contains(sprbuk.spr_u25D1__u222B_/* $VF was: spr◑∫ */())) {
                  short1 = 64;
                  b0 = 32;
                  sprlem = sprqo.spr_u00AE_;
                  short2 = short1;
               } else {
                  boolean flag = biginteger.bitLength() > 256;
                  if (flag) {
                     short1 = 128;
                     b0 = 64;
                     sprlem = sprdt.spr_u2018_;
                     short2 = short1;
                  } else {
                     short1 = 64;
                     b0 = 32;
                     sprlem = sprdt.spr_uFE3B_;
                     short2 = short1;
                  }
               }

               byte[] abyte2 = new byte[short2];
               boolean flag1 = true;
               byte[] abyte1 = abyte2;
               spr_u203B__u2440_/* $VF was: spr※⑀ */(abyte1, short1 / 2, 0, biginteger);
               spr_u203B__u2440_/* $VF was: spr※⑀ */(abyte1, short1 / 2, b0, biginteger1);

               try {
                  return new sprvhm(new sprddm(sprlem, sprxum), new sprfvg(abyte1));
               } catch (IOException ioexception) {
                  return null;
               }
            }

            if (sprqxk instanceof sprxrk) {
               sprcgm = new sprcgm(((sprxrk)sprqxk).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               sprnzkx__local30_17 = sprnzkx__local30_17;
            } else {
               sprhfm sprhfm = new sprhfm(
                  sprqxk.spr_u00AC__u203C_/* $VF was: spr¬‼ */(),
                  new sprfim(sprqxk.spr_u2584__u2020_/* $VF was: spr▄† */(), false),
                  sprqxk.spr_u2444__u00AC_/* $VF was: spr⑄¬ */(),
                  sprqxk.spr_u2507__u2046_/* $VF was: spr┇⁆ */(),
                  sprqxk.spr_u222E__u2031_/* $VF was: spr∮‱ */()
               );
               sprcgm = new sprcgm(sprhfm);
               sprnzkx__local30_17 = sprnzkx__local30_17;
            }
         }

         byte[] abyte = sprnzkx__local30_17.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().spr_u2593__u203B_/* $VF was: spr▓※ */(false);
         return new sprvhm(new sprddm(sprbr.spr_u21C6_, sprcgm), abyte);
      } else if (spryye instanceof sprlnk) {
         sprlnk sprlnk = (sprlnk)spryye;
         return new sprvhm(new sprddm(sprtu.spr_u2031_), sprlnk.spr_u2018_/* $VF was: spr‘ */());
      } else if (spryye instanceof sprwgk) {
         sprwgk sprwgk = (sprwgk)spryye;
         return new sprvhm(new sprddm(sprtu.spr_u201D_), sprwgk.spr_u2018_/* $VF was: spr‘ */());
      } else if (spryye instanceof sprpxk) {
         sprpxk sprpxk = (sprpxk)spryye;
         return new sprvhm(new sprddm(sprtu.spr_u203C_), sprpxk.spr_u2018_/* $VF was: spr‘ */());
      } else if (spryye instanceof sprnuk) {
         sprnuk sprnuk = (sprnuk)spryye;
         return new sprvhm(new sprddm(sprtu.spr_u2020_), sprnuk.spr_u2018_/* $VF was: spr‘ */());
      } else {
         throw new IOException(sprsjg.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u0006kCb\u0002`\u0002\u007f\u0006f\u0006`\u00102\r}\u00172\u0011w\u0000}\u0004|\nh\u0006v"));
      }
   }

   static {
      spr_u2031_.add(sprqo.spr_u2013_);
      spr_u2031_.add(sprqo.spr_uFE3C_);
      spr_u2031_.add(sprqo.spr_u224B_);
      spr_u2031_.add(sprqo.spr_u222E_);
      spr_u2031_.add(sprqo.spr_u203B_);
   }

   private static /* synthetic */ void spr_u203B__u2440_(byte[] arg0, int arg1, int arg2, BigInteger arg3) {
        int n;
        byte[] byArray = arg3.toByteArray();
        if (byArray.length < arg1) {
            byte[] byArray2 = new byte[arg1];
            System.arraycopy(byArray, 0, byArray2, byArray2.length - byArray.length, byArray.length);
            byArray = byArray2;
        }
        int n2 = n = 0;
        while (n2 != arg1) {
            int n3 = arg2 + n;
            byte by = byArray[byArray.length - 1 - n];
            arg0[n3] = by;
            n2 = ++n;
        }
    }
}
