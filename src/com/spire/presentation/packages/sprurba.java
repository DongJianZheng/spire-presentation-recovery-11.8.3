package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprurba {
   public sprwvn spr_u2022_ = new sprwvn();
   public sprhfr spr_u00AE_;
   public sprhfr spr_u00A9_;
   public sprhfr spr_u2019_;
   public sprhfr spr_u00B6_;
   public sprhfr spr_u201C_;
   public int spr_u2018_;
   public sprtyo<String, Integer> spr_u2020_;
   public sprhfr spr_u2026_;
   public sprhfr spr_u203C_;
   public sprhfr spr_u201D_;
   public sprwvn spr_u2031_ = new sprwvn();

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (this.spr_u2022_.size() > 0) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("numFmts", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         int l = 0;
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("count", String.valueOf(this.spr_u2022_.size()));

         for (int ax = 0; l < this.spr_u2022_.size(); l = ax) {
            Object object = this.spr_u2022_.get(ax);
            ax++;
            ((sprlnba)object).spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
         }
      }

      if (this.spr_u203C_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u203C_);
      }

      if (this.spr_u201C_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201C_);
      }

      if (this.spr_u201D_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201D_);
      }

      if (this.spr_u2026_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2026_);
      }

      if (this.spr_u2031_.size() > 0) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("cellXfs", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         int k = 0;
         sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("count", String.valueOf(this.spr_u2031_.size()));

         for (int j = 0; k < this.spr_u2031_.size(); k = j) {
            Object object1 = this.spr_u2031_.get(j);
            j++;
            ((sprawba)object1).spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
         }
      }

      if (this.spr_u00AE_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u00AE_);
      }

      if (this.spr_u00A9_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u00A9_);
      }

      if (this.spr_u2019_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2019_);
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("numFmts", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null) {
         sprhfr[] asprhfr = sprhfrx.spr_u2122__u253C_/* $VF was: spr™┼ */("numFmt", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         int i = asprhfr.length;

         int ax;
         for (int j1 = ax = 0; j1 < i; j1 = ax) {
            sprhfr sprhfrxx = asprhfr[ax];
            sprlnba axx = new sprlnba();
            axx.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrxx);
            this.spr_u2022_.add(axx);
            if (axx.spr_u2031_ > this.spr_u2018_) {
               this.spr_u2018_ = axx.spr_u2031_;
            }

            ax++;
            this.spr_u2020_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(axx.spr_u201D_, axx.spr_u2031_);
         }
      }

      this.spr_u203C_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("fonts", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201C_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("fills", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("borders", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2026_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("cellStyleXfs", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("cellXfs", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null) {
         sprhfr[] asprhfr1 = sprhfrx.spr_u2122__u253C_/* $VF was: spr™┼ */("xf", sprhfrx.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         int k = asprhfr1.length;

         int l;
         for (int i1 = l = 0; i1 < k; i1 = l) {
            sprhfr sprhfrxx = asprhfr1[l];
            sprawba sprawba = new sprawba();
            sprawba.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrxx);
            l++;
            this.spr_u2031_.add(sprawba);
         }
      }

      this.spr_u00AE_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("dxfs", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u00A9_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("tableStyles", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2019_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
   }

   public sprurba() {
      this.spr_u2020_ = new sprtyo<>();
      this.spr_u2018_ = 177;
   }
}
