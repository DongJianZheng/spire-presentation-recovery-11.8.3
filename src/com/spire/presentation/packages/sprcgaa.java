package com.spire.presentation.packages;

@sprtea
public final class sprcgaa implements sprqga {
   @Override
   public void spr_u251F__u00A7_/* $VF was: spr┟§ */(sprwnaa sprwnaa, sprqwq sprqwq, sprhsz sprhsz) throws sprogaa, sprieaa, sprqrz {
      int a = sprvhaa.spr_u322E__u20DE__u25CF_/* $VF was: spr㈮⃞● */(sprhsz.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */())[1];
      sprzvz ax = sprhsz.spr_u2538__u2022_/* $VF was: spr┸• */()[0];
      String axx;
      if ((axx = sprhsz.spr_u2538__u2022_/* $VF was: spr┸• */()[0].spr_u25D0__u25D0_/* $VF was: spr◐◐ */().spr_u2578__u2505_/* $VF was: spr╸┅ */()).length() == 0) {
         sprhiaa sprhiaa = com.spire.presentation.packages.sprhiaa.spr_u2328_;
         Object[] aobject1 = new Object[0];
         boolean flag1 = true;
         sprwnaa.spr_u25D1__u25CF_/* $VF was: spr◑● */(sprqwq, ax, sprhiaa, aobject1);
      } else {
         sprvrx sprvrx = new sprvrx(axx.length());

         int axxx;
         for (int k1 = axxx = 0; k1 < axx.length(); k1 = ++axxx) {
            char axxxx;
            switch (axxxx = axx.charAt(axxx)) {
               case 'c':

                  sprvrx.add("center");
                  break;
               case 'l':
                  sprvrx.add("left");
                  break;
               case 'r':
                  sprvrx.add("right");
                  break;
               default:
                  sprhiaa sprhiaax = sprhiaa.spr_u2030_;
                  Object[] aobject2 = new Object[1];
                  boolean flag2 = true;
                  aobject2[0] = Character.toString(axxxx);
                  sprwnaa.spr_u25D1__u25CF_/* $VF was: spr◑● */(sprqwq, ax, sprhiaax, aobject2);
                  sprvrx.add("center");
            }
         }

         if ((axxx = sprvrx.size()) < a) {
            sprhiaa sprhiaaxx = sprhiaa.spr_uFEFF__u2014_;
            Object[] aobject = new Object[2];
            boolean flag = true;
            aobject[0] = sprpkja.spr_u2444__u2444__uFEFF__u2014_/* $VF was: spr⑄⑄﻿— */(axx.length());
            aobject[1] = sprpkja.spr_u2444__u2444__uFEFF__u2014_/* $VF was: spr⑄⑄﻿— */(a);
            sprwnaa.spr_u25D1__u25CF_/* $VF was: spr◑● */(sprqwq, ax, sprhiaaxx, aobject);
         }

         if (sprhsz.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */().spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */().size() != 0) {
            sprqwq sprqwqx = sprwnaa.spr_u25D0__u25CD_/* $VF was: spr◐◍ */(sprqwq, sprfql.spr_u2156__u201C_/* $VF was: spr⅖“ */("{Mw[z\\"));

            for (Object __recoveredObject54 : sprhsz.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()) { sprmtz sprmtz = (sprmtz)__recoveredObject54;
               sprqwq sprqwqx__local55_23 = sprwnaa.spr_u25D0__u25CD_/* $VF was: spr◐◍ */(sprqwqx, sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\u001da"));
               sprvrx axxxx;
               int k = (axxxx = ((sprnbaa)sprmtz).spr_u2538__u2022_/* $VF was: spr┸• */()[0].spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */()).size();

               int axxxxx;
               for (int i1 = axxxxx = 0; i1 < axxx && axxxxx < k; i1 = axxxxx) {
                  sprmtz sprmtzx = (sprmtz)axxxx.get(axxxxx);
                  sprqwq axxxxxx;
                  (axxxxxx = sprwnaa.spr_u25D0__u25CD_/* $VF was: spr◐◍ */(sprqwqx__local55_23, sprfql.spr_u2156__u201C_/* $VF was: spr⅖“ */("Tb]")))
                     .spr_uFE3C__u253B_/* $VF was: spr︼┻ */(
                        sprdrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("p\u0006\u007f\u001c~\u0007r\u0005z\u000e}"), (String)sprvrx.spr_u232C__u00A9_/* $VF was: spr⌬© */(axxxxx)
                     );
                  sprzvz sprzvzx = ((sprnbaa)sprmtzx).spr_u2538__u2022_/* $VF was: spr┸• */()[0];
                  axxxxx++;
                  sprwnaa.spr_u257C__u25CD_/* $VF was: spr╼◍ */(axxxxxx, sprzvzx.spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */(), true);
               }

               for (int j1 = axxxxx = 0; j1 < axxx - k; j1 = axxxxx) {
                  axxxxx++;
                  sprwnaa.spr_u25D0__u25CD_/* $VF was: spr◐◍ */(sprqwqx__local55_23, sprfql.spr_u2156__u201C_/* $VF was: spr⅖“ */("Tb]"));
               }
            }
         }
      }
   }
}
