package com.spire.presentation.packages;

import java.util.Iterator;

public class sprglca {
   public static spralq spr_u2031_ = new spralq();

   public static void spr_u21C7__u2158_/* $VF was: spr⇇⅘ */(String s, String[] astring) {
      sprywq sprywq = new sprywq();

      sprywq sprywqx;
      label14: {
         try {
            sprywq.spr_u224B__u253B_/* $VF was: spr≋┻ */(
               new StringBuilder()
                  .insert(
                     0,
                     sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "[f\u001f4\u000by\u0011<\u0015*\u000e6\tdEhIiEy\u00027\u00046\u00030\t>Z{2\r!t_{Xg[\u001bG!\n5\t*Z{\u000f-\u0013)]vH.\u0010.I.Tw\b+\u0000vUiWiHi^v\u001f4\u000b=\u00140\u0000zEg"
                     )
                  )
                  .append(s)
                  .append(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0018\u0014\t"))
                  .toString()
            );
         } catch (Exception exception) {
            sprywqx = sprywq;
            break label14;
         }

         sprywqx = sprywq;
      }

      spr_u232C__u2157_/* $VF was: spr⌬⅗ */(
         (sprqwq)sprywqx.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(0),
         astring,
         "http://www.w3.org/2000/09/xmldsig#"
      );
   }

   public static void spr_u222D_/* $VF was: spr∭ */() {
      spr_u2031_.clear();
   }

   public static String spr_u2518__u2157_/* $VF was: spr┘⅗ */(sprkgr sprkgr, String s) {
      if (sprkgr.spr_u2042_/* $VF was: spr⁂ */() != null && sprkgr.spr_u2042_/* $VF was: spr⁂ */().size() > 0) {
         Iterator iterator = sprkgr.spr_u2042_/* $VF was: spr⁂ */().iterator();

         while (iterator.hasNext()) {
            Object a;
            sprsuga ax;
            if ((a = iterator.next()) instanceof sprsuga && (ax = (sprsuga)a).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals(s)) {
               return ax.spr_u201D__u253B_/* $VF was: spr”┻ */();
            }
         }
      }

      return "";
   }

   public static void spr_u251E__u2158_/* $VF was: spr┞⅘ */(sprqwq sprqwq, String[] astring, sprhdn sprhdn) {
      sprwvn sprwvn = new sprwvn();
      sprnxga sprnxga = sprqwq.spr_u2545__u253B_/* $VF was: spr╅┻ */(
         sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u0003*\u00140]\u000b\u00025\u0006-\u000e6\t*\u000f0\u0017\u000b\u0002?\u0002+\u00027\u0004<")
      );

      int a;
      for (int j1 = a = 0; j1 < sprnxga.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j1 = a) {
         sprkgr sprkgr = sprnxga.spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(a);
         a++;
         sprwvn.add(spr_u2518__u2157_/* $VF was: spr┘⅗ */(sprkgr, sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005X#E5R\u001fS")));
      }

      sprwvn.spr_u2500__u222B_/* $VF was: spr─∫ */();
      sprsnca sprsnca = new sprsnca("Relationships", "");
      sprsnca.spr_u2031_.add(new sprvica("xmlns", "http://schemas.openxmlformats.org/package/2006/relationships"));
      String s2 = ((sprqwq)sprqwq.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(0))
         .spr_u2042_/* $VF was: spr⁂ */()
         .spr_u224B__u06E9__uFEFF__u2014_/* $VF was: spr≋۩﻿— */(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f5\u0010"))
         .spr_u201D__u253B_/* $VF was: spr”┻ */();
      if ((s2 = s2.substring(0, s2.indexOf(63))).startsWith("/")) {
         s2 = s2.substring(1);
      }

      sprvzm ax;
      if ((ax = sprhdn.spr_u232E__u2504_/* $VF was: spr⌮┄ */(s2.trim())) != null) {
         sprywq sprywq = new sprywq();
         spreen spreen = null;

         sprywq sprywqx;
         label50: {
            try {
               spreen = sprhdn.spr_u252C__u2504_/* $VF was: spr┬┄ */(ax);
            } catch (Exception exception) {
               sprywqx = sprywq;
               break label50;
            }

            sprywqx = sprywq;
         }

         sprywqx.spr_u25D1__u251F_/* $VF was: spr◑┟ */(spreen);

         int axx;
         for (int l = axx = 0; l < sprwvn.size(); l = ++axx) {
            String s = (String)sprwvn.get(axx);

            int axxx;
            for (int i1 = axxx = 0; i1 < sprywq.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i1 = ++axxx) {
               sprqwq axxxx;
               if ((axxxx = (sprqwq)sprywq.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(axxx))
                  .spr_u251B__u253B_/* $VF was: spr┛┻ */("Id")
                  .equals(s)) {
                  String s1 = axxxx.spr_u251B__u253B_/* $VF was: spr┛┻ */("TargetMode");
                  sprsnca axxxxx;
                  (axxxxx = new sprsnca("Relationship", "")).spr_u2031_.add(new sprvica("Id", s));
                  axxxxx.spr_u2031_.add(new sprvica("Target", axxxx.spr_u251B__u253B_/* $VF was: spr┛┻ */("Target")));
                  axxxxx.spr_u2031_.add(new sprvica("TargetMode", sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s1) ? "Internal" : s1));
                  axxxxx.spr_u2031_.add(new sprvica("Type", axxxx.spr_u251B__u253B_/* $VF was: spr┛┻ */("Type")));
                  sprsnca.spr_u2444__u2157_/* $VF was: spr⑄⅗ */(axxxxx);
               }
            }
         }

         spreen.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         sprsnca.spr_uFE3B__u2158_/* $VF was: spr︻⅘ */(astring);
      }
   }

   public static String spr_u222B__u2158_/* $VF was: spr∫⅘ */(sprqwq sprqwq, spraqca[] aspraqca) {
      String s = "";
      s = new StringBuilder()
         .insert(0, s)
         .append(
            sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000b\u0005^1Y3S\u001fY0XvO;[8Dk\u0015>C\"Gl\u0018y@!@x@e\u00199E1\u0018d\u0007f\u0007y\u0007o\u0018.Z:S%^1\u0014t\t"
            )
         )
         .toString();
      s = new StringBuilder()
         .insert(0, s)
         .append(
            sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "e$8\t6\t0\u00048\u000b0\u001d8\u00130\b7*<\u00131\b=G\u0018\u000b>\b+\u000e-\u000f4Z{\u000f-\u0013)]vH.\u0010.I.Tw\b+\u0000v3\u000bHkWiVv5\u001c$t\u001f4\u000bt\u0004hS7JkWiViThR{YeH\u001a\u00067\b7\u000e:\u00065\u000e#\u0006-\u000e6\t\u0014\u0002-\u000f6\u0003g"
            )
         )
         .toString();
      String a;
      String s3 = a = spr_u2518__u2157_/* $VF was: spr┘⅗ */(
         sprqwq.spr_u2595__u253A_/* $VF was: spr▕┺ */(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("d?P8V\"B$R\u001bR\"_9S")),
         sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u000b>\b+\u000e-\u000f4")
      );
      String ax;
      if ((ax = s3.substring(s3.lastIndexOf(45) + 1)).toLowerCase().equals("sha1")) {
         aspraqca[0] = spraqca.spr_u2031_;
      } else if (ax.toLowerCase().equals(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("%_7\u0005c\u0001"))) {
         aspraqca[0] = spraqca.spr_u2026_;
      } else {
         aspraqca[0] = spraqca.spr_u2031_;
      }

      s = new StringBuilder()
         .insert(0, s)
         .append(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\n\u000e>\t8\u0013,\u0015<*<\u00131\b=G\u0018\u000b>\b+\u000e-\u000f4Z{"))
         .append(a)
         .append(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\tj\u0018\u0005^1Y7C#E3z3C>X2\t"))
         .toString();

      int axx;
      for (int k = axx = 0; k < sprqwq.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = ++axx) {
         sprkgr axxx;
         if ((axxx = sprqwq.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(axx))
            .spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
            .startsWith(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0002?\u0002+\u00027\u0004<"))) {
            s = new StringBuilder()
               .insert(0, s)
               .append(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0004R0R$R8T3\u0017\u0002N&Rk\u0015"))
               .append(spr_u2518__u2157_/* $VF was: spr┘⅗ */(axxx, "Type"))
               .append(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("{G\f5\u0010Z{"))
               .append(spr_u2518__u2157_/* $VF was: spr┘⅗ */(axxx, sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0004~")))
               .append(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("Eg"))
               .toString();
            sprqwq axxxx;
            if ((axxxx = axxx.spr_u2243__u253B_/* $VF was: spr≃┻ */(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002E7Y%Q9E;D"))) != null) {
               s = new StringBuilder().insert(0, s).append(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\r\u00158\t*\u00016\u00154\u0014g")).toString();

               int axxxxx;
               for (int l = axxxxx = 0; l < axxxx.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = axxxxx) {
                  sprkgr sprkgrx = axxxx.spr_u25CF__u253A_/* $VF was: spr●┺ */().spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(axxxxx);
                  StringBuilder stringbuilder = new StringBuilder()
                     .insert(0, s)
                     .append(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("jc$V8D0X$Zvv:P9E?C>Zk\u0015"))
                     .append(spr_u2518__u2157_/* $VF was: spr┘⅗ */(sprkgrx, sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u000b>\b+\u000e-\u000f4")));
                  String s4 = sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("t\tj\u0018\u0002E7Y%Q9E;\t");
                  axxxxx++;
                  s = stringbuilder.append(s4).toString();
               }

               s = new StringBuilder().insert(0, s).append(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("eH\r\u00158\t*\u00016\u00154\u0014g")).toString();
            }

            s = new StringBuilder()
               .insert(0, s)
               .append(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000b\u0012^1R%C\u001bR\"_9Svv:P9E?C>Zk\u0015"))
               .append(
                  spr_u2518__u2157_/* $VF was: spr┘⅗ */(
                     axxx.spr_u2243__u253B_/* $VF was: spr≃┻ */(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("#0\u0000<\u0014-*<\u00131\b=")),
                     sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("v:P9E?C>Z")
                  )
               )
               .append(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("Eg[v#0\u0000<\u0014-*<\u00131\b=Ye#0\u0000<\u0014-18\u000b,\u0002g"))
               .append(axxx.spr_u2243__u253B_/* $VF was: spr≃┻ */(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("s?P3D\"a7[#R")).spr_u201D__u253B_/* $VF was: spr”┻ */())
               .append(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("[v#0\u0000<\u0014-18\u000b,\u0002g"))
               .toString();
            s = new StringBuilder().insert(0, s).append(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0018\u0004R0R$R8T3\t")).toString();
         }
      }

      return new StringBuilder().insert(0, s).append(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("eH\n\u000e>\t<\u0003\u0010\t?\bg")).toString();
   }

   public static void spr_u2120__u2157_/* $VF was: spr℠⅗ */(String s, String[] astring, sprhdn sprhdn) {
      sprywq a = new sprywq();
      a.spr_u224B__u253B_/* $VF was: spr≋┻ */(
         sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "j\b.Z:\u0017 R$D?X8\nt\u0006x\u0007t\u00173Y5X2^8Pk\u0015\u0003c\u0010\u001an\u0015i\tjq?OvO;[8DlZ2D%^k\u0015>C\"Gl\u0018yD5_3Z7DxX&R8O;[0X$Z7C%\u00199E1\u0018&V5\\7P3\u0018d\u0007f\u0001yS?P?C7[{D?P8V\"B$Rt\t"
            )
            + s
            + sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("[v!0\u001fg")
      );
      spr_u251E__u2158_/* $VF was: spr┞⅘ */(a.spr_u252F__u253B_/* $VF was: spr┯┻ */(), astring, sprhdn);
   }

   public static void spr_u232C__u2157_/* $VF was: spr⌬⅗ */(sprqwq sprqwq, String[] astring, String s) {
      boolean flag = false;
      astring[0] = astring[0] + "<" + sprqwq.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
      String a;
      sprqwq sprqwqx;
      if ((a = sprqwq.spr_u251B__u253B_/* $VF was: spr┛┻ */("xmlns")) != null && !spr_u2031_.containsKey(a)) {
         sprqwqx = sprqwq;
         astring[0] = new StringBuilder()
            .insert(0, astring[0])
            .append(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("vO;[8Dk\u0015"))
            .append(a)
            .append(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("{"))
            .toString();
         spr_u2031_.put(a, 0);
      } else {
         if (s != null && !spr_u2031_.containsKey(s)) {
            astring[0] = new StringBuilder()
               .insert(0, astring[0])
               .append(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("vO;[8Dk\u0015"))
               .append(s)
               .append(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("{"))
               .toString();
            spr_u2031_.put(s, 0);
         }

         sprqwqx = sprqwq;
      }

      if (sprqwqx.spr_u25A2__u253B_/* $VF was: spr▢┻ */()) {
         sprwvn sprwvn = new sprwvn();
         spralq spralq = new spralq();
         Iterator iterator = sprqwq.spr_u2042_/* $VF was: spr⁂ */().iterator();

         while (iterator.hasNext()) {
            Object ax;
            if ((ax = iterator.next()) instanceof sprsuga) {
               sprsuga axx;
               sprsuga sprsugax = axx = (sprsuga)ax;
               int axxx = sprsugax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().charAt(0);
               String s2 = sprsugax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
               if (axxx < 'a') {
                  s2 = new StringBuilder().insert(0, "z").append(s2).toString();
               }

               spralq.put(s2, axx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               sprwvn.add(s2);
            }
         }

         sprwvn.spr_u2500__u222B_/* $VF was: spr─∫ */();

         for (Object __recoveredObject285 : sprwvn) { String s5 = (String)__recoveredObject285;
            String s6 = (String)spralq.get(s5);
            sprsuga sprsugax;
            if ((sprsugax = sprqwq.spr_u2042_/* $VF was: spr⁂ */().spr_u224B__u06E9__uFEFF__u2014_/* $VF was: spr≋۩﻿— */(s6)).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().startsWith("xmlns")) {
               if (sprsugax.spr_u2540_/* $VF was: spr╀ */() != null && !spr_u2031_.containsKey(sprsugax.spr_u2540_/* $VF was: spr╀ */())) {
                  String ax = astring[0];
                  astring[0] = new StringBuilder()
                     .insert(0, ax)
                     .append(" ")
                     .append(sprsugax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
                     .append(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0015"))
                     .append(sprsugax.spr_u2540_/* $VF was: spr╀ */())
                     .append(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("{"))
                     .toString();
               }
            } else {
               String s7 = sprsugax.spr_u2540_/* $VF was: spr╀ */();
               if (sprsugax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0004~"))) {
                  s7 = sprdsca.spr_u2525__u2157_/* $VF was: spr┥⅗ */(s7);
               }

               String ax = astring[0];
               astring[0] = new StringBuilder()
                  .insert(0, ax)
                  .append(" ")
                  .append(sprsugax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
                  .append(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z{"))
                  .append(s7)
                  .append(sprduo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015"))
                  .toString();
            }
         }
      }

      astring[0] = astring[0] + ">";
      sprnxga sprnxga = sprqwq.spr_u25CF__u253A_/* $VF was: spr●┺ */();

      int i;
      for (int j = i = 0; j < sprnxga.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++i) {
         sprkgr sprkgr;
         if ((sprkgr = sprnxga.spr_u25A6__uFE3B__uFEFF__u2014_/* $VF was: spr▦︻﻿— */(i)).spr_u2586__u2122_/* $VF was: spr▆™ */() != 14 && sprkgr.spr_u2586__u2122_/* $VF was: spr▆™ */() != 3) {
            spr_u232C__u2157_/* $VF was: spr⌬⅗ */((sprqwq)sprkgr, astring, s);
         } else {
            astring[0] = astring[0] + ((sprunga)sprkgr).spr_u2540_/* $VF was: spr╀ */();
         }
      }

      astring[0] = new StringBuilder()
         .insert(0, astring[0])
         .append(sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("[v"))
         .append(sprqwq.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
         .append(">")
         .toString();
   }
}
