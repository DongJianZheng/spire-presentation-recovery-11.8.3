package com.spire.presentation.packages;

import com.spire.presentation.FontScheme;
import com.spire.presentation.IActivePresentation;
import com.spire.presentation.Presentation;
import com.spire.presentation.drawing.ColorScheme;
import com.spire.presentation.drawing.FormatScheme;
import java.lang.reflect.InvocationTargetException;

public class sprlnca implements IActivePresentation {
   private spryfz spr_u201C_;
   private static spralq spr_u2018_;
   private ColorScheme spr_u2020_;
   private FormatScheme spr_u2026_;
   private IActivePresentation spr_u203C_;
   private FontScheme spr_u201D_;
   public static final String spr_u2031_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/themeOverride";

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "image";
      spr_u2018_ = sprpcz.spr_u2326__u2590_(astring);
   }

   public FormatScheme spr_u224B__u25A9_() {
      return this.spr_u2026_;
   }

   public sprlnca(IActivePresentation iactivepresentation, sprqkz sprqkz, spryfz spryfz) throws Exception {
      this(iactivepresentation);
      this.spr_u2503__u2156_(sprqkz, spryfz);
   }

   public ColorScheme spr_u2519__u2156_() {
      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = new ColorScheme(this);
      }

      return this.spr_u2020_;
   }

   public ColorScheme spr_u2326__u25A8_() {
      return this.spr_u2020_;
   }

   public sprlnca(IActivePresentation iactivepresentation) {
      this.spr_u203C_ = iactivepresentation;
   }

   public boolean spr_u250A__u2013_() {
      return this.spr_u2020_ == null && this.spr_u201D_ == null && this.spr_u2026_ == null;
   }

   public void spr_u2503__u2156_(sprqkz sprqkz, spryfz spryfz) throws Exception {
      sprkez sprkez = new sprkez(sprqkz);
      sprqkz.spr_u253D__u2591_(sprkez, spryfz.spr_u2018_, null, false, false, false);
      this.spr_u2527__u2539_(sprkez.spr_u252F__u253B_());
      sprkez.spr_u2022_.spr_u258E__u258F_(spr_u2018_);
      this.spr_u201C_ = sprkez.spr_u00AE_;
      this.spr_u201C_.spr_u201D_ = this;
   }

   public FontScheme spr_u222C__u2582_() {
      return this.spr_u201D_;
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u203C_.getPresentation();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public java.lang.String spr_u232C__u2156_() throws java.lang.Exception {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u250A__u2013_();
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.spryfz recoveredValue1 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
         if (recoveredValue1 == null) {
            return (java.lang.String)(null);
         } else {
            com.spire.presentation.packages.spryfz recoveredValue2 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
            com.spire.presentation.packages.sprkyq recoveredValue3 = ((com.spire.presentation.packages.spryfz)(recoveredValue2)).spr_u00B6_;
            com.spire.presentation.packages.sprhfr recoveredValue4 = ((com.spire.presentation.packages.sprkyq)(recoveredValue3)).spr_u252F__u253B_();
            ((com.spire.presentation.packages.sprhfr)(recoveredValue4)).spr_u25A9__u250E_();
            return (java.lang.String)(null);
         }
      }
      com.spire.presentation.packages.spryfz recoveredValue5 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
      if (recoveredValue5 != null) {
         com.spire.presentation.packages.spryfz recoveredValue6 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
         com.spire.presentation.packages.sprkyq recoveredValue7 = ((com.spire.presentation.packages.spryfz)(recoveredValue6)).spr_u00B6_;
         com.spire.presentation.packages.sprhfr recoveredValue8 = ((com.spire.presentation.packages.sprkyq)(recoveredValue7)).spr_u252F__u253B_();
         ((com.spire.presentation.packages.sprhfr)(recoveredValue8)).spr_u25A9__u250E_();
         tryExitrecoveredValue9: {
   try {
            com.spire.presentation.packages.spryfz recoveredValue10 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
            com.spire.presentation.packages.sprkyq recoveredValue11 = ((com.spire.presentation.packages.spryfz)(recoveredValue10)).spr_u00B6_;
            com.spire.presentation.packages.sprhfr recoveredValue12 = ((com.spire.presentation.packages.sprkyq)(recoveredValue11)).spr_u252F__u253B_();
            this.spr_u2120__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue12));
            
            break tryExitrecoveredValue9;
         } catch (java.lang.IllegalAccessException recoveredValue14) {
            ((java.lang.IllegalAccessException)(recoveredValue14)).printStackTrace();
            com.spire.presentation.packages.spryfz recoveredValue15 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
            java.lang.String recoveredValue16 = ((com.spire.presentation.packages.spryfz)(recoveredValue15)).spr_u2018_;
            return (java.lang.String)(recoveredValue16);
         } catch (java.lang.reflect.InvocationTargetException recoveredValue17) {
            ((java.lang.reflect.InvocationTargetException)(recoveredValue17)).printStackTrace();
            com.spire.presentation.packages.spryfz recoveredValue18 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
            java.lang.String recoveredValue19 = ((com.spire.presentation.packages.spryfz)(recoveredValue18)).spr_u2018_;
            return (java.lang.String)(recoveredValue19);
         } catch (java.lang.InstantiationException recoveredValue20) {
            ((java.lang.InstantiationException)(recoveredValue20)).printStackTrace();
            com.spire.presentation.packages.spryfz recoveredValue21 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
            java.lang.String recoveredValue22 = ((com.spire.presentation.packages.spryfz)(recoveredValue21)).spr_u2018_;
            return (java.lang.String)(recoveredValue22);
         }
         }
         com.spire.presentation.packages.spryfz recoveredValue23 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
         java.lang.String recoveredValue24 = ((com.spire.presentation.packages.spryfz)(recoveredValue23)).spr_u2018_;
         return (java.lang.String)(recoveredValue24);
      } else {
         com.spire.presentation.Presentation recoveredValue25 = ((com.spire.presentation.packages.sprlnca)(this)).getPresentation();
         com.spire.presentation.packages.sprrbca recoveredValue26 = ((com.spire.presentation.Presentation)(recoveredValue25)).spr_u2547__u2154_();
         com.spire.presentation.packages.sprqkz recoveredValue27 = ((com.spire.presentation.packages.sprrbca)(recoveredValue26)).spr_u2595__uFEFF__u2014_;
         com.spire.presentation.packages.sprqkz recoveredValue28 = recoveredValue27;
         java.lang.String recoveredValue29 = "application/vnd.openxmlformats-officedocument.themeOverride+xml";
         java.lang.String recoveredValue30 = "\u0015;J?\u0015?R.W.\u0015?R.W.u=_9H\"^.";
         java.lang.String recoveredValue31 = com.spire.presentation.packages.sprfke.spr_u2156__u201C_((java.lang.String)(recoveredValue30));
         java.lang.String recoveredValue32 = "xml";
         com.spire.presentation.packages.spryfz recoveredValue33 = ((com.spire.presentation.packages.sprqkz)(recoveredValue27)).spr_u2013__u2592_((java.lang.String)(recoveredValue29), (java.lang.String)(recoveredValue31), (java.lang.String)(recoveredValue32));
         ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_ = recoveredValue33;
         com.spire.presentation.packages.spryfz recoveredValue34 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
         ((com.spire.presentation.packages.spryfz)(recoveredValue34)).spr_u201D_ = this;
         com.spire.presentation.packages.spryfz recoveredValue35 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
         com.spire.presentation.packages.sprkez recoveredValue37 = new com.spire.presentation.packages.sprkez((com.spire.presentation.packages.sprqkz)(recoveredValue28));
         ((com.spire.presentation.packages.spryfz)(recoveredValue35)).spr_u00B6_ = recoveredValue37;
         com.spire.presentation.packages.spryfz recoveredValue38 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
         com.spire.presentation.packages.sprkyq recoveredValue39 = ((com.spire.presentation.packages.spryfz)(recoveredValue38)).spr_u00B6_;
         com.spire.presentation.packages.spryfz recoveredValue40 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
         ((com.spire.presentation.packages.sprkyq)(recoveredValue39)).spr_u00AE_ = recoveredValue40;
         com.spire.presentation.packages.spryfz recoveredValue41 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
         com.spire.presentation.packages.sprkyq recoveredValue42 = ((com.spire.presentation.packages.spryfz)(recoveredValue41)).spr_u00B6_;
         java.lang.String recoveredValue43 = "\u001eFZ\u0014NYT\u001cP\nK\u0016LD\u0000H\fI\u0000YG\u0017A\u0016F\u0010L\u001e\u001f[w-dT\u001a[\u0002\nV\u0018L\u001dC\u0015M\u0017GD\u0000\u0000G\n\u0000F\u001cECCV\u0011G\u0014G6T\u001cP\u000bK\u001dGYZ\u0014N\u0017QCCD\u0000\u0011V\rRC\rVQ\u001aJ\u001cO\u0018QWM\tG\u0017Z\u0014N\u001fM\u000bO\u0018V\n\f\u0016P\u001e\r\u001dP\u0018U\u0010L\u001eO\u0015\rK\u0012I\u0014VO\u0018K\u0017\u0000V\u001c";
         java.lang.String recoveredValue44 = com.spire.presentation.packages.sprbeea.spr_u2156__u201C_((java.lang.String)(recoveredValue43));
         ((com.spire.presentation.packages.sprkyq)(recoveredValue42)).spr_u224B__u253B_((java.lang.String)(recoveredValue44));
         com.spire.presentation.packages.spryfz recoveredValue45 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
         com.spire.presentation.packages.sprkyq recoveredValue46 = ((com.spire.presentation.packages.spryfz)(recoveredValue45)).spr_u00B6_;
         com.spire.presentation.packages.sprpcz recoveredValue49 = new com.spire.presentation.packages.sprpcz((com.spire.presentation.packages.spralq)((com.spire.presentation.packages.sprlnca.spr_u2018_)));
         ((com.spire.presentation.packages.sprkyq)(recoveredValue46)).spr_u2022_ = recoveredValue49;
         tryExitrecoveredValue50: {
   try {
            com.spire.presentation.packages.spryfz recoveredValue51 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
            com.spire.presentation.packages.sprkyq recoveredValue52 = ((com.spire.presentation.packages.spryfz)(recoveredValue51)).spr_u00B6_;
            com.spire.presentation.packages.sprhfr recoveredValue53 = ((com.spire.presentation.packages.sprkyq)(recoveredValue52)).spr_u252F__u253B_();
            this.spr_u2120__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue53));
            
            break tryExitrecoveredValue50;
         } catch (java.lang.IllegalAccessException recoveredValue55) {
            ((java.lang.IllegalAccessException)(recoveredValue55)).printStackTrace();
            com.spire.presentation.packages.spryfz recoveredValue56 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
            java.lang.String recoveredValue57 = ((com.spire.presentation.packages.spryfz)(recoveredValue56)).spr_u2018_;
            return (java.lang.String)(recoveredValue57);
         } catch (java.lang.reflect.InvocationTargetException recoveredValue58) {
            ((java.lang.reflect.InvocationTargetException)(recoveredValue58)).printStackTrace();
            com.spire.presentation.packages.spryfz recoveredValue59 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
            java.lang.String recoveredValue60 = ((com.spire.presentation.packages.spryfz)(recoveredValue59)).spr_u2018_;
            return (java.lang.String)(recoveredValue60);
         } catch (java.lang.InstantiationException recoveredValue61) {
            ((java.lang.InstantiationException)(recoveredValue61)).printStackTrace();
            com.spire.presentation.packages.spryfz recoveredValue62 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
            java.lang.String recoveredValue63 = ((com.spire.presentation.packages.spryfz)(recoveredValue62)).spr_u2018_;
            return (java.lang.String)(recoveredValue63);
         }
         }
         com.spire.presentation.packages.spryfz recoveredValue64 = ((com.spire.presentation.packages.sprlnca)(this)).spr_u201C_;
         java.lang.String recoveredValue65 = ((com.spire.presentation.packages.spryfz)(recoveredValue64)).spr_u2018_;
         return (java.lang.String)(recoveredValue65);
      }
   }


   private void spr_u2527__u2539_(sprhfr source) {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      if (source.spr_u2120__u253A_("clrScheme", a) != null) {
         this.spr_u2020_ = new ColorScheme(this);
         this.spr_u2020_.spr_u2587__u2539_(source, "clrScheme", a);
      }

      if (source.spr_u2120__u253A_("fontScheme", a) != null) {
         this.spr_u201D_ = new FontScheme();
         this.spr_u201D_.spr_u2587__u2539_(source, "fontScheme", a);
      }

      if (source.spr_u2120__u253A_("fmtScheme", a) != null) {
         this.spr_u2026_ = new FormatScheme(this);
         this.spr_u2026_.spr_u2587__u2539_(source, "fmtScheme", a);
      }
   }


   private void spr_u2120__u2539_(sprhfr target) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u25A6__u2539_(target, "clrScheme", a);
      }

      if (this.spr_u201D_ != null) {
         this.spr_u201D_.spr_u25A6__u2539_(target, "fontScheme", a);
      }

      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u25A6__u2539_(target, "fmtScheme", a);
      }
   }
}
