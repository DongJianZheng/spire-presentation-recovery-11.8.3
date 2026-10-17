package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprlbl implements sproh {
   private boolean spr_u2018_;
   private final sprzuk spr_u2020_;
   private boolean spr_u2026_;
   private boolean spr_u203C_;
   private int spr_u201D_;
   private sprjs spr_u2031_;

   @Override
   public byte[] spr_u00AC__u00AC_/* $VF was: spr¬¬ */(byte[] abyte) {
      sprzuk sprzuk = this.spr_u2020_;
      sprqxk sprqxkx;
      sprqxk sprqxkx__local17_14 = sprqxkx = this.spr_u2020_.spr_u25D1_/* $VF was: spr◑ */();
      sprgxh sprgxh = sprqxkx__local17_14.spr_u00AC__u203C_/* $VF was: spr¬‼ */();
      BigInteger biginteger = sprqxkx__local17_14.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      BigInteger biginteger1 = sprqxkx__local17_14.spr_u2507__u2046_/* $VF was: spr┇⁆ */();
      spreuh spreuh = sprgxh.spr_u322B__u20E1__u203C_/* $VF was: spr㈫⃡‼ */(abyte);
      if (this.spr_u2018_ || this.spr_u2026_) {
         spreuh = spreuh.spr_u3180__u203C_/* $VF was: sprㆀ‼ */(biginteger1);
      }

      BigInteger biginteger2 = sprzuk.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      if (this.spr_u2018_) {
         biginteger2 = biginteger2.multiply(sprqxkx__local17_14.spr_u224C__u2446_/* $VF was: spr≌⑆ */()).mod(biginteger);
      }

      byte[] abyte1 = spreuh.spr_u3180__u203C_/* $VF was: sprㆀ‼ */(biginteger2).spr_u253D__u203C_/* $VF was: spr┽‼ */().spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2018_/* $VF was: spr‘ */();
      return spryzk.spr_u25A7__u2447_/* $VF was: spr▧⑇ */(this.spr_u203C_, this.spr_u2031_, this.spr_u201D_, abyte, abyte1);
   }

   public sprlbl(sprzuk sprzuk, int i, sprjs sprjs) {
      this.spr_u2020_ = sprzuk;
      this.spr_u201D_ = i;
      this.spr_u2031_ = sprjs;
      this.spr_u2018_ = false;
      this.spr_u2026_ = false;
      this.spr_u203C_ = false;
   }

   public sprlbl(sprzuk sprzuk, int i, sprjs sprjs, boolean j, boolean k, boolean l) {
      this.spr_u2020_ = sprzuk;
      this.spr_u201D_ = i;
      this.spr_u2031_ = sprjs;
      this.spr_u2018_ = (boolean)j;
      sprlbl sprlbl;
      if (j) {
         sprlbl = this;
         this.spr_u2026_ = false;
      } else {
         sprlbl = this;
         this.spr_u2026_ = (boolean)k;
      }

      sprlbl.spr_u203C_ = (boolean)l;
      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(
         new sprfdl(
            sprapm.spr_u2156__u201C_/* $VF was: spr⅖“ */("p5|3f=P\u001b"),
            sprrkl.spr_u2587__u244A_/* $VF was: spr▇⑊ */(this.spr_u2020_.spr_u25D1_/* $VF was: spr◑ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */()),
            sprzuk,
            spriil.spr_u2019_
         )
      );
   }

   @Override
   public int spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */() {
      return this.spr_u2020_.spr_u25D1_/* $VF was: spr◑ */().spr_u00AC__u203C_/* $VF was: spr¬‼ */().spr_u2588_/* $VF was: spr█ */() / 8 * 2 + 1;
   }
}
