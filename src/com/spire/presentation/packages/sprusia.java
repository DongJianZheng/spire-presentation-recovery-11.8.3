package com.spire.presentation.packages;

public class sprusia implements sprgy<String>, sprqq<String> {
   private sprdvia spr_u201D_;
   private sprvrx<String> spr_u2031_ = new sprvrx<>();

   @Override
   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   public boolean spr_u2587__u2503_/* $VF was: spr▇┃ */(String s) {
      this.spr_u201D_.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      if (s == null) {
         throw new sprkyja(spraiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("0(,\n7?#3="));
      }

      boolean flag;
      if ((flag = this.spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s)) && this.spr_u201D_.spr_u2529__u2327__uFEFF__u2014_/* $VF was: spr┩⌧﻿— */()) {
         sprlnia.spr_u2585__u2328__uFEFF__u2014_/* $VF was: spr▅⌨﻿— */(s, this.spr_u201D_);
      }

      return flag;
   }

   @Override
   public sprmba<String> spr_u222D__u00AC_/* $VF was: spr∭¬ */() {
      return this.spr_u2031_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public void spr_u2501__u2504_/* $VF was: spr━┄ */(String s) {
      this.spr_u201D_.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      sprioia.spr_u2447__u2247__uFEFF__u2014_/* $VF was: spr⑇≇﻿— */(s);
      if (!this.spr_u2031_.spr_u251A__u00AC_/* $VF was: spr┚¬ */(s)) {
         this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(s);
         if (this.spr_u201D_.spr_u2529__u2327__uFEFF__u2014_/* $VF was: spr┩⌧﻿— */()) {
            sprlnia.spr_u257E__u2327__uFEFF__u2014_/* $VF was: spr╾⌧﻿— */(s, this.spr_u201D_);
         }
      }
   }

   public boolean spr_u2153__u2328__uFEFF__u2014_/* $VF was: spr⅓⌨﻿— */(String s) {
      this.spr_u201D_.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      return this.spr_u2031_.spr_u251A__u00AC_/* $VF was: spr┚¬ */(s);
   }

   public void spr_u253A__u2327__uFEFF__u2014_/* $VF was: spr┺⌧﻿— */(String[] astring, int i) {
      this.spr_u201D_.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      this.spr_u2031_.spr_u2521__u00AC_/* $VF was: spr┡¬ */(astring, i);
   }

   public void spr_u244A__u251E_/* $VF was: spr⑊┞ */(sprvvja sprvvja, int i) {
      this.spr_u201D_.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      ((sprww)this.spr_u2031_).copyTo(sprvvja, i);
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   public sprtca spr_u2102__u2328__uFEFF__u2014_/* $VF was: sprℂ⌨﻿— */() {
      return this.spr_u2031_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   @Override
   public void clear() {
      this.spr_u201D_.spr_u222C__u215C_/* $VF was: spr∬⅜ */();
      this.spr_u2031_.clear();
      if (this.spr_u201D_.spr_u2529__u2327__uFEFF__u2014_/* $VF was: spr┩⌧﻿— */()) {
         sprlnia.spr_u322E__u20DE__u2328__uFEFF__u2014_/* $VF was: spr㈮⃞⌨﻿— */(this.spr_u201D_);
      }
   }

   public boolean spr_u2555__u2525_/* $VF was: spr╕┥ */() {
      return false;
   }

   public sprusia(sprdvia sprdvia) {
      this.spr_u201D_ = sprdvia;
   }

   @Override
   public sprtca<String> iterator() { return this.spr_u222D__u00AC_(); }

   public void spr_u3028__u00AC_(java.lang.Object arg0) {
      java.lang.String recoveredValue0 = (java.lang.String)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprusia)(this)).spr_u2501__u2504_((java.lang.String)(recoveredValue0));
      return;
   }


   public void spr_u2521__u00AC_(java.lang.Object[] arg0, int arg1) {
      java.lang.String[] recoveredValue0 = (java.lang.String[])((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprusia)(this)).spr_u253A__u2327__uFEFF__u2014_((java.lang.String[])(recoveredValue0), (int)(arg1));
      return;
   }


   public boolean spr_u2527__u00AC_(java.lang.Object arg0) {
      java.lang.String recoveredValue0 = (java.lang.String)((java.lang.Object)(arg0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprusia)(this)).spr_u2587__u2503_((java.lang.String)(recoveredValue0));
      return recoveredValue1;
   }


   public boolean spr_u251A__u00AC_(java.lang.Object arg0) {
      java.lang.String recoveredValue0 = (java.lang.String)((java.lang.Object)(arg0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprusia)(this)).spr_u2153__u2328__uFEFF__u2014_((java.lang.String)(recoveredValue0));
      return recoveredValue1;
   }

}
