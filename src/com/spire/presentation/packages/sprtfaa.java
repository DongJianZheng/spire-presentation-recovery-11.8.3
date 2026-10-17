package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprtfaa implements sprqga {
   private String spr_u203C_;
   private int spr_u201D_;
   private String spr_u2031_;

   @Override
   public void spr_u251F__u00A7_/* $VF was: spr┟§ */(sprwnaa sprwnaa, sprqwq sprqwq, sprhsz sprhsz) throws sprogaa, sprieaa, sprqrz {
      sprqwq sprqwqx;
      sprhsz sprhszx;
      if (!sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(this.spr_u203C_, null)) {
         sprqwqx = sprwnaa.spr_u25D0__u25CD_/* $VF was: spr◐◍ */(sprqwq, sprdkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("ewm\u007fktl"));
         sprhszx = sprhsz;
         sprqwqx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("open", this.spr_u203C_);
         sprqwqx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("close", this.spr_u2031_);
      } else {
         sprqwqx = sprqwq;
         sprhszx = sprhsz;
      }

      int i = sprvhaa.spr_u322E__u20DE__u25CF_/* $VF was: spr㈮⃞● */(sprhszx.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */())[1];
      sprqwq sprqwqx__local26_14 = sprwnaa.spr_u25D0__u25CD_/* $VF was: spr◐◍ */(sprqwqx, sprphaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003'\u000f1\u00026"));
      Iterator iterator = sprhsz.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */().iterator();

      label49:
      while (true) {
         for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
            sprmtz sprmtz = (sprmtz)iterator.next();
            sprqwq sprqwqxx = sprwnaa.spr_u25D0__u25CD_/* $VF was: spr◐◍ */(sprqwqx__local26_14, sprdkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("eez"));
            sprvrx a = ((sprnbaa)sprmtz).spr_u2538__u2022_/* $VF was: spr┸• */()[0].spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */();
            int ax = a.size();
            if (this.spr_u201D_ <= 0 || ax <= this.spr_u201D_) {
               int axx;
               for (int l = axx = 0; l < i && axx < ax; l = axx) {
                  sprmtz sprmtzx = (sprmtz)a.get(axx);
                  sprqwq sprqwqxxx = sprwnaa.spr_u25D0__u25CD_/* $VF was: spr◐◍ */(sprqwqxx, sprphaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u001a7"));
                  sprzvz sprzvz = ((sprnbaa)sprmtzx).spr_u2538__u2022_/* $VF was: spr┸• */()[0];
                  axx++;
                  sprwnaa.spr_u257C__u25CD_/* $VF was: spr╼◍ */(sprqwqxxx, sprzvz.spr_u322D__u20DF__u21C6_/* $VF was: spr㈭⃟⇆ */(), true);
               }

               for (int i1 = axx = 0; i1 < i - ax; i1 = axx) {
                  axx++;
                  sprwnaa.spr_u25D0__u25CD_/* $VF was: spr◐◍ */(sprqwqxx, sprdkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("eel"));
               }
               continue label49;
            }

            sprhiaa sprhiaa = com.spire.presentation.packages.sprhiaa.spr_u21C6_;
            Object[] aobject = new Object[2];
            boolean flag = true;
            aobject[0] = sprhsz.spr_u2585__u258F_/* $VF was: spr▅▏ */().spr_u2440__u00A7_/* $VF was: spr⑀§ */();
            aobject[1] = this.spr_u201D_;
            sprwnaa.spr_u25D1__u25CF_/* $VF was: spr◑● */(sprqwqxx, sprmtz, sprhiaa, aobject);
         }

         return;
      }
   }

   public sprtfaa() {
      this(0, null, null);
   }

   public sprtfaa(String s, String s1) {
      this(0, s, s1);
   }

   public sprtfaa(int i, String s, String s1) {
      this.spr_u201D_ = i;
      this.spr_u203C_ = s;
      this.spr_u2031_ = s1;
   }
}
