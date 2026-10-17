package com.spire.presentation.drawing.animation;

import com.spire.presentation.AppException;
import com.spire.presentation.PptObject;
import com.spire.presentation.TriState;
import com.spire.presentation.packages.spragp;
import com.spire.presentation.packages.spragr;
import com.spire.presentation.packages.sprccr;
import com.spire.presentation.packages.sprcyq;
import com.spire.presentation.packages.sprdcr;
import com.spire.presentation.packages.sprhrba;
import com.spire.presentation.packages.sprias;
import com.spire.presentation.packages.sprnxe;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprsaz;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public abstract class CommonBehavior extends PptObject {
   public AnimationEffect spr_u2022_;
   public BehaviorAdditiveType spr_u00AE_;
   public String spr_u00A9_;
   public String spr_u2019_;
   public sprccr spr_u00B6_;
   public TriState spr_u201C_ = TriState.NULL;
   public sprcyq spr_u2018_;
   public static spragp spr_u2020_ = new spragp();
   public sprhrba spr_u2026_;
   private sprias spr_u203C_;
   public Timing spr_u201D_;
   public EffectFillType spr_u2031_;

   public void setAdditive(BehaviorAdditiveType behavioradditivetype) {
      this.spr_u00AE_ = behavioradditivetype;
   }

   public sprhrba spr_u25A5__u251F_/* $VF was: spr▥┟ */() {
      return this.spr_u2026_;
   }

   public void spr_u2022__u253A_/* $VF was: spr•┺ */(spragr spragr) throws AppException {
      Iterator iterator = spragr.spr_u00A9_.iterator();

      while (iterator.hasNext()) {
         String a;
         if ((a = (String)iterator.next()).contains(",")) {
            String[] ax;
            int i = (ax = a.split(",")).length;

            int axx;
            for (int k = axx = 0; k < i; k = axx) {
               sprdcr sprdcr = spr_u322C__u20DD__u2539_/* $VF was: spr㈬⃝┹ */(ax[axx]);
               axx++;
               this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u222C__u3027_/* $VF was: spr∬〧 */(sprdcr);
            }
         } else {
            sprdcr sprdcr = spr_u322C__u20DD__u2539_/* $VF was: spr㈬⃝┹ */(a);
            this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u222C__u3027_/* $VF was: spr∬〧 */(sprdcr);
         }
      }
   }

   public static sprdcr spr_u322C__u20DD__u2539_/* $VF was: spr㈬⃝┹ */(String s) throws AppException {
      s = sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s);
      int a;
      if ((a = spr_u2020_.spr_u3020__u2526_/* $VF was: spr〠┦ */(s)) == -1) {
         throw new AppException(sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u000f\u0016\r\u001c\u000f\r\u0004Y\u0013\u0016\tY\u001b\u0016\b\u0017\u0019"));
      } else {
         return (sprdcr)spr_u2020_.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(a);
      }
   }

   public void spr_u2021__u253A_/* $VF was: spr‡┺ */(spragr spragr) {
      Iterator a;
      Iterator iterator1 = a = this.spr_u25A5__u251F_/* $VF was: spr▥┟ */().iterator();

      while (iterator1.hasNext()) {
         sprdcr ax = (sprdcr)a.next();
         iterator1 = a;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(spragr.spr_u00A9_, spr_u2020_.spr_u2447__u00A9_/* $VF was: spr⑇© */(ax));
      }

      if (this.spr_u2018_ != null) {
         spragr.spr_u2026_ = this.spr_u2018_;
      }
   }

   public CommonBehavior() {
      this.spr_u00AE_ = BehaviorAdditiveType.UNDEFINED;
      this.spr_u2026_ = new sprhrba();
      this.spr_u00B6_ = sprccr.spr_u2018_;
      this.spr_u2031_ = EffectFillType.NONE;
      this.spr_u201D_ = new Timing();
      this.spr_u203C_ = new sprias();
   }

   public Timing getTiming() {
      return this.spr_u201D_;
   }

   public BehaviorAdditiveType getAdditive() {
      return this.spr_u00AE_;
   }

   public TriState getAccumulate() {
      return this.spr_u201C_;
   }

   public void setTiming(Timing timing) {
      this.spr_u201D_ = timing;
   }

   public void setAccumulate(TriState tristate) {
      this.spr_u201C_ = tristate;
   }

   public CommonBehavior(sprias sprias) {
      this.spr_u00AE_ = BehaviorAdditiveType.UNDEFINED;
      this.spr_u2026_ = new sprhrba();
      this.spr_u00B6_ = sprccr.spr_u2018_;
      this.spr_u2031_ = EffectFillType.NONE;
      this.spr_u201D_ = new Timing();
      this.spr_u203C_ = sprias;
   }

   public void spr_u253E__u253A_/* $VF was: spr┾┺ */(spragr[] aspragr) throws IllegalAccessException, InvocationTargetException, InstantiationException, AppException {
      this.spr_u2021__u253A_/* $VF was: spr‡┺ */(aspragr[0]);
   }

   static {
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u21C6_, "");
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u2328_, sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\b-\u00101R\"\u0015'\u00156\u00158\u0015 \u0005"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u2046_, sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\r\u0004\u0015\u0018W\u001e\u0016\u0011\u0016\u000f"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u250C_, "fillcolor");
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u233B_, sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a=\u00108?;\u0010;\u000e"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u2019_, sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0010\u0011\u0015S\u0016\u0013"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u2031_, sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a=\u00108R \u0005$\u0019"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u232C_, sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\t\u000b\u0012\u0012\u0018W\u001e\u0016\u0011\u0016\u000f"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u2506_, sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f$\b\u000b\u0004"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u2026_, sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\t\t&\u0004"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u2242_, sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f$\b\u000b\u000b"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u2122_, sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\t\t&\u0015"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u250D_, sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\b-\u00101R&\u0013 \u001d \u0015;\u0012"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u21A1_, "r");
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u00AC_, sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001\u000e\u0011\u0018\u0018\u000f"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u232D_, sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\b-\u00101R2\u0013:\b\u0007\u0015.\u0019"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u2326_, sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\r\u0004\u0015\u0018W\u001b\u0016\u0013\r.\r\u0004\u0015\u0018"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u2023_, sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\b-\u00101R2\u0013:\b\u0003\u0019=\u001b<\b"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(
         sprdcr.spr_u21AE_,
         sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u000e\r\u0004\u0015\u0018W\t\u001c\u0005\r9\u001c\u001e\u0016\u000f\u0018\t\u0010\u0012\u0017(\u0017\u0019\u001c\u000f\u0015\u0014\u0017\u0018"
         )
      );
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u2510_, sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f \u00058\u0019z\u0013$\u001d7\u0015 \u0005"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(
         sprdcr.spr_u224C_, sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\t\u0000\u0011\u001cS\u001f\u0012\u0017\t?\u001c\u0014\u0014\u0015\u0004")
      );
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u222C_, sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f \u000e;\u00171R;\u0012"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(
         sprdcr.spr_u2243_, sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\u000f\u0018\u0013\n\u001b\u0016\u000f\u0014S\u000b\u0012\r\u001c\r\u0014\u0016\u0013&\u0007")
      );
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u00AE_, sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\u0018z\n=\u0019#R&\u0013 \u001d \u0015;\u0012z\u0005"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u21A0_, sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u0014\u0015\u0011W\u001e\u0016\u0011\u0016\u000f"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_uFEFF__u2014_, sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("O0R;\u001e>\u00197\bz\u000f7\u001d8\u0019z\u0004"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(
         sprdcr.spr_u2042_, sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u001dS\u0016\u001f\u0013\u0018\u001a\tW\u000e\u001a\u001c\u0015\u0018W\u0004")
      );
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_uFE3B_, sprsaz.spr_u2156__u201C_/* $VF was: spr⅖“ */("O0R;\u001e>\u00197\bz\u000f7\u001d8\u0019z\u0006"));
      spr_u2020_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdcr.spr_u00A7_, sprnxe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d\u000f\u0018\n)\u000f\u0016\u001a\u000b\u0018\n\u000e"));
   }

   public sprias spr_u252A__u253A_/* $VF was: spr┪┺ */() {
      return this.spr_u203C_;
   }
}
