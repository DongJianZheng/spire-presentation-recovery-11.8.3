package com.spire.presentation.packages;

public final class sprjtja {
   public spreoja spr_u2026_;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 1;
   public sprqoja spr_u2031_;

   public sprjtja(sprgsfa sprgsfa) {
      if (sprgsfa.spr_u25A4__u2515_/* $VF was: spr▤┕ */()) {
         spriqfa spriqfa = (spriqfa)sprgsfa;
         this.spr_u2031_ = new sprqoja();
         this.spr_u2031_.spr_u2020_ = (int)spriqfa.spr_u2543__u2020__uFEFF__u2014_/* $VF was: spr╃†﻿— */().getHeight();
         this.spr_u2031_.spr_u201D_ = (int)spriqfa.spr_u2543__u2020__uFEFF__u2014_/* $VF was: spr╃†﻿— */().getWidth();
         this.spr_u2031_.spr_u2021_ = (int)spriqfa.spr_u2543__u2020__uFEFF__u2014_/* $VF was: spr╃†﻿— */().getMinX();
         this.spr_u2031_.spr_u2031_ = (int)spriqfa.spr_u2543__u2020__uFEFF__u2014_/* $VF was: spr╃†﻿— */().getMinY();
         sprjtja sprjtja;
         if (spriqfa.spr_u250B__u2020__uFEFF__u2014_/* $VF was: spr┋†﻿— */()) {
            sprjtja = this;
            this.spr_u2031_.spr_u00B6_ = 2;
         } else {
            sprjtja = this;
            this.spr_u2031_.spr_u00B6_ = 1;
         }

         sprjtja.spr_u2031_.spr_u201C_ = spriqfa.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2520__u2021__uFEFF__u2014_/* $VF was: spr┠‡﻿— */() * 2;
         this.spr_u2031_.spr_u2019_ = spriqfa.spr_u222B__u2020__uFEFF__u2014_/* $VF was: spr∫†﻿— */();
         this.spr_u2031_.spr_u2122_ = spriqfa.spr_u222B__u2020__uFEFF__u2014_/* $VF was: spr∫†﻿— */();
         this.spr_u2031_.spr_u2018_ = 0;
         this.spr_u2031_.spr_u203C_ = 0;
         this.spr_u2031_.spr_u00A9_ = spriqfa.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u201D_/* $VF was: spr” */();
         this.spr_u2031_.spr_u2022_ = spriqfa.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2158__u2021__uFEFF__u2014_/* $VF was: spr⅘‡﻿— */() * 2;
         this.spr_u2031_.spr_u00AE_ = new sprqnja(spriqfa.spr_u2530__u2122_/* $VF was: spr┰™ */());
      } else {
         this.spr_u2026_ = new spreoja();
         spriega spriega;
         sprrcga sprrcga = (spriega = (spriega)sprgsfa).spr_u2530__u2122_/* $VF was: spr┰™ */();
         this.spr_u2026_.spr_u2019_ = (int)(spriega.spr_u2553__u251C_/* $VF was: spr╓├ */() + 0.5);
         this.spr_u2026_.spr_u00B6_ = (int)(spriega.spr_u2157__u251C_/* $VF was: spr⅗├ */() + 0.5);
         this.spr_u2026_.spr_u2020_ = (int)(spriega.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + 0.5);
         this.spr_u2026_.spr_u2031_ = (int)(spriega.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 0.5);
         this.spr_u2026_.spr_u2021_ = (float)(sprrcga.spr_u2544__uFEFF__u2014_.getWidth() / sprrcga.spr_u2584_.getWidth() * 25.4F);
         this.spr_u2026_.spr_u2022_ = (float)(sprrcga.spr_u2544__uFEFF__u2014_.getHeight() / sprrcga.spr_u2584_.getHeight() * 25.4F);
         this.spr_u2026_.spr_u203C_ = 3;
         this.spr_u2026_.spr_u00A9_ = sprrcga.spr_u00B6__uFEFF__u2014_;
         this.spr_u2026_.spr_u2026_ = sprrcga.spr_u2538_;
         this.spr_u2026_.spr_u2018_ = 1;
         this.spr_u2026_.spr_u00AE_ = sprrcga.spr_u2538_ + 80;
         this.spr_u2026_.spr_u201C_ = 0;
         this.spr_u2026_.spr_u201D_ = 0;
      }
   }

   public int spr_u2501__u2518_/* $VF was: spr━┘ */() {
      if (this.spr_u2031_ == null && this.spr_u2026_ == null) {
         throw new sprquha(sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\np5\u007f/w'>0j\"j&"));
      } else {
         return !this.spr_u25A4__u2515_/* $VF was: spr▤┕ */() ? this.spr_u2026_.spr_u201C_ : this.spr_u2031_.spr_u2018_;
      }
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      return !this.spr_u25A4__u2515_/* $VF was: spr▤┕ */() ? this.spr_u2026_.spr_u203C_ : this.spr_u2031_.spr_u00B6_;
   }

   public boolean spr_u25A4__u2515_/* $VF was: spr▤┕ */() {
      if (this.spr_u2031_ == null && this.spr_u2026_ == null) {
         throw new sprquha(spropca.spr_u2156__u201C_/* $VF was: spr⅖“ */("85\u0007:\u001d2\u0015{\u0002/\u0010/\u0014"));
      } else {
         return this.spr_u2031_ != null && (this.spr_u2031_.spr_u00B6_ == 1 || this.spr_u2031_.spr_u00B6_ == 2);
      }
   }

   public boolean spr_u2509__u2519_/* $VF was: spr┉┙ */() {
      if (this.spr_u2031_ == null && this.spr_u2026_ == null) {
         throw new sprquha(sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\np5\u007f/w'>0j\"j&"));
      } else {
         return this.spr_u2026_ != null && this.spr_u2026_.spr_u203C_ == 5;
      }
   }

   public boolean spr_u2021__u2516_/* $VF was: spr‡┖ */() {
      if (this.spr_u2031_ == null && this.spr_u2026_ == null) {
         throw new sprquha(spropca.spr_u2156__u201C_/* $VF was: spr⅖“ */("85\u0007:\u001d2\u0015{\u0002/\u0010/\u0014"));
      } else {
         return this.spr_u2026_ != null && this.spr_u2026_.spr_u203C_ == 4;
      }
   }

   public int spr_u2026__u233A__uFEFF__u2014_/* $VF was: spr…⌺﻿— */() {
      return !this.spr_u25A4__u2515_/* $VF was: spr▤┕ */() ? this.spr_u2026_.spr_u2026_ : this.spr_u2031_.spr_u201C_;
   }

   public sprpeja spr_u2122__u2013_/* $VF was: spr™– */() {
      return !this.spr_u25A4__u2515_/* $VF was: spr▤┕ */()
         ? new sprpeja(this.spr_u2026_.spr_u2019_, this.spr_u2026_.spr_u00B6_, this.spr_u2026_.spr_u2020_, this.spr_u2026_.spr_u2031_)
         : new sprpeja(this.spr_u2031_.spr_u2021_, this.spr_u2031_.spr_u2031_, this.spr_u2031_.spr_u201D_, this.spr_u2031_.spr_u2020_);
   }

   public boolean spr_u2587__u2339__uFEFF__u2014_/* $VF was: spr▇⌹﻿— */() {
      if (this.spr_u2031_ == null && this.spr_u2026_ == null) {
         throw new sprquha(sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\np5\u007f/w'>0j\"j&"));
      } else {
         return this.spr_u2026_ != null && this.spr_u2026_.spr_u203C_ >= 3;
      }
   }

   public float spr_u2500__u00B6_/* $VF was: spr─¶ */() {
      return !this.spr_u25A4__u2515_/* $VF was: spr▤┕ */() ? this.spr_u2026_.spr_u2021_ : this.spr_u2031_.spr_u2019_;
   }

   public sprqnja spr_u2528__u233A__uFEFF__u2014_/* $VF was: spr┨⌺﻿— */() {
      if (this.spr_u2031_ == null) {
         throw new sprquha(spropca.spr_u2156__u201C_/* $VF was: spr⅖“ */("85\u0007:\u001d2\u0015{\u0002/\u0010/\u0014"));
      } else {
         return this.spr_u2031_.spr_u00AE_;
      }
   }

   public float spr_u233A__u00B6_/* $VF was: spr⌺¶ */() {
      return !this.spr_u25A4__u2515_/* $VF was: spr▤┕ */() ? this.spr_u2026_.spr_u2022_ : this.spr_u2031_.spr_u2122_;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return !this.spr_u25A4__u2515_/* $VF was: spr▤┕ */() ? this.spr_u2026_.spr_u00A9_ : this.spr_u2031_.spr_u00A9_;
   }

   public int spr_u2522__u2514_/* $VF was: spr┢└ */() {
      if (this.spr_u2031_ == null && this.spr_u2026_ == null) {
         throw new sprquha(sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\np5\u007f/w'>0j\"j&"));
      } else {
         return !this.spr_u25A4__u2515_/* $VF was: spr▤┕ */() ? this.spr_u2026_.spr_u201C_ : this.spr_u2031_.spr_u203C_;
      }
   }

   public boolean spr_u2501__u2519_/* $VF was: spr━┙ */() {
      if (this.spr_u2031_ == null && this.spr_u2026_ == null) {
         throw new sprquha(spropca.spr_u2156__u201C_/* $VF was: spr⅖“ */("85\u0007:\u001d2\u0015{\u0002/\u0010/\u0014"));
      } else {
         return this.spr_u2031_ != null && this.spr_u2031_.spr_u00B6_ == 2;
      }
   }

   public boolean spr_u2579__u233A__uFEFF__u2014_/* $VF was: spr╹⌺﻿— */() {
      return this.spr_u2551__u2519_/* $VF was: spr║┙ */() && (this.spr_u2026_.spr_u2018_ & 1) != 0;
   }

   public boolean spr_u2532__u233A__uFEFF__u2014_/* $VF was: spr┲⌺﻿— */() {
      if (this.spr_u2031_ == null && this.spr_u2026_ == null) {
         throw new sprquha(sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\np5\u007f/w'>0j\"j&"));
      } else {
         return this.spr_u2026_ != null && this.spr_u2026_.spr_u203C_ == 3;
      }
   }

   public boolean spr_u2551__u2519_/* $VF was: spr║┙ */() {
      if (this.spr_u2031_ == null && this.spr_u2026_ == null) {
         throw new sprquha(spropca.spr_u2156__u201C_/* $VF was: spr⅖“ */("85\u0007:\u001d2\u0015{\u0002/\u0010/\u0014"));
      } else {
         return this.spr_u2026_ != null && this.spr_u2026_.spr_u203C_ >= 4;
      }
   }

   public int spr_u2158__u2021__uFEFF__u2014_/* $VF was: spr⅘‡﻿— */() {
      if (this.spr_u2031_ == null && this.spr_u2026_ == null) {
         throw new sprquha(sprogf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\np5\u007f/w'>0j\"j&"));
      } else {
         return !this.spr_u25A4__u2515_/* $VF was: spr▤┕ */() ? this.spr_u2026_.spr_u00AE_ : this.spr_u2031_.spr_u2022_;
      }
   }
}
