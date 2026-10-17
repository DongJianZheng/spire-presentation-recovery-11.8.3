package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.charts.ITrendlines;
import com.spire.presentation.charts.TrendlineSimpleType;
import com.spire.presentation.drawing.EffectDag;
import java.lang.reflect.InvocationTargetException;

public class sprenba implements ITrendlines {
   public TextLineFormat spr_u2046_;
   public sprreca spr_u2122_;
   public String spr_u2021_;
   public sprdnba spr_u2022_;
   public sprufca spr_u00AE_;
   public EffectDag spr_u00A9_;
   public sprecz spr_u2019_;
   public sprpdca spr_u00B6_;
   public sprcwba spr_u201C_;
   public sprraca spr_u2018_;
   public sprwwba spr_u2020_;
   public static String spr_u2026_ = "trendline";
   public sprbmba spr_u203C_;
   public sprxsba spr_u201D_;
   public sprhfr spr_u2031_;

   @Override
   public void settype(TrendlineSimpleType trendlinesimpletype) {
      if (this.spr_u2022_ == null) {
         this.spr_u2022_ = new sprdnba();
      }

      this.spr_u2022_.spr_u203C_ = trendlinesimpletype;
   }

   @Override
   public void setName(String s) {
      this.spr_u2021_ = s;
   }

   @Override
   public void setbackward(float f) {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new sprwwba();
      }

      this.spr_u2020_.spr_u2031_ = f;
   }

   @Override
   public sprkba spr_u201D__u2026_/* $VF was: spr”… */() {
      return this.spr_u203C_ == null ? new sprbmba() : this.spr_u203C_;
   }

   @Override
   public void setintercept(float f) {
      if (this.spr_u2018_ == null) {
         this.spr_u2018_ = new sprraca();
      }

      this.spr_u2018_.spr_u201D_ = f;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2021_ != null) {
         sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("name", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()).spr_u2517__u253B_/* $VF was: spr┗┻ */(this.spr_u2021_);
      }

      if (this.spr_u2019_ != null) {
         this.spr_u2019_.spr_u2539__u253B_/* $VF was: spr┹┻ */();
      }

      if (this.spr_u2046_ != null) {
         if (this.spr_u2019_ == null) {
            this.spr_u2019_ = (sprecz)sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         }

         this.spr_u2046_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(this.spr_u2019_, "ln");
      }

      if (this.spr_u00A9_ != null) {
         if (this.spr_u2019_ == null) {
            this.spr_u2019_ = (sprecz)sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         }

         this.spr_u00A9_.spr_u2021__u2539_/* $VF was: spr‡┹ */(this.spr_u2019_);
      }

      if (this.spr_u2019_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2019_);
      }

      if (this.spr_u2022_ != null) {
         this.spr_u2022_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u201C_ != null) {
         this.spr_u201C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u00AE_ != null) {
         this.spr_u00AE_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2018_ != null) {
         this.spr_u2018_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2122_ != null) {
         this.spr_u2122_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u00B6_ != null) {
         this.spr_u00B6_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }

      if (this.spr_u2031_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2031_);
      }

      sprenba sprenba;
      if (this.spr_u203C_ != null) {
         sprenba = this;
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      } else {
         if (this.spr_u00B6_ != null && this.spr_u00B6_.spr_u2031_ || this.spr_u2122_ != null && this.spr_u2122_.spr_u201D_) {
            sprbmba a = new sprbmba();
            a.spr_u201D_ = new sprqeca();
            a.spr_u2031_ = new sprtpba();
            a.spr_u2031_.spr_u203C_ = "General";
            a.spr_u2031_.spr_u2031_ = false;
            a.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
         }

         sprenba = this;
      }

      if (sprenba.spr_u2031_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2031_);
      }
   }

   @Override
   public void setdisplayEquation(boolean i) {
      if (this.spr_u00B6_ == null) {
         this.spr_u00B6_ = new sprpdca();
      }

      this.spr_u00B6_.spr_u2031_ = (boolean)i;
   }

   @Override
   public void setpolynomialTrendlineOrder(int i) {
      if (this.spr_u201C_ == null) {
         this.spr_u201C_ = new sprcwba();
      }

      this.spr_u201C_.spr_u201D_ = i;
   }

   @Override
   public float getforward() {
      if (this.spr_u00AE_ == null) {
         this.spr_u00AE_ = new sprufca();
      }

      return this.spr_u00AE_.spr_u2031_;
   }

   @Override
   public String getName() {
      return this.spr_u2021_;
   }

   @Override
   public void setforward(float f) {
      if (this.spr_u00AE_ == null) {
         this.spr_u00AE_ = new sprufca();
      }

      this.spr_u00AE_.spr_u2031_ = f;
   }

   @Override
   public float getintercept() {
      if (this.spr_u2018_ == null) {
         this.spr_u2018_ = new sprraca();
      }

      return this.spr_u2018_.spr_u201D_;
   }

   @Override
   public TextLineFormat getLine() {
      if (this.spr_u2046_ == null) {
         this.spr_u2046_ = new TextLineFormat(null);
      }

      return this.spr_u2046_;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprwwba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2020_ = new sprwwba();
         this.spr_u2020_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprpdca.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u00B6_ = new sprpdca();
         this.spr_u00B6_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprreca.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2122_ = new sprreca();
         this.spr_u2122_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      this.spr_u2031_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprufca.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u00AE_ = new sprufca();
         this.spr_u00AE_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprraca.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2018_ = new sprraca();
         this.spr_u2018_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("name", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2021_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("name", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()).spr_u201D__u253B_/* $VF was: spr”┻ */();
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprcwba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201C_ = new sprcwba();
         this.spr_u201C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprxsba.spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u201D_ = new sprxsba();
         this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }

      this.spr_u2019_ = (sprecz)sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("spPr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2019_ != null && this.spr_u2019_.spr_u2120__u253A_/* $VF was: spr℠┺ */("ln", "http://schemas.openxmlformats.org/drawingml/2006/main") != null) {
         this.spr_u2046_ = new TextLineFormat(null);
         this.spr_u2046_.spr_u2504__u2538_/* $VF was: spr┄┸ */(this.spr_u2019_.spr_u2120__u253A_/* $VF was: spr℠┺ */("ln", "http://schemas.openxmlformats.org/drawingml/2006/main"));
      }

      if (this.spr_u2019_ != null && this.spr_u2019_.spr_u2120__u253A_/* $VF was: spr℠┺ */("effectLst", "http://schemas.openxmlformats.org/drawingml/2006/main") != null) {
         this.spr_u00A9_ = new EffectDag(null);
         this.spr_u00A9_.spr_u2504__u2538_/* $VF was: spr┄┸ */(this.spr_u2019_);
      }

      sprhfr sprhfrx;
      label53: {
         label52:
         if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprbmba.spr_u2026_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
            this.spr_u203C_ = new sprbmba();

            try {
               this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
            } catch (DocumentEditException documenteditexception) {
               documenteditexception.printStackTrace();
               break label52;
            }

            sprhfrx = sprhfr;
            break label53;
         }

         sprhfrx = sprhfr;
      }

      if (sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */(sprdnba.spr_u2031_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2022_ = new sprdnba();
         this.spr_u2022_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }
   }

   @Override
   public boolean getdisplayRSquaredValue() {
      if (this.spr_u2122_ == null) {
         this.spr_u2122_ = new sprreca();
      }

      return this.spr_u2122_.spr_u201D_;
   }

   @Override
   public void setdisplayRSquaredValue(boolean i) {
      if (this.spr_u2122_ == null) {
         this.spr_u2122_ = new sprreca();
      }

      this.spr_u2122_.spr_u201D_ = (boolean)i;
   }

   @Override
   public boolean getdisplayEquation() {
      if (this.spr_u00B6_ == null) {
         this.spr_u00B6_ = new sprpdca();
      }

      return this.spr_u00B6_.spr_u2031_;
   }

   @Override
   public float getbackward() {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new sprwwba();
      }

      return this.spr_u2020_.spr_u2031_;
   }

   @Override
   public int getperiod() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sprxsba();
      }

      return this.spr_u201D_.spr_u2031_;
   }

   @Override
   public void setperiod(int i) {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = new sprxsba();
      }

      this.spr_u201D_.spr_u2031_ = i;
   }

   @Override
   public TrendlineSimpleType gettype() {
      if (this.spr_u2022_ == null) {
         this.spr_u2022_ = new sprdnba();
      }

      return this.spr_u2022_.spr_u203C_;
   }

   @Override
   public EffectDag getEffect() {
      if (this.spr_u00A9_ == null) {
         this.spr_u00A9_ = new EffectDag(null);
      }

      return this.spr_u00A9_;
   }

   @Override
   public int getpolynomialTrendlineOrder() {
      if (this.spr_u201C_ == null) {
         this.spr_u201C_ = new sprcwba();
      }

      return this.spr_u201C_.spr_u201D_;
   }
}
