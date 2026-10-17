package com.spire.presentation.packages;

@sprtea
public final class sprmdaa implements sprcda {
   public String spr_u2440__u25CD_/* $VF was: spr⑀◍ */(sprwnaa sprwnaa, sprqwq sprqwq, sprhcaa sprhcaa) throws sprqrz {
      String s = sprhcaa.spr_u25D0__u25D0_/* $VF was: spr◐◐ */().spr_u2578__u2505_/* $VF was: spr╸┅ */();
      sprxwha a;
      if (!(a = new sprruha(sprsbj.spr_u2156__u201C_/* $VF was: spr⅖“ */("C[5\u00002\u0017Dt{t1u4\u0001C[5\u0000C_4\u0001C[5")).spr_u215A__u21C6__uFEFF__u2014_/* $VF was: spr⅚⇆﻿— */(s))
         .spr_u2587__u2019__uFEFF__u2014_/* $VF was: spr▇’﻿— */()) {
         sprhiaa sprhiaax = sprhiaa.spr_u21C7_;
         Object[] aobject1 = new Object[1];
         boolean flag1 = true;
         aobject1[0] = s;
         sprwnaa.spr_u25D1__u25CF_/* $VF was: spr◑● */(sprqwq, sprhcaa, sprhiaax, aobject1);
         return null;
      }

      String ax = a.spr_u2120__uFE34__uFEFF__u2014_/* $VF was: spr℠︴﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(1).spr_u2540_/* $VF was: spr╀ */();
      String s2 = a.spr_u2120__uFE34__uFEFF__u2014_/* $VF was: spr℠︴﻿— */().spr_u232C__u00A9_/* $VF was: spr⌬© */(2).spr_u2540_/* $VF was: spr╀ */();

      float axx;
      try {
         axx = Float.parseFloat(ax);
      } catch (NumberFormatException numberformatexception) {
         sprhiaa sprhiaa = com.spire.presentation.packages.sprhiaa.spr_u2046_;
         Object[] aobject2 = new Object[2];
         boolean flag2 = true;
         aobject2[0] = ax;
         aobject2[1] = s;
         sprwnaa.spr_u25D1__u25CF_/* $VF was: spr◑● */(sprqwq, sprhcaa, sprhiaa, aobject2);
         return null;
      }

      String s3;
      float f1;
      if (s2.equals("pt")
         || s2.equals("in")
         || s2.equals("cm")
         || s2.equals("mm")
         || s2.equals(sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00025"))
         || s2.equals(sprsbj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Mg"))) {
         s3 = s2;
         f1 = axx;
      } else if (s2.equals(sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017;"))) {
         s3 = "pt";
         f1 = axx * 12.0F;
      } else if (s2.equals(sprsbj.spr_u2156__u201C_/* $VF was: spr⅖“ */("Jo"))) {
         s3 = "in";
         f1 = axx / 72.0F;
      } else if (s2.equals(sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003<"))) {
         s3 = "pt";
         f1 = axx * 1238.0F / 1157.0F;
      } else {
         if (!s2.equals("sp")) {
            sprhiaa sprhiaaxx = sprhiaa.spr_u201D_;
            Object[] aobject = new Object[2];
            boolean flag = true;
            aobject[0] = s2;
            aobject[1] = s;
            sprwnaa.spr_u25D1__u25CF_/* $VF was: spr◑● */(sprqwq, sprhcaa, sprhiaaxx, aobject);
            return null;
         }

         s3 = "pt";
         f1 = axx / 65536.0F;
      }

      return sprpkja.spr_u244A__u2444__uFEFF__u2014_/* $VF was: spr⑊⑄﻿— */(f1) + s3;
   }

   @Override
   public void spr_u2476__u2122_/* $VF was: spr⑶™ */(sprwnaa sprwnaa, sprqwq sprqwq, sprnbaa sprnbaa) throws sprqrz {
      String a;
      if (!sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(a = this.spr_u2440__u25CD_/* $VF was: spr⑀◍ */(sprwnaa, sprqwq, sprnbaa.spr_u2538__u2022_/* $VF was: spr┸• */()[0]), null)) {
         if (sprnbaa.spr_u232D__u25D0_/* $VF was: spr⌭◐ */() == 2) {
            sprwnaa.spr_u222F__u25CD_/* $VF was: spr∯◍ */(sprqwq);
            sprwnaa.spr_u25D0__u25CD_/* $VF was: spr◐◍ */(sprqwq, sprsbj.spr_u2156__u201C_/* $VF was: spr⅖“ */("ElX~Kz")).spr_uFE3C__u253B_/* $VF was: spr︼┻ */("width", a);
         } else {
            sprqwq ax = sprwnaa.spr_u252A__u25CD_/* $VF was: spr┪◍ */(sprqwq, "span");
            ax.spr_uFE3C__u253B_/* $VF was: spr︼┻ */(
               "style",
               new StringBuilder()
                  .insert(0, sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n9\u0015?\u000e6J4\u0002>\u0013b"))
                  .append(a)
                  .append(sprsbj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013yGq\\2[vRz\u0012/"))
                  .toString()
            );
            sprwnaa.spr_u2122__u25CF_/* $VF was: spr™● */(ax, sprooz.spr_u2156__u201C_/* $VF was: spr⅖“ */("ø"), false);
         }
      }
   }
}
