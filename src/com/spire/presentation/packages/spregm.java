package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbfn;
import com.spire.presentation.packages.sprbxm;
import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprdye;
import com.spire.presentation.packages.sprfan;
import com.spire.presentation.packages.sprfcn;
import com.spire.presentation.packages.sprfqe;
import com.spire.presentation.packages.sprfwm;
import com.spire.presentation.packages.sprgbf;
import com.spire.presentation.packages.sprgen;
import com.spire.presentation.packages.sprgzm;
import com.spire.presentation.packages.sprhan;
import com.spire.presentation.packages.spridn;
import com.spire.presentation.packages.sprjfn;
import com.spire.presentation.packages.sprjzm;
import com.spire.presentation.packages.sprkdn;
import com.spire.presentation.packages.sprkgn;
import com.spire.presentation.packages.sprkoe;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprlzz;
import com.spire.presentation.packages.sprnvm;
import com.spire.presentation.packages.sprocn;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sprpan;
import com.spire.presentation.packages.sprpfn;
import com.spire.presentation.packages.sprqcn;
import com.spire.presentation.packages.sprqvg;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprtwm;
import com.spire.presentation.packages.sprufn;
import com.spire.presentation.packages.sprupm;
import com.spire.presentation.packages.spruwm;
import com.spire.presentation.packages.sprvan;
import com.spire.presentation.packages.sprwfn;
import com.spire.presentation.packages.sprxcn;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprycn;
import com.spire.presentation.packages.sprysb;
public class spregm {
   private static final String spr_u201D_ = "    ";
   private static final int spr_u2031_ = 32;

   public static String spr_u258A__u21C7_/* $VF was: spr▊⇇ */(Object object, boolean i) {
      sprxgf sprxgf;
      if (object instanceof sprxgf) {
         sprxgf = (sprxgf)object;
      } else {
         if (!(object instanceof sprco)) {
            return new StringBuilder()
               .insert(0, sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000,\u001e,\u001a5\u001bb\u001a \u001f'\u00166U6\f2\u0010b"))
               .append(object.toString())
               .toString();
         }

         sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */();
      }

      StringBuffer stringbuffer = new StringBuffer();
      spr_u257C__u2501_/* $VF was: spr╼━ */("", (boolean)i, sprxgf, stringbuffer);
      return stringbuffer.toString();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 4 ^ 2 ^ 5;
      int l1 = (2 ^ 5) << 4 ^ 3 << 1;
      int i2 = 5 << 4 ^ 1 << 1;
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

   public static String spr_u251D__u21C7_/* $VF was: spr┝⇇ */(Object object) {
      return spr_u258A__u21C7_/* $VF was: spr▊⇇ */(object, false);
   }

   public static void spr_u257C__u2501_/* $VF was: spr╼━ */(String s, boolean i, sprxgf sprxgf, StringBuffer stringbuffer) {
      String s1 = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      if (sprxgf instanceof sprfan) {
         stringbuffer.append(s);
         stringbuffer.append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("nQlH"));
         stringbuffer.append(s1);
      } else {
         if (sprxgf instanceof sprszm) {
            stringbuffer.append(s);
            StringBuffer stringbuffer2;
            if (sprxgf instanceof sprqcn) {
               stringbuffer2 = stringbuffer;
               stringbuffer.append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0007'b&'\u00047\u0010,\u0016'"));
            } else if (sprxgf instanceof sprcen) {
               stringbuffer.append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("dAr$saQqEjCa"));
               stringbuffer2 = stringbuffer;
            } else {
               stringbuffer.append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("&'\u00047\u0010,\u0016'"));
               stringbuffer2 = stringbuffer;
            }

            stringbuffer2.append(s1);
            sprszm sprszm = (sprszm)sprxgf;
            String s2 = new StringBuilder().insert(0, s).append("    ").toString();
            int j = 0;
            int k = sprszm.spr_u2339_/* $VF was: spr⌹ */();

            for (int k1 = j; k1 < k; k1 = j) {
               sprco sprcox = sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(j);
               j++;
               spr_u257C__u2501_/* $VF was: spr╼━ */(s2, (boolean)i, sprcox.spr_u201C_/* $VF was: spr“ */(), stringbuffer);
            }
         } else if (sprxgf instanceof spridn) {
            stringbuffer.append(s);
            StringBuffer stringbuffer1;
            if (sprxgf instanceof sprufn) {
               stringbuffer1 = stringbuffer;
               stringbuffer.append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("FeV\u0000WEp"));
            } else if (sprxgf instanceof sprocn) {
               stringbuffer.append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00060\u0010U\u0011\u00106"));
               stringbuffer1 = stringbuffer;
            } else {
               stringbuffer.append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("WEp"));
               stringbuffer1 = stringbuffer;
            }

            stringbuffer1.append(s1);
            spridn spridn = (spridn)sprxgf;
            String s3 = new StringBuilder().insert(0, s).append("    ").toString();
            int l = 0;
            int j1 = spridn.spr_u2339_/* $VF was: spr⌹ */();

            for (int l1 = l; l1 < j1; l1 = l) {
               sprco sprco = spridn.spr_u2026__u222B_/* $VF was: spr…∫ */(l);
               l++;
               spr_u257C__u2501_/* $VF was: spr╼━ */(s3, (boolean)i, sprco.spr_u201C_/* $VF was: spr“ */(), stringbuffer);
            }
         } else {
            if (sprxgf instanceof sprnvm) {
               stringbuffer.append(s);
               sprxgf sprxgfx;
               if (sprxgf instanceof sprkdn) {
                  sprxgfx = sprxgf;
                  stringbuffer.append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00000\u0010U\u0016\u0014%\u0012'\u0011b"));
               } else if (sprxgf instanceof sprycn) {
                  stringbuffer.append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("@eV\u0000PAcGaD$"));
                  sprxgfx = sprxgf;
               } else {
                  stringbuffer.append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016\u0014%\u0012'\u0011b"));
                  sprxgfx = sprxgf;
               }

               sprnvm sprnvm = (sprnvm)sprxgfx;
               stringbuffer.append(sprvan.spr_u2594__u2501_/* $VF was: spr▔━ */(sprnvm));
               if (!sprnvm.spr_u2546__u222B_/* $VF was: spr╆∫ */()) {
                  stringbuffer.append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000MmTlMcMt$"));
               }

               stringbuffer.append(s1);
               spr_u257C__u2501_/* $VF was: spr╼━ */(
                  new StringBuilder().insert(0, s).append("    ").toString(),
                  (boolean)i,
                  sprnvm.spr_u2444__u2502_/* $VF was: spr⑄│ */().spr_u201C_/* $VF was: spr“ */(),
                  stringbuffer
               );
               return;
            }

            if (sprxgf instanceof sproug) {
               sproug sproug = (sproug)sprxgf;
               boolean flag1;
               if (sprxgf instanceof sprfwm) {
                  stringbuffer.append(
                     s
                        + sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0007'b6-\u001b1\u00010\u0000!\u0001'\u0011b:!\u0001'\u0001b&6\u0007+\u001b%")
                        + "["
                        + sproug.spr_u222D__u21C6_/* $VF was: spr∭⇆ */().length
                        + sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("}$")
                  );
                  flag1 = (boolean)i;
               } else {
                  stringbuffer.append(
                     new StringBuilder()
                        .insert(0, s)
                        .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0007'b:!\u0001'\u0001b&6\u0007+\u001b%"))
                        .append("[")
                        .append(sproug.spr_u222D__u21C6_/* $VF was: spr∭⇆ */().length)
                        .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("}$"))
                        .toString()
                  );
                  flag1 = (boolean)i;
               }

               if (flag1) {
                  stringbuffer.append(spr_u2536__u21C7_/* $VF was: spr┶⇇ */(s, sproug.spr_u222D__u21C6_/* $VF was: spr∭⇆ */()));
                  return;
               }

               stringbuffer.append(s1);
               return;
            }

            if (sprxgf instanceof sprlem) {
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\u0017(\u0010!\u0001\u000b\u0011'\u001b6\u001c$\u001c'\u0007j"))
                     .append(((sprlem)sprxgf).spr_u2539__u2018_/* $VF was: spr┹‘ */())
                     .append(")")
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprjzm) {
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("raLeTmVaoMd,"))
                     .append(((sprjzm)sprxgf).spr_u2539__u2018_/* $VF was: spr┹‘ */())
                     .append(")")
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprbxm) {
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("7-\u001a.\u0010#\u001bj"))
                     .append(((sprbxm)sprxgf).spr_u2527__u222B_/* $VF was: spr┧∫ */())
                     .append(")")
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprktm) {
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("ijTaGaR,"))
                     .append(((sprktm)sprxgf).spr_u2540_/* $VF was: spr╀ */())
                     .append(")")
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprgbf) {
               sprgbf sprgbfx;
               sprgbf sprgbfx__local238_23 = sprgbfx = (sprgbf)sprxgf;
               byte[] abyte = sprgbfx__local238_23.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
               int i1 = sprgbfx__local238_23.spr_u258C__uFEFF__u2014_/* $VF was: spr▌﻿— */();
               boolean flag;
               if (sprgbfx__local238_23 instanceof sprdye) {
                  stringbuffer.append(
                     new StringBuilder()
                        .insert(0, s)
                        .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0007'b7+\u0001b&6\u0007+\u001b%"))
                        .append("[")
                        .append(abyte.length)
                        .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f$"))
                        .append(i1)
                        .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("(b"))
                        .toString()
                  );
                  flag = (boolean)i;
               } else if (sprgbfx__local238_23 instanceof sprbfn) {
                  stringbuffer.append(
                     new StringBuilder()
                        .insert(0, s)
                        .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("@l$bmT$spRmNc"))
                        .append("[")
                        .append(abyte.length)
                        .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yb"))
                        .append(i1)
                        .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("}$"))
                        .toString()
                  );
                  flag = (boolean)i;
               } else {
                  stringbuffer.append(
                     new StringBuilder()
                        .insert(0, s)
                        .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0007'b7+\u0001b&6\u0007+\u001b%"))
                        .append("[")
                        .append(abyte.length)
                        .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f$"))
                        .append(i1)
                        .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("(b"))
                        .toString()
                  );
                  flag = (boolean)i;
               }

               if (flag) {
                  stringbuffer.append(spr_u2536__u21C7_/* $VF was: spr┶⇇ */(s, abyte));
                  return;
               }

               stringbuffer.append(s1);
               return;
            }

            if (sprxgf instanceof sprupm) {
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("iE\u0015WTvIjG,"))
                     .append(((sprupm)sprxgf).spr_u2327_/* $VF was: spr⌧ */())
                     .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\b"))
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprkgn) {
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("QtB\u0018WTvIjG,"))
                     .append(((sprkgn)sprxgf).spr_u2327_/* $VF was: spr⌧ */())
                     .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\b"))
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprhan) {
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("nqMaRmCWTvIjG,"))
                     .append(((sprhan)sprxgf).spr_u2327_/* $VF was: spr⌧ */())
                     .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\b"))
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprpfn) {
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("pvIjTeBhEWTvIjG,"))
                     .append(((sprpfn)sprxgf).spr_u2327_/* $VF was: spr⌧ */())
                     .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\b"))
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprpan) {
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("vmSmBhEWTvIjG,"))
                     .append(((sprpan)sprxgf).spr_u2327_/* $VF was: spr⌧ */())
                     .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\b"))
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprfcn) {
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("bIpWTvIjG,"))
                     .append(((sprfcn)sprxgf).spr_u2327_/* $VF was: spr⌧ */())
                     .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\b"))
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprwfn) {
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("t2\u0011WTvIjG,"))
                     .append(((sprwfn)sprxgf).spr_u2327_/* $VF was: spr⌧ */())
                     .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\b"))
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof spruwm) {
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("gvAtHmCWTvIjG,"))
                     .append(((spruwm)sprxgf).spr_u2327_/* $VF was: spr⌧ */())
                     .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\b"))
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprxcn) {
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("RI`EkTaXWTvIjG,"))
                     .append(((sprxcn)sprxgf).spr_u2327_/* $VF was: spr⌧ */())
                     .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\b"))
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprgen) {
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("uPcPIiE,"))
                     .append(((sprgen)sprxgf).spr_u215E__u21A0_/* $VF was: spr⅞↠ */())
                     .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\b"))
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprjfn) {
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("gaNaReLmZaDPIiE,"))
                     .append(((sprjfn)sprxgf).spr_u215E__u21A0_/* $VF was: spr⅞↠ */())
                     .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\b"))
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprqvg) {
               sprqvg sprqvg = (sprqvg)sprxgf;
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("@eV\u0000ANqMaReTaD,"))
                     .append(sprqvg.spr_u2540_/* $VF was: spr╀ */())
                     .append(")")
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprtwm) {
               sprtwm sprtwm = (sprtwm)sprxgf;
               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s)
                     .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\u0017(\u0010!\u0001\u0006\u00101\u00160\u001c2\u0001-\u0007j"))
                     .append(sprtwm.spr_uFEFF__u2014__u2502_/* $VF was: spr﻿—│ */().spr_u2327_/* $VF was: spr⌧ */())
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t$"))
                     .append(s1)
                     .toString()
               );
               return;
            }

            if (sprxgf instanceof sprgzm) {
               sprgzm sprgzm = (sprgzm)sprxgf;
               stringbuffer.append(
                  new StringBuilder().insert(0, s).append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\r6\u00100\u001b#\u0019b")).append(s1).toString()
               );
               String s4 = new StringBuilder().insert(0, s).append("    ").toString();
               if (sprgzm.spr_u257D__u21C6_/* $VF was: spr╽⇆ */() != null) {
                  stringbuffer.append(
                     new StringBuilder()
                        .insert(0, s4)
                        .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("dmRaCp\u0000VEbEvEjCa\u001a$"))
                        .append(sprgzm.spr_u257D__u21C6_/* $VF was: spr╽⇆ */().spr_u2539__u2018_/* $VF was: spr┹‘ */())
                        .append(s1)
                        .toString()
                  );
               }

               if (sprgzm.spr_u2528__u00A9_/* $VF was: spr┨© */() != null) {
                  stringbuffer.append(
                     new StringBuilder()
                        .insert(0, s4)
                        .append(sprysb.spr_u2156__u201C_/* $VF was: spr⅖“ */("<,\u0011+\u0007'\u00166U\u0010\u0010$\u00100\u0010,\u0016'Ob"))
                        .append(sprgzm.spr_u2528__u00A9_/* $VF was: spr┨© */().toString())
                        .append(s1)
                        .toString()
                  );
               }

               if (sprgzm.spr_u2512__u222B_/* $VF was: spr┒∫ */() != null) {
                  spr_u257C__u2501_/* $VF was: spr╼━ */(s4, (boolean)i, sprgzm.spr_u2512__u222B_/* $VF was: spr┒∫ */(), stringbuffer);
               }

               stringbuffer.append(
                  new StringBuilder()
                     .insert(0, s4)
                     .append(sprlzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("ejCkDmNc\u001a$"))
                     .append(sprgzm.spr_u2122__u00AE_/* $VF was: spr™® */())
                     .append(s1)
                     .toString()
               );
               spr_u257C__u2501_/* $VF was: spr╼━ */(s4, (boolean)i, sprgzm.spr_u00A9__u222C_/* $VF was: spr©∬ */(), stringbuffer);
               return;
            }

            stringbuffer.append(new StringBuilder().insert(0, s).append(sprxgf.toString()).append(s1).toString());
         }
      }
   }

   private static java.lang.String spr_u2536__u21C7_(java.lang.String arg0, byte[] arg1) {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprkoe.spr_u2508__u222D_();
      java.lang.String recoveredValue1 = recoveredValue0;
      java.lang.StringBuffer recoveredValue3 = new java.lang.StringBuffer();
      java.lang.StringBuffer recoveredValue4 = recoveredValue3;
      java.lang.StringBuilder recoveredValue6 = new java.lang.StringBuilder();
      java.lang.StringBuilder recoveredValue7 = ((java.lang.StringBuilder)(recoveredValue6)).insert((int)(0), (java.lang.String)(arg0));
      java.lang.String recoveredValue8 = "    ";
      java.lang.StringBuilder recoveredValue9 = ((java.lang.StringBuilder)(recoveredValue7)).append((java.lang.String)(recoveredValue8));
      java.lang.String recoveredValue10 = ((java.lang.StringBuilder)(recoveredValue9)).toString();
      java.lang.String recoveredValue11 = recoveredValue10;
      java.lang.StringBuffer recoveredValue12 = ((java.lang.StringBuffer)(recoveredValue4)).append((java.lang.String)(recoveredValue1));
      int recoveredValue13 = 0;
      int recoveredValue14 = (int)(recoveredValue13);
      int recoveredValue15 = (int)(recoveredValue13);
      looprecoveredValue16: while (true) {
         int recoveredValue17 = arg1.length;
         if (recoveredValue15 >= recoveredValue17) {
            java.lang.String recoveredValue18 = ((java.lang.StringBuffer)(recoveredValue4)).toString();
            return (java.lang.String)(recoveredValue18);
         } else {
            int recoveredValue19 = arg1.length;
            int recoveredValue20 = (recoveredValue19 - recoveredValue14);
            if (recoveredValue20 <= 32) {
               java.lang.StringBuffer recoveredValue21 = ((java.lang.StringBuffer)(recoveredValue4)).append((java.lang.String)(recoveredValue11));
               int recoveredValue22 = arg1.length;
               int recoveredValue23 = (recoveredValue22 - recoveredValue14);
               byte[] recoveredValue24 = com.spire.presentation.packages.sprfqe.spr_u233B__u201D_((byte[])(arg1), (int)(recoveredValue14), (int)(recoveredValue23));
               java.lang.String recoveredValue25 = com.spire.presentation.packages.sprkoe.spr_u25D1__u2019_((byte[])(recoveredValue24));
               java.lang.StringBuffer recoveredValue26 = ((java.lang.StringBuffer)(recoveredValue4)).append((java.lang.String)(recoveredValue25));
               int recoveredValue27 = arg1.length;
               int recoveredValue28 = (recoveredValue27 - recoveredValue14);
               int recoveredValue29 = recoveredValue28;
               int recoveredValue30 = (int)(recoveredValue29);
               int recoveredValue31 = (int)(recoveredValue28);
               looprecoveredValue32: while (true) {
                  if (recoveredValue31 == 32) {
                     java.lang.String recoveredValue33 = "    ";
                     java.lang.StringBuffer recoveredValue34 = ((java.lang.StringBuffer)(recoveredValue4)).append((java.lang.String)(recoveredValue33));
                     int recoveredValue35 = arg1.length;
                     int recoveredValue36 = (recoveredValue35 - recoveredValue14);
                     java.lang.String recoveredValue37 = com.spire.presentation.packages.spregm.spr_u25A9__u21C7_((byte[])(arg1), (int)(recoveredValue14), (int)(recoveredValue36));
                     java.lang.StringBuffer recoveredValue38 = ((java.lang.StringBuffer)(recoveredValue4)).append((java.lang.String)(recoveredValue37));
                     java.lang.StringBuffer recoveredValue39 = ((java.lang.StringBuffer)(recoveredValue4)).append((java.lang.String)(recoveredValue1));
                     int recoveredValue40 = recoveredValue14 + (32);
                     int recoveredValue41 = (int)(recoveredValue40);
                     int recoveredValue42 = (int)(recoveredValue40);
                     recoveredValue14 = recoveredValue41;
                     recoveredValue15 = recoveredValue42;
                     continue looprecoveredValue16;
                  } else {
                     int recoveredValue43 = recoveredValue30 + (1);
                     java.lang.String recoveredValue44 = "  ";
                     java.lang.StringBuffer recoveredValue45 = ((java.lang.StringBuffer)(recoveredValue4)).append((java.lang.String)(recoveredValue44));
                     int recoveredValue46 = (int)(recoveredValue43);
                     int recoveredValue47 = (int)(recoveredValue43);
                     recoveredValue30 = recoveredValue46;
                     recoveredValue31 = recoveredValue47;
                     continue looprecoveredValue32;
                  }
               }
            } else {
               java.lang.StringBuffer recoveredValue48 = ((java.lang.StringBuffer)(recoveredValue4)).append((java.lang.String)(recoveredValue11));
               byte[] recoveredValue49 = com.spire.presentation.packages.sprfqe.spr_u233B__u201D_((byte[])(arg1), (int)(recoveredValue14), (int)(32));
               java.lang.String recoveredValue50 = com.spire.presentation.packages.sprkoe.spr_u25D1__u2019_((byte[])(recoveredValue49));
               java.lang.StringBuffer recoveredValue51 = ((java.lang.StringBuffer)(recoveredValue4)).append((java.lang.String)(recoveredValue50));
               java.lang.String recoveredValue52 = "    ";
               java.lang.StringBuffer recoveredValue53 = ((java.lang.StringBuffer)(recoveredValue4)).append((java.lang.String)(recoveredValue52));
               java.lang.String recoveredValue54 = com.spire.presentation.packages.spregm.spr_u25A9__u21C7_((byte[])(arg1), (int)(recoveredValue14), (int)(32));
               java.lang.StringBuffer recoveredValue55 = ((java.lang.StringBuffer)(recoveredValue4)).append((java.lang.String)(recoveredValue54));
               java.lang.StringBuffer recoveredValue56 = ((java.lang.StringBuffer)(recoveredValue4)).append((java.lang.String)(recoveredValue1));
               int recoveredValue57 = recoveredValue14 + (32);
               int recoveredValue58 = (int)(recoveredValue57);
               int recoveredValue59 = (int)(recoveredValue57);
               recoveredValue14 = recoveredValue58;
               recoveredValue15 = recoveredValue59;
               continue looprecoveredValue16;
            }
         }
      }
   }

   private static /* synthetic */ String spr_u25A9__u21C7_(byte[] arg0, int arg1, int arg2) {
        int n;
        StringBuffer stringBuffer = new StringBuffer();
        int n2 = n = arg1;
        while (n2 != arg1 + arg2) {
            if (arg0[n] >= 32 && arg0[n] <= 126) {
                stringBuffer.append((char)arg0[n]);
            }
            n2 = ++n;
        }
        return stringBuffer.toString();
    }
}
