package com.spire.presentation.packages;

public class sprrxja<T> extends spryhea {
   private int spr_u203C_;
   private T[] spr_u201D_;
   private int spr_u2031_;

   @Override
   public Object clone() {
      return this.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public void spr_u2531__u2447__uFEFF__u2014_/* $VF was: spr┱⑇﻿— */(sprrxja sprrxja) {
      sprrxja.spr_u201D_ = this.spr_u201D_;
      sprrxja.spr_u203C_ = this.spr_u203C_;
      sprrxja.spr_u2031_ = this.spr_u2031_;
   }

   public sprrxja(T[] aobject, int i, int j) {
      if (aobject == null) {
         throw new sprkyja("array");
      }

      if (i < 0) {
         throw new sprawja(
            "offset", sprcez.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u001adXd\u0010m\u0014~\u001c|\u0010*\u001b\u007f\u0018h\u0010xUx\u0010{\u0000c\u0007o\u0011")
         );
      }

      if (j < 0) {
         throw new sprawja("count", sprjth.spr_u2156__u201C_/* $VF was: spr⅖“ */("EBe\u0000eHlL\u007fD}H+C~@iHy\ryHzXb_nI"));
      }

      if (sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).spr_u2031__u2013_/* $VF was: spr‱– */() - i < j) {
         throw new sprquha(
            sprcez.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ":l\u0013y\u0010~Uk\u001bnUf\u0010d\u0012~\u001d*\u0002o\u0007oUe\u0000~Ue\u0013*\u0017e\u0000d\u0011yUl\u001axU~\u001doUk\u0007x\u0014sUe\u0007*\u0016e\u0000d\u0001*\u001cyUm\u0007o\u0014~\u0010xU~\u001dk\u001b*\u0001b\u0010*\u001b\u007f\u0018h\u0010xUe\u0013*\u0010f\u0010g\u0010d\u0001yUl\u0007e\u0018*\u001cd\u0011o\r*\u0001eU~\u001doUo\u001bnUe\u0013*\u0001b\u0010*\u0006e\u0000x\u0016oUi\u001af\u0019o\u0016~\u001ce\u001b"
            )
         );
      }

      this.spr_u201D_ = (T[])aobject;
      this.spr_u203C_ = i;
      this.spr_u2031_ = j;
   }

      public static <T> boolean spr_u2547__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprrxja<T> arg0, com.spire.presentation.packages.sprrxja<T> arg1) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprrxja.spr_u2506__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprrxja)(arg0), (com.spire.presentation.packages.sprrxja)(arg1));
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         return ((1 & 1) != 0);
      }
      return ((0 & 1) != 0);
   }


   public T[] spr_u2339__u224C_/* $VF was: spr⌹≌ */() {
      return this.spr_u201D_;
   }

   public int spr_u257B__u00A7_/* $VF was: spr╻§ */() {
      return this.spr_u203C_;
   }

      public static <T> boolean spr_u2506__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprrxja<T> arg0, com.spire.presentation.packages.sprrxja<T> arg1) {
      com.spire.presentation.packages.sprrxja recoveredValue0 = ((com.spire.presentation.packages.sprrxja)(arg1)).spr_u215C__u2530_();
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprrxja)(arg0)).spr_u2513__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprrxja)(recoveredValue0));
      return recoveredValue1;
   }


   public sprrxja() {
   }

   public sprrxja spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprrxja sprrxja = new sprrxja();
      this.spr_u2531__u2447__uFEFF__u2014_/* $VF was: spr┱⑇﻿— */(sprrxja);
      return sprrxja;
   }

      public static boolean spr_u2502__u2447__uFEFF__u2014_(com.spire.presentation.packages.sprrxja arg0, com.spire.presentation.packages.sprrxja arg1) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprrxja)(arg0)).spr_u2513__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprrxja)(arg1));
      return recoveredValue0;
   }


   public boolean spr_u2513__u2447__uFEFF__u2014_/* $VF was: spr┓⑇﻿— */(sprrxja<T> sprrxja) {
      return sprrxja.spr_u201D_ == this.spr_u201D_ && sprrxja.spr_u203C_ == this.spr_u203C_ && sprrxja.spr_u2031_ == this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      return spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(object, sprrxja.class) && this.spr_u2513__u2447__uFEFF__u2014_/* $VF was: spr┓⑇﻿— */((sprrxja<T>)object);
   }

   @Override
   public int hashCode() {
      return sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_).hashCode() ^ this.spr_u203C_ ^ this.spr_u2031_;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_;
   }

   public sprrxja(T[] aobject) {
      if (aobject == null) {
         throw new sprkyja("array");
      }

      this.spr_u201D_ = (T[])aobject;
      this.spr_u203C_ = 0;
      this.spr_u2031_ = sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aobject).spr_u2031__u2013_/* $VF was: spr‱– */();
   }

   public void spr_uFEFF__u2014__u252F_(java.lang.Object arg0) {
      com.spire.presentation.packages.sprrxja recoveredValue0 = (com.spire.presentation.packages.sprrxja)((java.lang.Object)(arg0));
      ((com.spire.presentation.packages.sprrxja)(this)).spr_u2531__u2447__uFEFF__u2014_((com.spire.presentation.packages.sprrxja)(recoveredValue0));
      return;
   }

}
