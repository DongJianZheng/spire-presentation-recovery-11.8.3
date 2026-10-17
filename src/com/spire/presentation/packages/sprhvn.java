package com.spire.presentation.packages;

import java.io.FileNotFoundException;
import java.util.Iterator;

@sprtea
public class sprhvn extends sprtsn {
   private int spr_u201D_ = 0;
   public static String spr_u2031_ = "OFD.xml";

   public sprgao spr_u2013__u250E_/* $VF was: spr–┎ */(int i) {
      String s = new StringBuilder().insert(0, "Doc_").append(i).toString();
      if (i >= this.spr_u201D_) {
         this.spr_u201D_ = i + 1;
      }

      sprgao sprgao = new sprgao(s, this);
      return (sprgao)this.spr_u257D__u250E_/* $VF was: spr╽┎ */(s, sprgao);
   }

   public sprzko spr_uFE3B__u2512_/* $VF was: spr︻┒ */() throws Exception {
      sprnco sprnco = this.spr_u232E__u250E_/* $VF was: spr⌮┎ */("OFD.xml");
      return new sprzko(new sprnco(sprnco));
   }

   public void spr_u215B__u2503_/* $VF was: spr⅛┃ */(spreen spreen, boolean i) throws Exception {
      this.spr_u201C_.spr_u2339__u250E_/* $VF was: spr⌹┎ */((boolean)i);

      try {
         this.spr_u222D__u00AE_/* $VF was: spr∭® */();
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      sprqhp sprqhp = new sprqhp(spreen);
      Iterator iterator;
      Iterator iterator1 = iterator = this.spr_u201C_.spr_u2510__u250E_/* $VF was: spr┐┎ */().iterator();

      while (iterator1.hasNext()) {
         sprfdo sprfdo = (sprfdo)iterator.next();
         iterator1 = iterator;
         sprqhp.spr_u2506__u2504_/* $VF was: spr┆┄ */(sprfdo.spr_u2547__u232E_/* $VF was: spr╇⌮ */(), sprfdo.spr_u25D1__u250D_/* $VF was: spr◑┍ */());
      }

      sprqhp.spr_u2547__uFE34_/* $VF was: spr╇︴ */();
      this.spr_u222D_/* $VF was: spr∭ */();
   }

   public sprgao spr_u2158__u2511_/* $VF was: spr⅘┑ */() {
      if (this.spr_uFEFF__u2014__u250E_/* $VF was: spr﻿—┎ */("OFD.xml")) {
         try {
            sprpfo sprpfo;
            if ((sprpfo = this.spr_uFE3B__u2512_/* $VF was: spr︻┒ */().spr_u2031__u2513_/* $VF was: spr‱┓ */()) != null) {
               sprlgo sprlgo = sprpfo.spr_u25A7__u2511_/* $VF was: spr▧┑ */();
               sprgao sprgao = new sprgao(sprlgo.spr_u2042__u250F_/* $VF was: spr⁂┏ */(), this);
               return (sprgao)this.spr_u257D__u250E_/* $VF was: spr╽┎ */(sprlgo.spr_u2042__u250F_/* $VF was: spr⁂┏ */(), sprgao);
            }
         } catch (Exception exception) {
            throw new sprbzia(sprhxr.spr_u2156__u201C_/* $VF was: spr⅖“ */(">&5N\t\r\u001d@时亖覒柰奀赅"));
         }
      }

      return this.spr_u2013__u250E_/* $VF was: spr–┎ */(0);
   }

   public void spr_u246B__u250E_/* $VF was: spr⑫┎ */(String s) throws Exception {
      if (s == null) {
         throw new FileNotFoundException("");
      }

      this.spr_u2042__u00AC_/* $VF was: spr⁂¬ */(s);
   }

   public sprgao spr_u251F__u250E_/* $VF was: spr┟┎ */(int i) {
      String s = new StringBuilder().insert(0, "Doc_").append(i).toString();
      sprgao sprgao = new sprgao(s, this);
      return (sprgao)this.spr_u2536__u250E_/* $VF was: spr┶┎ */(s, sprgao);
   }

   public static sprhvn spr_u2109__u2511_/* $VF was: spr℉┑ */() throws Exception {
      try {
         return new sprhvn(new sprmco());
      } catch (sprwdda sprwdda) {
         throw new sprwdda(
            new StringBuilder().insert(0, sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */("方沲剂庝\u0016!\u001d蘽抆寞嘱嶂伅稝閭ｫ叆嚇ｃ")).append(sprwdda.getMessage()).toString(), sprwdda
         );
      }
   }

   @sprtea
   public sprhvn(sprmco sprmco) {
      super("", null);
      super.spr_u201C_ = sprmco;
      this.spr_u21A0__u250E_/* $VF was: spr↠┎ */();
   }

   public void spr_uFE34__u00AC_/* $VF was: spr︴¬ */(spreen spreen) throws Exception {
      this.spr_u215B__u2503_/* $VF was: spr⅛┃ */(spreen, false);
   }

   public sprgao spr_u2521__u250E_/* $VF was: spr┡┎ */(String s) throws Exception {
      sprgao sprgao = new sprgao(s, this);
      return (sprgao)this.spr_u2536__u250E_/* $VF was: spr┶┎ */(s, sprgao);
   }

   public sprhvn spr_u2590__u2511_/* $VF was: spr▐┑ */(sprzko sprzko) {
      this.spr_u3181__u2511_/* $VF was: sprㆁ┑ */("OFD.xml", sprzko);
      return this;
   }

   public sprgao spr_u2556__u250E_/* $VF was: spr╖┎ */() {
      String s = new StringBuilder().insert(0, "Doc_").append(this.spr_u201D_).toString();
      this.spr_u201D_++;
      sprgao sprgao = new sprgao(s, this);
      return (sprgao)this.spr_u257D__u250E_/* $VF was: spr╽┎ */(s, sprgao);
   }

   public void spr_u2042__u00AC_/* $VF was: spr⁂¬ */(String s) throws Exception {
      sprgfja sprgfja = new sprgfja(s, 2, 3, 1);

      try {
         this.spr_uFE34__u00AC_/* $VF was: spr︴¬ */(sprgfja);
      } finally {
         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   private void spr_u21A0__u250E_() {
      com.spire.presentation.packages.sprmco recoveredValue0 = ((com.spire.presentation.packages.sprtsn)(this)).spr_u201C_;
      com.spire.presentation.packages.sprvrx recoveredValue1 = ((com.spire.presentation.packages.sprmco)(recoveredValue0)).spr_u2510__u250E_();
      com.spire.presentation.packages.sprvrx recoveredValue2 = recoveredValue1;
      if (recoveredValue1 == null) {
         return;
      } else {
         java.util.Iterator recoveredValue3 = ((java.lang.Iterable)(recoveredValue2)).iterator();
         java.util.Iterator recoveredValue4 = recoveredValue3;
         looprecoveredValue5: while (true) {
            boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue4)).hasNext();
            if ((recoveredValue6 ? 1 : 0) == 0) {
               return;
            } else {
               java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue4)).next();
               com.spire.presentation.packages.sprfdo recoveredValue8 = (com.spire.presentation.packages.sprfdo)((java.lang.Object)(recoveredValue7));
               com.spire.presentation.packages.sprfdo recoveredValue9 = recoveredValue8;
               java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprfdo)(recoveredValue8)).spr_u232D__uFEFF__u2014_();
               java.lang.String recoveredValue11 = "Doc_";
               boolean recoveredValue12 = ((java.lang.String)(recoveredValue10)).startsWith((java.lang.String)(recoveredValue11));
               if ((recoveredValue12 ? 1 : 0) == 0) {
                  continue looprecoveredValue5;
               } else {
                  java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprfdo)(recoveredValue9)).spr_u232D__uFEFF__u2014_();
                  java.lang.String recoveredValue14 = "Doc_";
                  java.lang.String recoveredValue15 = "";
                  java.lang.String recoveredValue16 = ((java.lang.String)(recoveredValue13)).replace((java.lang.CharSequence)(recoveredValue14), (java.lang.CharSequence)(recoveredValue15));
                  int recoveredValue17 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue16));
                  int recoveredValue18 = recoveredValue17;
                  int recoveredValue19 = ((com.spire.presentation.packages.sprhvn)(this)).spr_u201D_;
                  if (recoveredValue19 > recoveredValue18) {
                     continue looprecoveredValue5;
                  } else {
                     int recoveredValue20 = (recoveredValue18 + 1);
                     ((com.spire.presentation.packages.sprhvn)(this)).spr_u201D_ = recoveredValue20;
                     continue looprecoveredValue5;
                  }
               }
            }
         }
      }
   }
}
