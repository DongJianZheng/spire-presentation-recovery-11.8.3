package com.spire.presentation.packages;

@sprtea
public abstract class sprzeo {
   private sprdfo spr_u201D_;
   @sprtea
   public sprlmo spr_u2031_;

   public sprdfo spr_u2154__uFE3B_/* $VF was: spr⅔︻ */() {
      return this.spr_u201D_;
   }

   public sprmrn spr_u2514__u2518_/* $VF was: spr└┘ */(sprphja sprphja, sprcno sprcno) {
      sprmrn sprmrn;
      if ((sprmrn = this.spr_u2510__u2515_/* $VF was: spr┐┕ */(sprcno)) == null) {
         return null;
      }

      this.spr_u25A9__u2518_/* $VF was: spr▩┘ */(sprmrn, sprphja);
      return sprmrn;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 5 << 1;
      int l1 = 5 << 3 ^ 2;
      int i2 = 1 << 3;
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

   public abstract sprmrn spr_u2588__u2518_/* $VF was: spr█┘ */(sprcno sprcno);

   public sprmrn spr_u2510__u2515_/* $VF was: spr┐┕ */(sprcno sprcno) {
      if (sprcno.spr_u2579__u2519_/* $VF was: spr╹┙ */()) {
         sprmrn sprmrn = this.spr_u2588__u2518_/* $VF was: spr█┘ */(sprcno);
         if (!this.spr_u2031_.spr_u258B__u2518_/* $VF was: spr▋┘ */() || !sprcno.spr_u244A__u2519_/* $VF was: spr⑊┙ */()) {
            return sprmrn;
         }

         this.spr_u3180__u2518_/* $VF was: sprㆀ┘ */();
      }

      return this.spr_u3181__u2518_/* $VF was: sprㆁ┘ */(sprcno);
   }

   public static sprzeo spr_u2551__u2515_/* $VF was: spr║┕ */(byte[] abyte, sprlmo sprlmo) {
      return spr_u25A2__u2518_/* $VF was: spr▢┘ */(new sprdfo(abyte), sprlmo);
   }

   public static sprzeo spr_u25A2__u2518_/* $VF was: spr▢┘ */(sprdfo sprdfo, sprlmo sprlmo) {
      switch (sprdfo.spr_u2585__u2519_/* $VF was: spr▅┙ */()) {
         case 1:
         case 2:
            return new sprzoo(sprdfo, sprlmo);
         case 3:
            return new spruko(sprdfo, sprlmo);
         case 4:
         case 5:
            return new sprdjo(sprdfo, sprlmo);
         default:
            throw new IllegalStateException(sprhtc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015{+{/b.5-p4t&|,p`a9e%;"));
      }
   }

   public sprzeo(sprdfo sprdfo, sprlmo sprlmo) {
      this.spr_u2031_ = sprlmo;
      this.spr_u201D_ = sprdfo;
   }

   private void spr_u3180__u2518_() {
      com.spire.presentation.packages.sprlmo recoveredValue0 = ((com.spire.presentation.packages.sprzeo)(this)).spr_u2031_;
      com.spire.presentation.packages.sprqt recoveredValue1 = ((com.spire.presentation.packages.sprlmo)(recoveredValue0)).spr_u2159__u00AC_();
      java.lang.String recoveredValue2 = "\u0006]?Y-Q']k[*V%W?\u0018)]k[$J9](L'AkJ.V/]9]/\u0018*KkN.[?W9\u0018,J*H#Q(Ke\u0018\rY'T)Y(SkL$\u0018)Q?U*HkJ.V/]9Q%_kO\"T'\u0018)]kH.J-W9U.\\e";
      java.lang.String recoveredValue3 = com.spire.presentation.packages.spripe.spr_u2156__u201C_((java.lang.String)(recoveredValue2));
      ((com.spire.presentation.packages.sprqt)(recoveredValue1)).spr_u251A__u2013_((int)(1), (int)(3), (java.lang.String)(recoveredValue3));
      return;
   }

   private com.spire.presentation.packages.sprmrn spr_u3181__u2518_(com.spire.presentation.packages.sprcno arg0) {
      com.spire.presentation.packages.sprbmo recoveredValue3 = new com.spire.presentation.packages.sprbmo((com.spire.presentation.packages.sprdfo)((this.spr_u201D_)), (com.spire.presentation.packages.sprlmo)((this.spr_u2031_)));
      boolean recoveredValue4 = ((com.spire.presentation.packages.sprcno)(arg0)).spr_u2157__u2513_();
      com.spire.presentation.packages.sprmrn recoveredValue5 = ((com.spire.presentation.packages.sprbmo)(recoveredValue3)).spr_u2585__u2514_((boolean)(((0 & 1) != 0)), (boolean)(recoveredValue4));
      return (com.spire.presentation.packages.sprmrn)(recoveredValue5);
   }

   private void spr_u25A9__u2518_(com.spire.presentation.packages.sprmrn arg0, com.spire.presentation.packages.sprphja arg1) {
      com.spire.presentation.packages.sprqgp recoveredValue0 = ((com.spire.presentation.packages.sprmrn)(arg0)).spr_u322B__u20E1__u00AC_();
      if (recoveredValue0 != null) {
         com.spire.presentation.packages.sprdfo recoveredValue1 = this.spr_u201D_;
         com.spire.presentation.packages.sprpeja recoveredValue2 = ((com.spire.presentation.packages.sprdfo)(recoveredValue1)).spr_u2476__u2519_();
         com.spire.presentation.packages.sprgeja recoveredValue3 = com.spire.presentation.packages.sprgeja.spr_u2122__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprpeja)(recoveredValue2));
         com.spire.presentation.packages.sprgeja recoveredValue6 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)((com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_())), (com.spire.presentation.packages.sprphja)(arg1));
         com.spire.presentation.packages.sprqgp recoveredValue7 = com.spire.presentation.packages.sprqgp.spr_u2508__u2520_((com.spire.presentation.packages.sprgeja)(recoveredValue3), (com.spire.presentation.packages.sprgeja)(recoveredValue6));
         com.spire.presentation.packages.sprqgp recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.sprqgp recoveredValue9 = ((com.spire.presentation.packages.sprmrn)(arg0)).spr_u322B__u20E1__u00AC_();
         ((com.spire.presentation.packages.sprqgp)(recoveredValue9)).spr_u2544__u2520_((com.spire.presentation.packages.sprqgp)(recoveredValue8), (int)(1));
         return;
      } else {
         com.spire.presentation.packages.sprqgp recoveredValue11 = new com.spire.presentation.packages.sprqgp();
         ((com.spire.presentation.packages.sprmrn)(arg0)).spr_u2595__u2508_((com.spire.presentation.packages.sprqgp)(recoveredValue11));
         com.spire.presentation.packages.sprdfo recoveredValue12 = this.spr_u201D_;
         com.spire.presentation.packages.sprpeja recoveredValue13 = ((com.spire.presentation.packages.sprdfo)(recoveredValue12)).spr_u2476__u2519_();
         com.spire.presentation.packages.sprgeja recoveredValue14 = com.spire.presentation.packages.sprgeja.spr_u2122__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprpeja)(recoveredValue13));
         com.spire.presentation.packages.sprgeja recoveredValue17 = new com.spire.presentation.packages.sprgeja((com.spire.presentation.packages.sprsuja)((com.spire.presentation.packages.sprsuja.spr_u2518__u25A0_())), (com.spire.presentation.packages.sprphja)(arg1));
         com.spire.presentation.packages.sprqgp recoveredValue18 = com.spire.presentation.packages.sprqgp.spr_u2508__u2520_((com.spire.presentation.packages.sprgeja)(recoveredValue14), (com.spire.presentation.packages.sprgeja)(recoveredValue17));
         com.spire.presentation.packages.sprqgp recoveredValue19 = recoveredValue18;
         com.spire.presentation.packages.sprqgp recoveredValue20 = ((com.spire.presentation.packages.sprmrn)(arg0)).spr_u322B__u20E1__u00AC_();
         ((com.spire.presentation.packages.sprqgp)(recoveredValue20)).spr_u2544__u2520_((com.spire.presentation.packages.sprqgp)(recoveredValue19), (int)(1));
         return;
      }
   }
}
