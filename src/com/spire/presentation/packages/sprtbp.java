package com.spire.presentation.packages;

@sprtea
public class sprtbp implements Cloneable {
   private static float[] spr_uFE3B_;
   private int spr_u203B_;
   private static float[] spr_u00A7_;
   private int spr_u2046_;
   private static float[] spr_u2122_;
   private float spr_u2021_;
   private int spr_u2022_;
   private sprpln spr_u00AE_;
   private static float[] spr_u00A9_;
   private float spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private float[] spr_u2018_;
   private int spr_u2020_;
   private sprffp spr_u2026_;
   private float[] spr_u203C_;
   private static float[] spr_u201D_;
   private float spr_u2031_;

   public void spr_u322B__u20E1__u2527_/* $VF was: spr㈫⃡┧ */(float[] afloat) {
      if (afloat == null) {
         throw new NullPointerException("value");
      }

      this.spr_u2018_ = afloat;
   }

   public void spr_u2504__u2527_/* $VF was: spr┄┧ */(int i) {
      this.spr_u201C_ = i;
   }

   public sprtbp() {
      this.spr_u2018_ = spr_u2122_;
      this.spr_u2046_ = 0;
      this.spr_u203C_ = spr_u2122_;
      this.spr_u203B_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u00B6_ = 0;
      this.spr_u2031_ = 10.0F;
      this.spr_u201C_ = 0;
      this.spr_u2021_ = 1.0F;
      this.spr_u2026_ = new sprffp();
   }

   public int spr_u2526__u00AC_/* $VF was: spr┦¬ */() {
      return this.spr_u2022_;
   }

   public sprtbp(sprwbp sprwbp) {
      this(sprwbp, 1.0F);
   }

   public sprtbp(sprwbp sprwbp, float f) {
      this(new sprghp(sprwbp), f);
   }

   public void spr_u252D__u2527_/* $VF was: spr┭┧ */(float f) {
      this.spr_u2019_ = f;
   }

   public void spr_u2339__u00AC_/* $VF was: spr⌹¬ */(float f) {
      this.spr_u2021_ = f;
   }

   public void spr_u2589__u00AC_/* $VF was: spr▉¬ */(int i) {
      this.spr_u00B6_ = i;
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public float[] spr_u2500__u250F_/* $VF was: spr─┏ */() {
      return this.spr_u203C_;
   }

   public float[] spr_u2102__u2527_/* $VF was: sprℂ┧ */() {
      return this.spr_u2018_;
   }

   public float spr_u2328__u250F_/* $VF was: spr⌨┏ */() {
      return this.spr_u2019_;
   }

   public void spr_u257C__u2520_/* $VF was: spr╼┠ */(int i) {
      this.spr_u2020_ = i;
   }

   public static sprtbp spr_u00A7__u2520_/* $VF was: spr§┠ */(sprfvja sprfvja) {
      sprtbp sprtbp = new sprtbp(sprwbp.spr_u25D0__u2520_/* $VF was: spr◐┠ */(sprfvja.spr_u224C__u00B6_/* $VF was: spr≌¶ */()));
      sprtbp.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprfvja.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
      sprtbp.spr_u2504__u2527_/* $VF was: spr┄┧ */(sprfvja.spr_u2525__u2520_/* $VF was: spr┥┠ */());
      sprtbp.spr_u257C__u2520_/* $VF was: spr╼┠ */(sprfvja.spr_u257F__u2527_/* $VF was: spr╿┧ */());
      sprtbp.spr_u2589__u00AC_/* $VF was: spr▉¬ */(sprfvja.spr_u2547__u00A9_/* $VF was: spr╇© */());
      sprtbp.spr_u250E__u250C_/* $VF was: spr┎┌ */(sprfvja.spr_u215B__u250B_/* $VF was: spr⅛┋ */());
      sprtbp.spr_u252D__u2527_/* $VF was: spr┭┧ */(sprfvja.spr_u2328__u250F_/* $VF was: spr⌨┏ */());
      sprtbp.spr_u2030__u2520_/* $VF was: spr‰┠ */(sprfvja.spr_u252A__u2527_/* $VF was: spr┪┧ */());
      sprtbp.spr_u251F__u251B_/* $VF was: spr┟┛ */(sprfvja.spr_u2526__u00AC_/* $VF was: spr┦¬ */());
      sprtbp.spr_u2022__u2520_/* $VF was: spr•┠ */(sprfvja.spr_u252E__u00A7_/* $VF was: spr┮§ */());
      if (sprtbp.spr_u252E__u00A7_/* $VF was: spr┮§ */() == 5) {
         sprtbp.spr_u232D__u2520_/* $VF was: spr⌭┠ */(sprfvja.spr_u2500__u250F_/* $VF was: spr─┏ */());
      }

      if (sprfvja.spr_u2102__u2527_/* $VF was: sprℂ┧ */().length > 0 && sprtbp.spr_u2526__u00AC_/* $VF was: spr┦¬ */() != 1) {
         sprtbp.spr_u322B__u20E1__u2527_/* $VF was: spr㈫⃡┧ */(sprfvja.spr_u2102__u2527_/* $VF was: sprℂ┧ */());
      }

      return sprtbp;
   }

   public sprfvja spr_u2449__u2520_/* $VF was: spr⑉┠ */() {
      sprtbp sprtbp = this;
      spricja spricja = this.spr_u2120__u2013_/* $VF was: spr℠– */().spr_u246B__u250A_/* $VF was: spr⑫┊ */();

      try {
         sprfvja sprfvjax;
         sprfvja sprfvjax__local125_18 = sprfvjax = new sprfvja(spricja);
         sprfvjax__local125_18.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprtbp.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
         sprfvjax__local125_18.spr_u2504__u2527_/* $VF was: spr┄┧ */(sprtbp.spr_u2525__u2520_/* $VF was: spr┥┠ */());
         sprfvjax__local125_18.spr_u257C__u2520_/* $VF was: spr╼┠ */(sprtbp.spr_u257F__u2527_/* $VF was: spr╿┧ */());
         sprfvjax__local125_18.spr_u2589__u00AC_/* $VF was: spr▉¬ */(sprtbp.spr_u2547__u00A9_/* $VF was: spr╇© */());
         sprfvjax__local125_18.spr_u250E__u250C_/* $VF was: spr┎┌ */(sprtbp.spr_u215B__u250B_/* $VF was: spr⅛┋ */());
         sprfvjax__local125_18.spr_u252D__u2527_/* $VF was: spr┭┧ */(sprtbp.spr_u2328__u250F_/* $VF was: spr⌨┏ */());
         sprfvjax__local125_18.spr_u2030__u2520_/* $VF was: spr‰┠ */(sprtbp.spr_u252A__u2527_/* $VF was: spr┪┧ */());
         sprfvjax__local125_18.spr_u251F__u251B_/* $VF was: spr┟┛ */(sprtbp.spr_u2526__u00AC_/* $VF was: spr┦¬ */());
         sprfvjax__local125_18.spr_u2022__u2520_/* $VF was: spr•┠ */(sprtbp.spr_u252E__u00A7_/* $VF was: spr┮§ */());
         if (sprtbp.spr_u252E__u00A7_/* $VF was: spr┮§ */() == 5) {
            sprfvjax__local125_18.spr_u232D__u2520_/* $VF was: spr⌭┠ */(sprtbp.spr_u2500__u250F_/* $VF was: spr─┏ */());
         }

         if (sprtbp.spr_u2102__u2527_/* $VF was: sprℂ┧ */().length > 0 && sprfvjax__local125_18.spr_u2526__u00AC_/* $VF was: spr┦¬ */() != 1) {
            sprfvjax__local125_18.spr_u322B__u20E1__u2527_/* $VF was: spr㈫⃡┧ */(sprtbp.spr_u2102__u2527_/* $VF was: sprℂ┧ */());
         }

         return sprfvjax__local125_18;
      } finally {
         if (spricja != null) {
            spricja.dispose();
         }
      }
   }

   public void spr_u251F__u251B_/* $VF was: spr┟┛ */(int i) {
      this.spr_u2022_ = i;
   }

   public int spr_u2547__u00A9_/* $VF was: spr╇© */() {
      return this.spr_u00B6_;
   }

   public void spr_u2022__u2520_/* $VF was: spr•┠ */(int i) {
      this.spr_u203B_ = i;
      switch (this.spr_u203B_) {
         case 0:

            this.spr_u203C_ = spr_u2122_;
            return;
         case 1:
            this.spr_u203C_ = spr_u201D_;
            return;
         case 2:
            this.spr_u203C_ = spr_u00A7_;
            return;
         case 3:
            this.spr_u203C_ = spr_u00A9_;
            return;
         case 4:
            this.spr_u203C_ = spr_uFE3B_;
            return;
         case 5:
            return;
         default:
            throw new IllegalArgumentException(sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("a~_~[gZ0PqGx\u0014c@iXu\u001a"));
      }
   }

   public sprpln spr_u2120__u2013_/* $VF was: spr℠– */() {
      return this.spr_u00AE_;
   }

   public int spr_u252A__u2527_/* $VF was: spr┪┧ */() {
      return this.spr_u2046_;
   }

   public void spr_u2030__u2520_/* $VF was: spr‰┠ */(int i) {
      this.spr_u2046_ = i;
   }

   static {
      float[] afloat = new float[2];
      boolean flag = true;
      afloat[0] = 3.0F;
      afloat[1] = 1.0F;
      spr_u201D_ = afloat;
      afloat = new float[4];
      flag = true;
      afloat[0] = 3.0F;
      afloat[1] = 1.0F;
      afloat[2] = 1.0F;
      afloat[3] = 1.0F;
      spr_u00A9_ = afloat;
      afloat = new float[6];
      flag = true;
      afloat[0] = 3.0F;
      afloat[1] = 1.0F;
      afloat[2] = 1.0F;
      afloat[3] = 1.0F;
      afloat[4] = 1.0F;
      afloat[5] = 1.0F;
      spr_uFE3B_ = afloat;
      afloat = new float[2];
      flag = true;
      afloat[0] = 1.0F;
      afloat[1] = 1.0F;
      spr_u00A7_ = afloat;
      afloat = new float[0];
      flag = true;
      spr_u2122_ = afloat;
   }

   public int spr_u252E__u00A7_/* $VF was: spr┮§ */() {
      return this.spr_u203B_;
   }

   public int spr_u257F__u2527_/* $VF was: spr╿┧ */() {
      return this.spr_u2020_;
   }

   public sprtbp spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprtbp sprtbp = this.spr_u322C__u20DD__u250A_/* $VF was: spr㈬⃝┊ */();
      if (this.spr_u00AE_ != null) {
         sprtbp.spr_u00AE_ = this.spr_u00AE_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      }

      return sprtbp;
   }

   public void spr_u2532__u2509_/* $VF was: spr┲┉ */(sprwbp sprwbp) {
      this.spr_u2502__u2013_/* $VF was: spr│– */(new sprghp(sprwbp));
   }

   public float spr_u215B__u250B_/* $VF was: spr⅛┋ */() {
      return this.spr_u2031_;
   }

   public sprffp spr_u253A__u2520_/* $VF was: spr┺┠ */() {
      return this.spr_u2026_;
   }

   public void spr_u232D__u2520_/* $VF was: spr⌭┠ */(float[] afloat) {
      if (afloat == null) {
         throw new NullPointerException("value");
      }

      this.spr_u203C_ = afloat;
      this.spr_u203B_ = 5;
   }

   public sprtbp(sprpln sprpln, float f) {
      this.spr_u2018_ = spr_u2122_;
      this.spr_u2046_ = 0;
      this.spr_u203C_ = spr_u2122_;
      this.spr_u203B_ = 0;
      this.spr_u2020_ = 0;
      this.spr_u00B6_ = 0;
      this.spr_u2031_ = 10.0F;
      this.spr_u201C_ = 0;
      this.spr_u2021_ = 1.0F;
      this.spr_u2026_ = new sprffp();
      if (sprpln == null) {
         throw new NullPointerException(sprtkk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bG\u001fF\u0002"));
      }

      this.spr_u00AE_ = sprpln;
      this.spr_u2021_ = f;
   }

   public sprtbp(sprpln sprpln) {
      this(sprpln, 1.0F);
   }

   public sprtbp spr_u322C__u20DD__u250A_/* $VF was: spr㈬⃝┊ */() {
      return (sprtbp)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public int spr_u2525__u2520_/* $VF was: spr┥┠ */() {
      return this.spr_u201C_;
   }

   public void spr_u250E__u250C_/* $VF was: spr┎┌ */(float f) {
      this.spr_u2031_ = f;
   }

   public sprwbp spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      return this.spr_u2120__u2013_/* $VF was: spr℠– */() instanceof sprghp
            && !spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2120__u2013_/* $VF was: spr℠– */(), sprghp.class).spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u250A__u2013_/* $VF was: spr┊– */()
         ? spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2120__u2013_/* $VF was: spr℠– */(), sprghp.class).spr_u224C__u00B6_/* $VF was: spr≌¶ */()
         : sprwbp.spr_u2508_;
   }

   public float spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2021_;
   }

   public void spr_u2502__u2013_/* $VF was: spr│– */(sprpln sprpln) {
      this.spr_u00AE_ = sprpln;
   }
}
