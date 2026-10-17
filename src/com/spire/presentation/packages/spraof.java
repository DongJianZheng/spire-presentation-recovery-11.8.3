package com.spire.presentation.packages;

import java.util.ArrayList;

import java.util.List;

public final class spraof {
   private byte[] spr_u2026_;
   private final sprirf spr_u203C_;
   private byte[] spr_u201D_;
   private final spropf spr_u2031_;

   public spraof(sprirf sprirf) {
      if (sprirf == null) {
         throw new NullPointerException(sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("MSOSPA\u001d\u000f\u0000\u0012SGQ^"));
      }

      this.spr_u203C_ = sprirf;
      int i = sprirf.spr_u3027__u222E_/* $VF was: spr〧∮ */();
      this.spr_u2031_ = new spropf(sprirf.spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */(), i);
      byte[] abyte1 = new byte[i];
      boolean flag1 = true;
      this.spr_u201D_ = abyte1;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u2026_ = abyte;
   }

   public sprojf spr_u201C__u2242_/* $VF was: spr“≂ */(byte[] abyte, spreqf spreqf, sprrqf sprrqf) {
      if (abyte == null) {
         throw new NullPointerException(sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */(";u%c7w3T?w3c\"0k-v~#|:"));
      }

      if (abyte.length != this.spr_u203C_.spr_u3027__u222E_/* $VF was: spr〧∮ */()) {
         throw new IllegalArgumentException(
            sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("ATHX\u0012RT\u001d_XANSZWy[ZWNF\u001d\\XWYA\u001dFR\u0012_W\u001dWLG\\^\u001dFR\u0012N[GW\u001d][\u0012Y[ZWNF")
         );
      }

      if (spreqf == null) {
         throw new NullPointerException(sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("%y1~7d#b30k-v~#|:"));
      }

      if (sprrqf == null) {
         throw new NullPointerException(sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("RFNz\\AUsYVOWNA\u001d\u000f\u0000\u0012SGQ^"));
      }

      List list = this.spr_u253A__u222F_/* $VF was: spr┺∯ */(abyte, this.spr_u203C_.spr_u3027__u2042_/* $VF was: spr〧⁂ */(), this.spr_u203C_.spr_u21A1__u2242_/* $VF was: spr↡≂ */());
      int i = 0;

      int j;
      for (int j1 = j = 0; j1 < this.spr_u203C_.spr_u21A1__u2242_/* $VF was: spr↡≂ */(); j1 = j) {
         int k1 = this.spr_u203C_.spr_u3027__u2042_/* $VF was: spr〧⁂ */() - 1;
         int l1 = (Integer)list.get(j);
         j++;
         i += k1 - l1;
      }

      i <<= 8 - this.spr_u203C_.spr_u2026__u222F_/* $VF was: spr…∯ */() * sprvof.spr_u2339__u2046_/* $VF was: spr⌹⁆ */(this.spr_u203C_.spr_u3027__u2042_/* $VF was: spr〧⁂ */()) % 8;
      j = (int)Math.ceil(this.spr_u203C_.spr_u2026__u222F_/* $VF was: spr…∯ */() * sprvof.spr_u2339__u2046_/* $VF was: spr⌹⁆ */(this.spr_u203C_.spr_u3027__u2042_/* $VF was: spr〧⁂ */()) / 8.0);
      List list1 = this.spr_u253A__u222F_/* $VF was: spr┺∯ */(
         sprvof.spr_u3028__u222E_/* $VF was: spr〨∮ */(i, j), this.spr_u203C_.spr_u3027__u2042_/* $VF was: spr〧⁂ */(), this.spr_u203C_.spr_u2026__u222F_/* $VF was: spr…∯ */()
      );
      list.addAll(list1);
      byte[][] abyte2 = new byte[this.spr_u203C_.spr_u251A__u222F_/* $VF was: spr┚∯ */()][];
      boolean flag = true;
      byte[][] abyte1 = abyte2;

      int k;
      for (int l = k = 0; l < this.spr_u203C_.spr_u251A__u222F_/* $VF was: spr┚∯ */(); l = k) {
         sprrqf = (sprrqf)new sprtsf()
            .spr_u2103__u222E_/* $VF was: spr℃∮ */(sprrqf.spr_u2592__u222F_/* $VF was: spr▒∯ */())
            .spr_u251C__u222F_/* $VF was: spr├∯ */(sprrqf.spr_u25D0__u222E_/* $VF was: spr◐∮ */())
            .spr_u2449__u222F_/* $VF was: spr⑉∯ */(sprrqf.spr_u2022__u222F_/* $VF was: spr•∯ */())
            .spr_u215B__u222F_/* $VF was: spr⅛∯ */(k)
            .spr_u2156__u222E_/* $VF was: spr⅖∮ */(sprrqf.spr_u2242__u222F_/* $VF was: spr≂∯ */())
            .spr_u2582__u222F_/* $VF was: spr▂∯ */(sprrqf.spr_u258C__u222F_/* $VF was: spr▌∯ */())
            .spr_u2535__u2013_/* $VF was: spr┵– */();
         byte[][] abyte4 = spreqf.spr_u21C7_/* $VF was: spr⇇ */();
         int i1 = k;
         byte[] abyte3 = this.spr_u2042__u2242_/* $VF was: spr⁂≂ */(
            abyte4[k], (Integer)list.get(k), this.spr_u203C_.spr_u3027__u2042_/* $VF was: spr〧⁂ */() - 1 - (Integer)list.get(k), sprrqf
         );
         k++;
         abyte1[i1] = abyte3;
      }

      return new sprojf(this.spr_u203C_, abyte1);
   }

   public spreqf spr_u2528__u222F_/* $VF was: spr┨∯ */(byte[] abyte, sprrqf sprrqf) {
      if (abyte == null) {
         throw new NullPointerException(sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */(";u%c7w3T?w3c\"0k-v~#|:"));
      }

      if (abyte.length != this.spr_u203C_.spr_u3027__u222E_/* $VF was: spr〧∮ */()) {
         throw new IllegalArgumentException(
            sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("ATHX\u0012RT\u001d_XANSZWy[ZWNF\u001d\\XWYA\u001dFR\u0012_W\u001dWLG\\^\u001dFR\u0012N[GW\u001d][\u0012Y[ZWNF")
         );
      }

      if (sprrqf == null) {
         throw new NullPointerException(sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f\"c\u001eq%x\u0017t2b3c%0k-v~#|:"));
      }

      List list = this.spr_u253A__u222F_/* $VF was: spr┺∯ */(abyte, this.spr_u203C_.spr_u3027__u2042_/* $VF was: spr〧⁂ */(), this.spr_u203C_.spr_u21A1__u2242_/* $VF was: spr↡≂ */());
      int i = 0;

      int j;
      for (int j1 = j = 0; j1 < this.spr_u203C_.spr_u21A1__u2242_/* $VF was: spr↡≂ */(); j1 = j) {
         int k1 = this.spr_u203C_.spr_u3027__u2042_/* $VF was: spr〧⁂ */() - 1;
         int l1 = (Integer)list.get(j);
         j++;
         i += k1 - l1;
      }

      i <<= 8 - this.spr_u203C_.spr_u2026__u222F_/* $VF was: spr…∯ */() * sprvof.spr_u2339__u2046_/* $VF was: spr⌹⁆ */(this.spr_u203C_.spr_u3027__u2042_/* $VF was: spr〧⁂ */()) % 8;
      j = (int)Math.ceil(this.spr_u203C_.spr_u2026__u222F_/* $VF was: spr…∯ */() * sprvof.spr_u2339__u2046_/* $VF was: spr⌹⁆ */(this.spr_u203C_.spr_u3027__u2042_/* $VF was: spr〧⁂ */()) / 8.0);
      List list1 = this.spr_u253A__u222F_/* $VF was: spr┺∯ */(
         sprvof.spr_u3028__u222E_/* $VF was: spr〨∮ */(i, j), this.spr_u203C_.spr_u3027__u2042_/* $VF was: spr〧⁂ */(), this.spr_u203C_.spr_u2026__u222F_/* $VF was: spr…∯ */()
      );
      list.addAll(list1);
      byte[][] abyte2 = new byte[this.spr_u203C_.spr_u251A__u222F_/* $VF was: spr┚∯ */()][];
      boolean flag = true;
      byte[][] abyte1 = abyte2;

      int k;
      for (int l = k = 0; l < this.spr_u203C_.spr_u251A__u222F_/* $VF was: spr┚∯ */(); l = k) {
         sprrqf = (sprrqf)new sprtsf()
            .spr_u2103__u222E_/* $VF was: spr℃∮ */(sprrqf.spr_u2592__u222F_/* $VF was: spr▒∯ */())
            .spr_u251C__u222F_/* $VF was: spr├∯ */(sprrqf.spr_u25D0__u222E_/* $VF was: spr◐∮ */())
            .spr_u2449__u222F_/* $VF was: spr⑉∯ */(sprrqf.spr_u2022__u222F_/* $VF was: spr•∯ */())
            .spr_u215B__u222F_/* $VF was: spr⅛∯ */(k)
            .spr_u2156__u222E_/* $VF was: spr⅖∮ */(sprrqf.spr_u2242__u222F_/* $VF was: spr≂∯ */())
            .spr_u2582__u222F_/* $VF was: spr▂∯ */(sprrqf.spr_u258C__u222F_/* $VF was: spr▌∯ */())
            .spr_u2535__u2013_/* $VF was: spr┵– */();
         int i1 = k;
         byte[] abyte3 = this.spr_u2042__u2242_/* $VF was: spr⁂≂ */(this.spr_u25A2__u222F_/* $VF was: spr▢∯ */(k), 0, (Integer)list.get(k), sprrqf);
         k++;
         abyte1[i1] = abyte3;
      }

      return new spreqf(this.spr_u203C_, abyte1);
   }

   public byte[] spr_u250F__u222F_/* $VF was: spr┏∯ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2026_);
   }

   public spropf spr_u250D__u222F_/* $VF was: spr┍∯ */() {
      return this.spr_u2031_;
   }

   public sprojf spr_u250A__u222F_/* $VF was: spr┊∯ */(sprrqf sprrqf) {
      if (sprrqf == null) {
         throw new NullPointerException(sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("RFNz\\AUsYVOWNA\u001d\u000f\u0000\u0012SGQ^"));
      }

      byte[][] abyte2 = new byte[this.spr_u203C_.spr_u251A__u222F_/* $VF was: spr┚∯ */()][];
      boolean flag = true;
      byte[][] abyte = abyte2;

      int i;
      for (int j = i = 0; j < this.spr_u203C_.spr_u251A__u222F_/* $VF was: spr┚∯ */(); j = i) {
         sprrqf = (sprrqf)new sprtsf()
            .spr_u2103__u222E_/* $VF was: spr℃∮ */(sprrqf.spr_u2592__u222F_/* $VF was: spr▒∯ */())
            .spr_u251C__u222F_/* $VF was: spr├∯ */(sprrqf.spr_u25D0__u222E_/* $VF was: spr◐∮ */())
            .spr_u2449__u222F_/* $VF was: spr⑉∯ */(sprrqf.spr_u2022__u222F_/* $VF was: spr•∯ */())
            .spr_u215B__u222F_/* $VF was: spr⅛∯ */(i)
            .spr_u2156__u222E_/* $VF was: spr⅖∮ */(sprrqf.spr_u2242__u222F_/* $VF was: spr≂∯ */())
            .spr_u2582__u222F_/* $VF was: spr▂∯ */(sprrqf.spr_u258C__u222F_/* $VF was: spr▌∯ */())
            .spr_u2535__u2013_/* $VF was: spr┵– */();
         int k = i;
         byte[] abyte1 = this.spr_u2042__u2242_/* $VF was: spr⁂≂ */(this.spr_u25A2__u222F_/* $VF was: spr▢∯ */(i), 0, this.spr_u203C_.spr_u3027__u2042_/* $VF was: spr〧⁂ */() - 1, sprrqf);
         i++;
         abyte[k] = abyte1;
      }

      return new sprojf(this.spr_u203C_, abyte);
   }

   public sprlkf spr_u25D1__u2042_/* $VF was: spr◑⁂ */() {
      byte[][] abyte2 = new byte[this.spr_u203C_.spr_u251A__u222F_/* $VF was: spr┚∯ */()][];
      boolean flag = true;
      byte[][] abyte = abyte2;

      int i;
      for (int j = i = 0; j < abyte.length; j = i) {
         int k = i;
         byte[] abyte1 = this.spr_u25A2__u222F_/* $VF was: spr▢∯ */(i);
         i++;
         abyte[k] = abyte1;
      }

      return new sprlkf(this.spr_u203C_, abyte);
   }

   public sprirf spr_u253E__u2013_/* $VF was: spr┾– */() {
      return this.spr_u203C_;
   }

   public byte[] spr_u2102__u222F_/* $VF was: sprℂ∯ */(byte[] abyte, sprrqf sprrqf) {
      sprrqf = (sprrqf)new sprtsf()
         .spr_u2103__u222E_/* $VF was: spr℃∮ */(sprrqf.spr_u2592__u222F_/* $VF was: spr▒∯ */())
         .spr_u251C__u222F_/* $VF was: spr├∯ */(sprrqf.spr_u25D0__u222E_/* $VF was: spr◐∮ */())
         .spr_u2449__u222F_/* $VF was: spr⑉∯ */(sprrqf.spr_u2022__u222F_/* $VF was: spr•∯ */())
         .spr_u2535__u2013_/* $VF was: spr┵– */();
      return this.spr_u2031_.spr_u25A4__u222E_/* $VF was: spr▤∮ */(abyte, sprrqf.spr_u21C7_/* $VF was: spr⇇ */());
   }

   public void spr_u2158__u222E_/* $VF was: spr⅘∮ */(byte[] abyte, byte[] abyte1) {
      if (abyte == null) {
         throw new NullPointerException(sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("%u5b3d\u001du/C3u20k-v~#|:"));
      }

      if (abyte.length != this.spr_u203C_.spr_u3027__u222E_/* $VF was: spr〧∮ */()) {
         throw new IllegalArgumentException(
            sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("ATHX\u0012RT\u001dAXQOWIyXKnWXV\u001d\\XWYA\u001dFR\u0012_W\u001dWLG\\^\u001dFR\u0012N[GW\u001d][\u0012Y[ZWNF")
         );
      }

      if (abyte1 == null) {
         throw new NullPointerException(sprtza.spr_u2156__u201C_/* $VF was: spr⅖“ */("`#r:y5C3u20k-v~#|:"));
      }

      if (abyte1.length != this.spr_u203C_.spr_u3027__u222E_/* $VF was: spr〧∮ */()) {
         throw new IllegalArgumentException(
            sprrun.spr_u2156__u201C_/* $VF was: spr⅖“ */("N[GW\u001d][\u0012MG_^TQnWXV\u001d\\XWYA\u001dFR\u0012_W\u001dWLG\\^\u001dFR\u0012N[GW\u001d][\u0012Y[ZWNF")
         );
      }

      this.spr_u201D_ = abyte;
      this.spr_u2026_ = abyte1;
   }

   public byte[] spr_u21A1__u222F_/* $VF was: spr↡∯ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   private List<Integer> spr_u253A__u222F_(byte[] arg0, int arg1, int arg2) {
      if (arg0 == null) {
         throw new NullPointerException(sprrun.spr_u2156__u201C_("_NU\u001d\u000f\u0000\u0012SGQ^"));
      } else if (arg1 != 4 && arg1 != 16) {
         throw new IllegalArgumentException(sprtza.spr_u2156__u201C_("!08u3t%0\"\u007fvr30b09bv!`"));
      } else {
         int var4 = sprvof.spr_u2339__u2046_(arg1);
         if (arg2 > 8 * arg0.length / var4) {
            throw new IllegalArgumentException(sprrun.spr_u2156__u201C_("]HFqWSUIZ\u001dFR]\u001dPTU"));
         } else {
            ArrayList var5 = new ArrayList();

            int var6;
            for(int var10000 = var6 = 0; var10000 < arg0.length; var10000 = var6) {
               int var7;
               for(int var8 = var7 = 8 - var4; var8 >= 0; var8 = var7 -= var4) {
                  var5.add(arg0[var6] >> var7 & arg1 - 1);
                  if (var5.size() == arg2) {
                     return var5;
                  }
               }

               ++var6;
            }

            return var5;
         }
      }
   }

   private byte[] spr_u25A2__u222F_(int arg0) {
      if (arg0 >= 0 && arg0 < this.spr_u203C_.spr_u251A__u222F_()) {
         return this.spr_u2031_.spr_u25A4__u222E_(this.spr_u201D_, sprvof.spr_u3028__u222E_((long)arg0, 32));
      } else {
         throw new IllegalArgumentException(sprtza.spr_u2156__u201C_("?~2u.09e\"09vvr9e8t%"));
      }
   }

   private byte[] spr_u2042__u2242_(byte[] arg0, int arg1, int arg2, sprrqf arg3) {
      int var5 = this.spr_u203C_.spr_u3027__u222E_();
      if (arg0 == null) {
         throw new NullPointerException(sprtza.spr_u2156__u201C_("%d7b\"X7c>0k-v~#|:"));
      } else if (arg0.length != var5) {
         throw new IllegalArgumentException((new StringBuilder()).insert(0, sprrun.spr_u2156__u201C_("NF\\@Iz\\AU\u0012SWXVN\u0012I]\u001dPX\u0012")).append(var5).append(sprtza.spr_u2156__u201C_("4i\"u%")).toString());
      } else if (arg3 == null) {
         throw new NullPointerException(sprrun.spr_u2156__u201C_("RFNz\\AUsYVOWNA\u001d\u000f\u0000\u0012SGQ^"));
      } else if (arg3.spr_u21C7_() == null) {
         throw new NullPointerException(sprtza.spr_u2156__u201C_("9d%X7c>Q2t$u%cvr/d307b$q/0k-v~#|:"));
      } else if (arg1 + arg2 > this.spr_u203C_.spr_u3027__u2042_() - 1) {
         throw new IllegalArgumentException(sprrun.spr_u2156__u201C_("_\\J\u001dQUST\\\u001d^X\\ZFU\u0012PGNF\u001d\\RF\u001dPX\u0012Z@XSIWO\u0012IZ\\\\\u001dE"));
      } else if (arg2 == 0) {
         return arg0;
      } else {
         byte[] var6 = this.spr_u2042__u2242_(arg0, arg1, arg2 - 1, arg3);
         arg3 = (sprrqf)((sprtsf)((sprtsf)((sprtsf)(new sprtsf()).spr_u2103__u222E_(arg3.spr_u2592__u222F_())).spr_u251C__u222F_(arg3.spr_u25D0__u222E_())).spr_u2449__u222F_(arg3.spr_u2022__u222F_()).spr_u215B__u222F_(arg3.spr_u253C__u222F_()).spr_u2156__u222E_(arg1 + arg2 - 1).spr_u2582__u222F_(0)).spr_u2535__u2013_();
         byte[] var7 = this.spr_u2031_.spr_u25A4__u222E_(this.spr_u2026_, arg3.spr_u21C7_());
         arg3 = (sprrqf)((sprtsf)((sprtsf)((sprtsf)(new sprtsf()).spr_u2103__u222E_(arg3.spr_u2592__u222F_())).spr_u251C__u222F_(arg3.spr_u25D0__u222E_())).spr_u2449__u222F_(arg3.spr_u2022__u222F_()).spr_u215B__u222F_(arg3.spr_u253C__u222F_()).spr_u2156__u222E_(arg3.spr_u2242__u222F_()).spr_u2582__u222F_(1)).spr_u2535__u2013_();
         byte[] var8 = this.spr_u2031_.spr_u25A4__u222E_(this.spr_u2026_, arg3.spr_u21C7_());
         byte[] var10000 = new byte[var5];
         byte var10002 = 1;
         byte[] var9 = var10000;

         int var10;
         for(int var13 = var10 = 0; var13 < var5; var13 = var10) {
            var10002 = var6[var10];
            int var10001 = var10;
            var10002 = (byte)(var10002 ^ var8[var10]);
            ++var10;
            var9[var10001] = var10002;
         }

         return this.spr_u2031_.spr_u21C7__u2242_(var7, var9);
      }
   }
}
