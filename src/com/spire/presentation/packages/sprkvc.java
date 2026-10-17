package com.spire.presentation.packages;

import java.util.Enumeration;
import java.util.Hashtable;

public class sprkvc implements sprgg {
   public static final int spr_u2020_ = 4;
   public sprsc spr_u2026_;
   private Hashtable spr_u203C_;
   private Short spr_u201D_;
   private sprwyc spr_u2031_;

   @Override
   public com.spire.presentation.packages.sprgg spr_u201C__uFEFF__u2014_() {
      java.lang.Short recoveredValue0 = this.spr_u201D_;
      short recoveredValue1 = ((java.lang.Short)(recoveredValue0)).shortValue();
      java.util.Hashtable recoveredValue2 = this.spr_u203C_;
      java.lang.Short recoveredValue3 = this.spr_u201D_;
      java.lang.Object recoveredValue4 = ((java.util.Hashtable)(recoveredValue2)).get((java.lang.Object)(recoveredValue3));
      com.spire.presentation.packages.sprlc recoveredValue5 = (com.spire.presentation.packages.sprlc)(recoveredValue4);
      com.spire.presentation.packages.sprlc recoveredValue6 = com.spire.presentation.packages.sprzsc.spr_u2539__u2023_((short)(recoveredValue1), (com.spire.presentation.packages.sprlc)(recoveredValue5));
      com.spire.presentation.packages.sprlc recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprwyc recoveredValue8 = this.spr_u2031_;
      if (recoveredValue8 == null) {
         com.spire.presentation.packages.sprkvc recoveredValue11 = new com.spire.presentation.packages.sprkvc((java.lang.Short)((this.spr_u201D_)), (com.spire.presentation.packages.sprlc)(recoveredValue7));
         com.spire.presentation.packages.sprsc recoveredValue12 = this.spr_u2026_;
         ((com.spire.presentation.packages.sprkvc)(recoveredValue11)).spr_u252F_((com.spire.presentation.packages.sprsc)(recoveredValue12));
         return (com.spire.presentation.packages.sprgg)(recoveredValue11);
      } else {
         com.spire.presentation.packages.sprwyc recoveredValue13 = this.spr_u2031_;
         ((com.spire.presentation.packages.sprwyc)(recoveredValue13)).spr_u2593__uFE34_((com.spire.presentation.packages.sprlc)(recoveredValue7));
         com.spire.presentation.packages.sprkvc recoveredValue16 = new com.spire.presentation.packages.sprkvc((java.lang.Short)((this.spr_u201D_)), (com.spire.presentation.packages.sprlc)(recoveredValue7));
         com.spire.presentation.packages.sprsc recoveredValue17 = this.spr_u2026_;
         ((com.spire.presentation.packages.sprkvc)(recoveredValue16)).spr_u252F_((com.spire.presentation.packages.sprsc)(recoveredValue17));
         return (com.spire.presentation.packages.sprgg)(recoveredValue16);
      }
   }

   public void spr_u2519__uFE34_/* $VF was: spr┙︴ */() {
      if (this.spr_u2031_ != null && this.spr_u203C_.size() <= 4) {
         Enumeration enumeration;
         Enumeration enumeration1 = enumeration = this.spr_u203C_.elements();

         while (enumeration1.hasMoreElements()) {
            sprlc sprlc = (sprlc)enumeration.nextElement();
            enumeration1 = enumeration;
            this.spr_u2031_.spr_u2593__uFE34_/* $VF was: spr▓︴ */(sprlc);
         }

         this.spr_u2031_ = null;
      }
   }

   @Override
   public sprlc spr_u258D_/* $VF was: spr▍ */() {
      this.spr_u2519__uFE34_/* $VF was: spr┙︴ */();
      if (this.spr_u2031_ != null) {
         sprlc sprlc = sprzsc.spr_u2506__u2023_/* $VF was: spr┆‣ */(this.spr_u201D_);
         this.spr_u2031_.spr_u2593__uFE34_/* $VF was: spr▓︴ */(sprlc);
         return sprlc;
      } else {
         return sprzsc.spr_u2539__u2023_/* $VF was: spr┹‣ */(this.spr_u201D_, (sprlc)this.spr_u203C_.get(this.spr_u201D_));
      }
   }

   @Override
   public void spr_u244A_/* $VF was: spr⑊ */(byte i) {
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.write(i);
      } else {
         Enumeration enumeration;
         for (Enumeration enumeration1 = enumeration = this.spr_u203C_.elements(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
            ((sprlc)enumeration.nextElement()).spr_u244A_/* $VF was: spr⑊ */((byte)i);
         }
      }
   }

   @Override
   public void spr_u25A6__uFEFF__u2014_/* $VF was: spr▦﻿— */(short i) {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(
            sprrcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "r\u0005IJJ\u000bR\u000f\u0006\u001eIJR\u0018G\tMJK\u0005T\u000f\u0006\u0002G\u0019NJG\u0006A\u0005T\u0003R\u0002K\u0019"
            )
         );
      }

      this.spr_u21A0__uFE3B_/* $VF was: spr↠︻ */(spriua.spr_u2501__u2021_/* $VF was: spr━‡ */((short)i));
   }

   @Override
   public void spr_u25A4_/* $VF was: spr▤ */() {
      this.spr_u2519__uFE34_/* $VF was: spr┙︴ */();
   }

   @Override
   public void spr_u252F_/* $VF was: spr┯ */(sprsc sprsc) {
      this.spr_u2026_ = sprsc;
   }

   @Override
   public int spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */() {
      throw new IllegalStateException(
         sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u00069U:\u001a.\u001et\\|\u00013U;\u0010(U=U8\u0010:\u001c2\u001c(\u0010|15\u00129\u0006(")
      );
   }

   @Override
   public byte[] spr_u253B_/* $VF was: spr┻ */(short i) {
      sprlc sprlc;
      if ((sprlc = (sprlc)this.spr_u203C_.get(spriua.spr_u2501__u2021_/* $VF was: spr━‡ */((short)i))) == null) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprrcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u000bU\u0002g\u0006A\u0005T\u0003R\u0002KJ"))
               .append(i)
               .append(sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u001c/U2\u001a(U>\u00105\u001b;U(\u0007=\u00167\u00108"))
               .toString()
         );
      }

      sprlc = sprzsc.spr_u2539__u2023_/* $VF was: spr┹‣ */((short)i, sprlc);
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u2593__uFE34_/* $VF was: spr▓︴ */(sprlc);
      }

      byte[] abyte1 = new byte[sprlc.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprlc.spr_u257E_/* $VF was: spr╾ */(abyte1, 0);
      return abyte;
   }

   @Override
   public sprgg spr_u2535_/* $VF was: spr┵ */() {
      int i;
      if ((i = this.spr_u2026_.spr_u21C7__uFEFF__u2014_/* $VF was: spr⇇﻿— */().spr_uFEFF__u2014__uFE3B_/* $VF was: spr﻿—︻ */()) == 0) {
         sprfzc sprfzc;
         (sprfzc = new sprfzc()).spr_u252F_/* $VF was: spr┯ */(this.spr_u2026_);
         this.spr_u2031_.spr_u2593__uFE34_/* $VF was: spr▓︴ */(sprfzc);
         return sprfzc.spr_u2535_/* $VF was: spr┵ */();
      } else {
         this.spr_u201D_ = spriua.spr_u2501__u2021_/* $VF was: spr━‡ */(sprzsc.spr_u215A__u2022_/* $VF was: spr⅚• */(i));
         this.spr_u21A0__uFE3B_/* $VF was: spr↠︻ */(this.spr_u201D_);
         return this;
      }
   }

   

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      throw new IllegalStateException(
         sprrcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "?U\u000f\u0006\fI\u0018MB\u000fJR\u0005\u0006\rC\u001e\u0006\u000b\u0006\u000eC\fO\u0004O\u001eCJb\u0003A\u000fU\u001e"
         )
      );
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.reset();
      } else {
         Enumeration enumeration;
         for (Enumeration enumeration1 = enumeration = this.spr_u203C_.elements(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
            ((sprlc)enumeration.nextElement()).spr_u2504_/* $VF was: spr┄ */();
         }
      }
   }

   public void spr_u21A0__uFE3B_/* $VF was: spr↠︻ */(Short oshort) {
      if (!this.spr_u203C_.containsKey(oshort)) {
         sprlc sprlc = sprzsc.spr_u2506__u2023_/* $VF was: spr┆‣ */(oshort);
         this.spr_u203C_.put(oshort, sprlc);
      }
   }

   @Override
   public void spr_u2449_/* $VF was: spr⑉ */(byte[] abyte, int i, int j) {
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.write(abyte, i, j);
      } else {
         Enumeration enumeration;
         for (Enumeration enumeration1 = enumeration = this.spr_u203C_.elements(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
            ((sprlc)enumeration.nextElement()).spr_u2449_/* $VF was: spr⑉ */(abyte, i, j);
         }
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      throw new IllegalStateException(
         sprcye.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u00069U:\u001a.\u001et\\|\u00013U;\u0010(U=U8\u0010:\u001c2\u001c(\u0010|15\u00129\u0006(")
      );
   }


   private sprkvc(java.lang.Short arg0, com.spire.presentation.packages.sprlc arg1) {
      super();
      this.spr_u2031_ = null;
      java.util.Hashtable recoveredValue1 = new java.util.Hashtable();
      this.spr_u203C_ = recoveredValue1;
      this.spr_u201D_ = arg0;
      java.util.Hashtable recoveredValue2 = ((com.spire.presentation.packages.sprkvc)(this)).spr_u203C_;
      java.lang.Object recoveredValue3 = ((java.util.Hashtable)(recoveredValue2)).put((java.lang.Object)(arg0), (java.lang.Object)(arg1));
      return;
   }

   public sprkvc() {
      super();
      com.spire.presentation.packages.sprwyc recoveredValue1 = new com.spire.presentation.packages.sprwyc();
      this.spr_u2031_ = recoveredValue1;
      java.util.Hashtable recoveredValue3 = new java.util.Hashtable();
      this.spr_u203C_ = recoveredValue3;
      this.spr_u201D_ = null;
      return;
   }
}
