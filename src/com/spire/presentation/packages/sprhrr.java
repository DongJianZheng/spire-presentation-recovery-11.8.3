package com.spire.presentation.packages;

public class sprhrr {
   private static int spr_u2018_;
   private static sprujr[] spr_u2020_;
   private sprxkr spr_u2026_;
   private String[] spr_u203C_;
   private String[] spr_u201D_;
   private static String[] spr_u2031_;

   public sprhrr(sprxkr sprxkr) {
      String[] astring = new String[spr_u2018_];
      boolean flag = true;
      this.spr_u203C_ = astring;
      astring = new String[spr_u2018_];
      flag = true;
      this.spr_u201D_ = astring;
      this.spr_u2026_ = sprxkr;
   }

   public void spr_uFE3C__u253B_/* $VF was: spr︼┻ */(String s, String s1) {
      sprujr a;
      if ((a = sprmir.spr_u2449__u2541_/* $VF was: spr⑉╁ */(s)) != sprujr.spr_u233A_) {
         this.spr_u203C_[a.ordinal()] = s1;
      }
   }

   public float spr_u2013__u2543_/* $VF was: spr–╃ */(sprujr sprujr) {
      return sprmir.spr_u253D__u2540_/* $VF was: spr┽╀ */(this.spr_u2527__u2541_/* $VF was: spr┧╁ */(sprujr), this.spr_u2026_);
   }

   public float spr_u00AE__u2542_/* $VF was: spr®╂ */(sprujr sprujr) {
      return Math.min(this.spr_u246B__u2542_/* $VF was: spr⑫╂ */(sprujr), this.spr_u246B__u2542_/* $VF was: spr⑫╂ */(sprujr.spr_u232C_));
   }

   public float spr_u246B__u2542_/* $VF was: spr⑫╂ */(sprujr sprujr) {
      return (float)sprebp.spr_u3020__u2521_/* $VF was: spr〠┡ */(this.spr_u2527__u2541_/* $VF was: spr┧╁ */(sprujr));
   }

   public void spr_uFE3C__u2542_/* $VF was: spr︼╂ */(sprujr sprujr) {
      this.spr_u201D_[sprujr.ordinal()] = null;
   }

   public sprhrr spr_u2122__u2042_/* $VF was: spr™⁂ */() {
      sprhrr sprhrr = new sprhrr(this.spr_u2026_);
      sprujr[] a = spr_u2020_;
      int i = spr_u2020_.length;

      int ax;
      for (int k = ax = 0; k < i; k = ++ax) {
         sprujr sprujr = a[ax];
         String axx;
         if ((axx = this.spr_u201D_[sprujr.ordinal()]) != null) {
            sprhrr.spr_u201D_[sprujr.ordinal()] = axx;
         }

         String axxx;
         if ((axxx = this.spr_u203C_[sprujr.ordinal()]) != null) {
            sprhrr.spr_u201D_[sprujr.ordinal()] = axxx;
         }
      }

      return sprhrr;
   }

   public sprwbp spr_u25D1__u2542_/* $VF was: spr◑╂ */(sprujr sprujr) {
      return sprviz.spr_u215A__u2594_/* $VF was: spr⅚▔ */(this.spr_u2527__u2541_/* $VF was: spr┧╁ */(sprujr));
   }

   public String spr_u2527__u2541_/* $VF was: spr┧╁ */(sprujr sprujr) {
      String a;
      if ((a = this.spr_u203C_[sprujr.ordinal()]) == null) {
         a = this.spr_u201D_[sprujr.ordinal()];
      }

      if (a == null) {
         a = spr_u2031_[sprujr.ordinal()];
      }

      return a;
   }

   public void spr_u2042__u2541_/* $VF was: spr⁂╁ */(String s) {
      String[] a;
      int i = (a = s.split(sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011"))).length;

      int ax;
      for (int k = ax = 0; k < i; k = ++ax) {
         String[] axx;
         sprujr axxx;
         if ((axx = a[ax].split(":")).length >= 2
            && (axxx = sprmir.spr_u2449__u2541_/* $VF was: spr⑉╁ */(axx[0].trim())) != sprujr.spr_u233A_
            && this.spr_u203C_[axxx.ordinal()] == null) {
            this.spr_u203C_[axxx.ordinal()] = axx[1].trim();
         }
      }
   }

   public static void spr_u2557__u2541_/* $VF was: spr╗╁ */() {
      spr_u2018_ = 62;
      String[] astring = new String[spr_u2018_];
      boolean flag = true;
      spr_u2031_ = astring;
      spr_u2031_[sprujr.spr_u222D_.ordinal()] = "Times New Roman";
      spr_u2031_[sprujr.spr_u232B_.ordinal()] = sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bZ");
      spr_u2031_[sprujr.spr_u00A9_.ordinal()] = "normal";
      spr_u2031_[sprujr.spr_u2046_.ordinal()] = "normal";
      spr_u2031_[sprujr.spr_u2504_.ordinal()] = sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u0010\u001a\u0010\u001a\u0010\u001a");
      spr_u2031_[sprujr.spr_u250A_.ordinal()] = "start";
      spr_u2031_[sprujr.spr_u2511_.ordinal()] = "visible";
      spr_u2031_[sprujr.spr_u224C_.ordinal()] = "1";
      spr_u2031_[sprujr.spr_u232D_.ordinal()] = "1";
      spr_u2031_[sprujr.spr_u232C_.ordinal()] = "1";
      sprujr[] asprujr = new sprujr[14];
      flag = true;
      asprujr[0] = sprujr.spr_u232E_;
      asprujr[1] = sprujr.spr_u222D_;
      asprujr[2] = sprujr.spr_u232B_;
      asprujr[3] = sprujr.spr_u250B_;
      asprujr[4] = sprujr.spr_u222F_;
      asprujr[5] = sprujr.spr_u00A9_;
      asprujr[6] = sprujr.spr_u21A0_;
      asprujr[7] = sprujr.spr_u2046_;
      asprujr[8] = sprujr.spr_u2511_;
      asprujr[9] = sprujr.spr_u2504_;
      asprujr[10] = sprujr.spr_u232C_;
      asprujr[11] = sprujr.spr_u2247_;
      asprujr[12] = sprujr.spr_u2339_;
      asprujr[13] = sprujr.spr_u250A_;
      spr_u2020_ = asprujr;
   }

   static {
      spr_u2557__u2541_/* $VF was: spr╗╁ */();
   }

   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprhrr recoveredValue0 = ((com.spire.presentation.packages.sprhrr)(this)).spr_u2122__u2042_();
      return (java.lang.Object)(recoveredValue0);
   }

}
