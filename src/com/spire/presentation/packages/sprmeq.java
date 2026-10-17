package com.spire.presentation.packages;

import java.util.ArrayList;

public class sprmeq {
   @sprdla(spr_u2522__u00AE_ = "succeeded")
   private boolean spr_u201C_;
   @sprdla(spr_u2522__u00AE_ = "purchase_cost")
   private int spr_u2018_;
   @sprdla(spr_u2522__u00AE_ = "subscription_list")
   private ArrayList<sprfgq> spr_u2020_;
   @sprdla(spr_u2522__u00AE_ = "purchase_count")
   private int spr_u2026_;
   @sprdla(spr_u2522__u00AE_ = "message")
   private String spr_u203C_;
   @sprdla(spr_u2522__u00AE_ = "errorcode")
   private String spr_u201D_;
   @sprdla(spr_u2522__u00AE_ = "license_key")
   private String spr_u2031_;

   public sprmeq(boolean i, String s, String s1, int j, int k, String s2, ArrayList<sprfgq> arraylist) {
      this.spr_u201C_ = (boolean)i;
      this.spr_u201D_ = s;
      this.spr_u203C_ = s1;
      this.spr_u2026_ = j;
      this.spr_u2018_ = k;
      this.spr_u2031_ = s2;
      this.spr_u2020_ = arraylist;
   }

   public ArrayList<sprfgq> spr_u2247__u2532_/* $VF was: spr≇┲ */() {
      return this.spr_u2020_;
   }

   public String spr_u2046__u2531_/* $VF was: spr⁆┱ */() {
      return this.spr_u201D_;
   }

   public sprmeq() {
   }

   public void spr_u00A7__u2531_/* $VF was: spr§┱ */(ArrayList<sprfgq> arraylist) {
      this.spr_u2020_ = arraylist;
   }

   @Override
   public int hashCode() {
      Object[] aobject = new Object[7];
      boolean flag = true;
      aobject[0] = this.spr_u201C_;
      aobject[1] = this.spr_u201D_;
      aobject[2] = this.spr_u203C_;
      aobject[3] = this.spr_u2026_;
      aobject[4] = this.spr_u2018_;
      aobject[5] = this.spr_u2031_;
      aobject[6] = this.spr_u2020_;
      return sprwfq.spr_u322F__u20E0__u2531_/* $VF was: spr㈯⃠┱ */(aobject);
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder;
      (stringbuilder = new StringBuilder()).append(sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("&n$q6\"\u0016w'q&p,r1k*l\tk6v\nw1r0veyO"));
      stringbuilder.append(sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000]\u0000]S\bC\u001eE\u0018D\u0018DG\u0000")).append(this.spr_u201C_).append("\n");
      stringbuilder.append(sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\"e\" p7m7a*f 8e")).append(this.spr_u201D_).append("\n");
      stringbuilder.append(sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000]\u0000]M\u0018S\u000eA\u001aEG\u0000")).append(this.spr_u203C_).append("\n");
      stringbuilder.append(sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\"e\"5w7a-c6g\u0006m0l18e")).append(this.spr_u2026_).append("\n");
      stringbuilder.append(sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0000]\u0000\rU\u000fC\u0015A\u000eE>O\u000eTG\u0000")).append(this.spr_u2018_).append("\n");
      stringbuilder.append(sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"e\"en,a l6g\u000eg<8e")).append(this.spr_u2031_).append("\n");
      stringbuilder.append(sprzbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("]\u0000]\u0000\u000eU\u001fS\u001eR\u0014P\tI\u0012N1I\u000eTG\u0000"))
         .append(this.spr_u2020_)
         .append("\n");
      stringbuilder.append(sprcvz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007fO"));
      return stringbuilder.toString();
   }

   public void spr_u258E__u2532_/* $VF was: spr▎┲ */(String s) {
      this.spr_u2031_ = s;
   }

   public void spr_u233B__u2532_/* $VF was: spr⌻┲ */(String s) {
      this.spr_u201D_ = s;
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      } else if (object != null && this.getClass() == object.getClass()) {
         sprmeq sprmeq = (sprmeq)object;
         return this.spr_u201C_ == sprmeq.spr_u201C_
            && this.spr_u2026_ == sprmeq.spr_u2026_
            && this.spr_u2018_ == sprmeq.spr_u2018_
            && sprwfq.spr_u2533__u2019_/* $VF was: spr┳’ */(this.spr_u201D_, sprmeq.spr_u201D_)
            && sprwfq.spr_u2533__u2019_/* $VF was: spr┳’ */(this.spr_u203C_, sprmeq.spr_u203C_)
            && sprwfq.spr_u2533__u2019_/* $VF was: spr┳’ */(this.spr_u2031_, sprmeq.spr_u2031_)
            && sprwfq.spr_u2533__u2019_/* $VF was: spr┳’ */(this.spr_u2020_, sprmeq.spr_u2020_);
      } else {
         return false;
      }
   }

   public int spr_uFEFF__u2014__u2532_/* $VF was: spr﻿—┲ */() {
      return this.spr_u2026_;
   }

   public boolean spr_u246B__u2532_/* $VF was: spr⑫┲ */() {
      return this.spr_u201C_;
   }

   public void spr_u215E__u2532_/* $VF was: spr⅞┲ */(int i) {
      this.spr_u2026_ = i;
   }

   public String spr_u222F__u2532_/* $VF was: spr∯┲ */() {
      return this.spr_u2031_;
   }

   public int spr_u2595__u2532_/* $VF was: spr▕┲ */() {
      return this.spr_u2018_;
   }

   public void spr_u222D__u2531_/* $VF was: spr∭┱ */(int i) {
      this.spr_u2018_ = i;
   }

   public String spr_u2546__u2022_/* $VF was: spr╆• */() {
      return this.spr_u203C_;
   }

   public void spr_u2013__u2532_/* $VF was: spr–┲ */(String s) {
      this.spr_u203C_ = s;
   }

   public String spr_u215C__u2532_/* $VF was: spr⅜┲ */() {
      return new sprrzp().spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(this);
   }

   public void spr_u2505__u2532_/* $VF was: spr┅┲ */(boolean i) {
      this.spr_u201C_ = (boolean)i;
   }
}
