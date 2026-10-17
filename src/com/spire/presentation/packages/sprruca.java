package com.spire.presentation.packages;


import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprff;
import com.spire.presentation.packages.sprhada;
import com.spire.presentation.packages.sprlcia;
import com.spire.presentation.packages.sprmla;
import com.spire.presentation.packages.sprnjd;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprqfd;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprqxn;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.spruc;
import com.spire.presentation.packages.sprucq;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprxfd;
public class sprruca implements sprmla {
   private sprhada spr_u00A9_;
   private int spr_u2019_;
   private byte[] spr_u00B6_;
   private int spr_u201C_;
   private boolean spr_u2018_;
   private byte[] spr_u2020_;
   private spruc spr_u2026_;
   private byte[] spr_u203C_;
   private byte[] spr_u201D_;
   private int spr_u2031_;

   public sprruca(sprff sprff) {
      this.spr_u2019_ = sprff.spr_u257C_/* $VF was: spr╼ */();
      this.spr_u2026_ = new sprqfd(sprff);
      byte[] abyte3 = new byte[this.spr_u2019_];
      boolean flag3 = true;
      this.spr_u203C_ = abyte3;
      byte[] abyte2 = new byte[this.spr_u2019_ * 2];
      boolean flag2 = true;
      this.spr_u2020_ = abyte2;
      byte[] abyte1 = new byte[this.spr_u2026_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag1 = true;
      this.spr_u201D_ = abyte1;
      byte[] abyte = new byte[this.spr_u2026_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      this.spr_u00B6_ = abyte;
      this.spr_u00A9_ = new sprhada(sprff);
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) {
      return this.spr_u25A6__uFE3C_/* $VF was: spr▦︼ */((byte)i, abyte, j);
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = this.spr_u00A9_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */();
      astring[1] = sprqxn.spr_u2156__u201C_/* $VF was: spr⅖“ */("i~\u0007c");
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u00A9_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      byte[] abyte1 = new byte[this.spr_u2031_];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, this.spr_u2031_);
      return abyte;
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      int l = 0;

      int i1;
      for (int j1 = i1 = 0; j1 != j; j1 = i1) {
         byte b0 = abyte[i + i1];
         int k1 = k + l;
         i1++;
         l += this.spr_u25A6__uFE3C_/* $VF was: spr▦︼ */(b0, abyte1, k1);
      }

      return l;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u2018_ = (boolean)i;
      byte[] abyte;
      byte[] abyte1;
      sprt sprtx;
      sprruca sprruca;
      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprt, sprxfd.class)) {
         sprxfd sprxfdx;
         sprxfd sprxfdx__local85_17 = sprxfdx = (sprxfd)sprt;
         abyte = sprxfdx__local85_17.spr_u2587__u2013_/* $VF was: spr▇– */();
         abyte1 = sprxfdx__local85_17.spr_u232C__uFE3C_/* $VF was: spr⌬︼ */();
         this.spr_u2031_ = sprxfdx__local85_17.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() / 8;
         sprtx = sprxfdx__local85_17.spr_u2447_/* $VF was: spr⑇ */();
         sprruca = this;
      } else {
         if (!spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprt, sprnjd.class)) {
            throw new sprquha(sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("5W*X0P8\u0019,X.X1\\(\\.J|I=J/\\8\u0019(V||\u001da"));
         }

         sprnjd sprnjdx;
         sprnjd sprnjdx__local97_17 = sprnjdx = (sprnjd)sprt;
         abyte = sprnjdx__local97_17.spr_u252A_/* $VF was: spr┪ */();
         byte[] abyte4 = new byte[0];
         boolean flag1 = true;
         abyte1 = abyte4;
         this.spr_u2031_ = this.spr_u2026_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */() / 2;
         sprtx = sprnjdx__local97_17.spr_u25D1_/* $VF was: spr◑ */();
         sprruca = this;
      }

      byte[] abyte3 = new byte[sprruca.spr_u2019_];
      boolean flag = true;
      byte[] abyte2 = abyte3;
      this.spr_u2026_.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(sprtx);
      abyte3[this.spr_u2019_ - 1] = 1;
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, this.spr_u2019_);
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u2026_.spr_u257E_/* $VF was: spr╾ */(this.spr_u201D_, 0);
      abyte2[this.spr_u2019_ - 1] = 0;
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, this.spr_u2019_);
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(abyte, 0, abyte.length);
      this.spr_u2026_.spr_u257E_/* $VF was: spr╾ */(this.spr_u00B6_, 0);
      abyte2[this.spr_u2019_ - 1] = 2;
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, this.spr_u2019_);
      boolean flag2 = true;
      this.spr_u00A9_.spr_u2510_/* $VF was: spr┐ */(true, new sprnjd(sprtx, this.spr_u00B6_));
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return (i + this.spr_u201C_) / this.spr_u2019_ * this.spr_u2019_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_uFEFF__u2014__u06E9_/* $VF was: spr﻿—۩ */(true);
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return this.spr_u2018_ ? i + this.spr_u201C_ + this.spr_u2031_ : i + this.spr_u201C_ - this.spr_u2031_;
   }

   @Override
   public int spr_u257E_(byte[] arg0, int arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprruca)(this)).spr_u201C_;
      int recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2020_;
      int recoveredValue3 = recoveredValue2.length;
      byte[] recoveredValue4 = new byte[recoveredValue3];
      byte[] recoveredValue5 = recoveredValue4;
      ((com.spire.presentation.packages.sprruca)(this)).spr_u201C_ = 0;
      boolean recoveredValue6 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2018_;
      if (!((recoveredValue6 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprhada recoveredValue7 = ((com.spire.presentation.packages.sprruca)(this)).spr_u00A9_;
         byte[] recoveredValue8 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2020_;
         int recoveredValue9 = ((com.spire.presentation.packages.sprhada)(recoveredValue7)).spr_u2543_((byte[])(recoveredValue8), (int)(0), (byte[])(recoveredValue5), (int)(0));
         com.spire.presentation.packages.sprhada recoveredValue10 = ((com.spire.presentation.packages.sprruca)(this)).spr_u00A9_;
         byte[] recoveredValue11 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2020_;
         int recoveredValue12 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2019_;
         int recoveredValue13 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2019_;
         int recoveredValue14 = ((com.spire.presentation.packages.sprhada)(recoveredValue10)).spr_u2543_((byte[])(recoveredValue11), (int)(recoveredValue12), (byte[])(recoveredValue5), (int)(recoveredValue13));
         com.spire.presentation.packages.sprvvja recoveredValue15 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprvvja recoveredValue16 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
         com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue15), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue16), (int)(arg1), (int)(recoveredValue1));
         com.spire.presentation.packages.spruc recoveredValue17 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2026_;
         ((com.spire.presentation.packages.spruc)(recoveredValue17)).spr_u2449_((byte[])(recoveredValue5), (int)(0), (int)(recoveredValue1));
         this.spr_u2541__uFE3C_();
         byte[] recoveredValue18 = ((com.spire.presentation.packages.sprruca)(this)).spr_u203C_;
         com.spire.presentation.packages.sprvvja recoveredValue19 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue18));
         com.spire.presentation.packages.sprvvja recoveredValue20 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
         int recoveredValue21 = (arg1 + recoveredValue1);
         int recoveredValue22 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2031_;
         com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue19), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue20), (int)(recoveredValue21), (int)(recoveredValue22));
         this.spr_uFEFF__u2014__u06E9_((boolean)(((0 & 1) != 0)));
         int recoveredValue23 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2031_;
         int recoveredValue24 = (recoveredValue1 + recoveredValue23);
         return (int)(recoveredValue24);
      }
      int recoveredValue25 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2031_;
      if (recoveredValue1 <= recoveredValue25) {
         this.spr_u2541__uFE3C_();
         byte[] recoveredValue26 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2020_;
         int recoveredValue27 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2031_;
         int recoveredValue28 = (recoveredValue1 - recoveredValue27);
         boolean recoveredValue29 = this.spr_u2527__uFE3C_((byte[])(recoveredValue26), (int)(recoveredValue28));
         if (!((recoveredValue29 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.sprlcia recoveredValue33 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprqxn.spr_u2156__u201C_((java.lang.String)(("V'XfX.^%PfR(\u001b\u0003z\u001e\u001b Z/W#_"))))));
            throw recoveredValue33;
         }
         this.spr_uFEFF__u2014__u06E9_((boolean)(((0 & 1) != 0)));
         int recoveredValue34 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2031_;
         int recoveredValue35 = (recoveredValue1 - recoveredValue34);
         return (int)(recoveredValue35);
      } else {
         com.spire.presentation.packages.spruc recoveredValue36 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2026_;
         byte[] recoveredValue37 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2020_;
         int recoveredValue38 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2031_;
         int recoveredValue39 = (recoveredValue1 - recoveredValue38);
         ((com.spire.presentation.packages.spruc)(recoveredValue36)).spr_u2449_((byte[])(recoveredValue37), (int)(0), (int)(recoveredValue39));
         com.spire.presentation.packages.sprhada recoveredValue40 = ((com.spire.presentation.packages.sprruca)(this)).spr_u00A9_;
         byte[] recoveredValue41 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2020_;
         int recoveredValue42 = ((com.spire.presentation.packages.sprhada)(recoveredValue40)).spr_u2543_((byte[])(recoveredValue41), (int)(0), (byte[])(recoveredValue5), (int)(0));
         com.spire.presentation.packages.sprhada recoveredValue43 = ((com.spire.presentation.packages.sprruca)(this)).spr_u00A9_;
         byte[] recoveredValue44 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2020_;
         int recoveredValue45 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2019_;
         int recoveredValue46 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2019_;
         int recoveredValue47 = ((com.spire.presentation.packages.sprhada)(recoveredValue43)).spr_u2543_((byte[])(recoveredValue44), (int)(recoveredValue45), (byte[])(recoveredValue5), (int)(recoveredValue46));
         com.spire.presentation.packages.sprvvja recoveredValue48 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprvvja recoveredValue49 = com.spire.presentation.packages.sprvvja.spr_u2243__u2158_((java.lang.Object)(arg0));
         int recoveredValue50 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2031_;
         int recoveredValue51 = (recoveredValue1 - recoveredValue50);
         com.spire.presentation.packages.sprvvja.spr_u2026__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprvvja)(recoveredValue48), (int)(0), (com.spire.presentation.packages.sprvvja)(recoveredValue49), (int)(arg1), (int)(recoveredValue51));
         this.spr_u2541__uFE3C_();
         byte[] recoveredValue52 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2020_;
         int recoveredValue53 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2031_;
         int recoveredValue54 = (recoveredValue1 - recoveredValue53);
         boolean recoveredValue55 = this.spr_u2527__uFE3C_((byte[])(recoveredValue52), (int)(recoveredValue54));
         if (!((recoveredValue55 ? 1 : 0) != 0)) {
            com.spire.presentation.packages.sprlcia recoveredValue59 = new com.spire.presentation.packages.sprlcia((java.lang.String)((com.spire.presentation.packages.sprqxn.spr_u2156__u201C_((java.lang.String)(("V'XfX.^%PfR(\u001b\u0003z\u001e\u001b Z/W#_"))))));
            throw recoveredValue59;
         }
         this.spr_uFEFF__u2014__u06E9_((boolean)(((0 & 1) != 0)));
         int recoveredValue60 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2031_;
         int recoveredValue61 = (recoveredValue1 - recoveredValue60);
         return (int)(recoveredValue61);
      }
   }

   private void spr_uFEFF__u2014__u06E9_(boolean arg0) {
      this.spr_u00A9_.spr_u2504_();
      this.spr_u2026_.spr_u2504_();
      this.spr_u201C_ = 0;
      sprvvja.spr_u246B__u2447__uFEFF__u2014_(sprvvja.spr_u2243__u2158_(this.spr_u2020_), 0, this.spr_u2020_.length);
      if (arg0) {
         sprvvja.spr_u246B__u2447__uFEFF__u2014_(sprvvja.spr_u2243__u2158_(this.spr_u203C_), 0, this.spr_u203C_.length);
      }

      byte[] var10001 = new byte[this.spr_u2019_];
      boolean var10003 = true;
      byte[] var2 = var10001;
      var10001[this.spr_u2019_ - 1] = 2;
      this.spr_u2026_.spr_u2449_(var2, 0, this.spr_u2019_);
   }

   private /* synthetic */ int spr_u25A6__uFE3C_(byte arg0, byte[] arg1, int arg2) {
        this.spr_u2020_[this.spr_u201C_++] = arg0;
        sprruca sprruca2 = this;
        if (sprruca2.spr_u201C_ == sprruca2.spr_u2020_.length) {
            int n;
            sprruca sprruca3;
            if (this.spr_u2018_) {
                sprruca sprruca4 = this;
                sprruca sprruca5 = this;
                sprruca3 = sprruca5;
                n = sprruca4.spr_u00A9_.spr_u2543_(sprruca5.spr_u2020_, 0, arg1, arg2);
                sprruca4.spr_u2026_.spr_u2449_(arg1, arg2, this.spr_u2019_);
            } else {
                sprruca sprruca6 = this;
                sprruca3 = sprruca6;
                sprruca sprruca7 = this;
                sprruca6.spr_u2026_.spr_u2449_(sprruca7.spr_u2020_, 0, this.spr_u2019_);
                n = sprruca7.spr_u00A9_.spr_u2543_(this.spr_u2020_, 0, arg1, arg2);
            }
            sprruca3.spr_u201C_ = this.spr_u2019_;
            sprruca sprruca8 = this;
            sprvvja.spr_u2026__u2449__uFEFF__u2014_((sprvvja)sprvvja.spr_u2243__u2158_((Object)this.spr_u2020_), (int)sprruca8.spr_u2019_, (sprvvja)sprvvja.spr_u2243__u2158_((Object)sprruca8.spr_u2020_), (int)0, (int)this.spr_u2019_);
            return n;
        }
        return 0;
    }

   private /* synthetic */ void spr_u2541__uFE3C_() {
        sprruca sprruca2 = this;
        byte[] byArray = new byte[sprruca2.spr_u2019_];
        sprruca2.spr_u2026_.spr_u257E_(byArray, 0);
        int n = 0;
        int n2 = n;
        while (n2 < this.spr_u203C_.length) {
            sprruca sprruca3 = this;
            int n3 = n;
            byte by = spresca.spr_u2507__u2158_((Object)(spresca.spr_u232E__u2158_((Object)sprruca3.spr_u00B6_[n], (int)6) ^ spresca.spr_u232E__u2158_((Object)this.spr_u201D_[n3], (int)6) ^ spresca.spr_u232E__u2158_((Object)byArray[n], (int)6)), (int)9);
            sprruca3.spr_u203C_[n3] = by;
            n2 = ++n;
        }
    }

   private boolean spr_u2527__uFE3C_(byte[] arg0, int arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprruca)(this)).spr_u2031_;
         if (recoveredValue2 >= recoveredValue4) {
            return ((1 & 1) != 0);
         } else {
            byte[] recoveredValue5 = ((com.spire.presentation.packages.sprruca)(this)).spr_u203C_;
            byte recoveredValue6 = recoveredValue5[recoveredValue1];
            java.lang.Byte recoveredValue7 = java.lang.Byte.valueOf((byte)(recoveredValue6));
            int recoveredValue8 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue7), (int)(6));
            int recoveredValue9 = (arg1 + recoveredValue1);
            byte recoveredValue10 = arg0[recoveredValue9];
            java.lang.Byte recoveredValue11 = java.lang.Byte.valueOf((byte)(recoveredValue10));
            int recoveredValue12 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue11), (int)(6));
            if (recoveredValue8 == recoveredValue12) {
               int recoveredValue13 = recoveredValue1 + (1);
               int recoveredValue14 = (int)(recoveredValue13);
               int recoveredValue15 = (int)(recoveredValue13);
               recoveredValue1 = recoveredValue14;
               recoveredValue2 = recoveredValue15;
               continue looprecoveredValue3;
            } else {
               return ((0 & 1) != 0);
            }
         }
      }
   }
}
