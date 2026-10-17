package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Collection;
import java.util.Date;

public class sprbff {
   private final byte[] spr_u2020_;
   private sprri spr_u2026_ = new sprtxe();
   private final sprrgm spr_u203C_;
   private final sprjj spr_u201D_;
   private final sprqxe spr_u2031_;

   public void spr_u3004__u222C_/* $VF was: spr〄∬ */(sprqxe sprqxe, byte[] abyte) throws sprsdf {
      if (abyte != null && !sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, sprqxe.spr_u222C__u201D_/* $VF was: spr∬” */().spr_u2518__u201D_/* $VF was: spr┘” */())) {
         throw new sprsdf(sprstq.spr_u2156__u201C_/* $VF was: spr⅖“ */("91 =>,,5=x%9>0m<\"=>x#79x 99;%x?7\","));
      }
   }

   public void spr_u2555__u222C_/* $VF was: spr╕∬ */(sprsvl sprsvl) throws sprahf {
      this.spr_u2031_.spr_u2555__u222C_/* $VF was: spr╕∬ */(sprsvl);
   }

   public sprddm spr_u251F_/* $VF was: spr┟ */() {
      return this.spr_u203C_.spr_u251F_/* $VF was: spr┟ */();
   }

   public sprrgm spr_u2509__u201D_/* $VF was: spr┉” */() {
      return this.spr_u203C_;
   }

   public sprbff(sprrgm sprrgm, sprjj sprjj) throws sprahf, spruef {
      this.spr_u2020_ = null;

      try {
         this.spr_u203C_ = sprrgm;
         this.spr_u2031_ = new sprqxe(sprrgm.spr_u232D__u2501_/* $VF was: spr⌭━ */());
         this.spr_u201D_ = sprjj;
      } catch (IOException ioexception) {
         throw new spruef(ioexception.getMessage(), ioexception);
      }
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u203C_.spr_u2018_/* $VF was: spr‘ */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 5 << 3;
      int l1 = (2 ^ 5) << 4 ^ 2 << 1;
      int i2 = 3 << 3 ^ 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprbff(byte[] abyte, sprlj sprlj) throws sprahf, spruef {
      this(sprrgm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte), sprlj);
   }

   public sprqxe spr_u250A__u2021_/* $VF was: spr┊‡ */() {
      return this.spr_u2031_;
   }

   public static sprbff spr_u250C__u222D_/* $VF was: spr┌∭ */(sprqxe sprqxe, sprlj sprlj) throws sprahf, spruef {
      return new sprbff(new sprrgm(sprqxe.spr_u00AC__u2021_/* $VF was: spr¬‡ */().spr_u2509__u201D_/* $VF was: spr┉” */()), sprlj);
   }

   public Date spr_u257C__u222C_/* $VF was: spr╼∬ */() {
      sprtpl sprtpl;
      return (sprtpl = this.spr_u233E__u222C_/* $VF was: spr⌾∬ */()) != null ? sprtpl.spr_u00A9_/* $VF was: spr© */() : null;
   }

   public sprbff(byte[] abyte, sprrgm sprrgm, sprlj sprlj) throws sprahf, spruef {
      this.spr_u2020_ = abyte;

      try {
         sprrgm sprrgmx = this.spr_u203C_ = sprrgm;
         this.spr_u2031_ = new sprqxe(sprrgm.spr_u232D__u2501_/* $VF was: spr⌭━ */());
         this.spr_u201D_ = sprlj.spr_u2013__u00AC_/* $VF was: spr–¬ */(sprrgmx.spr_u251F_/* $VF was: spr┟ */());
      } catch (IOException ioexception) {
         throw new spruef(ioexception.getMessage(), ioexception);
      } catch (sprhjg sprhjg) {
         throw new spruef(sprhjg.getMessage(), sprhjg);
      }
   }

   public boolean spr_u322D__u20DF__u222C_/* $VF was: spr㈭⃟∬ */(spren spren, Date date) throws spruef {
      if (this.spr_u2031_.spr_u222C__u201D_/* $VF was: spr∬” */().spr_u251F__u2021_/* $VF was: spr┟‡ */().after(date)) {
         throw new sprsdf(sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("5J,F2W N1\u0003&F/F3B5J.MaW(N$\u0003(PaJ/\u00035K$\u0003'V5V3F"));
      }

      try {
         this.spr_u2504__u222D_/* $VF was: spr┄∭ */(spren, date);
         return true;
      } catch (Exception exception) {
         return false;
      }
   }

   public Date spr_u251F__u2021_/* $VF was: spr┟‡ */() {
      return this.spr_u2031_.spr_u222C__u201D_/* $VF was: spr∬” */().spr_u251F__u2021_/* $VF was: spr┟‡ */();
   }

   public sprbff(sprrgm sprrgm, sprlj sprlj) throws sprahf, spruef {
      this.spr_u2020_ = null;

      try {
         sprrgm sprrgmx = this.spr_u203C_ = sprrgm;
         this.spr_u2031_ = new sprqxe(sprrgm.spr_u232D__u2501_/* $VF was: spr⌭━ */());
         this.spr_u201D_ = sprlj.spr_u2013__u00AC_/* $VF was: spr–¬ */(sprrgmx.spr_u251F_/* $VF was: spr┟ */());
      } catch (IOException ioexception) {
         throw new spruef(ioexception.getMessage(), ioexception);
      } catch (sprhjg sprhjg) {
         throw new spruef(sprhjg.getMessage(), sprhjg);
      }
   }

   public void spr_u2504__u222D_/* $VF was: spr┄∭ */(spren spren, Date date) throws spruef {
      this.spr_u2539__u222C_/* $VF was: spr┹∬ */(spren instanceof sprodf, spren.spr_u2046__uFEFF__u2014_/* $VF was: spr⁆﻿— */(this.spr_u201D_, this.spr_u2020_), date);
   }

   public void spr_u2539__u222C_/* $VF was: spr┹∬ */(boolean i, byte[] abyte, Date date) throws spruef {
      if (this.spr_u2031_.spr_u222C__u201D_/* $VF was: spr∬” */().spr_u251F__u2021_/* $VF was: spr┟‡ */().after(date)) {
         throw new sprsdf(sprstq.spr_u2156__u201C_/* $VF was: spr⅖“ */("91 =>,,5=x*=#=?991\"6m,$5(x$+m1#x90(x+-9-?="));
      }

      this.spr_u2504__u222C_/* $VF was: spr┄∬ */((boolean)i, abyte, this.spr_u201D_);
      byte[] abyte1;
      sprbff sprbff;
      if (this.spr_u203C_.spr_u2121__u2500_/* $VF was: spr℡─ */() != null) {
         sprbff = this;
         abyte1 = this.spr_u2026_.spr_u258B__uFEFF__u2014_/* $VF was: spr▋﻿— */(this.spr_u201D_, this.spr_u203C_.spr_u2121__u2500_/* $VF was: spr℡─ */());
      } else {
         abyte1 = abyte;
         sprbff = this;
      }

      sprbff.spr_u3004__u222C_/* $VF was: spr〄∬ */(this.spr_u2031_, abyte1);
   }

   public sprtpl spr_u233E__u222C_/* $VF was: spr⌾∬ */() {
      sprug sprug;
      Collection collection;
      return (sprug = this.spr_u2031_.spr_u233B__u2021_/* $VF was: spr⌻‡ */()) != null
            && !(collection = sprug.spr_u2159_/* $VF was: spr⅙ */(this.spr_u2031_.spr_u2546__u201D_/* $VF was: spr╆” */())).isEmpty()
         ? (sprtpl)collection.iterator().next()
         : null;
   }

   public void spr_u2504__u222C_/* $VF was: spr┄∬ */(boolean i, byte[] abyte, sprjj sprjj) throws sprsdf {
      sprqgf[] asprqgf;
      if ((asprqgf = this.spr_u203C_.spr_u2121__u2500_/* $VF was: spr℡─ */()) != null) {
         sprqgf sprqgf = asprqgf[0];
         if (i || !sprqgf.spr_u233A__u222C_/* $VF was: spr⌺∬ */(abyte)) {
            if (sprqgf.spr_u201D__u222C_/* $VF was: spr”∬ */() <= 1
               || !sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, sprohf.spr_u2509__u222D_/* $VF was: spr┉∭ */(sprjj, sprqgf.spr_u2551__u00AC_/* $VF was: spr║¬ */()))) {
               throw new sprsdf(sprdsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("L#I$@5\u0003)B2KaM.WaE.V/G"));
            }
         }
      } else {
         if (!sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte, this.spr_u2031_.spr_u222C__u201D_/* $VF was: spr∬” */().spr_u2518__u201D_/* $VF was: spr┘” */())) {
            throw new sprsdf(sprstq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\":'=.,m0,+%x#79x+786)x$6m/?9=((<m,$5(+99 ("));
         }
      }
   }
}
